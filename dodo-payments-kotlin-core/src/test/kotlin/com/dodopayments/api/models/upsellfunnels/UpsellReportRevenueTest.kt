// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellReportRevenueTest {

    @Test
    fun create() {
        val upsellReportRevenue =
            UpsellReportRevenue.builder().amount(0L).currency("currency").payments(0L).build()

        assertThat(upsellReportRevenue.amount()).isEqualTo(0L)
        assertThat(upsellReportRevenue.currency()).isEqualTo("currency")
        assertThat(upsellReportRevenue.payments()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellReportRevenue =
            UpsellReportRevenue.builder().amount(0L).currency("currency").payments(0L).build()

        val roundtrippedUpsellReportRevenue =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellReportRevenue),
                jacksonTypeRef<UpsellReportRevenue>(),
            )

        assertThat(roundtrippedUpsellReportRevenue).isEqualTo(upsellReportRevenue)
    }
}
