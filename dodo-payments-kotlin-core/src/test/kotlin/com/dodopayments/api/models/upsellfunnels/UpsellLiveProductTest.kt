// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellLiveProductTest {

    @Test
    fun create() {
        val upsellLiveProduct =
            UpsellLiveProduct.builder()
                .funnelId("funnel_id")
                .funnelName("funnel_name")
                .productId("product_id")
                .collectionId("collection_id")
                .build()

        assertThat(upsellLiveProduct.funnelId()).isEqualTo("funnel_id")
        assertThat(upsellLiveProduct.funnelName()).isEqualTo("funnel_name")
        assertThat(upsellLiveProduct.productId()).isEqualTo("product_id")
        assertThat(upsellLiveProduct.collectionId()).isEqualTo("collection_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellLiveProduct =
            UpsellLiveProduct.builder()
                .funnelId("funnel_id")
                .funnelName("funnel_name")
                .productId("product_id")
                .collectionId("collection_id")
                .build()

        val roundtrippedUpsellLiveProduct =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellLiveProduct),
                jacksonTypeRef<UpsellLiveProduct>(),
            )

        assertThat(roundtrippedUpsellLiveProduct).isEqualTo(upsellLiveProduct)
    }
}
