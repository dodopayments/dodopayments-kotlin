// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellReportOfferTest {

    @Test
    fun create() {
        val upsellReportOffer =
            UpsellReportOffer.builder()
                .accepted(0L)
                .declined(0L)
                .failed(0L)
                .kind(UpsellOfferKind.PURCHASE)
                .offerId("offer_id")
                .open(0L)
                .productId("product_id")
                .addRevenue(
                    UpsellReportRevenue.builder()
                        .amount(0L)
                        .currency("currency")
                        .payments(0L)
                        .build()
                )
                .shown(0L)
                .skipped(0L)
                .timedOut(0L)
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .productName("product_name")
                .takeRate(0.0)
                .build()

        assertThat(upsellReportOffer.accepted()).isEqualTo(0L)
        assertThat(upsellReportOffer.declined()).isEqualTo(0L)
        assertThat(upsellReportOffer.failed()).isEqualTo(0L)
        assertThat(upsellReportOffer.kind()).isEqualTo(UpsellOfferKind.PURCHASE)
        assertThat(upsellReportOffer.offerId()).isEqualTo("offer_id")
        assertThat(upsellReportOffer.open()).isEqualTo(0L)
        assertThat(upsellReportOffer.productId()).isEqualTo("product_id")
        assertThat(upsellReportOffer.revenue())
            .containsExactly(
                UpsellReportRevenue.builder().amount(0L).currency("currency").payments(0L).build()
            )
        assertThat(upsellReportOffer.shown()).isEqualTo(0L)
        assertThat(upsellReportOffer.skipped()).isEqualTo(0L)
        assertThat(upsellReportOffer.timedOut()).isEqualTo(0L)
        assertThat(upsellReportOffer.condition())
            .isEqualTo(
                UpsellOfferCondition.ofOneClickAvailable(
                    UpsellOfferCondition.OneClickAvailable.builder()
                        .params(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
            )
        assertThat(upsellReportOffer.productName()).isEqualTo("product_name")
        assertThat(upsellReportOffer.takeRate()).isEqualTo(0.0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellReportOffer =
            UpsellReportOffer.builder()
                .accepted(0L)
                .declined(0L)
                .failed(0L)
                .kind(UpsellOfferKind.PURCHASE)
                .offerId("offer_id")
                .open(0L)
                .productId("product_id")
                .addRevenue(
                    UpsellReportRevenue.builder()
                        .amount(0L)
                        .currency("currency")
                        .payments(0L)
                        .build()
                )
                .shown(0L)
                .skipped(0L)
                .timedOut(0L)
                .oneClickAvailableCondition(JsonValue.from(mapOf<String, Any>()))
                .productName("product_name")
                .takeRate(0.0)
                .build()

        val roundtrippedUpsellReportOffer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellReportOffer),
                jacksonTypeRef<UpsellReportOffer>(),
            )

        assertThat(roundtrippedUpsellReportOffer).isEqualTo(upsellReportOffer)
    }
}
