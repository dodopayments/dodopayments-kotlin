// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.FeeAmount
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AcceptedPolicy
import com.dodopayments.api.models.payments.CustomerLimitedDetails
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GetDisputeTest {

    @Test
    fun create() {
        val getDispute =
            GetDispute.builder()
                .addAcceptedPolicy(
                    AcceptedPolicy.builder()
                        .brandId("brand_id")
                        .termsOfService("terms_of_service")
                        .privacyPolicy("privacy_policy")
                        .refundPolicy("refund_policy")
                        .build()
                )
                .amount("amount")
                .brandId("brand_id")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .customer(
                    CustomerLimitedDetails.builder()
                        .customerId("customer_id")
                        .email("email")
                        .name("name")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .phoneNumber("phone_number")
                        .build()
                )
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .paymentProvider(GetDispute.PaymentProvider.STRIPE)
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .draftUpdatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fee(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
                .isResolvedByRdr(true)
                .network("network")
                .networkReasonCode("network_reason_code")
                .reason("reason")
                .reasonTitle("reason_title")
                .remarks("remarks")
                .termsAcceptedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(getDispute.acceptedPolicies())
            .containsExactly(
                AcceptedPolicy.builder()
                    .brandId("brand_id")
                    .termsOfService("terms_of_service")
                    .privacyPolicy("privacy_policy")
                    .refundPolicy("refund_policy")
                    .build()
            )
        assertThat(getDispute.amount()).isEqualTo("amount")
        assertThat(getDispute.brandId()).isEqualTo("brand_id")
        assertThat(getDispute.businessId()).isEqualTo("business_id")
        assertThat(getDispute.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(getDispute.currency()).isEqualTo("currency")
        assertThat(getDispute.customer())
            .isEqualTo(
                CustomerLimitedDetails.builder()
                    .customerId("customer_id")
                    .email("email")
                    .name("name")
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .phoneNumber("phone_number")
                    .build()
            )
        assertThat(getDispute.disputeId()).isEqualTo("dispute_id")
        assertThat(getDispute.disputeStage()).isEqualTo(DisputeStage.PRE_DISPUTE)
        assertThat(getDispute.disputeStatus()).isEqualTo(DisputeStatus.DISPUTE_OPENED)
        assertThat(getDispute.paymentId()).isEqualTo("payment_id")
        assertThat(getDispute.paymentProvider()).isEqualTo(GetDispute.PaymentProvider.STRIPE)
        assertThat(getDispute.respondBy())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(getDispute.draftUpdatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(getDispute.fee())
            .isEqualTo(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
        assertThat(getDispute.isResolvedByRdr()).isEqualTo(true)
        assertThat(getDispute.network()).isEqualTo("network")
        assertThat(getDispute.networkReasonCode()).isEqualTo("network_reason_code")
        assertThat(getDispute.reason()).isEqualTo("reason")
        assertThat(getDispute.reasonTitle()).isEqualTo("reason_title")
        assertThat(getDispute.remarks()).isEqualTo("remarks")
        assertThat(getDispute.termsAcceptedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val getDispute =
            GetDispute.builder()
                .addAcceptedPolicy(
                    AcceptedPolicy.builder()
                        .brandId("brand_id")
                        .termsOfService("terms_of_service")
                        .privacyPolicy("privacy_policy")
                        .refundPolicy("refund_policy")
                        .build()
                )
                .amount("amount")
                .brandId("brand_id")
                .businessId("business_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency("currency")
                .customer(
                    CustomerLimitedDetails.builder()
                        .customerId("customer_id")
                        .email("email")
                        .name("name")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .phoneNumber("phone_number")
                        .build()
                )
                .disputeId("dispute_id")
                .disputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .paymentId("payment_id")
                .paymentProvider(GetDispute.PaymentProvider.STRIPE)
                .respondBy(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .draftUpdatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fee(FeeAmount.builder().amount(0L).currency(Currency.AED).build())
                .isResolvedByRdr(true)
                .network("network")
                .networkReasonCode("network_reason_code")
                .reason("reason")
                .reasonTitle("reason_title")
                .remarks("remarks")
                .termsAcceptedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedGetDispute =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(getDispute),
                jacksonTypeRef<GetDispute>(),
            )

        assertThat(roundtrippedGetDispute).isEqualTo(getDispute)
    }
}
