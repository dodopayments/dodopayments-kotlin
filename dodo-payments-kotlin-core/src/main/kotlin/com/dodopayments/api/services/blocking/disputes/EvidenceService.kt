// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.disputes

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.evidences.DisputeEvidence
import com.dodopayments.api.models.disputes.evidences.EvidenceListPage
import com.dodopayments.api.models.disputes.evidences.EvidenceListParams
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams
import com.google.errorprone.annotations.MustBeClosed

interface EvidenceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EvidenceService

    /** Get one evidence of a dispute. */
    fun retrieve(
        evidenceId: String,
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeEvidence = retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeEvidence

    /** List the evidences of a dispute, newest first. */
    fun list(
        disputeId: String,
        params: EvidenceListParams = EvidenceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceListPage = list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see list */
    fun list(
        params: EvidenceListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvidenceListPage

    /** @see list */
    fun list(disputeId: String, requestOptions: RequestOptions): EvidenceListPage =
        list(disputeId, EvidenceListParams.none(), requestOptions)

    /** A view of [EvidenceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EvidenceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences/{evidence_id}`, but
         * is otherwise the same as [EvidenceService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            evidenceId: String,
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeEvidence> =
            retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeEvidence>

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences`, but is otherwise
         * the same as [EvidenceService.list].
         */
        @MustBeClosed
        fun list(
            disputeId: String,
            params: EvidenceListParams = EvidenceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceListPage> =
            list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            params: EvidenceListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvidenceListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EvidenceListPage> =
            list(disputeId, EvidenceListParams.none(), requestOptions)
    }
}
