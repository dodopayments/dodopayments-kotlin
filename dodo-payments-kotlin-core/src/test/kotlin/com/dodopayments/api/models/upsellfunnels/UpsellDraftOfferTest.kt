// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellDraftOfferTest {

    @Test
    fun create() {
        val upsellDraftOffer =
            UpsellDraftOffer.builder()
                .key("key")
                .kind(UpsellOfferKind.PURCHASE)
                .productId("product_id")
                .accepted("accepted")
                .addAddon(
                    UpsellOfferAddon.builder()
                        .addonId("addon_id")
                        .defaultQuantity(0)
                        .maxQuantity(0)
                        .build()
                )
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .declined("declined")
                .discountId("discount_id")
                .headline("headline")
                .timerSeconds(0)
                .build()

        assertThat(upsellDraftOffer.key()).isEqualTo("key")
        assertThat(upsellDraftOffer.kind()).isEqualTo(UpsellOfferKind.PURCHASE)
        assertThat(upsellDraftOffer.productId()).isEqualTo("product_id")
        assertThat(upsellDraftOffer.accepted()).isEqualTo("accepted")
        assertThat(upsellDraftOffer.addons())
            .containsExactly(
                UpsellOfferAddon.builder()
                    .addonId("addon_id")
                    .defaultQuantity(0)
                    .maxQuantity(0)
                    .build()
            )
        assertThat(upsellDraftOffer.condition())
            .isEqualTo(
                UpsellOfferCondition.ofOneClickAvailable(
                    UpsellOfferCondition.OneClickAvailable.builder()
                        .params(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
            )
        assertThat(upsellDraftOffer.declined()).isEqualTo("declined")
        assertThat(upsellDraftOffer.discountId()).isEqualTo("discount_id")
        assertThat(upsellDraftOffer.headline()).isEqualTo("headline")
        assertThat(upsellDraftOffer.timerSeconds()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellDraftOffer =
            UpsellDraftOffer.builder()
                .key("key")
                .kind(UpsellOfferKind.PURCHASE)
                .productId("product_id")
                .accepted("accepted")
                .addAddon(
                    UpsellOfferAddon.builder()
                        .addonId("addon_id")
                        .defaultQuantity(0)
                        .maxQuantity(0)
                        .build()
                )
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .declined("declined")
                .discountId("discount_id")
                .headline("headline")
                .timerSeconds(0)
                .build()

        val roundtrippedUpsellDraftOffer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellDraftOffer),
                jacksonTypeRef<UpsellDraftOffer>(),
            )

        assertThat(roundtrippedUpsellDraftOffer).isEqualTo(upsellDraftOffer)
    }
}
