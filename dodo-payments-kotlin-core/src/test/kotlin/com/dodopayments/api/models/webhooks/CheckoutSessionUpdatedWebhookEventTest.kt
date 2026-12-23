// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.payments.IntentStatus
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CheckoutSessionUpdatedWebhookEventTest {

    @Test
    fun create() {
        val checkoutSessionUpdatedWebhookEvent =
            CheckoutSessionUpdatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CheckoutSessionUpdatedWebhookEvent.Data.builder()
                        .billingAddress(
                            CheckoutSessionUpdatedWebhookEvent.Data.BillingAddress.builder()
                                .city("city")
                                .country(CountryCode.AF)
                                .state("state")
                                .street("street")
                                .zipcode("zipcode")
                                .build()
                        )
                        .checkoutSessionId("checkout_session_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addDiscountCode("string")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .origin(CheckoutSessionUpdatedWebhookEvent.Data.Origin.MERCHANT)
                        .addProductCart(
                            CheckoutSessionUpdatedWebhookEvent.Data.ProductCart.builder()
                                .productId("product_id")
                                .quantity(0)
                                .amount(0)
                                .build()
                        )
                        .sessionType(CheckoutSessionUpdatedWebhookEvent.Data.SessionType.ONE_TIME)
                        .status(CheckoutSessionUpdatedWebhookEvent.Data.Status.OPEN)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .billingCurrency(Currency.AED)
                        .customerEmail("customer_email")
                        .customerId("customer_id")
                        .customerName("customer_name")
                        .metadata(JsonValue.from(mapOf<String, Any>()))
                        .paymentId("payment_id")
                        .paymentStatus(IntentStatus.SUCCEEDED)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(checkoutSessionUpdatedWebhookEvent.businessId()).isEqualTo("business_id")
        assertThat(checkoutSessionUpdatedWebhookEvent.data())
            .isEqualTo(
                CheckoutSessionUpdatedWebhookEvent.Data.builder()
                    .billingAddress(
                        CheckoutSessionUpdatedWebhookEvent.Data.BillingAddress.builder()
                            .city("city")
                            .country(CountryCode.AF)
                            .state("state")
                            .street("street")
                            .zipcode("zipcode")
                            .build()
                    )
                    .checkoutSessionId("checkout_session_id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addDiscountCode("string")
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .origin(CheckoutSessionUpdatedWebhookEvent.Data.Origin.MERCHANT)
                    .addProductCart(
                        CheckoutSessionUpdatedWebhookEvent.Data.ProductCart.builder()
                            .productId("product_id")
                            .quantity(0)
                            .amount(0)
                            .build()
                    )
                    .sessionType(CheckoutSessionUpdatedWebhookEvent.Data.SessionType.ONE_TIME)
                    .status(CheckoutSessionUpdatedWebhookEvent.Data.Status.OPEN)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .billingCurrency(Currency.AED)
                    .customerEmail("customer_email")
                    .customerId("customer_id")
                    .customerName("customer_name")
                    .metadata(JsonValue.from(mapOf<String, Any>()))
                    .paymentId("payment_id")
                    .paymentStatus(IntentStatus.SUCCEEDED)
                    .build()
            )
        assertThat(checkoutSessionUpdatedWebhookEvent.timestamp())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val checkoutSessionUpdatedWebhookEvent =
            CheckoutSessionUpdatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CheckoutSessionUpdatedWebhookEvent.Data.builder()
                        .billingAddress(
                            CheckoutSessionUpdatedWebhookEvent.Data.BillingAddress.builder()
                                .city("city")
                                .country(CountryCode.AF)
                                .state("state")
                                .street("street")
                                .zipcode("zipcode")
                                .build()
                        )
                        .checkoutSessionId("checkout_session_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addDiscountCode("string")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .origin(CheckoutSessionUpdatedWebhookEvent.Data.Origin.MERCHANT)
                        .addProductCart(
                            CheckoutSessionUpdatedWebhookEvent.Data.ProductCart.builder()
                                .productId("product_id")
                                .quantity(0)
                                .amount(0)
                                .build()
                        )
                        .sessionType(CheckoutSessionUpdatedWebhookEvent.Data.SessionType.ONE_TIME)
                        .status(CheckoutSessionUpdatedWebhookEvent.Data.Status.OPEN)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .billingCurrency(Currency.AED)
                        .customerEmail("customer_email")
                        .customerId("customer_id")
                        .customerName("customer_name")
                        .metadata(JsonValue.from(mapOf<String, Any>()))
                        .paymentId("payment_id")
                        .paymentStatus(IntentStatus.SUCCEEDED)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedCheckoutSessionUpdatedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(checkoutSessionUpdatedWebhookEvent),
                jacksonTypeRef<CheckoutSessionUpdatedWebhookEvent>(),
            )

        assertThat(roundtrippedCheckoutSessionUpdatedWebhookEvent)
            .isEqualTo(checkoutSessionUpdatedWebhookEvent)
    }
}
