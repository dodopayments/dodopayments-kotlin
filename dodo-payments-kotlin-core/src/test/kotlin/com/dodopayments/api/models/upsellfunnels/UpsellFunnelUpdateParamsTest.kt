// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelUpdateParamsTest {

    @Test
    fun create() {
        UpsellFunnelUpdateParams.builder().id("id").name("name").build()
    }

    @Test
    fun pathParams() {
        val params = UpsellFunnelUpdateParams.builder().id("id").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params = UpsellFunnelUpdateParams.builder().id("id").name("name").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("name")
    }
}
