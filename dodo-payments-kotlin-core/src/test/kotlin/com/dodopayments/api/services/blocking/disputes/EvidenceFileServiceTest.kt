// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.disputes

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EvidenceFileServiceTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceFileService = client.disputes().evidenceFiles()

        val evidenceFileUpload = evidenceFileService.create("dispute_id")

        evidenceFileUpload.validate()
    }
}
