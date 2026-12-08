// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.brands.policies

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BrandPoliciesTest {

    @Test
    fun create() {
        val brandPolicies =
            BrandPolicies.builder()
                .brandId("brand_id")
                .policies(
                    BrandPolicies.Policies.builder()
                        .termsOfService("terms_of_service")
                        .privacyPolicy("privacy_policy")
                        .refundPolicy("refund_policy")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(brandPolicies.brandId()).isEqualTo("brand_id")
        assertThat(brandPolicies.policies())
            .isEqualTo(
                BrandPolicies.Policies.builder()
                    .termsOfService("terms_of_service")
                    .privacyPolicy("privacy_policy")
                    .refundPolicy("refund_policy")
                    .build()
            )
        assertThat(brandPolicies.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val brandPolicies =
            BrandPolicies.builder()
                .brandId("brand_id")
                .policies(
                    BrandPolicies.Policies.builder()
                        .termsOfService("terms_of_service")
                        .privacyPolicy("privacy_policy")
                        .refundPolicy("refund_policy")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBrandPolicies =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(brandPolicies),
                jacksonTypeRef<BrandPolicies>(),
            )

        assertThat(roundtrippedBrandPolicies).isEqualTo(brandPolicies)
    }
}
