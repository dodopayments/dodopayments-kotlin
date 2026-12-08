// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.auditlogs

import com.dodopayments.api.core.AutoPagerAsync
import com.dodopayments.api.core.PageAsync
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.services.async.AuditLogServiceAsync
import java.util.Objects

/** @see AuditLogServiceAsync.list */
class AuditLogListPageAsync
private constructor(
    private val service: AuditLogServiceAsync,
    private val params: AuditLogListParams,
    private val response: AuditLogListPageResponse,
) : PageAsync<AuditEntry> {

    /**
     * Delegates to [AuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see AuditLogListPageResponse.items
     */
    override fun items(): List<AuditEntry> = response._items().getNullable("items") ?: emptyList()

    /**
     * Delegates to [AuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see AuditLogListPageResponse.nextCursor
     */
    fun nextCursor(): String? = response._nextCursor().getNullable("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor() != null

    fun nextPageParams(): AuditLogListParams {
        val nextCursor =
            nextCursor() ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override suspend fun nextPage(): AuditLogListPageAsync = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<AuditEntry> = AutoPagerAsync.from(this)

    /** The parameters that were used to request this page. */
    fun params(): AuditLogListParams = params

    /** The response that this page was parsed from. */
    fun response(): AuditLogListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AuditLogListPageAsync].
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

    /** A builder for [AuditLogListPageAsync]. */
    class Builder internal constructor() {

        private var service: AuditLogServiceAsync? = null
        private var params: AuditLogListParams? = null
        private var response: AuditLogListPageResponse? = null

        internal fun from(auditLogListPageAsync: AuditLogListPageAsync) = apply {
            service = auditLogListPageAsync.service
            params = auditLogListPageAsync.params
            response = auditLogListPageAsync.response
        }

        fun service(service: AuditLogServiceAsync) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: AuditLogListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: AuditLogListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [AuditLogListPageAsync].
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
        fun build(): AuditLogListPageAsync =
            AuditLogListPageAsync(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuditLogListPageAsync &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "AuditLogListPageAsync{service=$service, params=$params, response=$response}"
}
