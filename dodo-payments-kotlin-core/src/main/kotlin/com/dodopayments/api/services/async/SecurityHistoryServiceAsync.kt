// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.securityhistory.SecurityHistoryListPageAsync
import com.dodopayments.api.models.securityhistory.SecurityHistoryListParams
import com.google.errorprone.annotations.MustBeClosed

interface SecurityHistoryServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityHistoryServiceAsync

    /** Gives one page of the Security History of the business, newest first. */
    suspend fun list(
        params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityHistoryListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): SecurityHistoryListPageAsync =
        list(SecurityHistoryListParams.none(), requestOptions)

    /**
     * A view of [SecurityHistoryServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): SecurityHistoryServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security-history`, but is otherwise the same as
         * [SecurityHistoryServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityHistoryListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            requestOptions: RequestOptions
        ): HttpResponseFor<SecurityHistoryListPageAsync> =
            list(SecurityHistoryListParams.none(), requestOptions)
    }
}
