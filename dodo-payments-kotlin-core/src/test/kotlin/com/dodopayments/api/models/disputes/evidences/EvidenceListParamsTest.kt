// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvidenceListParamsTest {

    @Test
    fun create() {
        EvidenceListParams.builder().disputeId("dispute_id").pageNumber(0).pageSize(0).build()
    }

    @Test
    fun pathParams() {
        val params = EvidenceListParams.builder().disputeId("dispute_id").build()

        assertThat(params._pathParam(0)).isEqualTo("dispute_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            EvidenceListParams.builder().disputeId("dispute_id").pageNumber(0).pageSize(0).build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("page_number", "0").put("page_size", "0").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = EvidenceListParams.builder().disputeId("dispute_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
