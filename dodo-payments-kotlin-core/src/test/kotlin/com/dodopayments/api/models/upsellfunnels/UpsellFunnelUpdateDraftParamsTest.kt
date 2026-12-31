// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelUpdateDraftParamsTest {

    @Test
    fun create() {
        UpsellFunnelUpdateDraftParams.builder()
            .id("id")
            .upsellFunnelDraft(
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
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            UpsellFunnelUpdateDraftParams.builder()
                .id("id")
                .upsellFunnelDraft(
                    UpsellFunnelDraft.builder()
                        .addOffer(
                            UpsellDraftOffer.builder()
                                .key("key")
                                .kind(UpsellOfferKind.PURCHASE)
                                .productId("product_id")
                                .build()
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            UpsellFunnelUpdateDraftParams.builder()
                .id("id")
                .upsellFunnelDraft(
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
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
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
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            UpsellFunnelUpdateDraftParams.builder()
                .id("id")
                .upsellFunnelDraft(
                    UpsellFunnelDraft.builder()
                        .addOffer(
                            UpsellDraftOffer.builder()
                                .key("key")
                                .kind(UpsellOfferKind.PURCHASE)
                                .productId("product_id")
                                .build()
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                UpsellFunnelDraft.builder()
                    .addOffer(
                        UpsellDraftOffer.builder()
                            .key("key")
                            .kind(UpsellOfferKind.PURCHASE)
                            .productId("product_id")
                            .build()
                    )
                    .addTrigger(
                        UpsellFunnelTrigger.builder()
                            .refId("ref_id")
                            .scope(UpsellTriggerScope.PRODUCT)
                            .build()
                    )
                    .build()
            )
    }
}
