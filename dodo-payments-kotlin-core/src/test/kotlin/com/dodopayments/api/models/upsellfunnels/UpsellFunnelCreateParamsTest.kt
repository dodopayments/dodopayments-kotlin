// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelCreateParamsTest {

    @Test
    fun create() {
        UpsellFunnelCreateParams.builder().name("name").build()
    }

    @Test
    fun body() {
        val params = UpsellFunnelCreateParams.builder().name("name").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("name")
    }
}
