// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payments

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.subscriptions.AttachAddon
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OneTimeProductCartItemTest {

    @Test
    fun create() {
        val oneTimeProductCartItem =
            OneTimeProductCartItem.builder()
                .productId("product_id")
                .quantity(0)
                .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                .amount(0)
                .build()

        assertThat(oneTimeProductCartItem.productId()).isEqualTo("product_id")
        assertThat(oneTimeProductCartItem.quantity()).isEqualTo(0)
        assertThat(oneTimeProductCartItem.addons())
            .containsExactly(AttachAddon.builder().addonId("addon_id").quantity(0).build())
        assertThat(oneTimeProductCartItem.amount()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val oneTimeProductCartItem =
            OneTimeProductCartItem.builder()
                .productId("product_id")
                .quantity(0)
                .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                .amount(0)
                .build()

        val roundtrippedOneTimeProductCartItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(oneTimeProductCartItem),
                jacksonTypeRef<OneTimeProductCartItem>(),
            )

        assertThat(roundtrippedOneTimeProductCartItem).isEqualTo(oneTimeProductCartItem)
    }
}
