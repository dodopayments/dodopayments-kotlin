// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelListParamsTest {

    @Test
    fun create() {
        UpsellFunnelListParams.builder()
            .pageNumber(0)
            .pageSize(0)
            .status(UpsellFunnelStatus.DRAFT)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            UpsellFunnelListParams.builder()
                .pageNumber(0)
                .pageSize(0)
                .status(UpsellFunnelStatus.DRAFT)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("status", "draft")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UpsellFunnelListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
