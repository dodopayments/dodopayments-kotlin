// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellReportEdgeTest {

    @Test
    fun create() {
        val upsellReportEdge =
            UpsellReportEdge.builder().count(0L).from("from").to("to").outcome("outcome").build()

        assertThat(upsellReportEdge.count()).isEqualTo(0L)
        assertThat(upsellReportEdge.from()).isEqualTo("from")
        assertThat(upsellReportEdge.to()).isEqualTo("to")
        assertThat(upsellReportEdge.outcome()).isEqualTo("outcome")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellReportEdge =
            UpsellReportEdge.builder().count(0L).from("from").to("to").outcome("outcome").build()

        val roundtrippedUpsellReportEdge =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellReportEdge),
                jacksonTypeRef<UpsellReportEdge>(),
            )

        assertThat(roundtrippedUpsellReportEdge).isEqualTo(upsellReportEdge)
    }
}
