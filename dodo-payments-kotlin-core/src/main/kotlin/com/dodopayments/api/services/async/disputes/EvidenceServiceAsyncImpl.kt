// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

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
import com.dodopayments.api.core.http.parseAsync
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepareAsync
import com.dodopayments.api.models.disputes.evidences.DisputeEvidence
import com.dodopayments.api.models.disputes.evidences.EvidenceListPageAsync
import com.dodopayments.api.models.disputes.evidences.EvidenceListPageResponse
import com.dodopayments.api.models.disputes.evidences.EvidenceListParams
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams

class EvidenceServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    EvidenceServiceAsync {

    private val withRawResponse: EvidenceServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): EvidenceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EvidenceServiceAsync =
        EvidenceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun retrieve(
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions,
    ): DisputeEvidence =
        // get /disputes/{dispute_id}/evidences/{evidence_id}
        withRawResponse().retrieve(params, requestOptions).parseAsync()

    override suspend fun list(
        params: EvidenceListParams,
        requestOptions: RequestOptions,
    ): EvidenceListPageAsync =
        // get /disputes/{dispute_id}/evidences
        withRawResponse().list(params, requestOptions).parseAsync()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EvidenceServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): EvidenceServiceAsync.WithRawResponse =
            EvidenceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val retrieveHandler: Handler<DisputeEvidence> =
            jsonHandler<DisputeEvidence>(clientOptions.jsonMapper)

        override suspend fun retrieve(
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DisputeEvidence> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("evidenceId", params.evidenceId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "evidences",
                        checkPathParam("evidenceId", params._pathParam(1)),
                    )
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

        private val listHandler: Handler<EvidenceListPageResponse> =
            jsonHandler<EvidenceListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: EvidenceListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EvidenceListPageAsync> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "evidences",
                    )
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
                        EvidenceListPageAsync.builder()
                            .service(EvidenceServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
