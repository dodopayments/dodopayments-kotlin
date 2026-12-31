// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.disputes

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EvidenceServiceTest {

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceService = client.disputes().evidences()

        val disputeEvidence =
            evidenceService.retrieve(
                EvidenceRetrieveParams.builder()
                    .disputeId("dispute_id")
                    .evidenceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        disputeEvidence.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceService = client.disputes().evidences()

        val page = evidenceService.list("dispute_id")

        page.response().validate()
    }
}
