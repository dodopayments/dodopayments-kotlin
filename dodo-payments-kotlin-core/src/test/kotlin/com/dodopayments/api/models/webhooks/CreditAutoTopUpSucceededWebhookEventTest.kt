// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CreditAutoTopUpSucceededWebhookEventTest {

    @Test
    fun create() {
        val creditAutoTopUpSucceededWebhookEvent =
            CreditAutoTopUpSucceededWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CreditAutoTopUpSucceededWebhookEvent.Data.builder()
                        .brandId("brand_id")
                        .creditEntitlementId("credit_entitlement_id")
                        .creditEntitlementName("credit_entitlement_name")
                        .customerId("customer_id")
                        .subscriptionId("subscription_id")
                        .amount(0)
                        .credits("credits")
                        .currency(Currency.AED)
                        .failureReason("failure_reason")
                        .invoiceId("invoice_id")
                        .paymentId("payment_id")
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(creditAutoTopUpSucceededWebhookEvent.businessId()).isEqualTo("business_id")
        assertThat(creditAutoTopUpSucceededWebhookEvent.data())
            .isEqualTo(
                CreditAutoTopUpSucceededWebhookEvent.Data.builder()
                    .brandId("brand_id")
                    .creditEntitlementId("credit_entitlement_id")
                    .creditEntitlementName("credit_entitlement_name")
                    .customerId("customer_id")
                    .subscriptionId("subscription_id")
                    .amount(0)
                    .credits("credits")
                    .currency(Currency.AED)
                    .failureReason("failure_reason")
                    .invoiceId("invoice_id")
                    .paymentId("payment_id")
                    .build()
            )
        assertThat(creditAutoTopUpSucceededWebhookEvent.timestamp())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val creditAutoTopUpSucceededWebhookEvent =
            CreditAutoTopUpSucceededWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CreditAutoTopUpSucceededWebhookEvent.Data.builder()
                        .brandId("brand_id")
                        .creditEntitlementId("credit_entitlement_id")
                        .creditEntitlementName("credit_entitlement_name")
                        .customerId("customer_id")
                        .subscriptionId("subscription_id")
                        .amount(0)
                        .credits("credits")
                        .currency(Currency.AED)
                        .failureReason("failure_reason")
                        .invoiceId("invoice_id")
                        .paymentId("payment_id")
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedCreditAutoTopUpSucceededWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(creditAutoTopUpSucceededWebhookEvent),
                jacksonTypeRef<CreditAutoTopUpSucceededWebhookEvent>(),
            )

        assertThat(roundtrippedCreditAutoTopUpSucceededWebhookEvent)
            .isEqualTo(creditAutoTopUpSucceededWebhookEvent)
    }
}
