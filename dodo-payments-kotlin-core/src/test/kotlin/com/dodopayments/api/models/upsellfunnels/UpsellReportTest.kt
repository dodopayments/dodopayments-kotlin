// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellReportTest {

    @Test
    fun create() {
        val upsellReport =
            UpsellReport.builder()
                .addEdge(
                    UpsellReportEdge.builder()
                        .count(0L)
                        .from("from")
                        .to("to")
                        .outcome("outcome")
                        .build()
                )
                .journeys(0L)
                .addOffer(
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
                )
                .versionNo(0)
                .build()

        assertThat(upsellReport.edges())
            .containsExactly(
                UpsellReportEdge.builder()
                    .count(0L)
                    .from("from")
                    .to("to")
                    .outcome("outcome")
                    .build()
            )
        assertThat(upsellReport.journeys()).isEqualTo(0L)
        assertThat(upsellReport.offers())
            .containsExactly(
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
            )
        assertThat(upsellReport.versionNo()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellReport =
            UpsellReport.builder()
                .addEdge(
                    UpsellReportEdge.builder()
                        .count(0L)
                        .from("from")
                        .to("to")
                        .outcome("outcome")
                        .build()
                )
                .journeys(0L)
                .addOffer(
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
                )
                .versionNo(0)
                .build()

        val roundtrippedUpsellReport =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellReport),
                jacksonTypeRef<UpsellReport>(),
            )

        assertThat(roundtrippedUpsellReport).isEqualTo(upsellReport)
    }
}
