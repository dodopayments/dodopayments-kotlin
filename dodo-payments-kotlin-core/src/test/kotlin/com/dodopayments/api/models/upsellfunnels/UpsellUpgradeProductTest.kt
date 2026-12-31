// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellUpgradeProductTest {

    @Test
    fun create() {
        val upsellUpgradeProduct =
            UpsellUpgradeProduct.builder().productId("product_id").name("name").build()

        assertThat(upsellUpgradeProduct.productId()).isEqualTo("product_id")
        assertThat(upsellUpgradeProduct.name()).isEqualTo("name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellUpgradeProduct =
            UpsellUpgradeProduct.builder().productId("product_id").name("name").build()

        val roundtrippedUpsellUpgradeProduct =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellUpgradeProduct),
                jacksonTypeRef<UpsellUpgradeProduct>(),
            )

        assertThat(roundtrippedUpsellUpgradeProduct).isEqualTo(upsellUpgradeProduct)
    }
}
