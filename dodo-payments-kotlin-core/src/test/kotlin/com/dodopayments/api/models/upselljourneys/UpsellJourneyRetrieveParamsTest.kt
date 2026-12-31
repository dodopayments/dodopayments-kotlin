// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellJourneyRetrieveParamsTest {

    @Test
    fun create() {
        UpsellJourneyRetrieveParams.builder().id("id").build()
    }

    @Test
    fun pathParams() {
        val params = UpsellJourneyRetrieveParams.builder().id("id").build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
