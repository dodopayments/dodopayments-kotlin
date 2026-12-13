// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.me

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeCredentialTest {

    @Test
    fun create() {
        val meCredential =
            MeCredential.builder()
                .addAllowedCidr("string")
                .addScope("string")
                .type(CredentialKind.API_KEY)
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .neverExpires(true)
                .build()

        assertThat(meCredential.allowedCidrs()).containsExactly("string")
        assertThat(meCredential.scopes()).containsExactly("string")
        assertThat(meCredential.type()).isEqualTo(CredentialKind.API_KEY)
        assertThat(meCredential.id()).isEqualTo("id")
        assertThat(meCredential.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meCredential.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meCredential.name()).isEqualTo("name")
        assertThat(meCredential.neverExpires()).isEqualTo(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meCredential =
            MeCredential.builder()
                .addAllowedCidr("string")
                .addScope("string")
                .type(CredentialKind.API_KEY)
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .neverExpires(true)
                .build()

        val roundtrippedMeCredential =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meCredential),
                jacksonTypeRef<MeCredential>(),
            )

        assertThat(roundtrippedMeCredential).isEqualTo(meCredential)
    }
}
