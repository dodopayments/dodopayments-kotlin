// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.payments.IntentStatus
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DiscountRetrieveReservationsResponseTest {

    @Test
    fun create() {
        val discountRetrieveReservationsResponse =
            DiscountRetrieveReservationsResponse.builder()
                .addItem(
                    DiscountRetrieveReservationsResponse.Item.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerId("customer_id")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .paymentId("payment_id")
                        .paymentStatus(IntentStatus.SUCCEEDED)
                        .subscriptionId("subscription_id")
                        .build()
                )
                .build()

        assertThat(discountRetrieveReservationsResponse.items())
            .containsExactly(
                DiscountRetrieveReservationsResponse.Item.builder()
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .customerId("customer_id")
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .paymentId("payment_id")
                    .paymentStatus(IntentStatus.SUCCEEDED)
                    .subscriptionId("subscription_id")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val discountRetrieveReservationsResponse =
            DiscountRetrieveReservationsResponse.builder()
                .addItem(
                    DiscountRetrieveReservationsResponse.Item.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerId("customer_id")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .paymentId("payment_id")
                        .paymentStatus(IntentStatus.SUCCEEDED)
                        .subscriptionId("subscription_id")
                        .build()
                )
                .build()

        val roundtrippedDiscountRetrieveReservationsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(discountRetrieveReservationsResponse),
                jacksonTypeRef<DiscountRetrieveReservationsResponse>(),
            )

        assertThat(roundtrippedDiscountRetrieveReservationsResponse)
            .isEqualTo(discountRetrieveReservationsResponse)
    }
}
