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

class UpsellLiveProduct
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val funnelId: JsonField<String>,
    private val funnelName: JsonField<String>,
    private val productId: JsonField<String>,
    private val collectionId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("funnel_id") @ExcludeMissing funnelId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("funnel_name")
        @ExcludeMissing
        funnelName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("product_id") @ExcludeMissing productId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("collection_id")
        @ExcludeMissing
        collectionId: JsonField<String> = JsonMissing.of(),
    ) : this(funnelId, funnelName, productId, collectionId, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun funnelId(): String = funnelId.getRequired("funnel_id")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun funnelName(): String = funnelName.getRequired("funnel_name")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun productId(): String = productId.getRequired("product_id")

    /**
     * The trigger collection, when the funnel holds the product through a collection.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun collectionId(): String? = collectionId.getNullable("collection_id")

    /**
     * Returns the raw JSON value of [funnelId].
     *
     * Unlike [funnelId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("funnel_id") @ExcludeMissing fun _funnelId(): JsonField<String> = funnelId

    /**
     * Returns the raw JSON value of [funnelName].
     *
     * Unlike [funnelName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("funnel_name") @ExcludeMissing fun _funnelName(): JsonField<String> = funnelName

    /**
     * Returns the raw JSON value of [productId].
     *
     * Unlike [productId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_id") @ExcludeMissing fun _productId(): JsonField<String> = productId

    /**
     * Returns the raw JSON value of [collectionId].
     *
     * Unlike [collectionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("collection_id")
    @ExcludeMissing
    fun _collectionId(): JsonField<String> = collectionId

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
         * Returns a mutable builder for constructing an instance of [UpsellLiveProduct].
         *
         * The following fields are required:
         * ```kotlin
         * .funnelId()
         * .funnelName()
         * .productId()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellLiveProduct]. */
    class Builder internal constructor() {

        private var funnelId: JsonField<String>? = null
        private var funnelName: JsonField<String>? = null
        private var productId: JsonField<String>? = null
        private var collectionId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellLiveProduct: UpsellLiveProduct) = apply {
            funnelId = upsellLiveProduct.funnelId
            funnelName = upsellLiveProduct.funnelName
            productId = upsellLiveProduct.productId
            collectionId = upsellLiveProduct.collectionId
            additionalProperties = upsellLiveProduct.additionalProperties.toMutableMap()
        }

        fun funnelId(funnelId: String) = funnelId(JsonField.of(funnelId))

        /**
         * Sets [Builder.funnelId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.funnelId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun funnelId(funnelId: JsonField<String>) = apply { this.funnelId = funnelId }

        fun funnelName(funnelName: String) = funnelName(JsonField.of(funnelName))

        /**
         * Sets [Builder.funnelName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.funnelName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun funnelName(funnelName: JsonField<String>) = apply { this.funnelName = funnelName }

        fun productId(productId: String) = productId(JsonField.of(productId))

        /**
         * Sets [Builder.productId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productId(productId: JsonField<String>) = apply { this.productId = productId }

        /** The trigger collection, when the funnel holds the product through a collection. */
        fun collectionId(collectionId: String?) = collectionId(JsonField.ofNullable(collectionId))

        /**
         * Sets [Builder.collectionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.collectionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun collectionId(collectionId: JsonField<String>) = apply {
            this.collectionId = collectionId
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
         * Returns an immutable instance of [UpsellLiveProduct].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .funnelId()
         * .funnelName()
         * .productId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellLiveProduct =
            UpsellLiveProduct(
                checkRequired("funnelId", funnelId),
                checkRequired("funnelName", funnelName),
                checkRequired("productId", productId),
                collectionId,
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
    fun validate(): UpsellLiveProduct = apply {
        if (validated) {
            return@apply
        }

        funnelId()
        funnelName()
        productId()
        collectionId()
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
        (if (funnelId.asKnown() == null) 0 else 1) +
            (if (funnelName.asKnown() == null) 0 else 1) +
            (if (productId.asKnown() == null) 0 else 1) +
            (if (collectionId.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellLiveProduct &&
            funnelId == other.funnelId &&
            funnelName == other.funnelName &&
            productId == other.productId &&
            collectionId == other.collectionId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(funnelId, funnelName, productId, collectionId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellLiveProduct{funnelId=$funnelId, funnelName=$funnelName, productId=$productId, collectionId=$collectionId, additionalProperties=$additionalProperties}"
}
