// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.models.disputes.DisputeListParams.DisputeStage
import com.dodopayments.api.models.disputes.DisputeListParams.DisputeStatus
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DisputeListParamsTest {

    @Test
    fun create() {
        DisputeListParams.builder()
            .amountGte(0L)
            .amountLte(0L)
            .addBillingCountry(DisputeListParams.BillingCountry.AF)
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .currency(DisputeListParams.Currency.AED)
            .customerId("customer_id")
            .disputeStage(DisputeListParams.DisputeStage.PRE_DISPUTE)
            .addDisputeStage(DisputeStage.PRE_DISPUTE)
            .disputeStatus(DisputeListParams.DisputeStatus.DISPUTE_OPENED)
            .addDisputeStatus(DisputeStatus.DISPUTE_OPENED)
            .pageNumber(0)
            .pageSize(0)
            .sortBy(DisputeListParams.SortBy.CREATED_AT)
            .sortOrder(DisputeListParams.SortOrder.ASC)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            DisputeListParams.builder()
                .amountGte(0L)
                .amountLte(0L)
                .addBillingCountry(DisputeListParams.BillingCountry.AF)
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(DisputeListParams.Currency.AED)
                .customerId("customer_id")
                .disputeStage(DisputeListParams.DisputeStage.PRE_DISPUTE)
                .addDisputeStage(DisputeStage.PRE_DISPUTE)
                .disputeStatus(DisputeListParams.DisputeStatus.DISPUTE_OPENED)
                .addDisputeStatus(DisputeStatus.DISPUTE_OPENED)
                .pageNumber(0)
                .pageSize(0)
                .sortBy(DisputeListParams.SortBy.CREATED_AT)
                .sortOrder(DisputeListParams.SortOrder.ASC)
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
                    .put("dispute_stage", "pre_dispute")
                    .put("dispute_stages", "pre_dispute")
                    .put("dispute_status", "dispute_opened")
                    .put("dispute_statuses", "dispute_opened")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = DisputeListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
