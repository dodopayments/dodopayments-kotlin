// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.errors

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.http.Headers

abstract class DodoPaymentsServiceException
protected constructor(message: String, cause: Throwable? = null) :
    DodoPaymentsException(message, cause) {

    abstract fun statusCode(): Int

    abstract fun headers(): Headers

    abstract fun body(): JsonValue

    /**
     * The error code of the API, for example `NOT_FOUND`. Null if the response has none, like most
     * `401` responses. The API can add new codes.
     */
    fun code(): String? = body().asObject()?.get("code")?.asString()
}
