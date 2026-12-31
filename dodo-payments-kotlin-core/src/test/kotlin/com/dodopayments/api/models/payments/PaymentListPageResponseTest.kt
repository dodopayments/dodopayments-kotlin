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

internal class PaymentListPageResponseTest {

    @Test
    fun create() {
        val paymentListPageResponse =
            PaymentListPageResponse.builder()
                .addItem(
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
                )
                .build()

        assertThat(paymentListPageResponse.items())
            .containsExactly(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val paymentListPageResponse =
            PaymentListPageResponse.builder()
                .addItem(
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
                )
                .build()

        val roundtrippedPaymentListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(paymentListPageResponse),
                jacksonTypeRef<PaymentListPageResponse>(),
            )

        assertThat(roundtrippedPaymentListPageResponse).isEqualTo(paymentListPageResponse)
    }
}
