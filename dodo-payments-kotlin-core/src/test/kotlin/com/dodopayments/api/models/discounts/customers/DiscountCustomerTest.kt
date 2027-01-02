// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts.customers

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DiscountCustomerTest {

    @Test
    fun create() {
        val discountCustomer = DiscountCustomer.builder().customerId("customer_id").build()

        assertThat(discountCustomer.customerId()).isEqualTo("customer_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val discountCustomer = DiscountCustomer.builder().customerId("customer_id").build()

        val roundtrippedDiscountCustomer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(discountCustomer),
                jacksonTypeRef<DiscountCustomer>(),
            )

        assertThat(roundtrippedDiscountCustomer).isEqualTo(discountCustomer)
    }
}
