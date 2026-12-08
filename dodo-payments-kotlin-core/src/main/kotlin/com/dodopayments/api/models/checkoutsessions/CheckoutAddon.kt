// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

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

/** One add-on of a checkout session line. */
class CheckoutAddon
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val addonId: JsonField<String>,
    private val quantity: JsonField<Int>,
    private val maxQuantity: JsonField<Int>,
    private val minQuantity: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("addon_id") @ExcludeMissing addonId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("quantity") @ExcludeMissing quantity: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("max_quantity")
        @ExcludeMissing
        maxQuantity: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("min_quantity") @ExcludeMissing minQuantity: JsonField<Int> = JsonMissing.of(),
    ) : this(addonId, quantity, maxQuantity, minQuantity, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun addonId(): String = addonId.getRequired("addon_id")

    /**
     * Number of units of this addon.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun quantity(): Int = quantity.getRequired("quantity")

    /**
     * The maximum quantity of this add-on for this session, for one unit of the product. It
     * replaces the add-on maximum. Omit it to keep the add-on maximum.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxQuantity(): Int? = maxQuantity.getNullable("max_quantity")

    /**
     * The minimum quantity of this add-on for this session, for one unit of the product. It
     * replaces the add-on minimum. Omit it to keep the add-on minimum.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun minQuantity(): Int? = minQuantity.getNullable("min_quantity")

    /**
     * Returns the raw JSON value of [addonId].
     *
     * Unlike [addonId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("addon_id") @ExcludeMissing fun _addonId(): JsonField<String> = addonId

    /**
     * Returns the raw JSON value of [quantity].
     *
     * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("quantity") @ExcludeMissing fun _quantity(): JsonField<Int> = quantity

    /**
     * Returns the raw JSON value of [maxQuantity].
     *
     * Unlike [maxQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_quantity") @ExcludeMissing fun _maxQuantity(): JsonField<Int> = maxQuantity

    /**
     * Returns the raw JSON value of [minQuantity].
     *
     * Unlike [minQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("min_quantity") @ExcludeMissing fun _minQuantity(): JsonField<Int> = minQuantity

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
         * Returns a mutable builder for constructing an instance of [CheckoutAddon].
         *
         * The following fields are required:
         * ```kotlin
         * .addonId()
         * .quantity()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [CheckoutAddon]. */
    class Builder internal constructor() {

        private var addonId: JsonField<String>? = null
        private var quantity: JsonField<Int>? = null
        private var maxQuantity: JsonField<Int> = JsonMissing.of()
        private var minQuantity: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(checkoutAddon: CheckoutAddon) = apply {
            addonId = checkoutAddon.addonId
            quantity = checkoutAddon.quantity
            maxQuantity = checkoutAddon.maxQuantity
            minQuantity = checkoutAddon.minQuantity
            additionalProperties = checkoutAddon.additionalProperties.toMutableMap()
        }

        fun addonId(addonId: String) = addonId(JsonField.of(addonId))

        /**
         * Sets [Builder.addonId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addonId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun addonId(addonId: JsonField<String>) = apply { this.addonId = addonId }

        /** Number of units of this addon. */
        fun quantity(quantity: Int) = quantity(JsonField.of(quantity))

        /**
         * Sets [Builder.quantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.quantity] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun quantity(quantity: JsonField<Int>) = apply { this.quantity = quantity }

        /**
         * The maximum quantity of this add-on for this session, for one unit of the product. It
         * replaces the add-on maximum. Omit it to keep the add-on maximum.
         */
        fun maxQuantity(maxQuantity: Int?) = maxQuantity(JsonField.ofNullable(maxQuantity))

        /**
         * Alias for [Builder.maxQuantity].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxQuantity(maxQuantity: Int) = maxQuantity(maxQuantity as Int?)

        /**
         * Sets [Builder.maxQuantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxQuantity] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxQuantity(maxQuantity: JsonField<Int>) = apply { this.maxQuantity = maxQuantity }

        /**
         * The minimum quantity of this add-on for this session, for one unit of the product. It
         * replaces the add-on minimum. Omit it to keep the add-on minimum.
         */
        fun minQuantity(minQuantity: Int?) = minQuantity(JsonField.ofNullable(minQuantity))

        /**
         * Alias for [Builder.minQuantity].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun minQuantity(minQuantity: Int) = minQuantity(minQuantity as Int?)

        /**
         * Sets [Builder.minQuantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minQuantity] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun minQuantity(minQuantity: JsonField<Int>) = apply { this.minQuantity = minQuantity }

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
         * Returns an immutable instance of [CheckoutAddon].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .addonId()
         * .quantity()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CheckoutAddon =
            CheckoutAddon(
                checkRequired("addonId", addonId),
                checkRequired("quantity", quantity),
                maxQuantity,
                minQuantity,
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
    fun validate(): CheckoutAddon = apply {
        if (validated) {
            return@apply
        }

        addonId()
        quantity()
        maxQuantity()
        minQuantity()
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
        (if (addonId.asKnown() == null) 0 else 1) +
            (if (quantity.asKnown() == null) 0 else 1) +
            (if (maxQuantity.asKnown() == null) 0 else 1) +
            (if (minQuantity.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CheckoutAddon &&
            addonId == other.addonId &&
            quantity == other.quantity &&
            maxQuantity == other.maxQuantity &&
            minQuantity == other.minQuantity &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(addonId, quantity, maxQuantity, minQuantity, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CheckoutAddon{addonId=$addonId, quantity=$quantity, maxQuantity=$maxQuantity, minQuantity=$minQuantity, additionalProperties=$additionalProperties}"
}
