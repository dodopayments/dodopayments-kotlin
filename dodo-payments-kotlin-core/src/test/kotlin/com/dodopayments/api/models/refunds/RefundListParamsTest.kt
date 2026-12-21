// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.refunds

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RefundListParamsTest {

    @Test
    fun create() {
        RefundListParams.builder()
            .amountGte(0L)
            .amountLte(0L)
            .addBillingCountry(RefundListParams.BillingCountry.AF)
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .currency(RefundListParams.Currency.AED)
            .customerId("customer_id")
            .pageNumber(0)
            .pageSize(0)
            .q("q")
            .sortBy(RefundListParams.SortBy.CREATED_AT)
            .sortOrder(RefundListParams.SortOrder.ASC)
            .status(RefundListParams.Status.SUCCEEDED)
            .addStatus(RefundListParams.Status.SUCCEEDED)
            .subscriptionId("subscription_id")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            RefundListParams.builder()
                .amountGte(0L)
                .amountLte(0L)
                .addBillingCountry(RefundListParams.BillingCountry.AF)
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(RefundListParams.Currency.AED)
                .customerId("customer_id")
                .pageNumber(0)
                .pageSize(0)
                .q("q")
                .sortBy(RefundListParams.SortBy.CREATED_AT)
                .sortOrder(RefundListParams.SortOrder.ASC)
                .status(RefundListParams.Status.SUCCEEDED)
                .addStatus(RefundListParams.Status.SUCCEEDED)
                .subscriptionId("subscription_id")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("amount_gte", "0")
                    .put("amount_lte", "0")
                    .put("billing_country", "AF")
                    .put("created_at_gte", "2019-12-27T18:11:19.117Z")
                    .put("created_at_lte", "2019-12-27T18:11:19.117Z")
                    .put("currency", "AED")
                    .put("customer_id", "customer_id")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("q", "q")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .put("status", "succeeded")
                    .put("statuses", "succeeded")
                    .put("subscription_id", "subscription_id")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = RefundListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
