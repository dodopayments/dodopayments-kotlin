// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.handlers.errorBodyHandler
import com.dodopayments.api.core.handlers.errorHandler
import com.dodopayments.api.core.handlers.jsonHandler
import com.dodopayments.api.core.http.HttpMethod
import com.dodopayments.api.core.http.HttpRequest
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponse.Handler
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.core.http.json
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepare
import com.dodopayments.api.models.upsellfunnels.UpsellFunnel
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelArchiveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListPage
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListPageResponse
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

class UpsellFunnelServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    UpsellFunnelService {

    private val withRawResponse: UpsellFunnelService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): UpsellFunnelService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): UpsellFunnelService =
        UpsellFunnelServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun create(
        params: UpsellFunnelCreateParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // post /upsell-funnels
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: UpsellFunnelRetrieveParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // get /upsell-funnels/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // patch /upsell-funnels/{id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: UpsellFunnelListParams,
        requestOptions: RequestOptions,
    ): UpsellFunnelListPage =
        // get /upsell-funnels
        withRawResponse().list(params, requestOptions).parse()

    override fun archive(
        params: UpsellFunnelArchiveParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // post /upsell-funnels/{id}/archive
        withRawResponse().archive(params, requestOptions).parse()

    override fun publish(
        params: UpsellFunnelPublishParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // post /upsell-funnels/{id}/publish
        withRawResponse().publish(params, requestOptions).parse()

    override fun restore(
        params: UpsellFunnelRestoreParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // post /upsell-funnels/{id}/restore
        withRawResponse().restore(params, requestOptions).parse()

    override fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams,
        requestOptions: RequestOptions,
    ): UpsellProductOptions =
        // get /upsell-funnels/product-options
        withRawResponse().retrieveProductOptions(params, requestOptions).parse()

    override fun retrieveReport(
        params: UpsellFunnelRetrieveReportParams,
        requestOptions: RequestOptions,
    ): UpsellReport =
        // get /upsell-funnels/{id}/report
        withRawResponse().retrieveReport(params, requestOptions).parse()

    override fun unpublish(
        params: UpsellFunnelUnpublishParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // post /upsell-funnels/{id}/unpublish
        withRawResponse().unpublish(params, requestOptions).parse()

    override fun updateDraft(
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions,
    ): UpsellFunnel =
        // put /upsell-funnels/{id}/draft
        withRawResponse().updateDraft(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UpsellFunnelService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): UpsellFunnelService.WithRawResponse =
            UpsellFunnelServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val createHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun create(
            params: UpsellFunnelCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun retrieve(
            params: UpsellFunnelRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun update(
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<UpsellFunnelListPageResponse> =
            jsonHandler<UpsellFunnelListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: UpsellFunnelListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnelListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        UpsellFunnelListPage.builder()
                            .service(UpsellFunnelServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val archiveHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun archive(
            params: UpsellFunnelArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "archive")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { archiveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val publishHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun publish(
            params: UpsellFunnelPublishParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "publish")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { publishHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val restoreHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun restore(
            params: UpsellFunnelRestoreParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "restore")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { restoreHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveProductOptionsHandler: Handler<UpsellProductOptions> =
            jsonHandler<UpsellProductOptions>(clientOptions.jsonMapper)

        override fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellProductOptions> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", "product-options")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveProductOptionsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveReportHandler: Handler<UpsellReport> =
            jsonHandler<UpsellReport>(clientOptions.jsonMapper)

        override fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellReport> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "report")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveReportHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val unpublishHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun unpublish(
            params: UpsellFunnelUnpublishParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "unpublish")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { unpublishHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateDraftHandler: Handler<UpsellFunnel> =
            jsonHandler<UpsellFunnel>(clientOptions.jsonMapper)

        override fun updateDraft(
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellFunnel> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("upsell-funnels", params._pathParam(0), "draft")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateDraftHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
