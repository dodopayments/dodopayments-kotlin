// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellTriggerSummaryTest {

    @Test
    fun create() {
        val upsellTriggerSummary =
            UpsellTriggerSummary.builder()
                .refId("ref_id")
                .scope(UpsellTriggerScope.PRODUCT)
                .name("name")
                .build()

        assertThat(upsellTriggerSummary.refId()).isEqualTo("ref_id")
        assertThat(upsellTriggerSummary.scope()).isEqualTo(UpsellTriggerScope.PRODUCT)
        assertThat(upsellTriggerSummary.name()).isEqualTo("name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellTriggerSummary =
            UpsellTriggerSummary.builder()
                .refId("ref_id")
                .scope(UpsellTriggerScope.PRODUCT)
                .name("name")
                .build()

        val roundtrippedUpsellTriggerSummary =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellTriggerSummary),
                jacksonTypeRef<UpsellTriggerSummary>(),
            )

        assertThat(roundtrippedUpsellTriggerSummary).isEqualTo(upsellTriggerSummary)
    }
}
