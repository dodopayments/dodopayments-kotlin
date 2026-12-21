// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.customers

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerListParamsTest {

    @Test
    fun create() {
        CustomerListParams.builder()
            .addBillingCountry(CustomerListParams.BillingCountry.AF)
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .email("email")
            .hasActiveSubscription(true)
            .hasSucceededPayment(true)
            .name("name")
            .pageNumber(0)
            .pageSize(0)
            .q("q")
            .sortBy(CustomerListParams.SortBy.CREATED_AT)
            .sortOrder(CustomerListParams.SortOrder.ASC)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CustomerListParams.builder()
                .addBillingCountry(CustomerListParams.BillingCountry.AF)
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .email("email")
                .hasActiveSubscription(true)
                .hasSucceededPayment(true)
                .name("name")
                .pageNumber(0)
                .pageSize(0)
                .q("q")
                .sortBy(CustomerListParams.SortBy.CREATED_AT)
                .sortOrder(CustomerListParams.SortOrder.ASC)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("billing_country", "AF")
                    .put("created_at_gte", "2019-12-27T18:11:19.117Z")
                    .put("created_at_lte", "2019-12-27T18:11:19.117Z")
                    .put("email", "email")
                    .put("has_active_subscription", "true")
                    .put("has_succeeded_payment", "true")
                    .put("name", "name")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("q", "q")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = CustomerListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
