// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelVersionTest {

    @Test
    fun create() {
        val upsellFunnelVersion =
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

        assertThat(upsellFunnelVersion.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(upsellFunnelVersion.offers())
            .containsExactly(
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
        assertThat(upsellFunnelVersion.triggers())
            .containsExactly(
                UpsellFunnelTrigger.builder()
                    .refId("ref_id")
                    .scope(UpsellTriggerScope.PRODUCT)
                    .build()
            )
        assertThat(upsellFunnelVersion.versionNo()).isEqualTo(0)
        assertThat(upsellFunnelVersion.firstOffer()).isEqualTo("first_offer")
        assertThat(upsellFunnelVersion.publishedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnelVersion =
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

        val roundtrippedUpsellFunnelVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnelVersion),
                jacksonTypeRef<UpsellFunnelVersion>(),
            )

        assertThat(roundtrippedUpsellFunnelVersion).isEqualTo(upsellFunnelVersion)
    }
}
