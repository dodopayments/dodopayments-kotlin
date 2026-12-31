// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

/** The facts that a product picker shows. Publish makes the decision. */
class UpsellProductOptions
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val liveCollections: JsonField<List<UpsellLiveCollection>>,
    private val liveProducts: JsonField<List<UpsellLiveProduct>>,
    private val upgradeProducts: JsonField<List<UpsellUpgradeProduct>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("live_collections")
        @ExcludeMissing
        liveCollections: JsonField<List<UpsellLiveCollection>> = JsonMissing.of(),
        @JsonProperty("live_products")
        @ExcludeMissing
        liveProducts: JsonField<List<UpsellLiveProduct>> = JsonMissing.of(),
        @JsonProperty("upgrade_products")
        @ExcludeMissing
        upgradeProducts: JsonField<List<UpsellUpgradeProduct>> = JsonMissing.of(),
    ) : this(liveCollections, liveProducts, upgradeProducts, mutableMapOf())

    /**
     * Each active collection that is a live trigger, or that has a product with a live trigger. A
     * collection has one row for each funnel.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun liveCollections(): List<UpsellLiveCollection> =
        liveCollections.getRequired("live_collections")

    /**
     * Each product that a live funnel holds.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun liveProducts(): List<UpsellLiveProduct> = liveProducts.getRequired("live_products")

    /**
     * The products that can be an upgrade of `upgrade_from`. Empty without `upgrade_from`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun upgradeProducts(): List<UpsellUpgradeProduct> =
        upgradeProducts.getRequired("upgrade_products")

    /**
     * Returns the raw JSON value of [liveCollections].
     *
     * Unlike [liveCollections], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("live_collections")
    @ExcludeMissing
    fun _liveCollections(): JsonField<List<UpsellLiveCollection>> = liveCollections

    /**
     * Returns the raw JSON value of [liveProducts].
     *
     * Unlike [liveProducts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("live_products")
    @ExcludeMissing
    fun _liveProducts(): JsonField<List<UpsellLiveProduct>> = liveProducts

    /**
     * Returns the raw JSON value of [upgradeProducts].
     *
     * Unlike [upgradeProducts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("upgrade_products")
    @ExcludeMissing
    fun _upgradeProducts(): JsonField<List<UpsellUpgradeProduct>> = upgradeProducts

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
         * Returns a mutable builder for constructing an instance of [UpsellProductOptions].
         *
         * The following fields are required:
         * ```kotlin
         * .liveCollections()
         * .liveProducts()
         * .upgradeProducts()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellProductOptions]. */
    class Builder internal constructor() {

        private var liveCollections: JsonField<MutableList<UpsellLiveCollection>>? = null
        private var liveProducts: JsonField<MutableList<UpsellLiveProduct>>? = null
        private var upgradeProducts: JsonField<MutableList<UpsellUpgradeProduct>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellProductOptions: UpsellProductOptions) = apply {
            liveCollections = upsellProductOptions.liveCollections.map { it.toMutableList() }
            liveProducts = upsellProductOptions.liveProducts.map { it.toMutableList() }
            upgradeProducts = upsellProductOptions.upgradeProducts.map { it.toMutableList() }
            additionalProperties = upsellProductOptions.additionalProperties.toMutableMap()
        }

        /**
         * Each active collection that is a live trigger, or that has a product with a live trigger.
         * A collection has one row for each funnel.
         */
        fun liveCollections(liveCollections: List<UpsellLiveCollection>) =
            liveCollections(JsonField.of(liveCollections))

        /**
         * Sets [Builder.liveCollections] to an arbitrary JSON value.
         *
         * You should usually call [Builder.liveCollections] with a well-typed
         * `List<UpsellLiveCollection>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun liveCollections(liveCollections: JsonField<List<UpsellLiveCollection>>) = apply {
            this.liveCollections = liveCollections.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellLiveCollection] to [liveCollections].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLiveCollection(liveCollection: UpsellLiveCollection) = apply {
            liveCollections =
                (liveCollections ?: JsonField.of(mutableListOf())).also {
                    checkKnown("liveCollections", it).add(liveCollection)
                }
        }

        /** Each product that a live funnel holds. */
        fun liveProducts(liveProducts: List<UpsellLiveProduct>) =
            liveProducts(JsonField.of(liveProducts))

        /**
         * Sets [Builder.liveProducts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.liveProducts] with a well-typed
         * `List<UpsellLiveProduct>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun liveProducts(liveProducts: JsonField<List<UpsellLiveProduct>>) = apply {
            this.liveProducts = liveProducts.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellLiveProduct] to [liveProducts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLiveProduct(liveProduct: UpsellLiveProduct) = apply {
            liveProducts =
                (liveProducts ?: JsonField.of(mutableListOf())).also {
                    checkKnown("liveProducts", it).add(liveProduct)
                }
        }

        /** The products that can be an upgrade of `upgrade_from`. Empty without `upgrade_from`. */
        fun upgradeProducts(upgradeProducts: List<UpsellUpgradeProduct>) =
            upgradeProducts(JsonField.of(upgradeProducts))

        /**
         * Sets [Builder.upgradeProducts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.upgradeProducts] with a well-typed
         * `List<UpsellUpgradeProduct>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun upgradeProducts(upgradeProducts: JsonField<List<UpsellUpgradeProduct>>) = apply {
            this.upgradeProducts = upgradeProducts.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellUpgradeProduct] to [upgradeProducts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUpgradeProduct(upgradeProduct: UpsellUpgradeProduct) = apply {
            upgradeProducts =
                (upgradeProducts ?: JsonField.of(mutableListOf())).also {
                    checkKnown("upgradeProducts", it).add(upgradeProduct)
                }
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
         * Returns an immutable instance of [UpsellProductOptions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .liveCollections()
         * .liveProducts()
         * .upgradeProducts()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellProductOptions =
            UpsellProductOptions(
                checkRequired("liveCollections", liveCollections).map { it.toImmutable() },
                checkRequired("liveProducts", liveProducts).map { it.toImmutable() },
                checkRequired("upgradeProducts", upgradeProducts).map { it.toImmutable() },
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
    fun validate(): UpsellProductOptions = apply {
        if (validated) {
            return@apply
        }

        liveCollections().forEach { it.validate() }
        liveProducts().forEach { it.validate() }
        upgradeProducts().forEach { it.validate() }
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
        (liveCollections.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (liveProducts.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (upgradeProducts.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellProductOptions &&
            liveCollections == other.liveCollections &&
            liveProducts == other.liveProducts &&
            upgradeProducts == other.upgradeProducts &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(liveCollections, liveProducts, upgradeProducts, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellProductOptions{liveCollections=$liveCollections, liveProducts=$liveProducts, upgradeProducts=$upgradeProducts, additionalProperties=$additionalProperties}"
}
