// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.auditlogs.AuditEntry
import com.dodopayments.api.models.auditlogs.AuditLogListPage
import com.dodopayments.api.models.auditlogs.AuditLogListParams
import com.dodopayments.api.models.auditlogs.AuditLogRetrieveParams
import com.google.errorprone.annotations.MustBeClosed

interface AuditLogService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): AuditLogService

    /** Gives one entry of the Audit Log, with its bodies and its headers. */
    fun retrieve(
        id: String,
        params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditEntry = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: AuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditEntry

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): AuditEntry =
        retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

    /** Gives one page of the Audit Log of the business in the mode of the API key, newest first. */
    fun list(
        params: AuditLogListParams = AuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditLogListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): AuditLogListPage =
        list(AuditLogListParams.none(), requestOptions)

    /** A view of [AuditLogService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): AuditLogService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /audit-logs/{id}`, but is otherwise the same as
         * [AuditLogService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditEntry> = retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: AuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditEntry>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<AuditEntry> =
            retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /audit-logs`, but is otherwise the same as
         * [AuditLogService.list].
         */
        @MustBeClosed
        fun list(
            params: AuditLogListParams = AuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditLogListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<AuditLogListPage> =
            list(AuditLogListParams.none(), requestOptions)
    }
}
