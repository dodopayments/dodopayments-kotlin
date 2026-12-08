// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.brands.policies

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PolicyUpdateParamsTest {

    @Test
    fun create() {
        PolicyUpdateParams.builder()
            .id("brnd_8dFiAW42v28JzhlVSocjq")
            .termsOfService("terms_of_service")
            .privacyPolicy("privacy_policy")
            .refundPolicy("refund_policy")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PolicyUpdateParams.builder()
                .id("brnd_8dFiAW42v28JzhlVSocjq")
                .termsOfService("terms_of_service")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("brnd_8dFiAW42v28JzhlVSocjq")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            PolicyUpdateParams.builder()
                .id("brnd_8dFiAW42v28JzhlVSocjq")
                .termsOfService("terms_of_service")
                .privacyPolicy("privacy_policy")
                .refundPolicy("refund_policy")
                .build()

        val body = params._body()

        assertThat(body.termsOfService()).isEqualTo("terms_of_service")
        assertThat(body.privacyPolicy()).isEqualTo("privacy_policy")
        assertThat(body.refundPolicy()).isEqualTo("refund_policy")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            PolicyUpdateParams.builder()
                .id("brnd_8dFiAW42v28JzhlVSocjq")
                .termsOfService("terms_of_service")
                .build()

        val body = params._body()

        assertThat(body.termsOfService()).isEqualTo("terms_of_service")
    }
}
