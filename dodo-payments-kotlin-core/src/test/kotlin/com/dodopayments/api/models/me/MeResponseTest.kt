// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.me

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeResponseTest {

    @Test
    fun create() {
        val meResponse =
            MeResponse.builder()
                .businessId("business_id")
                .credential(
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
                )
                .liveMode(true)
                .businessName("business_name")
                .build()

        assertThat(meResponse.businessId()).isEqualTo("business_id")
        assertThat(meResponse.credential())
            .isEqualTo(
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
            )
        assertThat(meResponse.liveMode()).isEqualTo(true)
        assertThat(meResponse.businessName()).isEqualTo("business_name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meResponse =
            MeResponse.builder()
                .businessId("business_id")
                .credential(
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
                )
                .liveMode(true)
                .businessName("business_name")
                .build()

        val roundtrippedMeResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meResponse),
                jacksonTypeRef<MeResponse>(),
            )

        assertThat(roundtrippedMeResponse).isEqualTo(meResponse)
    }
}
