// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements.grants

import com.dodopayments.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantListAllParamsTest {

    @Test
    fun create() {
        GrantListAllParams.builder()
            .externalLicenseId("external_license_id")
            .pageNumber(0)
            .pageSize(0)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            GrantListAllParams.builder()
                .externalLicenseId("external_license_id")
                .pageNumber(0)
                .pageSize(0)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("external_license_id", "external_license_id")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = GrantListAllParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
