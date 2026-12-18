// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantCreateParamsTest {

    @Test
    fun create() {
        GrantCreateParams.builder()
            .id("ent_jt7jcvI79Xh8eehqgWdcm")
            .customerId("customer_id")
            .subscriptionId("subscription_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            GrantCreateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .customerId("customer_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("ent_jt7jcvI79Xh8eehqgWdcm")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            GrantCreateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .customerId("customer_id")
                .subscriptionId("subscription_id")
                .build()

        val body = params._body()

        assertThat(body.customerId()).isEqualTo("customer_id")
        assertThat(body.subscriptionId()).isEqualTo("subscription_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            GrantCreateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .customerId("customer_id")
                .build()

        val body = params._body()

        assertThat(body.customerId()).isEqualTo("customer_id")
    }
}
