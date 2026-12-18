// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.creditentitlements

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AutoTopUpResponseTest {

    @Test
    fun create() {
        val autoTopUpResponse =
            AutoTopUpResponse.builder()
                .enabled(true)
                .credits("credits")
                .maxRefillsPerPeriod(0)
                .threshold("threshold")
                .build()

        assertThat(autoTopUpResponse.enabled()).isEqualTo(true)
        assertThat(autoTopUpResponse.credits()).isEqualTo("credits")
        assertThat(autoTopUpResponse.maxRefillsPerPeriod()).isEqualTo(0)
        assertThat(autoTopUpResponse.threshold()).isEqualTo("threshold")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val autoTopUpResponse =
            AutoTopUpResponse.builder()
                .enabled(true)
                .credits("credits")
                .maxRefillsPerPeriod(0)
                .threshold("threshold")
                .build()

        val roundtrippedAutoTopUpResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(autoTopUpResponse),
                jacksonTypeRef<AutoTopUpResponse>(),
            )

        assertThat(roundtrippedAutoTopUpResponse).isEqualTo(autoTopUpResponse)
    }
}
