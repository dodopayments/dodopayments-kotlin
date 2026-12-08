// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AddonPriceTierTest {

    @Test
    fun create() {
        val addonPriceTier = AddonPriceTier.builder().min(0).unitPrice(0).max(0).build()

        assertThat(addonPriceTier.min()).isEqualTo(0)
        assertThat(addonPriceTier.unitPrice()).isEqualTo(0)
        assertThat(addonPriceTier.max()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val addonPriceTier = AddonPriceTier.builder().min(0).unitPrice(0).max(0).build()

        val roundtrippedAddonPriceTier =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(addonPriceTier),
                jacksonTypeRef<AddonPriceTier>(),
            )

        assertThat(roundtrippedAddonPriceTier).isEqualTo(addonPriceTier)
    }
}
