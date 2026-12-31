// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.AutoPager
import com.dodopayments.api.core.Page
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.blocking.UpsellFunnelService
import java.util.Objects

/** @see UpsellFunnelService.list */
class UpsellFunnelListPage
private constructor(
    private val service: UpsellFunnelService,
    private val params: UpsellFunnelListParams,
    private val response: UpsellFunnelListPageResponse,
) : Page<UpsellFunnelListItem> {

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

    override fun nextPage(): UpsellFunnelListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<UpsellFunnelListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): UpsellFunnelListParams = params

    /** The response that this page was parsed from. */
    fun response(): UpsellFunnelListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UpsellFunnelListPage].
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

    /** A builder for [UpsellFunnelListPage]. */
    class Builder internal constructor() {

        private var service: UpsellFunnelService? = null
        private var params: UpsellFunnelListParams? = null
        private var response: UpsellFunnelListPageResponse? = null

        internal fun from(upsellFunnelListPage: UpsellFunnelListPage) = apply {
            service = upsellFunnelListPage.service
            params = upsellFunnelListPage.params
            response = upsellFunnelListPage.response
        }

        fun service(service: UpsellFunnelService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: UpsellFunnelListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UpsellFunnelListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UpsellFunnelListPage].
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
        fun build(): UpsellFunnelListPage =
            UpsellFunnelListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "UpsellFunnelListPage{service=$service, params=$params, response=$response}"
}
