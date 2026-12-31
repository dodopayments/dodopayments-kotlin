// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelRetrieveProductOptionsParamsTest {

    @Test
    fun create() {
        UpsellFunnelRetrieveProductOptionsParams.builder().upgradeFrom("upgrade_from").build()
    }

    @Test
    fun queryParams() {
        val params =
            UpsellFunnelRetrieveProductOptionsParams.builder().upgradeFrom("upgrade_from").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("upgrade_from", "upgrade_from").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UpsellFunnelRetrieveProductOptionsParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
