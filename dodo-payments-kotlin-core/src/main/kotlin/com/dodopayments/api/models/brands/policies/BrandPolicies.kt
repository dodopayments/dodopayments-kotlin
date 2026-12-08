// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.brands.policies

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

/** The current version of the policy links of a brand. */
class BrandPolicies
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val brandId: JsonField<String>,
    private val policies: JsonField<Policies>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("brand_id") @ExcludeMissing brandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("policies") @ExcludeMissing policies: JsonField<Policies> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(brandId, policies, updatedAt, mutableMapOf())

    /**
     * The brand of the links. The business id is the primary brand.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun brandId(): String = brandId.getRequired("brand_id")

    /**
     * The policy links of one version.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun policies(): Policies = policies.getRequired("policies")

    /**
     * The time when this version was added.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [brandId].
     *
     * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

    /**
     * Returns the raw JSON value of [policies].
     *
     * Unlike [policies], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("policies") @ExcludeMissing fun _policies(): JsonField<Policies> = policies

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [BrandPolicies].
         *
         * The following fields are required:
         * ```kotlin
         * .brandId()
         * .policies()
         * .updatedAt()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [BrandPolicies]. */
    class Builder internal constructor() {

        private var brandId: JsonField<String>? = null
        private var policies: JsonField<Policies>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(brandPolicies: BrandPolicies) = apply {
            brandId = brandPolicies.brandId
            policies = brandPolicies.policies
            updatedAt = brandPolicies.updatedAt
            additionalProperties = brandPolicies.additionalProperties.toMutableMap()
        }

        /** The brand of the links. The business id is the primary brand. */
        fun brandId(brandId: String) = brandId(JsonField.of(brandId))

        /**
         * Sets [Builder.brandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brandId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

        /** The policy links of one version. */
        fun policies(policies: Policies) = policies(JsonField.of(policies))

        /**
         * Sets [Builder.policies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.policies] with a well-typed [Policies] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun policies(policies: JsonField<Policies>) = apply { this.policies = policies }

        /** The time when this version was added. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [BrandPolicies].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .brandId()
         * .policies()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BrandPolicies =
            BrandPolicies(
                checkRequired("brandId", brandId),
                checkRequired("policies", policies),
                checkRequired("updatedAt", updatedAt),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): BrandPolicies = apply {
        if (validated) {
            return@apply
        }

        brandId()
        policies().validate()
        updatedAt()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    internal fun validity(): Int =
        (if (brandId.asKnown() == null) 0 else 1) +
            (policies.asKnown()?.validity() ?: 0) +
            (if (updatedAt.asKnown() == null) 0 else 1)

    /** The policy links of one version. */
    class Policies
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
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun termsOfService(): String = termsOfService.getRequired("terms_of_service")

        /**
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun privacyPolicy(): String? = privacyPolicy.getNullable("privacy_policy")

        /**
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
             * Returns a mutable builder for constructing an instance of [Policies].
             *
             * The following fields are required:
             * ```kotlin
             * .termsOfService()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Policies]. */
        class Builder internal constructor() {

            private var termsOfService: JsonField<String>? = null
            private var privacyPolicy: JsonField<String> = JsonMissing.of()
            private var refundPolicy: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(policies: Policies) = apply {
                termsOfService = policies.termsOfService
                privacyPolicy = policies.privacyPolicy
                refundPolicy = policies.refundPolicy
                additionalProperties = policies.additionalProperties.toMutableMap()
            }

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
             * Returns an immutable instance of [Policies].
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
            fun build(): Policies =
                Policies(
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
        fun validate(): Policies = apply {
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

            return other is Policies &&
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
            "Policies{termsOfService=$termsOfService, privacyPolicy=$privacyPolicy, refundPolicy=$refundPolicy, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BrandPolicies &&
            brandId == other.brandId &&
            policies == other.policies &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(brandId, policies, updatedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BrandPolicies{brandId=$brandId, policies=$policies, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
