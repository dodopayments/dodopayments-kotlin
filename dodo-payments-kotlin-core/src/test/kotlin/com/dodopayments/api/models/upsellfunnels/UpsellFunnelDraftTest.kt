// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelDraftTest {

    @Test
    fun create() {
        val upsellFunnelDraft =
            UpsellFunnelDraft.builder()
                .addOffer(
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
                )
                .addTrigger(
                    UpsellFunnelTrigger.builder()
                        .refId("ref_id")
                        .scope(UpsellTriggerScope.PRODUCT)
                        .build()
                )
                .firstOffer("first_offer")
                .build()

        assertThat(upsellFunnelDraft.offers())
            .containsExactly(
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
            )
        assertThat(upsellFunnelDraft.triggers())
            .containsExactly(
                UpsellFunnelTrigger.builder()
                    .refId("ref_id")
                    .scope(UpsellTriggerScope.PRODUCT)
                    .build()
            )
        assertThat(upsellFunnelDraft.firstOffer()).isEqualTo("first_offer")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnelDraft =
            UpsellFunnelDraft.builder()
                .addOffer(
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
                )
                .addTrigger(
                    UpsellFunnelTrigger.builder()
                        .refId("ref_id")
                        .scope(UpsellTriggerScope.PRODUCT)
                        .build()
                )
                .firstOffer("first_offer")
                .build()

        val roundtrippedUpsellFunnelDraft =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnelDraft),
                jacksonTypeRef<UpsellFunnelDraft>(),
            )

        assertThat(roundtrippedUpsellFunnelDraft).isEqualTo(upsellFunnelDraft)
    }
}
