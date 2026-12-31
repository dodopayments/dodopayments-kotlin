// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelTest {

    @Test
    fun create() {
        val upsellFunnel =
            UpsellFunnel.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .status(UpsellFunnelStatus.DRAFT)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .draft(
                    UpsellFunnelVersion.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addOffer(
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
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .versionNo(0)
                        .firstOffer("first_offer")
                        .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .liveVersion(
                    UpsellFunnelVersion.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addOffer(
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
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .versionNo(0)
                        .firstOffer("first_offer")
                        .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(upsellFunnel.id()).isEqualTo("id")
        assertThat(upsellFunnel.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellFunnel.name()).isEqualTo("name")
        assertThat(upsellFunnel.status()).isEqualTo(UpsellFunnelStatus.DRAFT)
        assertThat(upsellFunnel.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellFunnel.draft())
            .isEqualTo(
                UpsellFunnelVersion.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addOffer(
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
                    )
                    .addTrigger(
                        UpsellFunnelTrigger.builder()
                            .refId("ref_id")
                            .scope(UpsellTriggerScope.PRODUCT)
                            .build()
                    )
                    .versionNo(0)
                    .firstOffer("first_offer")
                    .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(upsellFunnel.liveVersion())
            .isEqualTo(
                UpsellFunnelVersion.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addOffer(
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
                    )
                    .addTrigger(
                        UpsellFunnelTrigger.builder()
                            .refId("ref_id")
                            .scope(UpsellTriggerScope.PRODUCT)
                            .build()
                    )
                    .versionNo(0)
                    .firstOffer("first_offer")
                    .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnel =
            UpsellFunnel.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .status(UpsellFunnelStatus.DRAFT)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .draft(
                    UpsellFunnelVersion.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addOffer(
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
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .versionNo(0)
                        .firstOffer("first_offer")
                        .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .liveVersion(
                    UpsellFunnelVersion.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addOffer(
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
                        )
                        .addTrigger(
                            UpsellFunnelTrigger.builder()
                                .refId("ref_id")
                                .scope(UpsellTriggerScope.PRODUCT)
                                .build()
                        )
                        .versionNo(0)
                        .firstOffer("first_offer")
                        .publishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedUpsellFunnel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnel),
                jacksonTypeRef<UpsellFunnel>(),
            )

        assertThat(roundtrippedUpsellFunnel).isEqualTo(upsellFunnel)
    }
}
