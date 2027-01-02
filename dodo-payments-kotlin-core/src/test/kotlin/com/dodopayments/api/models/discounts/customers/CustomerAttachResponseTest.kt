// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts.customers

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerAttachResponseTest {

    @Test
    fun create() {
        val customerAttachResponse =
            CustomerAttachResponse.builder()
                .addItem(DiscountCustomer.builder().customerId("customer_id").build())
                .build()

        assertThat(customerAttachResponse.items())
            .containsExactly(DiscountCustomer.builder().customerId("customer_id").build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val customerAttachResponse =
            CustomerAttachResponse.builder()
                .addItem(DiscountCustomer.builder().customerId("customer_id").build())
                .build()

        val roundtrippedCustomerAttachResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customerAttachResponse),
                jacksonTypeRef<CustomerAttachResponse>(),
            )

        assertThat(roundtrippedCustomerAttachResponse).isEqualTo(customerAttachResponse)
    }
}
