// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellJourneyStepTest {

    @Test
    fun create() {
        val upsellJourneyStep =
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

        assertThat(upsellJourneyStep.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellJourneyStep.currency()).isEqualTo(Currency.AED)
        assertThat(upsellJourneyStep.offerId()).isEqualTo("offer_id")
        assertThat(upsellJourneyStep.outcome()).isEqualTo(UpsellStepOutcome.SHOWN)
        assertThat(upsellJourneyStep.paymentIds()).containsExactly("string")
        assertThat(upsellJourneyStep.seq()).isEqualTo(0)
        assertThat(upsellJourneyStep.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellJourneyStep.payMode()).isEqualTo(UpsellPayMode.ONE_CLICK)
        assertThat(upsellJourneyStep.quoteTotal()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellJourneyStep =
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

        val roundtrippedUpsellJourneyStep =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellJourneyStep),
                jacksonTypeRef<UpsellJourneyStep>(),
            )

        assertThat(roundtrippedUpsellJourneyStep).isEqualTo(upsellJourneyStep)
    }
}
