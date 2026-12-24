// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.evidences.DisputeEvidence
import com.dodopayments.api.models.disputes.evidences.EvidenceListPageAsync
import com.dodopayments.api.models.disputes.evidences.EvidenceListParams
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams
import com.google.errorprone.annotations.MustBeClosed

interface EvidenceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EvidenceServiceAsync

    /** Get one evidence of a dispute. */
    suspend fun retrieve(
        evidenceId: String,
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeEvidence = retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeEvidence

    /** List the evidences of a dispute, newest first. */
    suspend fun list(
        disputeId: String,
        params: EvidenceListParams = EvidenceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceListPageAsync = list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see list */
    suspend fun list(
        params: EvidenceListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceListPageAsync

    /** @see list */
    suspend fun list(disputeId: String, requestOptions: RequestOptions): EvidenceListPageAsync =
        list(disputeId, EvidenceListParams.none(), requestOptions)

    /**
     * A view of [EvidenceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): EvidenceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences/{evidence_id}`, but
         * is otherwise the same as [EvidenceServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            evidenceId: String,
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeEvidence> =
            retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeEvidence>

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences`, but is otherwise
         * the same as [EvidenceServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            disputeId: String,
            params: EvidenceListParams = EvidenceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceListPageAsync> =
            list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        suspend fun list(
            params: EvidenceListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EvidenceListPageAsync> =
            list(disputeId, EvidenceListParams.none(), requestOptions)
    }
}
