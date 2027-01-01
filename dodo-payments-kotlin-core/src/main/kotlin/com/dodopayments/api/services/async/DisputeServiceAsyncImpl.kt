// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.checkPathParam
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.handlers.errorBodyHandler
import com.dodopayments.api.core.handlers.errorHandler
import com.dodopayments.api.core.handlers.jsonHandler
import com.dodopayments.api.core.http.HttpMethod
import com.dodopayments.api.core.http.HttpRequest
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponse.Handler
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.core.http.handleAsync
import com.dodopayments.api.core.http.json
import com.dodopayments.api.core.http.parseAsync
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepareAsync
import com.dodopayments.api.models.disputes.DisputeAcceptParams
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.DisputeListPageAsync
import com.dodopayments.api.models.disputes.DisputeListPageResponse
import com.dodopayments.api.models.disputes.DisputeListParams
import com.dodopayments.api.models.disputes.DisputeRetrieveParams
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsyncImpl
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsyncImpl

class DisputeServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DisputeServiceAsync {

    private val withRawResponse: DisputeServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val evidences: EvidenceServiceAsync by lazy { EvidenceServiceAsyncImpl(clientOptions) }

    private val evidenceFiles: EvidenceFileServiceAsync by lazy {
        EvidenceFileServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): DisputeServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DisputeServiceAsync =
        DisputeServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun evidences(): EvidenceServiceAsync = evidences

    override fun evidenceFiles(): EvidenceFileServiceAsync = evidenceFiles

    override suspend fun retrieve(
        params: DisputeRetrieveParams,
        requestOptions: RequestOptions,
    ): GetDispute =
        // get /disputes/{dispute_id}
        withRawResponse().retrieve(params, requestOptions).parseAsync()

    override suspend fun list(
        params: DisputeListParams,
        requestOptions: RequestOptions,
    ): DisputeListPageAsync =
        // get /disputes
        withRawResponse().list(params, requestOptions).parseAsync()

    override suspend fun accept(
        params: DisputeAcceptParams,
        requestOptions: RequestOptions,
    ): GetDispute =
        // post /disputes/{dispute_id}/accept
        withRawResponse().accept(params, requestOptions).parseAsync()

    override suspend fun challenge(
        params: DisputeChallengeParams,
        requestOptions: RequestOptions,
    ): GetDispute =
        // post /disputes/{dispute_id}/challenge
        withRawResponse().challenge(params, requestOptions).parseAsync()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DisputeServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val evidences: EvidenceServiceAsync.WithRawResponse by lazy {
            EvidenceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val evidenceFiles: EvidenceFileServiceAsync.WithRawResponse by lazy {
            EvidenceFileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): DisputeServiceAsync.WithRawResponse =
            DisputeServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        override fun evidences(): EvidenceServiceAsync.WithRawResponse = evidences

        override fun evidenceFiles(): EvidenceFileServiceAsync.WithRawResponse = evidenceFiles

        private val retrieveHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: DisputeRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("disputes", checkPathParam("disputeId", params._pathParam(0)))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<DisputeListPageResponse> =
            jsonHandler<DisputeListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: DisputeListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DisputeListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("disputes")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        DisputeListPageAsync.builder()
                            .service(DisputeServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val acceptHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override suspend fun accept(
            params: DisputeAcceptParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "accept",
                    )
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { acceptHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val challengeHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override suspend fun challenge(
            params: DisputeChallengeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "challenge",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { challengeHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
