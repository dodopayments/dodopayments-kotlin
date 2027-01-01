// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.brands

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
import com.dodopayments.api.core.http.json
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepare
import com.dodopayments.api.models.brands.policies.BrandPolicies
import com.dodopayments.api.models.brands.policies.PolicyRetrieveParams
import com.dodopayments.api.models.brands.policies.PolicyUpdateParams

class PolicyServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    PolicyService {

    private val withRawResponse: PolicyService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): PolicyService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PolicyService =
        PolicyServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun retrieve(
        params: PolicyRetrieveParams,
        requestOptions: RequestOptions,
    ): BrandPolicies =
        // get /brands/{id}/policies
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(params: PolicyUpdateParams, requestOptions: RequestOptions): BrandPolicies =
        // put /brands/{id}/policies
        withRawResponse().update(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        PolicyService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PolicyService.WithRawResponse =
            PolicyServiceImpl.WithRawResponseImpl(clientOptions.toBuilder().apply(modifier).build())

        private val retrieveHandler: Handler<BrandPolicies> =
            jsonHandler<BrandPolicies>(clientOptions.jsonMapper)

        override fun retrieve(
            params: PolicyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BrandPolicies> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "brands",
                        checkPathParam("id", params._pathParam(0)),
                        "policies",
                    )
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

        private val updateHandler: Handler<BrandPolicies> =
            jsonHandler<BrandPolicies>(clientOptions.jsonMapper)

        override fun update(
            params: PolicyUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BrandPolicies> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "brands",
                        checkPathParam("id", params._pathParam(0)),
                        "policies",
                    )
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
    }
}
