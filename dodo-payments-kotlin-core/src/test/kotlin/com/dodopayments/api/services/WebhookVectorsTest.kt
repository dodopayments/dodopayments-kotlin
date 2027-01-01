// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services

import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.core.UnwrapWebhookParams
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.errors.DodoPaymentsWebhookException
import com.dodopayments.api.models.webhooks.UnwrapWebhookEvent
import com.standardwebhooks.Webhook
import java.time.Instant
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class WebhookVectorsTest {

    /**
     * Cases that all SDKs share. The test signs the payload when it runs, and `{wrong_signature}`
     * is the signature of another payload.
     */
    enum class Vector(
        val valid: Boolean,
        val timestampOffsetSeconds: Long,
        vararg val headers: Pair<String, String>,
    ) {
        VALID(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{signature}",
        ),
        WRONG_SIGNATURE(
            false,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature}",
        ),
        SIGNATURE_WITHOUT_A_VERSION(
            false,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "invalid",
        ),
        OLD_TIMESTAMP(
            false,
            -600,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{signature}",
        ),
        SEVERAL_SIGNATURES(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature} {signature}",
        ),
        SEVERAL_SIGNATURES_ALL_WRONG(
            false,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature} {wrong_signature}",
        ),
        TITLE_CASE(
            true,
            0,
            "Webhook-Id" to "msg_1",
            "Webhook-Timestamp" to "{timestamp}",
            "Webhook-Signature" to "{signature}",
        ),
        UPPER_CASE(
            true,
            0,
            "WEBHOOK-ID" to "msg_1",
            "WEBHOOK-TIMESTAMP" to "{timestamp}",
            "WEBHOOK-SIGNATURE" to "{signature}",
        ),
        SPLIT_HEADER_VALID_SIGNATURE_LAST(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature}",
            "webhook-signature" to "{signature}",
        ),
        SPLIT_HEADER_VALID_SIGNATURE_FIRST(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{signature}",
            "webhook-signature" to "{wrong_signature}",
        ),
        HEADER_SPLIT_AT_THE_COMMA(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "v1",
            "webhook-signature" to "{signature_value}",
        ),
        FOLDED_HEADER_COMMA_AND_SPACE(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature}, {signature}",
        ),
        FOLDED_HEADER_COMMA(
            true,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature},{signature}",
        ),
        FOLDED_HEADER_ALL_WRONG(
            false,
            0,
            "webhook-id" to "msg_1",
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{wrong_signature}, {wrong_signature}",
        ),
        MISSING_ID(
            false,
            0,
            "webhook-timestamp" to "{timestamp}",
            "webhook-signature" to "{signature}",
        ),
        MISSING_TIMESTAMP(false, 0, "webhook-id" to "msg_1", "webhook-signature" to "{signature}"),
        MISSING_SIGNATURE(false, 0, "webhook-id" to "msg_1", "webhook-timestamp" to "{timestamp}"),
    }

    @ParameterizedTest
    @EnumSource
    fun unwrap(vector: Vector) {
        val payload =
            "{\"business_id\":\"business_id\",\"data\":{\"abandoned_at\":\"2019-12-27T18:11:19.117Z\",\"abandonment_reason\":\"payment_failed\",\"brand_id\":\"brand_id\",\"customer_id\":\"customer_id\",\"payment_id\":\"payment_id\",\"status\":\"abandoned\",\"recovered_payment_id\":\"recovered_payment_id\"},\"timestamp\":\"2019-12-27T18:11:19.117Z\",\"type\":\"abandoned_checkout.detected\"}"

        if (vector.valid) {
            unwrap(vector, payload).validate()
        } else {
            assertThrows<DodoPaymentsWebhookException> { unwrap(vector, payload) }
        }
    }

    @Test
    fun unwrap_unknownEventType_isNotAnotherEvent() {
        val event =
            unwrap(
                Vector.VALID,
                "{\"business_id\":\"business_id\",\"data\":{\"abandoned_at\":\"2019-12-27T18:11:19.117Z\",\"abandonment_reason\":\"payment_failed\",\"brand_id\":\"brand_id\",\"customer_id\":\"customer_id\",\"payment_id\":\"payment_id\",\"status\":\"abandoned\",\"recovered_payment_id\":\"recovered_payment_id\"},\"timestamp\":\"2019-12-27T18:11:19.117Z\",\"type\":\"brand.new_event\"}",
            )

        assertThat(event.toString()).startsWith("UnwrapWebhookEvent{_unknown=")
    }

    private fun unwrap(vector: Vector, payload: String): UnwrapWebhookEvent {
        val client = DodoPaymentsOkHttpClient.builder().bearerToken("My Bearer Token").build()
        val webhook = Webhook("whsec_MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw")
        val timestamp = Instant.now().epochSecond + vector.timestampOffsetSeconds
        val signature = webhook.sign("msg_1", timestamp, payload)
        val headers = Headers.builder()
        vector.headers.forEach { (name, value) ->
            headers.put(
                name,
                value
                    .replace("{timestamp}", timestamp.toString())
                    .replace("{signature}", signature)
                    .replace("{signature_value}", signature.removePrefix("v1,"))
                    .replace("{wrong_signature}", webhook.sign("msg_1", timestamp, "other")),
            )
        }

        return client
            .webhooks()
            .unwrap(
                UnwrapWebhookParams.builder()
                    .body(payload)
                    .headers(headers.build())
                    .secret("whsec_MfKQ9r8GKYqrTwjUPD8ILPZIo2LaLaSw")
                    .build()
            )
    }
}
