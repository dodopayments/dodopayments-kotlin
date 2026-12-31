// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelRetrieveReportParamsTest {

    @Test
    fun create() {
        UpsellFunnelRetrieveReportParams.builder()
            .id("id")
            .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .version(0)
            .build()
    }

    @Test
    fun pathParams() {
        val params = UpsellFunnelRetrieveReportParams.builder().id("id").build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            UpsellFunnelRetrieveReportParams.builder()
                .id("id")
                .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version(0)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("from", "2019-12-27T18:11:19.117Z")
                    .put("to", "2019-12-27T18:11:19.117Z")
                    .put("version", "0")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UpsellFunnelRetrieveReportParams.builder().id("id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
