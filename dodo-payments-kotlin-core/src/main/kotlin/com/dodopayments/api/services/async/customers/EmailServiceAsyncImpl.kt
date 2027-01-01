// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.customers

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
import com.dodopayments.api.models.customers.emails.EmailBody
import com.dodopayments.api.models.customers.emails.EmailListPageAsync
import com.dodopayments.api.models.customers.emails.EmailListPageResponse
import com.dodopayments.api.models.customers.emails.EmailListParams
import com.dodopayments.api.models.customers.emails.EmailRetrieveBodyParams

class EmailServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    EmailServiceAsync {

    private val withRawResponse: EmailServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): EmailServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): EmailServiceAsync =
        EmailServiceAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override suspend fun list(
        params: EmailListParams,
        requestOptions: RequestOptions,
    ): EmailListPageAsync =
        // get /customers/{customer_id}/emails
        withRawResponse().list(params, requestOptions).parseAsync()

    override suspend fun retrieveBody(
        params: EmailRetrieveBodyParams,
        requestOptions: RequestOptions,
    ): EmailBody =
        // get /customers/{customer_id}/emails/{email_log_id}/body
        withRawResponse().retrieveBody(params, requestOptions).parseAsync()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EmailServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): EmailServiceAsync.WithRawResponse =
            EmailServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val listHandler: Handler<EmailListPageResponse> =
            jsonHandler<EmailListPageResponse>(clientOptions.jsonMapper)

        override suspend fun list(
            params: EmailListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EmailListPageAsync> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "emails",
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
                        EmailListPageAsync.builder()
                            .service(EmailServiceAsyncImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val retrieveBodyHandler: Handler<EmailBody> =
            jsonHandler<EmailBody>(clientOptions.jsonMapper)

        override suspend fun retrieveBody(
            params: EmailRetrieveBodyParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EmailBody> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("emailLogId", params.emailLogId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "emails",
                        checkPathParam("emailLogId", params._pathParam(1)),
                        "body",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.executeAsync(request, requestOptions)
            return errorHandler.handleAsync(response).parseable {
                response
                    .use { retrieveBodyHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
