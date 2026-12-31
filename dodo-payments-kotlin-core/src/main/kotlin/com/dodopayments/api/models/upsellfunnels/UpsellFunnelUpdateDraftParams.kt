// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import java.util.Objects

/**
 * Replaces the draft of the funnel. The live version does not change until the next publish. The
 * response has new offer IDs, which the next request can use as offer keys.
 */
class UpsellFunnelUpdateDraftParams
private constructor(
    private val id: String?,
    private val upsellFunnelDraft: UpsellFunnelDraft,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): String? = id

    /** The full draft of a funnel. It replaces the stored draft. */
    fun upsellFunnelDraft(): UpsellFunnelDraft = upsellFunnelDraft

    fun _additionalBodyProperties(): Map<String, JsonValue> =
        upsellFunnelDraft._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [UpsellFunnelUpdateDraftParams].
         *
         * The following fields are required:
         * ```kotlin
         * .upsellFunnelDraft()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellFunnelUpdateDraftParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var upsellFunnelDraft: UpsellFunnelDraft? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(upsellFunnelUpdateDraftParams: UpsellFunnelUpdateDraftParams) = apply {
            id = upsellFunnelUpdateDraftParams.id
            upsellFunnelDraft = upsellFunnelUpdateDraftParams.upsellFunnelDraft
            additionalHeaders = upsellFunnelUpdateDraftParams.additionalHeaders.toBuilder()
            additionalQueryParams = upsellFunnelUpdateDraftParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** The full draft of a funnel. It replaces the stored draft. */
        fun upsellFunnelDraft(upsellFunnelDraft: UpsellFunnelDraft) = apply {
            this.upsellFunnelDraft = upsellFunnelDraft
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [UpsellFunnelUpdateDraftParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .upsellFunnelDraft()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellFunnelUpdateDraftParams =
            UpsellFunnelUpdateDraftParams(
                id,
                checkRequired("upsellFunnelDraft", upsellFunnelDraft),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): UpsellFunnelDraft = upsellFunnelDraft

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelUpdateDraftParams &&
            id == other.id &&
            upsellFunnelDraft == other.upsellFunnelDraft &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(id, upsellFunnelDraft, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "UpsellFunnelUpdateDraftParams{id=$id, upsellFunnelDraft=$upsellFunnelDraft, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
