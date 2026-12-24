// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidencefiles

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvidenceFileUploadTest {

    @Test
    fun create() {
        val evidenceFileUpload =
            EvidenceFileUpload.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .uploadUrl("upload_url")
                .build()

        assertThat(evidenceFileUpload.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(evidenceFileUpload.fileId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(evidenceFileUpload.uploadUrl()).isEqualTo("upload_url")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val evidenceFileUpload =
            EvidenceFileUpload.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .uploadUrl("upload_url")
                .build()

        val roundtrippedEvidenceFileUpload =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(evidenceFileUpload),
                jacksonTypeRef<EvidenceFileUpload>(),
            )

        assertThat(roundtrippedEvidenceFileUpload).isEqualTo(evidenceFileUpload)
    }
}
