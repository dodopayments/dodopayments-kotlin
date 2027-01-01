// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.entitlements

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
import com.dodopayments.api.models.entitlements.grants.EntitlementGrant
import com.dodopayments.api.models.entitlements.grants.GrantCreateParams
import com.dodopayments.api.models.entitlements.grants.GrantFulfillLicenseKeyParams
import com.dodopayments.api.models.entitlements.grants.GrantListAllPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListAllPageResponse
import com.dodopayments.api.models.entitlements.grants.GrantListAllParams
import com.dodopayments.api.models.entitlements.grants.GrantListPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListPageResponse
import com.dodopayments.api.models.entitlements.grants.GrantListParams
import com.dodopayments.api.models.entitlements.grants.GrantRevokeParams
import com.dodopayments.api.models.entitlements.grants.GrantUpdateParams

class GrantServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    GrantServiceAsync {

    private val withRawResponse: GrantServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): GrantServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): GrantServiceAsync =
        GrantServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions,
    ): EntitlementGrant =
        // post /entitlements/{id}/grants
        withRawResponse().create(params, requestOptions).parseAsync()

    override suspend fun update(
        params: GrantUpdateParams,
        requestOptions: RequestOptions,
    ): EntitlementGrant =
        // patch /entitlements/{id}/grants/{grant_id}
        withRawResponse().update(params, requestOptions).parseAsync()

    override suspend fun list(
        params: GrantListParams,
        requestOptions: RequestOptions,
    ): GrantListPageAsync =
        // get /entitlements/{id}/grants
        withRawResponse().list(params, requestOptions).parseAsync()

    override suspend fun fulfillLicenseKey(
        params: GrantFulfillLicenseKeyParams,
        requestOptions: RequestOptions,
    ): EntitlementGrant =
        // post /grants/{grant_id}/license-key
        withRawResponse().fulfillLicenseKey(params, requestOptions).parseAsync()

    override suspend fun listAll(
        params: GrantListAllParams,
        requestOptions: RequestOptions,
    ): GrantListAllPageAsync =
        // get /entitlements/grants
        withRawResponse().listAll(params, requestOptions).parseAsync()

    override suspend fun revoke(
        params: GrantRevokeParams,
        requestOptions: RequestOptions,
    ): EntitlementGrant =
        // delete /entitlements/{id}/grants/{grant_id}
        withRawResponse().revoke(params, requestOptions).parseAsync()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        GrantServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): GrantServiceAsync.WithRawResponse =
            GrantServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val createHandler: Handler<EntitlementGrant> =
            jsonHandler<EntitlementGrant>(clientOptions.jsonMapper)

        override suspend fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EntitlementGrant> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "entitlements",
                        checkPathParam("id", params._pathParam(0)),
                        "grants",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<EntitlementGrant> =
            jsonHandler<EntitlementGrant>(clientOptions.jsonMapper)

        override suspend fun update(
            params: GrantUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EntitlementGrant> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("grantId", params.grantId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "entitlements",
                        checkPathParam("id", params._pathParam(0)),
                        "grants",
                        checkPathParam("grantId", params._pathParam(1)),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<GrantListPageResponse> =
            jsonHandler<GrantListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: GrantListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GrantListPageAsync> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "entitlements",
                        checkPathParam("id", params._pathParam(0)),
                        "grants",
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
                        GrantListPageAsync.builder()
                            .service(GrantServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val fulfillLicenseKeyHandler: Handler<EntitlementGrant> =
            jsonHandler<EntitlementGrant>(clientOptions.jsonMapper)

        override suspend fun fulfillLicenseKey(
            params: GrantFulfillLicenseKeyParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EntitlementGrant> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("grantId", params.grantId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "grants",
                        checkPathParam("grantId", params._pathParam(0)),
                        "license-key",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { fulfillLicenseKeyHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listAllHandler: Handler<GrantListAllPageResponse> =
            jsonHandler<GrantListAllPageResponse>(clientOptions.jsonMapper)

        override suspend fun listAll(
            params: GrantListAllParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GrantListAllPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("entitlements", "grants")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { listAllHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        GrantListAllPageAsync.builder()
                            .service(GrantServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val revokeHandler: Handler<EntitlementGrant> =
            jsonHandler<EntitlementGrant>(clientOptions.jsonMapper)

        override suspend fun revoke(
            params: GrantRevokeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EntitlementGrant> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("grantId", params.grantId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "entitlements",
                        checkPathParam("id", params._pathParam(0)),
                        "grants",
                        checkPathParam("grantId", params._pathParam(1)),
                    )
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { revokeHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
