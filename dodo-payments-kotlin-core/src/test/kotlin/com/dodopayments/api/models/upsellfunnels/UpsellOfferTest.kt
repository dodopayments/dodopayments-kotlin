// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellOfferTest {

    @Test
    fun create() {
        val upsellOffer =
            UpsellOffer.builder()
                .id("id")
                .addAddon(
                    UpsellOfferAddon.builder()
                        .addonId("addon_id")
                        .defaultQuantity(0)
                        .maxQuantity(0)
                        .build()
                )
                .kind(UpsellOfferKind.PURCHASE)
                .productId("product_id")
                .accepted("accepted")
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .declined("declined")
                .discountId("discount_id")
                .headline("headline")
                .timerSeconds(0)
                .build()

        assertThat(upsellOffer.id()).isEqualTo("id")
        assertThat(upsellOffer.addons())
            .containsExactly(
                UpsellOfferAddon.builder()
                    .addonId("addon_id")
                    .defaultQuantity(0)
                    .maxQuantity(0)
                    .build()
            )
        assertThat(upsellOffer.kind()).isEqualTo(UpsellOfferKind.PURCHASE)
        assertThat(upsellOffer.productId()).isEqualTo("product_id")
        assertThat(upsellOffer.accepted()).isEqualTo("accepted")
        assertThat(upsellOffer.condition())
            .isEqualTo(
                UpsellOfferCondition.ofOneClickAvailable(
                    UpsellOfferCondition.OneClickAvailable.builder()
                        .params(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
            )
        assertThat(upsellOffer.declined()).isEqualTo("declined")
        assertThat(upsellOffer.discountId()).isEqualTo("discount_id")
        assertThat(upsellOffer.headline()).isEqualTo("headline")
        assertThat(upsellOffer.timerSeconds()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellOffer =
            UpsellOffer.builder()
                .id("id")
                .addAddon(
                    UpsellOfferAddon.builder()
                        .addonId("addon_id")
                        .defaultQuantity(0)
                        .maxQuantity(0)
                        .build()
                )
                .kind(UpsellOfferKind.PURCHASE)
                .productId("product_id")
                .accepted("accepted")
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .declined("declined")
                .discountId("discount_id")
                .headline("headline")
                .timerSeconds(0)
                .build()

        val roundtrippedUpsellOffer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellOffer),
                jacksonTypeRef<UpsellOffer>(),
            )

        assertThat(roundtrippedUpsellOffer).isEqualTo(upsellOffer)
    }
}
