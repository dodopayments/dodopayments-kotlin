// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.securityhistory.SecurityHistoryListPage
import com.dodopayments.api.models.securityhistory.SecurityHistoryListParams
import com.google.errorprone.annotations.MustBeClosed

interface SecurityHistoryService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityHistoryService

    /** Gives one page of the Security History of the business, newest first. */
    fun list(
        params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityHistoryListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): SecurityHistoryListPage =
        list(SecurityHistoryListParams.none(), requestOptions)

    /**
     * A view of [SecurityHistoryService] that provides access to raw HTTP responses for each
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
        ): SecurityHistoryService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security-history`, but is otherwise the same as
         * [SecurityHistoryService.list].
         */
        @MustBeClosed
        fun list(
            params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityHistoryListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<SecurityHistoryListPage> =
            list(SecurityHistoryListParams.none(), requestOptions)
    }
}
