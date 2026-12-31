// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvidenceFileInputTest {

    @Test
    fun create() {
        val evidenceFileInput =
            EvidenceFileInput.builder()
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .fileName("file_name")
                .evidenceType(EvidenceFileType.RECEIPT)
                .build()

        assertThat(evidenceFileInput.fileId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(evidenceFileInput.fileName()).isEqualTo("file_name")
        assertThat(evidenceFileInput.evidenceType()).isEqualTo(EvidenceFileType.RECEIPT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val evidenceFileInput =
            EvidenceFileInput.builder()
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .fileName("file_name")
                .evidenceType(EvidenceFileType.RECEIPT)
                .build()

        val roundtrippedEvidenceFileInput =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(evidenceFileInput),
                jacksonTypeRef<EvidenceFileInput>(),
            )

        assertThat(roundtrippedEvidenceFileInput).isEqualTo(evidenceFileInput)
    }
}
