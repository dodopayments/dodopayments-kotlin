// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.brands.policies

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

/**
 * Add a version of the policy links of a brand. The checkout shows these links when the session has
 * `require_terms_acceptance`. A request equal to the current links adds no version.
 */
class PolicyUpdateParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): String? = id

    /**
     * URL of the Terms of Service page. Only http and https URLs are valid.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun termsOfService(): String = body.termsOfService()

    /**
     * URL of the Privacy Policy page. Only http and https URLs are valid. An empty value is no
     * link.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun privacyPolicy(): String? = body.privacyPolicy()

    /**
     * URL of the Refund Policy page. Only http and https URLs are valid. An empty value is no link.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun refundPolicy(): String? = body.refundPolicy()

    /**
     * Returns the raw JSON value of [termsOfService].
     *
     * Unlike [termsOfService], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _termsOfService(): JsonField<String> = body._termsOfService()

    /**
     * Returns the raw JSON value of [privacyPolicy].
     *
     * Unlike [privacyPolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _privacyPolicy(): JsonField<String> = body._privacyPolicy()

    /**
     * Returns the raw JSON value of [refundPolicy].
     *
     * Unlike [refundPolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _refundPolicy(): JsonField<String> = body._refundPolicy()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [PolicyUpdateParams].
         *
         * The following fields are required:
         * ```kotlin
         * .termsOfService()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [PolicyUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(policyUpdateParams: PolicyUpdateParams) = apply {
            id = policyUpdateParams.id
            body = policyUpdateParams.body.toBuilder()
            additionalHeaders = policyUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = policyUpdateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [termsOfService]
         * - [privacyPolicy]
         * - [refundPolicy]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** URL of the Terms of Service page. Only http and https URLs are valid. */
        fun termsOfService(termsOfService: String) = apply { body.termsOfService(termsOfService) }

        /**
         * Sets [Builder.termsOfService] to an arbitrary JSON value.
         *
         * You should usually call [Builder.termsOfService] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun termsOfService(termsOfService: JsonField<String>) = apply {
            body.termsOfService(termsOfService)
        }

        /**
         * URL of the Privacy Policy page. Only http and https URLs are valid. An empty value is no
         * link.
         */
        fun privacyPolicy(privacyPolicy: String?) = apply { body.privacyPolicy(privacyPolicy) }

        /**
         * Sets [Builder.privacyPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.privacyPolicy] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun privacyPolicy(privacyPolicy: JsonField<String>) = apply {
            body.privacyPolicy(privacyPolicy)
        }

        /**
         * URL of the Refund Policy page. Only http and https URLs are valid. An empty value is no
         * link.
         */
        fun refundPolicy(refundPolicy: String?) = apply { body.refundPolicy(refundPolicy) }

        /**
         * Sets [Builder.refundPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.refundPolicy] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun refundPolicy(refundPolicy: JsonField<String>) = apply {
            body.refundPolicy(refundPolicy)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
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
         * Returns an immutable instance of [PolicyUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .termsOfService()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PolicyUpdateParams =
            PolicyUpdateParams(
                id,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** The policy links of a brand. Only `terms_of_service` is necessary. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val termsOfService: JsonField<String>,
        private val privacyPolicy: JsonField<String>,
        private val refundPolicy: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("terms_of_service")
            @ExcludeMissing
            termsOfService: JsonField<String> = JsonMissing.of(),
            @JsonProperty("privacy_policy")
            @ExcludeMissing
            privacyPolicy: JsonField<String> = JsonMissing.of(),
            @JsonProperty("refund_policy")
            @ExcludeMissing
            refundPolicy: JsonField<String> = JsonMissing.of(),
        ) : this(termsOfService, privacyPolicy, refundPolicy, mutableMapOf())

        /**
         * URL of the Terms of Service page. Only http and https URLs are valid.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun termsOfService(): String = termsOfService.getRequired("terms_of_service")

        /**
         * URL of the Privacy Policy page. Only http and https URLs are valid. An empty value is no
         * link.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun privacyPolicy(): String? = privacyPolicy.getNullable("privacy_policy")

        /**
         * URL of the Refund Policy page. Only http and https URLs are valid. An empty value is no
         * link.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun refundPolicy(): String? = refundPolicy.getNullable("refund_policy")

        /**
         * Returns the raw JSON value of [termsOfService].
         *
         * Unlike [termsOfService], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("terms_of_service")
        @ExcludeMissing
        fun _termsOfService(): JsonField<String> = termsOfService

        /**
         * Returns the raw JSON value of [privacyPolicy].
         *
         * Unlike [privacyPolicy], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("privacy_policy")
        @ExcludeMissing
        fun _privacyPolicy(): JsonField<String> = privacyPolicy

        /**
         * Returns the raw JSON value of [refundPolicy].
         *
         * Unlike [refundPolicy], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("refund_policy")
        @ExcludeMissing
        fun _refundPolicy(): JsonField<String> = refundPolicy

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```kotlin
             * .termsOfService()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var termsOfService: JsonField<String>? = null
            private var privacyPolicy: JsonField<String> = JsonMissing.of()
            private var refundPolicy: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                termsOfService = body.termsOfService
                privacyPolicy = body.privacyPolicy
                refundPolicy = body.refundPolicy
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** URL of the Terms of Service page. Only http and https URLs are valid. */
            fun termsOfService(termsOfService: String) =
                termsOfService(JsonField.of(termsOfService))

            /**
             * Sets [Builder.termsOfService] to an arbitrary JSON value.
             *
             * You should usually call [Builder.termsOfService] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun termsOfService(termsOfService: JsonField<String>) = apply {
                this.termsOfService = termsOfService
            }

            /**
             * URL of the Privacy Policy page. Only http and https URLs are valid. An empty value is
             * no link.
             */
            fun privacyPolicy(privacyPolicy: String?) =
                privacyPolicy(JsonField.ofNullable(privacyPolicy))

            /**
             * Sets [Builder.privacyPolicy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privacyPolicy] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun privacyPolicy(privacyPolicy: JsonField<String>) = apply {
                this.privacyPolicy = privacyPolicy
            }

            /**
             * URL of the Refund Policy page. Only http and https URLs are valid. An empty value is
             * no link.
             */
            fun refundPolicy(refundPolicy: String?) =
                refundPolicy(JsonField.ofNullable(refundPolicy))

            /**
             * Sets [Builder.refundPolicy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.refundPolicy] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun refundPolicy(refundPolicy: JsonField<String>) = apply {
                this.refundPolicy = refundPolicy
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .termsOfService()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("termsOfService", termsOfService),
                    privacyPolicy,
                    refundPolicy,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            termsOfService()
            privacyPolicy()
            refundPolicy()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (termsOfService.asKnown() == null) 0 else 1) +
                (if (privacyPolicy.asKnown() == null) 0 else 1) +
                (if (refundPolicy.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                termsOfService == other.termsOfService &&
                privacyPolicy == other.privacyPolicy &&
                refundPolicy == other.refundPolicy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(termsOfService, privacyPolicy, refundPolicy, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{termsOfService=$termsOfService, privacyPolicy=$privacyPolicy, refundPolicy=$refundPolicy, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PolicyUpdateParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "PolicyUpdateParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
