// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts.customers

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerAttachParamsTest {

    @Test
    fun create() {
        CustomerAttachParams.builder().discountId("discount_id").addCustomerId("string").build()
    }

    @Test
    fun pathParams() {
        val params =
            CustomerAttachParams.builder().discountId("discount_id").addCustomerId("string").build()

        assertThat(params._pathParam(0)).isEqualTo("discount_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CustomerAttachParams.builder().discountId("discount_id").addCustomerId("string").build()

        val body = params._body()

        assertThat(body.customerIds()).containsExactly("string")
    }
}
