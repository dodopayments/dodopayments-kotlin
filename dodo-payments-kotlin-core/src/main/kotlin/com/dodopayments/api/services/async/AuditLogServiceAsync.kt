// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.auditlogs.AuditEntry
import com.dodopayments.api.models.auditlogs.AuditLogListPageAsync
import com.dodopayments.api.models.auditlogs.AuditLogListParams
import com.dodopayments.api.models.auditlogs.AuditLogRetrieveParams
import com.google.errorprone.annotations.MustBeClosed

interface AuditLogServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): AuditLogServiceAsync

    /** Gives one entry of the Audit Log, with its bodies and its headers. */
    suspend fun retrieve(
        id: String,
        params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditEntry = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: AuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditEntry

    /** @see retrieve */
    suspend fun retrieve(id: String, requestOptions: RequestOptions): AuditEntry =
        retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

    /** Gives one page of the Audit Log of the business in the mode of the API key, newest first. */
    suspend fun list(
        params: AuditLogListParams = AuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditLogListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): AuditLogListPageAsync =
        list(AuditLogListParams.none(), requestOptions)

    /**
     * A view of [AuditLogServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): AuditLogServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /audit-logs/{id}`, but is otherwise the same as
         * [AuditLogServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditEntry> = retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: AuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditEntry>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AuditEntry> = retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /audit-logs`, but is otherwise the same as
         * [AuditLogServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: AuditLogListParams = AuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditLogListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(requestOptions: RequestOptions): HttpResponseFor<AuditLogListPageAsync> =
            list(AuditLogListParams.none(), requestOptions)
    }
}
