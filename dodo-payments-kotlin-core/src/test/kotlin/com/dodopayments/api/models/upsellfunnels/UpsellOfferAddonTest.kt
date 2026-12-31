// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellOfferAddonTest {

    @Test
    fun create() {
        val upsellOfferAddon =
            UpsellOfferAddon.builder().addonId("addon_id").defaultQuantity(0).maxQuantity(0).build()

        assertThat(upsellOfferAddon.addonId()).isEqualTo("addon_id")
        assertThat(upsellOfferAddon.defaultQuantity()).isEqualTo(0)
        assertThat(upsellOfferAddon.maxQuantity()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellOfferAddon =
            UpsellOfferAddon.builder().addonId("addon_id").defaultQuantity(0).maxQuantity(0).build()

        val roundtrippedUpsellOfferAddon =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellOfferAddon),
                jacksonTypeRef<UpsellOfferAddon>(),
            )

        assertThat(roundtrippedUpsellOfferAddon).isEqualTo(upsellOfferAddon)
    }
}
