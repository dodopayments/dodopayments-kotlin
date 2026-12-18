// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.entitlements

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.entitlements.grants.EntitlementGrant
import com.dodopayments.api.models.entitlements.grants.GrantCreateParams
import com.dodopayments.api.models.entitlements.grants.GrantFulfillLicenseKeyParams
import com.dodopayments.api.models.entitlements.grants.GrantListAllPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListAllParams
import com.dodopayments.api.models.entitlements.grants.GrantListPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListParams
import com.dodopayments.api.models.entitlements.grants.GrantRevokeParams
import com.dodopayments.api.models.entitlements.grants.GrantUpdateParams
import com.google.errorprone.annotations.MustBeClosed

interface GrantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): GrantServiceAsync

    /**
     * POST /entitlements/{id}/grants (public API). Gives a digital files or feature flag
     * entitlement to a customer with no payment, for example to a customer that you imported.
     */
    suspend fun create(
        id: String,
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant = create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    suspend fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant

    /**
     * PATCH /entitlements/{id}/grants/{grant_id} (public API). Only a license key grant that has a
     * key accepts it.
     */
    suspend fun update(
        grantId: String,
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant = update(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see update */
    suspend fun update(
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant

    /** GET /entitlements/{id}/grants (public API) */
    suspend fun list(
        id: String,
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListPageAsync = list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    suspend fun list(
        params: GrantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListPageAsync

    /** @see list */
    suspend fun list(id: String, requestOptions: RequestOptions): GrantListPageAsync =
        list(id, GrantListParams.none(), requestOptions)

    /**
     * For entitlements whose license-key config uses `manual` fulfillment, grants are created in
     * the `pending` state without a key. Call this endpoint to deliver the key: the grant moves to
     * `delivered`, the customer is emailed the key, and the `license_key.created` and
     * `entitlement_grant.delivered` webhook events are sent.
     */
    suspend fun fulfillLicenseKey(
        grantId: String,
        params: GrantFulfillLicenseKeyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant =
        fulfillLicenseKey(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see fulfillLicenseKey */
    suspend fun fulfillLicenseKey(
        params: GrantFulfillLicenseKeyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant

    /** GET /entitlements/grants (public API) */
    suspend fun listAll(
        params: GrantListAllParams = GrantListAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListAllPageAsync

    /** @see listAll */
    suspend fun listAll(requestOptions: RequestOptions): GrantListAllPageAsync =
        listAll(GrantListAllParams.none(), requestOptions)

    /**
     * Revoke a single grant. Idempotent: re-revoking an already-revoked grant returns the grant in
     * its current state.
     */
    suspend fun revoke(
        grantId: String,
        params: GrantRevokeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant = revoke(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see revoke */
    suspend fun revoke(
        params: GrantRevokeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EntitlementGrant

    /** A view of [GrantServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): GrantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /entitlements/{id}/grants`, but is otherwise the
         * same as [GrantServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            id: String,
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        suspend fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant>

        /**
         * Returns a raw HTTP response for `patch /entitlements/{id}/grants/{grant_id}`, but is
         * otherwise the same as [GrantServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            grantId: String,
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant> =
            update(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant>

        /**
         * Returns a raw HTTP response for `get /entitlements/{id}/grants`, but is otherwise the
         * same as [GrantServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            id: String,
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListPageAsync> =
            list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        suspend fun list(
            params: GrantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GrantListPageAsync> = list(id, GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /grants/{grant_id}/license-key`, but is otherwise
         * the same as [GrantServiceAsync.fulfillLicenseKey].
         */
        @MustBeClosed
        suspend fun fulfillLicenseKey(
            grantId: String,
            params: GrantFulfillLicenseKeyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant> =
            fulfillLicenseKey(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see fulfillLicenseKey */
        @MustBeClosed
        suspend fun fulfillLicenseKey(
            params: GrantFulfillLicenseKeyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant>

        /**
         * Returns a raw HTTP response for `get /entitlements/grants`, but is otherwise the same as
         * [GrantServiceAsync.listAll].
         */
        @MustBeClosed
        suspend fun listAll(
            params: GrantListAllParams = GrantListAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListAllPageAsync>

        /** @see listAll */
        @MustBeClosed
        suspend fun listAll(
            requestOptions: RequestOptions
        ): HttpResponseFor<GrantListAllPageAsync> =
            listAll(GrantListAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /entitlements/{id}/grants/{grant_id}`, but is
         * otherwise the same as [GrantServiceAsync.revoke].
         */
        @MustBeClosed
        suspend fun revoke(
            grantId: String,
            params: GrantRevokeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant> =
            revoke(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see revoke */
        @MustBeClosed
        suspend fun revoke(
            params: GrantRevokeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EntitlementGrant>
    }
}
