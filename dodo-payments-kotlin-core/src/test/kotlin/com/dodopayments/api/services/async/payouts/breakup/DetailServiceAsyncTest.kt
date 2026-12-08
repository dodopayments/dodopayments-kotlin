// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.payouts.breakup

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.parallel.ResourceLock

@ExtendWith(TestServerExtension::class)
@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class DetailServiceAsyncTest {

    @Test
    suspend fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()

        val page = detailServiceAsync.list("pyt_zFTrrn4sk3x3y2vjDBW3T")

        page.response().validate()
    }

    @Test
    suspend fun downloadCsv() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()

        detailServiceAsync.downloadCsv("pyt_zFTrrn4sk3x3y2vjDBW3T")
    }

    @Test
    suspend fun downloadXlsx(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response = detailServiceAsync.downloadXlsx("pyt_zFTrrn4sk3x3y2vjDBW3T")

        assertThat(response.body()).hasContent("abc")
    }
}
