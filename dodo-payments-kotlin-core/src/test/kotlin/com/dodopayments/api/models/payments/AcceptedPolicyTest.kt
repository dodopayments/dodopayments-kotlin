// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payments

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcceptedPolicyTest {

    @Test
    fun create() {
        val acceptedPolicy =
            AcceptedPolicy.builder()
                .brandId("brand_id")
                .termsOfService("terms_of_service")
                .privacyPolicy("privacy_policy")
                .refundPolicy("refund_policy")
                .build()

        assertThat(acceptedPolicy.brandId()).isEqualTo("brand_id")
        assertThat(acceptedPolicy.termsOfService()).isEqualTo("terms_of_service")
        assertThat(acceptedPolicy.privacyPolicy()).isEqualTo("privacy_policy")
        assertThat(acceptedPolicy.refundPolicy()).isEqualTo("refund_policy")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val acceptedPolicy =
            AcceptedPolicy.builder()
                .brandId("brand_id")
                .termsOfService("terms_of_service")
                .privacyPolicy("privacy_policy")
                .refundPolicy("refund_policy")
                .build()

        val roundtrippedAcceptedPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(acceptedPolicy),
                jacksonTypeRef<AcceptedPolicy>(),
            )

        assertThat(roundtrippedAcceptedPolicy).isEqualTo(acceptedPolicy)
    }
}
