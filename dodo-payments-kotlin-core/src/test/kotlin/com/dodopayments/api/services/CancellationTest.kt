// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services

import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder
import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.status
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import java.net.InetAddress
import java.net.ServerSocket
import java.time.Duration
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class CancellationTest {

    enum class Stall(val response: ResponseDefinitionBuilder) {
        BEFORE_THE_RESPONSE(ok("{}").withFixedDelay(10_000)),
        // The first of 100 parts arrives after 100 ms, and the JSON value is in the last one.
        IN_THE_BODY(ok("{}".padStart(100)).withChunkedDribbleDelay(100, 10_000)),
        IN_THE_ERROR_BODY(
            status(400).withBody("{}".padStart(100)).withChunkedDribbleDelay(100, 10_000)
        ),
    }

    @ParameterizedTest
    @EnumSource
    fun timeout_endsTheCall(stall: Stall, wmRuntimeInfo: WireMockRuntimeInfo) {
        stubFor(get(anyUrl()).willReturn(stall.response))
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .maxRetries(0)
                .timeout(Duration.ofSeconds(30))
                .bearerToken("My Bearer Token")
                .build()
        val service = client.checkoutSessions()

        // The call and the timeout share one thread, so this also shows that the call does not
        // block it.
        assertThrows<TimeoutCancellationException> {
            runBlocking { withTimeout(500) { service.retrieve("id") } }
        }
    }

    @Test
    fun cancel_whileTheBodyIsRead_closesTheConnection() {
        ServerSocket(0, 1, InetAddress.getLoopbackAddress()).use { server ->
            val client =
                DodoPaymentsOkHttpClientAsync.builder()
                    .baseUrl("http://127.0.0.1:${server.localPort}")
                    .maxRetries(0)
                    .timeout(Duration.ofSeconds(30))
                    .bearerToken("My Bearer Token")
                    .build()
            val service = client.checkoutSessions()
            val bodyStarted = CompletableDeferred<Unit>()
            // The server sends a part of the body, and then waits until the client closes the
            // connection.
            val connectionClosed = CompletableFuture.supplyAsync {
                server.accept().use { socket ->
                    val reader = socket.getInputStream().bufferedReader()
                    while (!reader.readLine().isNullOrEmpty()) {}
                    socket
                        .getOutputStream()
                        .write("HTTP/1.1 200 OK\r\nContent-Length: 2\r\n\r\n{".toByteArray())
                    bodyStarted.complete(Unit)
                    runCatching { reader.read() }.getOrDefault(-1) == -1
                }
            }

            runBlocking {
                val call = launch { service.retrieve("id") }
                bodyStarted.await()
                call.cancel()
                call.join()
            }

            assertThat(connectionClosed.get(10, TimeUnit.SECONDS)).isTrue()
        }
    }

    @Test
    fun blockingCalls_onAllThreadsOfDispatchersIo_end(wmRuntimeInfo: WireMockRuntimeInfo) {
        stubFor(get(anyUrl()).willReturn(ok("{}")))
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .maxRetries(0)
                .timeout(Duration.ofSeconds(30))
                .bearerToken("My Bearer Token")
                .build()
        val service = client.checkoutSessions()
        val threads = maxOf(64, Runtime.getRuntime().availableProcessors())
        val allThreadsAreHeld = CountDownLatch(threads)

        runBlocking {
            List(threads + 1) {
                    async(Dispatchers.IO) {
                        allThreadsAreHeld.countDown()
                        check(allThreadsAreHeld.await(10, TimeUnit.SECONDS))
                        runBlocking { withTimeout(10_000) { service.retrieve("id") } }
                    }
                }
                .awaitAll()
        }
    }
}
