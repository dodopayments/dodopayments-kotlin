// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.misc

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FeeAmountTest {

    @Test
    fun create() {
        val feeAmount = FeeAmount.builder().amount(0L).currency(Currency.AED).build()

        assertThat(feeAmount.amount()).isEqualTo(0L)
        assertThat(feeAmount.currency()).isEqualTo(Currency.AED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val feeAmount = FeeAmount.builder().amount(0L).currency(Currency.AED).build()

        val roundtrippedFeeAmount =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(feeAmount),
                jacksonTypeRef<FeeAmount>(),
            )

        assertThat(roundtrippedFeeAmount).isEqualTo(feeAmount)
    }
}
