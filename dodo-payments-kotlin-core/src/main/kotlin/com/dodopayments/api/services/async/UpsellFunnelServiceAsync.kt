// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.upsellfunnels.UpsellFunnel
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelArchiveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListPageAsync
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelPublishParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRestoreParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveProductOptionsParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveReportParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUnpublishParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateDraftParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateParams
import com.dodopayments.api.models.upsellfunnels.UpsellProductOptions
import com.dodopayments.api.models.upsellfunnels.UpsellReport
import com.google.errorprone.annotations.MustBeClosed

interface UpsellFunnelServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): UpsellFunnelServiceAsync

    /** Adds a funnel with the status `draft` and an empty draft. */
    suspend fun create(
        params: UpsellFunnelCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** Gives one funnel with its live version and its draft. */
    suspend fun retrieve(
        id: String,
        params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: UpsellFunnelRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see retrieve */
    suspend fun retrieve(id: String, requestOptions: RequestOptions): UpsellFunnel =
        retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

    /** Changes the name of the funnel. The versions do not change. */
    suspend fun update(
        id: String,
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    suspend fun update(
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** Lists the funnels of the business, the newest first. */
    suspend fun list(
        params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnelListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): UpsellFunnelListPageAsync =
        list(UpsellFunnelListParams.none(), requestOptions)

    /**
     * Archives the funnel. A live funnel stops its offers. The funnel keeps its offers for a
     * restore.
     */
    suspend fun archive(
        id: String,
        params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = archive(params.toBuilder().id(id).build(), requestOptions)

    /** @see archive */
    suspend fun archive(
        params: UpsellFunnelArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see archive */
    suspend fun archive(id: String, requestOptions: RequestOptions): UpsellFunnel =
        archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

    /** Makes the draft the live version of the funnel. */
    suspend fun publish(
        id: String,
        params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = publish(params.toBuilder().id(id).build(), requestOptions)

    /** @see publish */
    suspend fun publish(
        params: UpsellFunnelPublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see publish */
    suspend fun publish(id: String, requestOptions: RequestOptions): UpsellFunnel =
        publish(id, UpsellFunnelPublishParams.none(), requestOptions)

    /** Puts an archived funnel back to `draft`. */
    suspend fun restore(
        id: String,
        params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = restore(params.toBuilder().id(id).build(), requestOptions)

    /** @see restore */
    suspend fun restore(
        params: UpsellFunnelRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see restore */
    suspend fun restore(id: String, requestOptions: RequestOptions): UpsellFunnel =
        restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

    /**
     * Gives the products and the collections that live funnels hold, and the products that can be
     * an upgrade of `upgrade_from`. A publish can still refuse a product.
     */
    suspend fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams =
            UpsellFunnelRetrieveProductOptionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellProductOptions

    /** @see retrieveProductOptions */
    suspend fun retrieveProductOptions(requestOptions: RequestOptions): UpsellProductOptions =
        retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

    /**
     * Gives the result of each offer of one version, and the paths of the customers. The counts can
     * be some minutes late.
     */
    suspend fun retrieveReport(
        id: String,
        params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellReport = retrieveReport(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveReport */
    suspend fun retrieveReport(
        params: UpsellFunnelRetrieveReportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellReport

    /** @see retrieveReport */
    suspend fun retrieveReport(id: String, requestOptions: RequestOptions): UpsellReport =
        retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

    /** Stops the offers of a live funnel. The funnel goes back to `draft` and keeps its offers. */
    suspend fun unpublish(
        id: String,
        params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = unpublish(params.toBuilder().id(id).build(), requestOptions)

    /** @see unpublish */
    suspend fun unpublish(
        params: UpsellFunnelUnpublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see unpublish */
    suspend fun unpublish(id: String, requestOptions: RequestOptions): UpsellFunnel =
        unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

    /**
     * Replaces the draft of the funnel. The live version does not change until the next publish.
     * The response has new offer IDs, which the next request can use as offer keys.
     */
    suspend fun updateDraft(
        id: String,
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = updateDraft(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateDraft */
    suspend fun updateDraft(
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /**
     * A view of [UpsellFunnelServiceAsync] that provides access to raw HTTP responses for each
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
        ): UpsellFunnelServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            params: UpsellFunnelCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: UpsellFunnelRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> =
            retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /upsell-funnels/{id}`, but is otherwise the same
         * as [UpsellFunnelServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            id: String,
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> = update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnelListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            requestOptions: RequestOptions
        ): HttpResponseFor<UpsellFunnelListPageAsync> =
            list(UpsellFunnelListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/archive`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.archive].
         */
        @MustBeClosed
        suspend fun archive(
            id: String,
            params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            archive(params.toBuilder().id(id).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        suspend fun archive(
            params: UpsellFunnelArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see archive */
        @MustBeClosed
        suspend fun archive(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> =
            archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/publish`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.publish].
         */
        @MustBeClosed
        suspend fun publish(
            id: String,
            params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            publish(params.toBuilder().id(id).build(), requestOptions)

        /** @see publish */
        @MustBeClosed
        suspend fun publish(
            params: UpsellFunnelPublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see publish */
        @MustBeClosed
        suspend fun publish(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> =
            publish(id, UpsellFunnelPublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/restore`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.restore].
         */
        @MustBeClosed
        suspend fun restore(
            id: String,
            params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            restore(params.toBuilder().id(id).build(), requestOptions)

        /** @see restore */
        @MustBeClosed
        suspend fun restore(
            params: UpsellFunnelRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see restore */
        @MustBeClosed
        suspend fun restore(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> =
            restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/product-options`, but is otherwise
         * the same as [UpsellFunnelServiceAsync.retrieveProductOptions].
         */
        @MustBeClosed
        suspend fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams =
                UpsellFunnelRetrieveProductOptionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellProductOptions>

        /** @see retrieveProductOptions */
        @MustBeClosed
        suspend fun retrieveProductOptions(
            requestOptions: RequestOptions
        ): HttpResponseFor<UpsellProductOptions> =
            retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}/report`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.retrieveReport].
         */
        @MustBeClosed
        suspend fun retrieveReport(
            id: String,
            params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellReport> =
            retrieveReport(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveReport */
        @MustBeClosed
        suspend fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellReport>

        /** @see retrieveReport */
        @MustBeClosed
        suspend fun retrieveReport(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellReport> =
            retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/unpublish`, but is otherwise
         * the same as [UpsellFunnelServiceAsync.unpublish].
         */
        @MustBeClosed
        suspend fun unpublish(
            id: String,
            params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            unpublish(params.toBuilder().id(id).build(), requestOptions)

        /** @see unpublish */
        @MustBeClosed
        suspend fun unpublish(
            params: UpsellFunnelUnpublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see unpublish */
        @MustBeClosed
        suspend fun unpublish(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> =
            unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /upsell-funnels/{id}/draft`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.updateDraft].
         */
        @MustBeClosed
        suspend fun updateDraft(
            id: String,
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            updateDraft(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateDraft */
        @MustBeClosed
        suspend fun updateDraft(
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>
    }
}
