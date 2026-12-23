// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CheckoutSessionExpireParamsTest {

    @Test
    fun create() {
        CheckoutSessionExpireParams.builder().id("cks_n010SZaY4NXc7F1ck3Tq1").build()
    }

    @Test
    fun pathParams() {
        val params = CheckoutSessionExpireParams.builder().id("cks_n010SZaY4NXc7F1ck3Tq1").build()

        assertThat(params._pathParam(0)).isEqualTo("cks_n010SZaY4NXc7F1ck3Tq1")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
