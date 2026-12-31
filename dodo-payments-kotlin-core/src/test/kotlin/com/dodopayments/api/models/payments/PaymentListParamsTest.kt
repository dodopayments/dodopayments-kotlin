// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payments

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentListParamsTest {

    @Test
    fun create() {
        PaymentListParams.builder()
            .addBillingCountry(PaymentListParams.BillingCountry.AF)
            .brandId("brand_id")
            .addCardNetwork("string")
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .currency(PaymentListParams.Currency.AED)
            .customerId("customer_id")
            .hasDispute(true)
            .hasRefund(true)
            .pageNumber(0)
            .pageSize(0)
            .addPaymentMethodType("string")
            .productId("product_id")
            .q("q")
            .sortBy(PaymentListParams.SortBy.CREATED_AT)
            .sortOrder(PaymentListParams.SortOrder.ASC)
            .status(PaymentListParams.Status.SUCCEEDED)
            .addStatus(IntentStatus.SUCCEEDED)
            .subscriptionId("subscription_id")
            .totalAmountGte(0L)
            .totalAmountLte(0L)
            .upsell(true)
            .upsellJourneyId("upsell_journey_id")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            PaymentListParams.builder()
                .addBillingCountry(PaymentListParams.BillingCountry.AF)
                .brandId("brand_id")
                .addCardNetwork("string")
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(PaymentListParams.Currency.AED)
                .customerId("customer_id")
                .hasDispute(true)
                .hasRefund(true)
                .pageNumber(0)
                .pageSize(0)
                .addPaymentMethodType("string")
                .productId("product_id")
                .q("q")
                .sortBy(PaymentListParams.SortBy.CREATED_AT)
                .sortOrder(PaymentListParams.SortOrder.ASC)
                .status(PaymentListParams.Status.SUCCEEDED)
                .addStatus(IntentStatus.SUCCEEDED)
                .subscriptionId("subscription_id")
                .totalAmountGte(0L)
                .totalAmountLte(0L)
                .upsell(true)
                .upsellJourneyId("upsell_journey_id")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("billing_country", "AF")
                    .put("brand_id", "brand_id")
                    .put("card_network", "string")
                    .put("created_at_gte", "2019-12-27T18:11:19.117Z")
                    .put("created_at_lte", "2019-12-27T18:11:19.117Z")
                    .put("currency", "AED")
                    .put("customer_id", "customer_id")
                    .put("has_dispute", "true")
                    .put("has_refund", "true")
                    .put("page_number", "0")
                    .put("page_size", "0")
                    .put("payment_method_type", "string")
                    .put("product_id", "product_id")
                    .put("q", "q")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .put("status", "succeeded")
                    .put("statuses", "succeeded")
                    .put("subscription_id", "subscription_id")
                    .put("total_amount_gte", "0")
                    .put("total_amount_lte", "0")
                    .put("upsell", "true")
                    .put("upsell_journey_id", "upsell_journey_id")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = PaymentListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
