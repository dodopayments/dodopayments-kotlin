// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.evidencefiles.EvidenceFileCreateParams
import com.dodopayments.api.models.disputes.evidencefiles.EvidenceFileUpload
import com.google.errorprone.annotations.MustBeClosed

interface EvidenceFileServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EvidenceFileServiceAsync

    /**
     * Create an upload URL for one evidence file of the dispute. Upload the file to this URL. Then
     * send its `file_id` in the challenge request.
     */
    suspend fun create(
        disputeId: String,
        params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceFileUpload = create(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see create */
    suspend fun create(
        params: EvidenceFileCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceFileUpload

    /** @see create */
    suspend fun create(disputeId: String, requestOptions: RequestOptions): EvidenceFileUpload =
        create(disputeId, EvidenceFileCreateParams.none(), requestOptions)

    /**
     * A view of [EvidenceFileServiceAsync] that provides access to raw HTTP responses for each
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
        ): EvidenceFileServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/evidence-files`, but is
         * otherwise the same as [EvidenceFileServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            disputeId: String,
            params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceFileUpload> =
            create(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        suspend fun create(
            params: EvidenceFileCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceFileUpload>

        /** @see create */
        @MustBeClosed
        suspend fun create(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EvidenceFileUpload> =
            create(disputeId, EvidenceFileCreateParams.none(), requestOptions)
    }
}
