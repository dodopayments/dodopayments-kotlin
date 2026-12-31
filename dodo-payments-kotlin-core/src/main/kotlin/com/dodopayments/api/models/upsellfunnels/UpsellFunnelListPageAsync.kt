// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.AutoPagerAsync
import com.dodopayments.api.core.PageAsync
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.async.UpsellFunnelServiceAsync
import java.util.Objects

/** @see UpsellFunnelServiceAsync.list */
class UpsellFunnelListPageAsync
private constructor(
    private val service: UpsellFunnelServiceAsync,
    private val params: UpsellFunnelListParams,
    private val response: UpsellFunnelListPageResponse,
) : PageAsync<UpsellFunnelListItem> {

    /**
     * Delegates to [UpsellFunnelListPageResponse], but gracefully handles missing data.
     *
     * @see UpsellFunnelListPageResponse.items
     */
    override fun items(): List<UpsellFunnelListItem> =
        response._items().getNullable("items") ?: emptyList()

    override fun hasNextPage(): Boolean = items().isNotEmpty()

    fun nextPageParams(): UpsellFunnelListParams {
        val pageNumber = params.pageNumber() ?: 1
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override suspend fun nextPage(): UpsellFunnelListPageAsync = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<UpsellFunnelListItem> = AutoPagerAsync.from(this)

    /** The parameters that were used to request this page. */
    fun params(): UpsellFunnelListParams = params

    /** The response that this page was parsed from. */
    fun response(): UpsellFunnelListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UpsellFunnelListPageAsync].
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

    /** A builder for [UpsellFunnelListPageAsync]. */
    class Builder internal constructor() {

        private var service: UpsellFunnelServiceAsync? = null
        private var params: UpsellFunnelListParams? = null
        private var response: UpsellFunnelListPageResponse? = null

        internal fun from(upsellFunnelListPageAsync: UpsellFunnelListPageAsync) = apply {
            service = upsellFunnelListPageAsync.service
            params = upsellFunnelListPageAsync.params
            response = upsellFunnelListPageAsync.response
        }

        fun service(service: UpsellFunnelServiceAsync) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: UpsellFunnelListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UpsellFunnelListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UpsellFunnelListPageAsync].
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
        fun build(): UpsellFunnelListPageAsync =
            UpsellFunnelListPageAsync(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelListPageAsync &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "UpsellFunnelListPageAsync{service=$service, params=$params, response=$response}"
}
