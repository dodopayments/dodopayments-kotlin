// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellProductOptionsTest {

    @Test
    fun create() {
        val upsellProductOptions =
            UpsellProductOptions.builder()
                .addLiveCollection(
                    UpsellLiveCollection.builder()
                        .collectionId("collection_id")
                        .funnelId("funnel_id")
                        .funnelName("funnel_name")
                        .build()
                )
                .addLiveProduct(
                    UpsellLiveProduct.builder()
                        .funnelId("funnel_id")
                        .funnelName("funnel_name")
                        .productId("product_id")
                        .collectionId("collection_id")
                        .build()
                )
                .addUpgradeProduct(
                    UpsellUpgradeProduct.builder().productId("product_id").name("name").build()
                )
                .build()

        assertThat(upsellProductOptions.liveCollections())
            .containsExactly(
                UpsellLiveCollection.builder()
                    .collectionId("collection_id")
                    .funnelId("funnel_id")
                    .funnelName("funnel_name")
                    .build()
            )
        assertThat(upsellProductOptions.liveProducts())
            .containsExactly(
                UpsellLiveProduct.builder()
                    .funnelId("funnel_id")
                    .funnelName("funnel_name")
                    .productId("product_id")
                    .collectionId("collection_id")
                    .build()
            )
        assertThat(upsellProductOptions.upgradeProducts())
            .containsExactly(
                UpsellUpgradeProduct.builder().productId("product_id").name("name").build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellProductOptions =
            UpsellProductOptions.builder()
                .addLiveCollection(
                    UpsellLiveCollection.builder()
                        .collectionId("collection_id")
                        .funnelId("funnel_id")
                        .funnelName("funnel_name")
                        .build()
                )
                .addLiveProduct(
                    UpsellLiveProduct.builder()
                        .funnelId("funnel_id")
                        .funnelName("funnel_name")
                        .productId("product_id")
                        .collectionId("collection_id")
                        .build()
                )
                .addUpgradeProduct(
                    UpsellUpgradeProduct.builder().productId("product_id").name("name").build()
                )
                .build()

        val roundtrippedUpsellProductOptions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellProductOptions),
                jacksonTypeRef<UpsellProductOptions>(),
            )

        assertThat(roundtrippedUpsellProductOptions).isEqualTo(upsellProductOptions)
    }
}
