// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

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

/** An add-on that the customer can add to the offer product. */
class UpsellOfferAddon
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val addonId: JsonField<String>,
    private val defaultQuantity: JsonField<Int>,
    private val maxQuantity: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("addon_id") @ExcludeMissing addonId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("default_quantity")
        @ExcludeMissing
        defaultQuantity: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("max_quantity") @ExcludeMissing maxQuantity: JsonField<Int> = JsonMissing.of(),
    ) : this(addonId, defaultQuantity, maxQuantity, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun addonId(): String = addonId.getRequired("addon_id")

    /**
     * The quantity that the offer shows first.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun defaultQuantity(): Int = defaultQuantity.getRequired("default_quantity")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxQuantity(): Int = maxQuantity.getRequired("max_quantity")

    /**
     * Returns the raw JSON value of [addonId].
     *
     * Unlike [addonId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("addon_id") @ExcludeMissing fun _addonId(): JsonField<String> = addonId

    /**
     * Returns the raw JSON value of [defaultQuantity].
     *
     * Unlike [defaultQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("default_quantity")
    @ExcludeMissing
    fun _defaultQuantity(): JsonField<Int> = defaultQuantity

    /**
     * Returns the raw JSON value of [maxQuantity].
     *
     * Unlike [maxQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_quantity") @ExcludeMissing fun _maxQuantity(): JsonField<Int> = maxQuantity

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
         * Returns a mutable builder for constructing an instance of [UpsellOfferAddon].
         *
         * The following fields are required:
         * ```kotlin
         * .addonId()
         * .defaultQuantity()
         * .maxQuantity()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellOfferAddon]. */
    class Builder internal constructor() {

        private var addonId: JsonField<String>? = null
        private var defaultQuantity: JsonField<Int>? = null
        private var maxQuantity: JsonField<Int>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellOfferAddon: UpsellOfferAddon) = apply {
            addonId = upsellOfferAddon.addonId
            defaultQuantity = upsellOfferAddon.defaultQuantity
            maxQuantity = upsellOfferAddon.maxQuantity
            additionalProperties = upsellOfferAddon.additionalProperties.toMutableMap()
        }

        fun addonId(addonId: String) = addonId(JsonField.of(addonId))

        /**
         * Sets [Builder.addonId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addonId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun addonId(addonId: JsonField<String>) = apply { this.addonId = addonId }

        /** The quantity that the offer shows first. */
        fun defaultQuantity(defaultQuantity: Int) = defaultQuantity(JsonField.of(defaultQuantity))

        /**
         * Sets [Builder.defaultQuantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultQuantity] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun defaultQuantity(defaultQuantity: JsonField<Int>) = apply {
            this.defaultQuantity = defaultQuantity
        }

        fun maxQuantity(maxQuantity: Int) = maxQuantity(JsonField.of(maxQuantity))

        /**
         * Sets [Builder.maxQuantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxQuantity] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxQuantity(maxQuantity: JsonField<Int>) = apply { this.maxQuantity = maxQuantity }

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
         * Returns an immutable instance of [UpsellOfferAddon].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .addonId()
         * .defaultQuantity()
         * .maxQuantity()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellOfferAddon =
            UpsellOfferAddon(
                checkRequired("addonId", addonId),
                checkRequired("defaultQuantity", defaultQuantity),
                checkRequired("maxQuantity", maxQuantity),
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
    fun validate(): UpsellOfferAddon = apply {
        if (validated) {
            return@apply
        }

        addonId()
        defaultQuantity()
        maxQuantity()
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
            (if (defaultQuantity.asKnown() == null) 0 else 1) +
            (if (maxQuantity.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellOfferAddon &&
            addonId == other.addonId &&
            defaultQuantity == other.defaultQuantity &&
            maxQuantity == other.maxQuantity &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(addonId, defaultQuantity, maxQuantity, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellOfferAddon{addonId=$addonId, defaultQuantity=$defaultQuantity, maxQuantity=$maxQuantity, additionalProperties=$additionalProperties}"
}
