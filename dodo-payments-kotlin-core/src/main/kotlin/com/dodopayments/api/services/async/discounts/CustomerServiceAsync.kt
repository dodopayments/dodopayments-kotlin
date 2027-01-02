// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.discounts

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.discounts.customers.CustomerAttachParams
import com.dodopayments.api.models.discounts.customers.CustomerAttachResponse
import com.dodopayments.api.models.discounts.customers.CustomerDetachParams
import com.dodopayments.api.models.discounts.customers.CustomerListPageAsync
import com.dodopayments.api.models.discounts.customers.CustomerListParams
import com.google.errorprone.annotations.MustBeClosed

interface CustomerServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CustomerServiceAsync

    /** GET /discounts/{discount_id}/customers */
    suspend fun list(
        discountId: String,
        params: CustomerListParams = CustomerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerListPageAsync =
        list(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see list */
    suspend fun list(
        params: CustomerListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerListPageAsync

    /** @see list */
    suspend fun list(discountId: String, requestOptions: RequestOptions): CustomerListPageAsync =
        list(discountId, CustomerListParams.none(), requestOptions)

    /**
     * Idempotently attaches customers to a discount's allowlist (backs `customer_eligibility =
     * 'specific'`). All `customer_ids` must already exist in the caller's business; unknown/foreign
     * ids reject the whole request with 422.
     */
    suspend fun attach(
        discountId: String,
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerAttachResponse =
        attach(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see attach */
    suspend fun attach(
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerAttachResponse

    /** DELETE /discounts/{discount_id}/customers/{customer_id} */
    suspend fun detach(
        customerId: String,
        params: CustomerDetachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = detach(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see detach */
    suspend fun detach(
        params: CustomerDetachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * A view of [CustomerServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CustomerServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            discountId: String,
            params: CustomerListParams = CustomerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerListPageAsync> =
            list(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        suspend fun list(
            params: CustomerListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            discountId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CustomerListPageAsync> =
            list(discountId, CustomerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerServiceAsync.attach].
         */
        @MustBeClosed
        suspend fun attach(
            discountId: String,
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerAttachResponse> =
            attach(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see attach */
        @MustBeClosed
        suspend fun attach(
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerAttachResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /discounts/{discount_id}/customers/{customer_id}`, but is otherwise the same as
         * [CustomerServiceAsync.detach].
         */
        @MustBeClosed
        suspend fun detach(
            customerId: String,
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = detach(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see detach */
        @MustBeClosed
        suspend fun detach(
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
