// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.evidences.EvidenceFileInput
import com.dodopayments.api.models.disputes.evidences.EvidenceFileType
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class DisputeServiceAsyncTest {

    @Test
    suspend fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDispute = disputeServiceAsync.retrieve("dispute_id")

        getDispute.validate()
    }

    @Test
    suspend fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val page = disputeServiceAsync.list()

        page.response().validate()
    }

    @Test
    suspend fun accept() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDispute = disputeServiceAsync.accept("dispute_id")

        getDispute.validate()
    }

    @Test
    suspend fun challenge() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDispute =
            disputeServiceAsync.challenge(
                DisputeChallengeParams.builder()
                    .disputeId("dispute_id")
                    .addFile(
                        EvidenceFileInput.builder()
                            .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .fileName("file_name")
                            .evidenceType(EvidenceFileType.RECEIPT)
                            .build()
                    )
                    .productServiceDetails("product_service_details")
                    .productType("product_type")
                    .reasonToWin("reason_to_win")
                    .remarks("remarks")
                    .build()
            )

        getDispute.validate()
    }
}
