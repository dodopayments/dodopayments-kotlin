// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.AutoPager
import com.dodopayments.api.core.Page
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.blocking.disputes.EvidenceService
import java.util.Objects

/** @see EvidenceService.list */
class EvidenceListPage
private constructor(
    private val service: EvidenceService,
    private val params: EvidenceListParams,
    private val response: EvidenceListPageResponse,
) : Page<DisputeEvidence> {

    /**
     * Delegates to [EvidenceListPageResponse], but gracefully handles missing data.
     *
     * @see EvidenceListPageResponse.items
     */
    override fun items(): List<DisputeEvidence> =
        response._items().getNullable("items") ?: emptyList()

    override fun hasNextPage(): Boolean = items().isNotEmpty()

    fun nextPageParams(): EvidenceListParams {
        val pageNumber = params.pageNumber() ?: 1
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): EvidenceListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<DisputeEvidence> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): EvidenceListParams = params

    /** The response that this page was parsed from. */
    fun response(): EvidenceListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EvidenceListPage].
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

    /** A builder for [EvidenceListPage]. */
    class Builder internal constructor() {

        private var service: EvidenceService? = null
        private var params: EvidenceListParams? = null
        private var response: EvidenceListPageResponse? = null

        internal fun from(evidenceListPage: EvidenceListPage) = apply {
            service = evidenceListPage.service
            params = evidenceListPage.params
            response = evidenceListPage.response
        }

        fun service(service: EvidenceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: EvidenceListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EvidenceListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EvidenceListPage].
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
        fun build(): EvidenceListPage =
            EvidenceListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EvidenceListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "EvidenceListPage{service=$service, params=$params, response=$response}"
}
