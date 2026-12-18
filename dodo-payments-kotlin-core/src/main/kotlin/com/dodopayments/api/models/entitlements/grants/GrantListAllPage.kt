// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements.grants

import com.dodopayments.api.core.AutoPager
import com.dodopayments.api.core.Page
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.blocking.entitlements.GrantService
import java.util.Objects

/** @see GrantService.listAll */
class GrantListAllPage
private constructor(
    private val service: GrantService,
    private val params: GrantListAllParams,
    private val response: GrantListAllPageResponse,
) : Page<EntitlementGrant> {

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

    override fun nextPage(): GrantListAllPage = service.listAll(nextPageParams())

    fun autoPager(): AutoPager<EntitlementGrant> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): GrantListAllParams = params

    /** The response that this page was parsed from. */
    fun response(): GrantListAllPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [GrantListAllPage].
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

    /** A builder for [GrantListAllPage]. */
    class Builder internal constructor() {

        private var service: GrantService? = null
        private var params: GrantListAllParams? = null
        private var response: GrantListAllPageResponse? = null

        internal fun from(grantListAllPage: GrantListAllPage) = apply {
            service = grantListAllPage.service
            params = grantListAllPage.params
            response = grantListAllPage.response
        }

        fun service(service: GrantService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: GrantListAllParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: GrantListAllPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [GrantListAllPage].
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
        fun build(): GrantListAllPage =
            GrantListAllPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GrantListAllPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "GrantListAllPage{service=$service, params=$params, response=$response}"
}
