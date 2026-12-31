// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelTriggerTest {

    @Test
    fun create() {
        val upsellFunnelTrigger =
            UpsellFunnelTrigger.builder().refId("ref_id").scope(UpsellTriggerScope.PRODUCT).build()

        assertThat(upsellFunnelTrigger.refId()).isEqualTo("ref_id")
        assertThat(upsellFunnelTrigger.scope()).isEqualTo(UpsellTriggerScope.PRODUCT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnelTrigger =
            UpsellFunnelTrigger.builder().refId("ref_id").scope(UpsellTriggerScope.PRODUCT).build()

        val roundtrippedUpsellFunnelTrigger =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnelTrigger),
                jacksonTypeRef<UpsellFunnelTrigger>(),
            )

        assertThat(roundtrippedUpsellFunnelTrigger).isEqualTo(upsellFunnelTrigger)
    }
}
