// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.discounts.DiscountType
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AppliedDiscountTest {

    @Test
    fun create() {
        val appliedDiscount =
            AppliedDiscount.builder()
                .amount(0)
                .amountSaved(0L)
                .code("code")
                .discountId("discount_id")
                .type(DiscountType.FLAT)
                .cycles(0)
                .build()

        assertThat(appliedDiscount.amount()).isEqualTo(0)
        assertThat(appliedDiscount.amountSaved()).isEqualTo(0L)
        assertThat(appliedDiscount.code()).isEqualTo("code")
        assertThat(appliedDiscount.discountId()).isEqualTo("discount_id")
        assertThat(appliedDiscount.type()).isEqualTo(DiscountType.FLAT)
        assertThat(appliedDiscount.cycles()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val appliedDiscount =
            AppliedDiscount.builder()
                .amount(0)
                .amountSaved(0L)
                .code("code")
                .discountId("discount_id")
                .type(DiscountType.FLAT)
                .cycles(0)
                .build()

        val roundtrippedAppliedDiscount =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(appliedDiscount),
                jacksonTypeRef<AppliedDiscount>(),
            )

        assertThat(roundtrippedAppliedDiscount).isEqualTo(appliedDiscount)
    }
}
