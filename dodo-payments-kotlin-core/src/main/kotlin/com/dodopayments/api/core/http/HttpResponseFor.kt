package com.dodopayments.api.core.http

import com.dodopayments.api.core.http.HttpResponse.Handler
import java.io.InputStream
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.asExecutor
import kotlinx.coroutines.suspendCancellableCoroutine

interface HttpResponseFor<T> : HttpResponse {

    fun parse(): T
}

internal fun <T> HttpResponse.parseable(parse: () -> T): HttpResponseFor<T> =
    object : HttpResponseFor<T> {

        private val parsed: T by lazy { parse() }

        override fun parse(): T = parsed

        override fun statusCode(): Int = this@parseable.statusCode()

        override fun headers(): Headers = this@parseable.headers()

        override fun body(): InputStream = this@parseable.body()

        override fun close() = this@parseable.close()
    }

/**
 * The threads for blocking work of the client. The client does not use `Dispatchers.IO`, because
 * callers can hold all of its threads while they wait for the client. A limited view of it needs
 * kotlinx-coroutines 1.9, and an app can have an older version.
 */
internal val ioDispatcher: CoroutineDispatcher =
    ThreadPoolExecutor(64, 64, 60, TimeUnit.SECONDS, LinkedBlockingQueue()) { runnable ->
            Thread(runnable, "dodo-payments-kotlin-core-io").apply { isDaemon = true }
        }
        .apply { allowCoreThreadTimeOut(true) }
        .asCoroutineDispatcher()

/** Parses the response on an I/O thread, because this can wait for the body. */
internal suspend fun <T> HttpResponseFor<T>.parseAsync(): T = readAsync(::parse)

/** Handles the response on an I/O thread, because this can wait for the body of an error. */
internal suspend fun Handler<HttpResponse>.handleAsync(response: HttpResponse): HttpResponse =
    readAsync {
        try {
            handle(response)
        } catch (e: Throwable) {
            response.close()
            throw e
        }
    }

/** A cancelled caller continues at once. It does not wait until [read] ends. */
private suspend fun <T> readAsync(read: () -> T): T = suspendCancellableCoroutine { continuation ->
    ioDispatcher.asExecutor().execute { continuation.resumeWith(runCatching(read)) }
}
