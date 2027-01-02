// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.discounts

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.models.discounts.customers.CustomerAttachParams
import com.dodopayments.api.models.discounts.customers.CustomerDetachParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CustomerServiceTest {

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerService = client.discounts().customers()

        val page = customerService.list("discount_id")

        page.response().validate()
    }

    @Test
    fun attach() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerService = client.discounts().customers()

        val response =
            customerService.attach(
                CustomerAttachParams.builder()
                    .discountId("discount_id")
                    .addCustomerId("string")
                    .build()
            )

        response.validate()
    }

    @Test
    fun detach() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerService = client.discounts().customers()

        customerService.detach(
            CustomerDetachParams.builder()
                .discountId("discount_id")
                .customerId("customer_id")
                .build()
        )
    }
}
