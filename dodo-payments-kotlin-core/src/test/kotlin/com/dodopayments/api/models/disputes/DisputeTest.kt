// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.FeeAmount
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DisputeTest {

    @Test
    fun create() {
        val dispute =
            Dispute.builder()
                .amount("amount")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fee(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
                .isResolvedByRdr(true)
                .remarks("remarks")
                .build()

        assertThat(dispute.amount()).isEqualTo("amount")
        assertThat(dispute.businessId()).isEqualTo("business_id")
        assertThat(dispute.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(dispute.currency()).isEqualTo("currency")
        assertThat(dispute.disputeId()).isEqualTo("dispute_id")
        assertThat(dispute.disputeStage()).isEqualTo(DisputeStage.PRE_DISPUTE)
        assertThat(dispute.disputeStatus()).isEqualTo(DisputeStatus.DISPUTE_OPENED)
        assertThat(dispute.paymentId()).isEqualTo("payment_id")
        assertThat(dispute.respondBy()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(dispute.fee())
            .isEqualTo(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
        assertThat(dispute.isResolvedByRdr()).isEqualTo(true)
        assertThat(dispute.remarks()).isEqualTo("remarks")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val dispute =
            Dispute.builder()
                .amount("amount")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fee(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
                .isResolvedByRdr(true)
                .remarks("remarks")
                .build()

        val roundtrippedDispute =
            jsonMapper.readValue(jsonMapper.writeValueAsString(dispute), jacksonTypeRef<Dispute>())

        assertThat(roundtrippedDispute).isEqualTo(dispute)
    }
}
