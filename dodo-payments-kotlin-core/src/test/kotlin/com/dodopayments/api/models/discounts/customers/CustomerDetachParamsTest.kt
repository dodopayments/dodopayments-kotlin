// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts.customers

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerDetachParamsTest {

    @Test
    fun create() {
        CustomerDetachParams.builder().discountId("discount_id").customerId("customer_id").build()
    }

    @Test
    fun pathParams() {
        val params =
            CustomerDetachParams.builder()
                .discountId("discount_id")
                .customerId("customer_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("discount_id")
        assertThat(params._pathParam(1)).isEqualTo("customer_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
