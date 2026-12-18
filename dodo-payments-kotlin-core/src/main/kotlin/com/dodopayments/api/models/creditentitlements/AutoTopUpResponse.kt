// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.creditentitlements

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
import java.util.Collections
import java.util.Objects

/** The auto top-up settings of one credit entitlement in a response. */
class AutoTopUpResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val enabled: JsonField<Boolean>,
    private val credits: JsonField<String>,
    private val maxRefillsPerPeriod: JsonField<Int>,
    private val threshold: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("credits") @ExcludeMissing credits: JsonField<String> = JsonMissing.of(),
        @JsonProperty("max_refills_per_period")
        @ExcludeMissing
        maxRefillsPerPeriod: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("threshold") @ExcludeMissing threshold: JsonField<String> = JsonMissing.of(),
    ) : this(enabled, credits, maxRefillsPerPeriod, threshold, mutableMapOf())

    /**
     * Whether a debit below the threshold starts a refill.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabled(): Boolean = enabled.getRequired("enabled")

    /**
     * The credits of one refill. Null uses the credits of one billing period.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun credits(): String? = credits.getNullable("credits")

    /**
     * The maximum number of refills in one billing period of the subscription.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxRefillsPerPeriod(): Int? = maxRefillsPerPeriod.getNullable("max_refills_per_period")

    /**
     * A refill starts when a debit takes the balance below this value.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threshold(): String? = threshold.getNullable("threshold")

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

    /**
     * Returns the raw JSON value of [credits].
     *
     * Unlike [credits], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("credits") @ExcludeMissing fun _credits(): JsonField<String> = credits

    /**
     * Returns the raw JSON value of [maxRefillsPerPeriod].
     *
     * Unlike [maxRefillsPerPeriod], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("max_refills_per_period")
    @ExcludeMissing
    fun _maxRefillsPerPeriod(): JsonField<Int> = maxRefillsPerPeriod

    /**
     * Returns the raw JSON value of [threshold].
     *
     * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("threshold") @ExcludeMissing fun _threshold(): JsonField<String> = threshold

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
         * Returns a mutable builder for constructing an instance of [AutoTopUpResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .enabled()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [AutoTopUpResponse]. */
    class Builder internal constructor() {

        private var enabled: JsonField<Boolean>? = null
        private var credits: JsonField<String> = JsonMissing.of()
        private var maxRefillsPerPeriod: JsonField<Int> = JsonMissing.of()
        private var threshold: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(autoTopUpResponse: AutoTopUpResponse) = apply {
            enabled = autoTopUpResponse.enabled
            credits = autoTopUpResponse.credits
            maxRefillsPerPeriod = autoTopUpResponse.maxRefillsPerPeriod
            threshold = autoTopUpResponse.threshold
            additionalProperties = autoTopUpResponse.additionalProperties.toMutableMap()
        }

        /** Whether a debit below the threshold starts a refill. */
        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

        /** The credits of one refill. Null uses the credits of one billing period. */
        fun credits(credits: String?) = credits(JsonField.ofNullable(credits))

        /**
         * Sets [Builder.credits] to an arbitrary JSON value.
         *
         * You should usually call [Builder.credits] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun credits(credits: JsonField<String>) = apply { this.credits = credits }

        /** The maximum number of refills in one billing period of the subscription. */
        fun maxRefillsPerPeriod(maxRefillsPerPeriod: Int?) =
            maxRefillsPerPeriod(JsonField.ofNullable(maxRefillsPerPeriod))

        /**
         * Alias for [Builder.maxRefillsPerPeriod].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxRefillsPerPeriod(maxRefillsPerPeriod: Int) =
            maxRefillsPerPeriod(maxRefillsPerPeriod as Int?)

        /**
         * Sets [Builder.maxRefillsPerPeriod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxRefillsPerPeriod] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxRefillsPerPeriod(maxRefillsPerPeriod: JsonField<Int>) = apply {
            this.maxRefillsPerPeriod = maxRefillsPerPeriod
        }

        /** A refill starts when a debit takes the balance below this value. */
        fun threshold(threshold: String?) = threshold(JsonField.ofNullable(threshold))

        /**
         * Sets [Builder.threshold] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threshold] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun threshold(threshold: JsonField<String>) = apply { this.threshold = threshold }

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
         * Returns an immutable instance of [AutoTopUpResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .enabled()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AutoTopUpResponse =
            AutoTopUpResponse(
                checkRequired("enabled", enabled),
                credits,
                maxRefillsPerPeriod,
                threshold,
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
    fun validate(): AutoTopUpResponse = apply {
        if (validated) {
            return@apply
        }

        enabled()
        credits()
        maxRefillsPerPeriod()
        threshold()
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
        (if (enabled.asKnown() == null) 0 else 1) +
            (if (credits.asKnown() == null) 0 else 1) +
            (if (maxRefillsPerPeriod.asKnown() == null) 0 else 1) +
            (if (threshold.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AutoTopUpResponse &&
            enabled == other.enabled &&
            credits == other.credits &&
            maxRefillsPerPeriod == other.maxRefillsPerPeriod &&
            threshold == other.threshold &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(enabled, credits, maxRefillsPerPeriod, threshold, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AutoTopUpResponse{enabled=$enabled, credits=$credits, maxRefillsPerPeriod=$maxRefillsPerPeriod, threshold=$threshold, additionalProperties=$additionalProperties}"
}
