// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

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

/** One tier of a Volume or Graduated add-on. */
class AddonPriceTier
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val min: JsonField<Int>,
    private val unitPrice: JsonField<Int>,
    private val max: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("min") @ExcludeMissing min: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("unit_price") @ExcludeMissing unitPrice: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("max") @ExcludeMissing max: JsonField<Int> = JsonMissing.of(),
    ) : this(min, unitPrice, max, mutableMapOf())

    /**
     * The first quantity of the tier. The first tier starts at 1.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun min(): Int = min.getRequired("min")

    /**
     * The price of one unit in this tier, in the lowest unit of the add-on currency. It must be 0
     * or more.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun unitPrice(): Int = unitPrice.getRequired("unit_price")

    /**
     * The last quantity of the tier. Only the last tier has null, and it must have null.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun max(): Int? = max.getNullable("max")

    /**
     * Returns the raw JSON value of [min].
     *
     * Unlike [min], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("min") @ExcludeMissing fun _min(): JsonField<Int> = min

    /**
     * Returns the raw JSON value of [unitPrice].
     *
     * Unlike [unitPrice], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("unit_price") @ExcludeMissing fun _unitPrice(): JsonField<Int> = unitPrice

    /**
     * Returns the raw JSON value of [max].
     *
     * Unlike [max], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max") @ExcludeMissing fun _max(): JsonField<Int> = max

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
         * Returns a mutable builder for constructing an instance of [AddonPriceTier].
         *
         * The following fields are required:
         * ```kotlin
         * .min()
         * .unitPrice()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [AddonPriceTier]. */
    class Builder internal constructor() {

        private var min: JsonField<Int>? = null
        private var unitPrice: JsonField<Int>? = null
        private var max: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(addonPriceTier: AddonPriceTier) = apply {
            min = addonPriceTier.min
            unitPrice = addonPriceTier.unitPrice
            max = addonPriceTier.max
            additionalProperties = addonPriceTier.additionalProperties.toMutableMap()
        }

        /** The first quantity of the tier. The first tier starts at 1. */
        fun min(min: Int) = min(JsonField.of(min))

        /**
         * Sets [Builder.min] to an arbitrary JSON value.
         *
         * You should usually call [Builder.min] with a well-typed [Int] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun min(min: JsonField<Int>) = apply { this.min = min }

        /**
         * The price of one unit in this tier, in the lowest unit of the add-on currency. It must be
         * 0 or more.
         */
        fun unitPrice(unitPrice: Int) = unitPrice(JsonField.of(unitPrice))

        /**
         * Sets [Builder.unitPrice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unitPrice] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun unitPrice(unitPrice: JsonField<Int>) = apply { this.unitPrice = unitPrice }

        /** The last quantity of the tier. Only the last tier has null, and it must have null. */
        fun max(max: Int?) = max(JsonField.ofNullable(max))

        /**
         * Alias for [Builder.max].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun max(max: Int) = max(max as Int?)

        /**
         * Sets [Builder.max] to an arbitrary JSON value.
         *
         * You should usually call [Builder.max] with a well-typed [Int] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun max(max: JsonField<Int>) = apply { this.max = max }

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
         * Returns an immutable instance of [AddonPriceTier].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .min()
         * .unitPrice()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AddonPriceTier =
            AddonPriceTier(
                checkRequired("min", min),
                checkRequired("unitPrice", unitPrice),
                max,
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
    fun validate(): AddonPriceTier = apply {
        if (validated) {
            return@apply
        }

        min()
        unitPrice()
        max()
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
        (if (min.asKnown() == null) 0 else 1) +
            (if (unitPrice.asKnown() == null) 0 else 1) +
            (if (max.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AddonPriceTier &&
            min == other.min &&
            unitPrice == other.unitPrice &&
            max == other.max &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(min, unitPrice, max, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AddonPriceTier{min=$min, unitPrice=$unitPrice, max=$max, additionalProperties=$additionalProperties}"
}
