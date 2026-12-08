// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.brands

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.brands.policies.BrandPolicies
import com.dodopayments.api.models.brands.policies.PolicyRetrieveParams
import com.dodopayments.api.models.brands.policies.PolicyUpdateParams
import com.google.errorprone.annotations.MustBeClosed

interface PolicyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PolicyServiceAsync

    /** Get the current policy links of a brand. */
    suspend fun retrieve(
        id: String,
        params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BrandPolicies = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: PolicyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BrandPolicies

    /** @see retrieve */
    suspend fun retrieve(id: String, requestOptions: RequestOptions): BrandPolicies =
        retrieve(id, PolicyRetrieveParams.none(), requestOptions)

    /**
     * Add a version of the policy links of a brand. The checkout shows these links when the session
     * has `require_terms_acceptance`. A request equal to the current links adds no version.
     */
    suspend fun update(
        id: String,
        params: PolicyUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BrandPolicies = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    suspend fun update(
        params: PolicyUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BrandPolicies

    /**
     * A view of [PolicyServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PolicyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /brands/{id}/policies`, but is otherwise the same as
         * [PolicyServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BrandPolicies> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: PolicyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BrandPolicies>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BrandPolicies> =
            retrieve(id, PolicyRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /brands/{id}/policies`, but is otherwise the same as
         * [PolicyServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            id: String,
            params: PolicyUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BrandPolicies> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: PolicyUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BrandPolicies>
    }
}
