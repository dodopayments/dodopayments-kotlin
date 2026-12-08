// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CheckoutAddonTest {

    @Test
    fun create() {
        val checkoutAddon =
            CheckoutAddon.builder()
                .addonId("addon_id")
                .quantity(0)
                .maxQuantity(1)
                .minQuantity(0)
                .build()

        assertThat(checkoutAddon.addonId()).isEqualTo("addon_id")
        assertThat(checkoutAddon.quantity()).isEqualTo(0)
        assertThat(checkoutAddon.maxQuantity()).isEqualTo(1)
        assertThat(checkoutAddon.minQuantity()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val checkoutAddon =
            CheckoutAddon.builder()
                .addonId("addon_id")
                .quantity(0)
                .maxQuantity(1)
                .minQuantity(0)
                .build()

        val roundtrippedCheckoutAddon =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(checkoutAddon),
                jacksonTypeRef<CheckoutAddon>(),
            )

        assertThat(roundtrippedCheckoutAddon).isEqualTo(checkoutAddon)
    }
}
