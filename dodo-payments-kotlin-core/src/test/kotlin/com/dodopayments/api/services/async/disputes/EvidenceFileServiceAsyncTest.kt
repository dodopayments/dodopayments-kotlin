// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EvidenceFileServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceFileServiceAsync = client.disputes().evidenceFiles()

        val evidenceFileUpload = evidenceFileServiceAsync.create("dispute_id")

        evidenceFileUpload.validate()
    }
}
