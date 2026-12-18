// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.creditentitlements

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AutoTopUpRequestTest {

    @Test
    fun create() {
        val autoTopUpRequest =
            AutoTopUpRequest.builder()
                .enabled(true)
                .credits("credits")
                .maxRefillsPerPeriod(0)
                .threshold("threshold")
                .build()

        assertThat(autoTopUpRequest.enabled()).isEqualTo(true)
        assertThat(autoTopUpRequest.credits()).isEqualTo("credits")
        assertThat(autoTopUpRequest.maxRefillsPerPeriod()).isEqualTo(0)
        assertThat(autoTopUpRequest.threshold()).isEqualTo("threshold")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val autoTopUpRequest =
            AutoTopUpRequest.builder()
                .enabled(true)
                .credits("credits")
                .maxRefillsPerPeriod(0)
                .threshold("threshold")
                .build()

        val roundtrippedAutoTopUpRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(autoTopUpRequest),
                jacksonTypeRef<AutoTopUpRequest>(),
            )

        assertThat(roundtrippedAutoTopUpRequest).isEqualTo(autoTopUpRequest)
    }
}
