// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.handlers.errorBodyHandler
import com.dodopayments.api.core.handlers.errorHandler
import com.dodopayments.api.core.handlers.jsonHandler
import com.dodopayments.api.core.http.HttpMethod
import com.dodopayments.api.core.http.HttpRequest
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponse.Handler
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepare
import com.dodopayments.api.models.securityhistory.SecurityHistoryListPage
import com.dodopayments.api.models.securityhistory.SecurityHistoryListPageResponse
import com.dodopayments.api.models.securityhistory.SecurityHistoryListParams

class SecurityHistoryServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SecurityHistoryService {

    private val withRawResponse: SecurityHistoryService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SecurityHistoryService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityHistoryService =
        SecurityHistoryServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun list(
        params: SecurityHistoryListParams,
        requestOptions: RequestOptions,
    ): SecurityHistoryListPage =
        // get /security-history
        withRawResponse().list(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SecurityHistoryService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): SecurityHistoryService.WithRawResponse =
            SecurityHistoryServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val listHandler: Handler<SecurityHistoryListPageResponse> =
            jsonHandler<SecurityHistoryListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: SecurityHistoryListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityHistoryListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("security-history")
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
                        SecurityHistoryListPage.builder()
                            .service(SecurityHistoryServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
