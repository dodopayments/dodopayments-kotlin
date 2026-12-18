// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements.grants

import com.dodopayments.api.core.AutoPagerAsync
import com.dodopayments.api.core.PageAsync
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.async.entitlements.GrantServiceAsync
import java.util.Objects

/** @see GrantServiceAsync.listAll */
class GrantListAllPageAsync
private constructor(
    private val service: GrantServiceAsync,
    private val params: GrantListAllParams,
    private val response: GrantListAllPageResponse,
) : PageAsync<EntitlementGrant> {

    /**
     * Delegates to [GrantListAllPageResponse], but gracefully handles missing data.
     *
     * @see GrantListAllPageResponse.items
     */
    override fun items(): List<EntitlementGrant> =
        response._items().getNullable("items") ?: emptyList()

    override fun hasNextPage(): Boolean = items().isNotEmpty()

    fun nextPageParams(): GrantListAllParams {
        val pageNumber = params.pageNumber() ?: 1
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override suspend fun nextPage(): GrantListAllPageAsync = service.listAll(nextPageParams())

    fun autoPager(): AutoPagerAsync<EntitlementGrant> = AutoPagerAsync.from(this)

    /** The parameters that were used to request this page. */
    fun params(): GrantListAllParams = params

    /** The response that this page was parsed from. */
    fun response(): GrantListAllPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [GrantListAllPageAsync].
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .response()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [GrantListAllPageAsync]. */
    class Builder internal constructor() {

        private var service: GrantServiceAsync? = null
        private var params: GrantListAllParams? = null
        private var response: GrantListAllPageResponse? = null

        internal fun from(grantListAllPageAsync: GrantListAllPageAsync) = apply {
            service = grantListAllPageAsync.service
            params = grantListAllPageAsync.params
            response = grantListAllPageAsync.response
        }

        fun service(service: GrantServiceAsync) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: GrantListAllParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: GrantListAllPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [GrantListAllPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): GrantListAllPageAsync =
            GrantListAllPageAsync(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GrantListAllPageAsync &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "GrantListAllPageAsync{service=$service, params=$params, response=$response}"
}
