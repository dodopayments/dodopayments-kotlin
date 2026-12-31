// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellLiveCollectionTest {

    @Test
    fun create() {
        val upsellLiveCollection =
            UpsellLiveCollection.builder()
                .collectionId("collection_id")
                .funnelId("funnel_id")
                .funnelName("funnel_name")
                .build()

        assertThat(upsellLiveCollection.collectionId()).isEqualTo("collection_id")
        assertThat(upsellLiveCollection.funnelId()).isEqualTo("funnel_id")
        assertThat(upsellLiveCollection.funnelName()).isEqualTo("funnel_name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellLiveCollection =
            UpsellLiveCollection.builder()
                .collectionId("collection_id")
                .funnelId("funnel_id")
                .funnelName("funnel_name")
                .build()

        val roundtrippedUpsellLiveCollection =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellLiveCollection),
                jacksonTypeRef<UpsellLiveCollection>(),
            )

        assertThat(roundtrippedUpsellLiveCollection).isEqualTo(upsellLiveCollection)
    }
}
