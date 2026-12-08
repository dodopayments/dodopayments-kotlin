// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PriceBreakdownTest {

    @Test
    fun create() {
        val priceBreakdown =
            PriceBreakdown.builder()
                .currency(Currency.AED)
                .model(AddonPricingModel.FLAT)
                .addTier(
                    PriceBreakdown.Tier.builder()
                        .amount(0L)
                        .min(0)
                        .quantity(0)
                        .unitPrice(0)
                        .max(0)
                        .build()
                )
                .build()

        assertThat(priceBreakdown.currency()).isEqualTo(Currency.AED)
        assertThat(priceBreakdown.model()).isEqualTo(AddonPricingModel.FLAT)
        assertThat(priceBreakdown.tiers())
            .containsExactly(
                PriceBreakdown.Tier.builder()
                    .amount(0L)
                    .min(0)
                    .quantity(0)
                    .unitPrice(0)
                    .max(0)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val priceBreakdown =
            PriceBreakdown.builder()
                .currency(Currency.AED)
                .model(AddonPricingModel.FLAT)
                .addTier(
                    PriceBreakdown.Tier.builder()
                        .amount(0L)
                        .min(0)
                        .quantity(0)
                        .unitPrice(0)
                        .max(0)
                        .build()
                )
                .build()

        val roundtrippedPriceBreakdown =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(priceBreakdown),
                jacksonTypeRef<PriceBreakdown>(),
            )

        assertThat(roundtrippedPriceBreakdown).isEqualTo(priceBreakdown)
    }
}
