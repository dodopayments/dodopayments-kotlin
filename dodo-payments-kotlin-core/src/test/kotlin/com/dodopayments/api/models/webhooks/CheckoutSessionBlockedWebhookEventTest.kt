// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CheckoutSessionBlockedWebhookEventTest {

    @Test
    fun create() {
        val checkoutSessionBlockedWebhookEvent =
            CheckoutSessionBlockedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CheckoutSessionBlockedWebhookEvent.Data.builder()
                        .checkoutSessionId("checkout_session_id")
                        .message("message")
                        .domain("domain")
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(checkoutSessionBlockedWebhookEvent.businessId()).isEqualTo("business_id")
        assertThat(checkoutSessionBlockedWebhookEvent.data())
            .isEqualTo(
                CheckoutSessionBlockedWebhookEvent.Data.builder()
                    .checkoutSessionId("checkout_session_id")
                    .message("message")
                    .domain("domain")
                    .build()
            )
        assertThat(checkoutSessionBlockedWebhookEvent.timestamp())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val checkoutSessionBlockedWebhookEvent =
            CheckoutSessionBlockedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    CheckoutSessionBlockedWebhookEvent.Data.builder()
                        .checkoutSessionId("checkout_session_id")
                        .message("message")
                        .domain("domain")
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedCheckoutSessionBlockedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(checkoutSessionBlockedWebhookEvent),
                jacksonTypeRef<CheckoutSessionBlockedWebhookEvent>(),
            )

        assertThat(roundtrippedCheckoutSessionBlockedWebhookEvent)
            .isEqualTo(checkoutSessionBlockedWebhookEvent)
    }
}
