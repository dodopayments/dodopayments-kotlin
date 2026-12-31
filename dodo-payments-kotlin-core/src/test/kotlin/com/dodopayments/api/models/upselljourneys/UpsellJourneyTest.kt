// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellJourneyTest {

    @Test
    fun create() {
        val upsellJourney =
            UpsellJourney.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .customerId("customer_id")
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .firstPaymentId("first_payment_id")
                .funnelId("funnel_id")
                .status(UpsellJourneyStatus.ACTIVE)
                .addStep(
                    UpsellJourneyStep.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .currency(Currency.AED)
                        .offerId("offer_id")
                        .outcome(UpsellStepOutcome.SHOWN)
                        .addPaymentId("string")
                        .seq(0)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .payMode(UpsellPayMode.ONE_CLICK)
                        .quoteTotal(0L)
                        .build()
                )
                .versionNo(0)
                .build()

        assertThat(upsellJourney.id()).isEqualTo("id")
        assertThat(upsellJourney.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellJourney.customerId()).isEqualTo("customer_id")
        assertThat(upsellJourney.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellJourney.firstPaymentId()).isEqualTo("first_payment_id")
        assertThat(upsellJourney.funnelId()).isEqualTo("funnel_id")
        assertThat(upsellJourney.status()).isEqualTo(UpsellJourneyStatus.ACTIVE)
        assertThat(upsellJourney.steps())
            .containsExactly(
                UpsellJourneyStep.builder()
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .currency(Currency.AED)
                    .offerId("offer_id")
                    .outcome(UpsellStepOutcome.SHOWN)
                    .addPaymentId("string")
                    .seq(0)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .payMode(UpsellPayMode.ONE_CLICK)
                    .quoteTotal(0L)
                    .build()
            )
        assertThat(upsellJourney.versionNo()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellJourney =
            UpsellJourney.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .customerId("customer_id")
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .firstPaymentId("first_payment_id")
                .funnelId("funnel_id")
                .status(UpsellJourneyStatus.ACTIVE)
                .addStep(
                    UpsellJourneyStep.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .currency(Currency.AED)
                        .offerId("offer_id")
                        .outcome(UpsellStepOutcome.SHOWN)
                        .addPaymentId("string")
                        .seq(0)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .payMode(UpsellPayMode.ONE_CLICK)
                        .quoteTotal(0L)
                        .build()
                )
                .versionNo(0)
                .build()

        val roundtrippedUpsellJourney =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellJourney),
                jacksonTypeRef<UpsellJourney>(),
            )

        assertThat(roundtrippedUpsellJourney).isEqualTo(upsellJourney)
    }
}
