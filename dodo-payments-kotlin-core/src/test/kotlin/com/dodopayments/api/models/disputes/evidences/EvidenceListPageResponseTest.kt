// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvidenceListPageResponseTest {

    @Test
    fun create() {
        val evidenceListPageResponse =
            EvidenceListPageResponse.builder()
                .addItem(
                    DisputeEvidence.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addFile(
                            DisputeEvidenceFile.builder()
                                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .contentType("content_type")
                                .evidenceType(EvidenceFileType.RECEIPT)
                                .fileName("file_name")
                                .sizeBytes(0L)
                                .build()
                        )
                        .accessLogId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .disputeId("dispute_id")
                        .evidenceDocId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .productServiceDetails("product_service_details")
                        .productType("product_type")
                        .reasonToWin("reason_to_win")
                        .remarks("remarks")
                        .build()
                )
                .build()

        assertThat(evidenceListPageResponse.items())
            .containsExactly(
                DisputeEvidence.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addFile(
                        DisputeEvidenceFile.builder()
                            .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .contentType("content_type")
                            .evidenceType(EvidenceFileType.RECEIPT)
                            .fileName("file_name")
                            .sizeBytes(0L)
                            .build()
                    )
                    .accessLogId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .disputeId("dispute_id")
                    .evidenceDocId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .productServiceDetails("product_service_details")
                    .productType("product_type")
                    .reasonToWin("reason_to_win")
                    .remarks("remarks")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val evidenceListPageResponse =
            EvidenceListPageResponse.builder()
                .addItem(
                    DisputeEvidence.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addFile(
                            DisputeEvidenceFile.builder()
                                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .contentType("content_type")
                                .evidenceType(EvidenceFileType.RECEIPT)
                                .fileName("file_name")
                                .sizeBytes(0L)
                                .build()
                        )
                        .accessLogId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .disputeId("dispute_id")
                        .evidenceDocId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .productServiceDetails("product_service_details")
                        .productType("product_type")
                        .reasonToWin("reason_to_win")
                        .remarks("remarks")
                        .build()
                )
                .build()

        val roundtrippedEvidenceListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(evidenceListPageResponse),
                jacksonTypeRef<EvidenceListPageResponse>(),
            )

        assertThat(roundtrippedEvidenceListPageResponse).isEqualTo(evidenceListPageResponse)
    }
}
