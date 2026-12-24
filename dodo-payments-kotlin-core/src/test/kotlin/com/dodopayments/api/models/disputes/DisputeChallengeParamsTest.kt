// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.models.disputes.evidences.EvidenceFileInput
import com.dodopayments.api.models.disputes.evidences.EvidenceFileType
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DisputeChallengeParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params = DisputeChallengeParams.builder().disputeId("dispute_id").build()

        assertThat(params._pathParam(0)).isEqualTo("dispute_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.files())
            .containsExactly(
                EvidenceFileInput.builder()
                    .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .fileName("file_name")
                    .evidenceType(EvidenceFileType.RECEIPT)
                    .build()
            )
        assertThat(body.productServiceDetails()).isEqualTo("product_service_details")
        assertThat(body.productType()).isEqualTo("product_type")
        assertThat(body.reasonToWin()).isEqualTo("reason_to_win")
        assertThat(body.remarks()).isEqualTo("remarks")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = DisputeChallengeParams.builder().disputeId("dispute_id").build()

        val body = params._body()
    }
}
