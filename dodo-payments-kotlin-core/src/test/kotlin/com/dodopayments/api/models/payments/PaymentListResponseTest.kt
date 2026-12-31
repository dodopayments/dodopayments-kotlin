// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payments

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.disputes.DisputeStatus
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentListResponseTest {

    @Test
    fun create() {
        val paymentListResponse =
            PaymentListResponse.builder()
                .billingCountry(CountryCode.AF)
                .brandId("brand_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(Currency.AED)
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
                .digitalProductsDelivered(true)
                .hasLicenseKey(true)
                .includesUsage(true)
                .isMultiSubscription(true)
                .metadata(
                    Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .paymentId("payment_id")
                .paymentProvider(PaymentListResponse.PaymentProvider.STRIPE)
                .retryAttempt(0)
                .addServicePeriod(
                    SubscriptionServicePeriod.builder()
                        .endsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .prorationFactor("1")
                        .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subscriptionId("subscription_id")
                        .build()
                )
                .addSubscriptionId("string")
                .totalAmount(0)
                .cardExpMonth("card_exp_month")
                .cardExpYear("card_exp_year")
                .cardLastFour("card_last_four")
                .cardNetwork("card_network")
                .cardType("card_type")
                .chargeType(ChargeType.NEW)
                .checkoutSessionId("checkout_session_id")
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .invoiceId("invoice_id")
                .invoiceUrl("invoice_url")
                .paymentMethod("payment_method")
                .paymentMethodType("payment_method_type")
                .refundStatus(PaymentRefundStatus.PARTIAL)
                .status(IntentStatus.SUCCEEDED)
                .subscriptionId("subscription_id")
                .threeDSFlow(ThreeDSFlow.CHALLENGE)
                .threeDSStatus(ThreeDSStatus.AUTHENTICATED)
                .threeDSVersion("three_ds_version")
                .upsellJourneyId("upsell_journey_id")
                .build()

        assertThat(paymentListResponse.billingCountry()).isEqualTo(CountryCode.AF)
        assertThat(paymentListResponse.brandId()).isEqualTo("brand_id")
        assertThat(paymentListResponse.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(paymentListResponse.currency()).isEqualTo(Currency.AED)
        assertThat(paymentListResponse.customer())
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
        assertThat(paymentListResponse.digitalProductsDelivered()).isEqualTo(true)
        assertThat(paymentListResponse.hasLicenseKey()).isEqualTo(true)
        assertThat(paymentListResponse.includesUsage()).isEqualTo(true)
        assertThat(paymentListResponse.isMultiSubscription()).isEqualTo(true)
        assertThat(paymentListResponse.metadata())
            .isEqualTo(
                Metadata.builder().putAdditionalProperty("foo", JsonValue.from("string")).build()
            )
        assertThat(paymentListResponse.paymentId()).isEqualTo("payment_id")
        assertThat(paymentListResponse.paymentProvider())
            .isEqualTo(PaymentListResponse.PaymentProvider.STRIPE)
        assertThat(paymentListResponse.retryAttempt()).isEqualTo(0)
        assertThat(paymentListResponse.servicePeriods())
            .containsExactly(
                SubscriptionServicePeriod.builder()
                    .endsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .prorationFactor("1")
                    .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .subscriptionId("subscription_id")
                    .build()
            )
        assertThat(paymentListResponse.subscriptionIds()).containsExactly("string")
        assertThat(paymentListResponse.totalAmount()).isEqualTo(0)
        assertThat(paymentListResponse.cardExpMonth()).isEqualTo("card_exp_month")
        assertThat(paymentListResponse.cardExpYear()).isEqualTo("card_exp_year")
        assertThat(paymentListResponse.cardLastFour()).isEqualTo("card_last_four")
        assertThat(paymentListResponse.cardNetwork()).isEqualTo("card_network")
        assertThat(paymentListResponse.cardType()).isEqualTo("card_type")
        assertThat(paymentListResponse.chargeType()).isEqualTo(ChargeType.NEW)
        assertThat(paymentListResponse.checkoutSessionId()).isEqualTo("checkout_session_id")
        assertThat(paymentListResponse.disputeStatus()).isEqualTo(DisputeStatus.DISPUTE_OPENED)
        assertThat(paymentListResponse.invoiceId()).isEqualTo("invoice_id")
        assertThat(paymentListResponse.invoiceUrl()).isEqualTo("invoice_url")
        assertThat(paymentListResponse.paymentMethod()).isEqualTo("payment_method")
        assertThat(paymentListResponse.paymentMethodType()).isEqualTo("payment_method_type")
        assertThat(paymentListResponse.refundStatus()).isEqualTo(PaymentRefundStatus.PARTIAL)
        assertThat(paymentListResponse.status()).isEqualTo(IntentStatus.SUCCEEDED)
        assertThat(paymentListResponse.subscriptionId()).isEqualTo("subscription_id")
        assertThat(paymentListResponse.threeDSFlow()).isEqualTo(ThreeDSFlow.CHALLENGE)
        assertThat(paymentListResponse.threeDSStatus()).isEqualTo(ThreeDSStatus.AUTHENTICATED)
        assertThat(paymentListResponse.threeDSVersion()).isEqualTo("three_ds_version")
        assertThat(paymentListResponse.upsellJourneyId()).isEqualTo("upsell_journey_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val paymentListResponse =
            PaymentListResponse.builder()
                .billingCountry(CountryCode.AF)
                .brandId("brand_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(Currency.AED)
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
                .digitalProductsDelivered(true)
                .hasLicenseKey(true)
                .includesUsage(true)
                .isMultiSubscription(true)
                .metadata(
                    Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .paymentId("payment_id")
                .paymentProvider(PaymentListResponse.PaymentProvider.STRIPE)
                .retryAttempt(0)
                .addServicePeriod(
                    SubscriptionServicePeriod.builder()
                        .endsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .prorationFactor("1")
                        .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subscriptionId("subscription_id")
                        .build()
                )
                .addSubscriptionId("string")
                .totalAmount(0)
                .cardExpMonth("card_exp_month")
                .cardExpYear("card_exp_year")
                .cardLastFour("card_last_four")
                .cardNetwork("card_network")
                .cardType("card_type")
                .chargeType(ChargeType.NEW)
                .checkoutSessionId("checkout_session_id")
                .disputeStatus(DisputeStatus.DISPUTE_OPENED)
                .invoiceId("invoice_id")
                .invoiceUrl("invoice_url")
                .paymentMethod("payment_method")
                .paymentMethodType("payment_method_type")
                .refundStatus(PaymentRefundStatus.PARTIAL)
                .status(IntentStatus.SUCCEEDED)
                .subscriptionId("subscription_id")
                .threeDSFlow(ThreeDSFlow.CHALLENGE)
                .threeDSStatus(ThreeDSStatus.AUTHENTICATED)
                .threeDSVersion("three_ds_version")
                .upsellJourneyId("upsell_journey_id")
                .build()

        val roundtrippedPaymentListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(paymentListResponse),
                jacksonTypeRef<PaymentListResponse>(),
            )

        assertThat(roundtrippedPaymentListResponse).isEqualTo(paymentListResponse)
    }
}
