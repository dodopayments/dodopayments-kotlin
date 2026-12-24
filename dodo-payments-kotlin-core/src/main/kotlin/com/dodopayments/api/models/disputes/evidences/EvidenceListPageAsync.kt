// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.AutoPagerAsync
import com.dodopayments.api.core.PageAsync
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsync
import java.util.Objects

/** @see EvidenceServiceAsync.list */
class EvidenceListPageAsync
private constructor(
    private val service: EvidenceServiceAsync,
    private val params: EvidenceListParams,
    private val response: EvidenceListPageResponse,
) : PageAsync<DisputeEvidence> {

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

    override suspend fun nextPage(): EvidenceListPageAsync = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<DisputeEvidence> = AutoPagerAsync.from(this)

    /** The parameters that were used to request this page. */
    fun params(): EvidenceListParams = params

    /** The response that this page was parsed from. */
    fun response(): EvidenceListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EvidenceListPageAsync].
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

    /** A builder for [EvidenceListPageAsync]. */
    class Builder internal constructor() {

        private var service: EvidenceServiceAsync? = null
        private var params: EvidenceListParams? = null
        private var response: EvidenceListPageResponse? = null

        internal fun from(evidenceListPageAsync: EvidenceListPageAsync) = apply {
            service = evidenceListPageAsync.service
            params = evidenceListPageAsync.params
            response = evidenceListPageAsync.response
        }

        fun service(service: EvidenceServiceAsync) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: EvidenceListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EvidenceListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EvidenceListPageAsync].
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
        fun build(): EvidenceListPageAsync =
            EvidenceListPageAsync(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EvidenceListPageAsync &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "EvidenceListPageAsync{service=$service, params=$params, response=$response}"
}
