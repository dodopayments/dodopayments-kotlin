// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DisputeListResponseTest {

    @Test
    fun create() {
        val disputeListResponse =
            DisputeListResponse.builder()
                .amount("amount")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .paymentProvider(DisputeListResponse.PaymentProvider.STRIPE)
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .customerEmail("customer_email")
                .draftUpdatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .isResolvedByRdr(true)
                .network("network")
                .networkReasonCode("network_reason_code")
                .reasonTitle("reason_title")
                .build()

        assertThat(disputeListResponse.amount()).isEqualTo("amount")
        assertThat(disputeListResponse.businessId()).isEqualTo("business_id")
        assertThat(disputeListResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(disputeListResponse.currency()).isEqualTo("currency")
        assertThat(disputeListResponse.disputeId()).isEqualTo("dispute_id")
        assertThat(disputeListResponse.disputeStage()).isEqualTo(DisputeStage.PRE_DISPUTE)
        assertThat(disputeListResponse.disputeStatus()).isEqualTo(DisputeStatus.DISPUTE_OPENED)
        assertThat(disputeListResponse.paymentId()).isEqualTo("payment_id")
        assertThat(disputeListResponse.paymentProvider())
            .isEqualTo(DisputeListResponse.PaymentProvider.STRIPE)
        assertThat(disputeListResponse.respondBy())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(disputeListResponse.customerEmail()).isEqualTo("customer_email")
        assertThat(disputeListResponse.draftUpdatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(disputeListResponse.isResolvedByRdr()).isEqualTo(true)
        assertThat(disputeListResponse.network()).isEqualTo("network")
        assertThat(disputeListResponse.networkReasonCode()).isEqualTo("network_reason_code")
        assertThat(disputeListResponse.reasonTitle()).isEqualTo("reason_title")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val disputeListResponse =
            DisputeListResponse.builder()
                .amount("amount")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .paymentProvider(DisputeListResponse.PaymentProvider.STRIPE)
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .customerEmail("customer_email")
                .draftUpdatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .isResolvedByRdr(true)
                .network("network")
                .networkReasonCode("network_reason_code")
                .reasonTitle("reason_title")
                .build()

        val roundtrippedDisputeListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(disputeListResponse),
                jacksonTypeRef<DisputeListResponse>(),
            )

        assertThat(roundtrippedDisputeListResponse).isEqualTo(disputeListResponse)
    }
}
