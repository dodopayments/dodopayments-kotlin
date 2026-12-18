// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.LocalDate
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FuturePaymentTest {

    @Test
    fun create() {
        val futurePayment =
            FuturePayment.builder()
                .amount(0L)
                .startsAt(LocalDate.parse("2026-11-22"))
                .tax(0L)
                .cycles(0)
                .build()

        assertThat(futurePayment.amount()).isEqualTo(0L)
        assertThat(futurePayment.startsAt()).isEqualTo(LocalDate.parse("2026-11-22"))
        assertThat(futurePayment.tax()).isEqualTo(0L)
        assertThat(futurePayment.cycles()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val futurePayment =
            FuturePayment.builder()
                .amount(0L)
                .startsAt(LocalDate.parse("2026-11-22"))
                .tax(0L)
                .cycles(0)
                .build()

        val roundtrippedFuturePayment =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(futurePayment),
                jacksonTypeRef<FuturePayment>(),
            )

        assertThat(roundtrippedFuturePayment).isEqualTo(futurePayment)
    }
}
