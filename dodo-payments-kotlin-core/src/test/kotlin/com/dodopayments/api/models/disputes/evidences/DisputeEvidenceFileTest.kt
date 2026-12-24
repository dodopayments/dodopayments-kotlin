// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DisputeEvidenceFileTest {

    @Test
    fun create() {
        val disputeEvidenceFile =
            DisputeEvidenceFile.builder()
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .contentType("content_type")
                .evidenceType(EvidenceFileType.RECEIPT)
                .fileName("file_name")
                .sizeBytes(0L)
                .build()

        assertThat(disputeEvidenceFile.fileId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(disputeEvidenceFile.contentType()).isEqualTo("content_type")
        assertThat(disputeEvidenceFile.evidenceType()).isEqualTo(EvidenceFileType.RECEIPT)
        assertThat(disputeEvidenceFile.fileName()).isEqualTo("file_name")
        assertThat(disputeEvidenceFile.sizeBytes()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val disputeEvidenceFile =
            DisputeEvidenceFile.builder()
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .contentType("content_type")
                .evidenceType(EvidenceFileType.RECEIPT)
                .fileName("file_name")
                .sizeBytes(0L)
                .build()

        val roundtrippedDisputeEvidenceFile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(disputeEvidenceFile),
                jacksonTypeRef<DisputeEvidenceFile>(),
            )

        assertThat(roundtrippedDisputeEvidenceFile).isEqualTo(disputeEvidenceFile)
    }
}
