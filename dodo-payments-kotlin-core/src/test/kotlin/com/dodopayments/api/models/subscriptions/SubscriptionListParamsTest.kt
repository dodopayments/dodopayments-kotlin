// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SubscriptionListParamsTest {

    @Test
    fun create() {
        SubscriptionListParams.builder()
            .addBillingCountry(SubscriptionListParams.BillingCountry.AF)
            .brandId("brand_id")
            .cancelAtNextBillingDate(true)
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .currency(SubscriptionListParams.Currency.AED)
            .customerId("customer_id")
            .inTrial(true)
            .locale("locale")
            .nextBillingDateGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .nextBillingDateLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .pageNumber(0)
            .pageSize(0)
            .addPaymentFrequencyInterval(SubscriptionListParams.PaymentFrequencyInterval.DAY)
            .productId("product_id")
            .q("q")
            .recurringPreTaxAmountGte(0L)
            .recurringPreTaxAmountLte(0L)
            .sortBy(SubscriptionListParams.SortBy.CREATED_AT)
            .sortOrder(SubscriptionListParams.SortOrder.ASC)
            .status(SubscriptionListParams.Status.PENDING)
            .addStatus(SubscriptionStatus.PENDING)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SubscriptionListParams.builder()
                .addBillingCountry(SubscriptionListParams.BillingCountry.AF)
                .brandId("brand_id")
                .cancelAtNextBillingDate(true)
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(SubscriptionListParams.Currency.AED)
                .customerId("customer_id")
                .inTrial(true)
                .locale("locale")
                .nextBillingDateGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .nextBillingDateLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageNumber(0)
                .pageSize(0)
                .addPaymentFrequencyInterval(SubscriptionListParams.PaymentFrequencyInterval.DAY)
                .productId("product_id")
                .q("q")
                .recurringPreTaxAmountGte(0L)
                .recurringPreTaxAmountLte(0L)
                .sortBy(SubscriptionListParams.SortBy.CREATED_AT)
                .sortOrder(SubscriptionListParams.SortOrder.ASC)
                .status(SubscriptionListParams.Status.PENDING)
                .addStatus(SubscriptionStatus.PENDING)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("billing_country", "AF")
                    .put("brand_id", "brand_id")
                    .put("cancel_at_next_billing_date", "true")
                    .put("created_at_gte", "2019-12-27T18:11:19.117Z")
                    .put("created_at_lte", "2019-12-27T18:11:19.117Z")
                    .put("currency", "AED")
                    .put("customer_id", "customer_id")
                    .put("in_trial", "true")
                    .put("locale", "locale")
                    .put("next_billing_date_gte", "2019-12-27T18:11:19.117Z")
                    .put("next_billing_date_lte", "2019-12-27T18:11:19.117Z")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("payment_frequency_interval", "Day")
                    .put("product_id", "product_id")
                    .put("q", "q")
                    .put("recurring_pre_tax_amount_gte", "0")
                    .put("recurring_pre_tax_amount_lte", "0")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .put("status", "pending")
                    .put("statuses", "pending")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SubscriptionListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
