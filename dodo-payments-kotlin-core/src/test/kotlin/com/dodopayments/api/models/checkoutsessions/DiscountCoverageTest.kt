// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DiscountCoverageTest {

    @Test
    fun create() {
        val discountCoverage =
            DiscountCoverage.builder().code("code").covers(DiscountCoverage.Covers.ALL).build()

        assertThat(discountCoverage.code()).isEqualTo("code")
        assertThat(discountCoverage.covers()).isEqualTo(DiscountCoverage.Covers.ALL)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val discountCoverage =
            DiscountCoverage.builder().code("code").covers(DiscountCoverage.Covers.ALL).build()

        val roundtrippedDiscountCoverage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(discountCoverage),
                jacksonTypeRef<DiscountCoverage>(),
            )

        assertThat(roundtrippedDiscountCoverage).isEqualTo(discountCoverage)
    }
}
