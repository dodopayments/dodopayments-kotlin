// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.DisputeAcceptParams
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.DisputeListPageAsync
import com.dodopayments.api.models.disputes.DisputeListParams
import com.dodopayments.api.models.disputes.DisputeRetrieveParams
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsync
import com.google.errorprone.annotations.MustBeClosed

interface DisputeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DisputeServiceAsync

    fun evidences(): EvidenceServiceAsync

    fun evidenceFiles(): EvidenceFileServiceAsync

    suspend fun retrieve(
        disputeId: String,
        params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: DisputeRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see retrieve */
    suspend fun retrieve(disputeId: String, requestOptions: RequestOptions): GetDispute =
        retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

    suspend fun list(
        params: DisputeListParams = DisputeListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): DisputeListPageAsync =
        list(DisputeListParams.none(), requestOptions)

    /** Accept an open dispute. */
    suspend fun accept(
        disputeId: String,
        params: DisputeAcceptParams = DisputeAcceptParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see accept */
    suspend fun accept(
        params: DisputeAcceptParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see accept */
    suspend fun accept(disputeId: String, requestOptions: RequestOptions): GetDispute =
        accept(disputeId, DisputeAcceptParams.none(), requestOptions)

    /**
     * If the dispute has a draft evidence from the dashboard, the draft becomes the evidence. Each
     * field that you send replaces the draft value. Each field that you do not send keeps the draft
     * value. A `files` list replaces the draft files.
     */
    suspend fun challenge(
        disputeId: String,
        params: DisputeChallengeParams = DisputeChallengeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see challenge */
    suspend fun challenge(
        params: DisputeChallengeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see challenge */
    suspend fun challenge(disputeId: String, requestOptions: RequestOptions): GetDispute =
        challenge(disputeId, DisputeChallengeParams.none(), requestOptions)

    /**
     * A view of [DisputeServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): DisputeServiceAsync.WithRawResponse

        fun evidences(): EvidenceServiceAsync.WithRawResponse

        fun evidenceFiles(): EvidenceFileServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}`, but is otherwise the same
         * as [DisputeServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            disputeId: String,
            params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: DisputeRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> =
            retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /disputes`, but is otherwise the same as
         * [DisputeServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: DisputeListParams = DisputeListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(requestOptions: RequestOptions): HttpResponseFor<DisputeListPageAsync> =
            list(DisputeListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/accept`, but is otherwise
         * the same as [DisputeServiceAsync.accept].
         */
        @MustBeClosed
        suspend fun accept(
            disputeId: String,
            params: DisputeAcceptParams = DisputeAcceptParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see accept */
        @MustBeClosed
        suspend fun accept(
            params: DisputeAcceptParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see accept */
        @MustBeClosed
        suspend fun accept(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> =
            accept(disputeId, DisputeAcceptParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/challenge`, but is otherwise
         * the same as [DisputeServiceAsync.challenge].
         */
        @MustBeClosed
        suspend fun challenge(
            disputeId: String,
            params: DisputeChallengeParams = DisputeChallengeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see challenge */
        @MustBeClosed
        suspend fun challenge(
            params: DisputeChallengeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see challenge */
        @MustBeClosed
        suspend fun challenge(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> =
            challenge(disputeId, DisputeChallengeParams.none(), requestOptions)
    }
}
