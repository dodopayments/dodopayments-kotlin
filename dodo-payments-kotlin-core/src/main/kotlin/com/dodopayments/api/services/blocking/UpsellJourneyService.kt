// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.upselljourneys.UpsellJourney
import com.dodopayments.api.models.upselljourneys.UpsellJourneyRetrieveParams
import com.google.errorprone.annotations.MustBeClosed

interface UpsellJourneyService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): UpsellJourneyService

    /**
     * Gives the offers that a customer got after a first payment, with the payments of each offer.
     */
    fun retrieve(
        id: String,
        params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellJourney = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: UpsellJourneyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellJourney

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): UpsellJourney =
        retrieve(id, UpsellJourneyRetrieveParams.none(), requestOptions)

    /**
     * A view of [UpsellJourneyService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): UpsellJourneyService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /upsell-journeys/{id}`, but is otherwise the same as
         * [UpsellJourneyService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellJourney> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: UpsellJourneyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellJourney>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellJourney> =
            retrieve(id, UpsellJourneyRetrieveParams.none(), requestOptions)
    }
}
