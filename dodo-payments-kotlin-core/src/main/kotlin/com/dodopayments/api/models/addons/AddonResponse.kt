// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class AddonResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val businessId: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val currency: JsonField<Currency>,
    private val minQuantity: JsonField<Int>,
    private val name: JsonField<String>,
    private val price: JsonField<Int>,
    private val pricingModel: JsonField<AddonPricingModel>,
    private val taxCategory: JsonField<TaxCategory>,
    private val trialBilling: JsonField<AddonTrialBilling>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val image: JsonField<String>,
    private val maxQuantity: JsonField<Int>,
    private val priceTiers: JsonField<List<AddonPriceTier>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("business_id")
        @ExcludeMissing
        businessId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<Currency> = JsonMissing.of(),
        @JsonProperty("min_quantity")
        @ExcludeMissing
        minQuantity: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("price") @ExcludeMissing price: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("pricing_model")
        @ExcludeMissing
        pricingModel: JsonField<AddonPricingModel> = JsonMissing.of(),
        @JsonProperty("tax_category")
        @ExcludeMissing
        taxCategory: JsonField<TaxCategory> = JsonMissing.of(),
        @JsonProperty("trial_billing")
        @ExcludeMissing
        trialBilling: JsonField<AddonTrialBilling> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("image") @ExcludeMissing image: JsonField<String> = JsonMissing.of(),
        @JsonProperty("max_quantity")
        @ExcludeMissing
        maxQuantity: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("price_tiers")
        @ExcludeMissing
        priceTiers: JsonField<List<AddonPriceTier>> = JsonMissing.of(),
    ) : this(
        id,
        businessId,
        createdAt,
        currency,
        minQuantity,
        name,
        price,
        pricingModel,
        taxCategory,
        trialBilling,
        updatedAt,
        description,
        image,
        maxQuantity,
        priceTiers,
        mutableMapOf(),
    )

    /**
     * id of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Unique identifier for the business to which the addon belongs.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun businessId(): String = businessId.getRequired("business_id")

    /**
     * Created time
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Currency of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currency(): Currency = currency.getRequired("currency")

    /**
     * The minimum quantity of the addon for each unit of the product. A value of 1 or more makes
     * the addon required.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun minQuantity(): Int = minQuantity.getRequired("min_quantity")

    /**
     * Name of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * The unit price of a flat addon. For the volume and graduated pricing models, the first tier
     * price.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun price(): Int = price.getRequired("price")

    /**
     * The pricing model of the addon.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pricingModel(): AddonPricingModel = pricingModel.getRequired("pricing_model")

    /**
     * Tax category applied to this Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun taxCategory(): TaxCategory = taxCategory.getRequired("tax_category")

    /**
     * When the addon bills in a trial of its subscription.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun trialBilling(): AddonTrialBilling = trialBilling.getRequired("trial_billing")

    /**
     * Updated time
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Optional description of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): String? = description.getNullable("description")

    /**
     * Image of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun image(): String? = image.getNullable("image")

    /**
     * The maximum quantity of the addon for each unit of the product. Null means no limit.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxQuantity(): Int? = maxQuantity.getNullable("max_quantity")

    /**
     * The tiers of a volume or a graduated addon. Absent for a flat addon.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun priceTiers(): List<AddonPriceTier>? = priceTiers.getNullable("price_tiers")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [businessId].
     *
     * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("business_id") @ExcludeMissing fun _businessId(): JsonField<String> = businessId

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<Currency> = currency

    /**
     * Returns the raw JSON value of [minQuantity].
     *
     * Unlike [minQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("min_quantity") @ExcludeMissing fun _minQuantity(): JsonField<Int> = minQuantity

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [price].
     *
     * Unlike [price], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("price") @ExcludeMissing fun _price(): JsonField<Int> = price

    /**
     * Returns the raw JSON value of [pricingModel].
     *
     * Unlike [pricingModel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("pricing_model")
    @ExcludeMissing
    fun _pricingModel(): JsonField<AddonPricingModel> = pricingModel

    /**
     * Returns the raw JSON value of [taxCategory].
     *
     * Unlike [taxCategory], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tax_category")
    @ExcludeMissing
    fun _taxCategory(): JsonField<TaxCategory> = taxCategory

    /**
     * Returns the raw JSON value of [trialBilling].
     *
     * Unlike [trialBilling], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("trial_billing")
    @ExcludeMissing
    fun _trialBilling(): JsonField<AddonTrialBilling> = trialBilling

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<String> = image

    /**
     * Returns the raw JSON value of [maxQuantity].
     *
     * Unlike [maxQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_quantity") @ExcludeMissing fun _maxQuantity(): JsonField<Int> = maxQuantity

    /**
     * Returns the raw JSON value of [priceTiers].
     *
     * Unlike [priceTiers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("price_tiers")
    @ExcludeMissing
    fun _priceTiers(): JsonField<List<AddonPriceTier>> = priceTiers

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
         * Returns a mutable builder for constructing an instance of [AddonResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .businessId()
         * .createdAt()
         * .currency()
         * .minQuantity()
         * .name()
         * .price()
         * .pricingModel()
         * .taxCategory()
         * .trialBilling()
         * .updatedAt()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [AddonResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var businessId: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var currency: JsonField<Currency>? = null
        private var minQuantity: JsonField<Int>? = null
        private var name: JsonField<String>? = null
        private var price: JsonField<Int>? = null
        private var pricingModel: JsonField<AddonPricingModel>? = null
        private var taxCategory: JsonField<TaxCategory>? = null
        private var trialBilling: JsonField<AddonTrialBilling>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var description: JsonField<String> = JsonMissing.of()
        private var image: JsonField<String> = JsonMissing.of()
        private var maxQuantity: JsonField<Int> = JsonMissing.of()
        private var priceTiers: JsonField<MutableList<AddonPriceTier>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(addonResponse: AddonResponse) = apply {
            id = addonResponse.id
            businessId = addonResponse.businessId
            createdAt = addonResponse.createdAt
            currency = addonResponse.currency
            minQuantity = addonResponse.minQuantity
            name = addonResponse.name
            price = addonResponse.price
            pricingModel = addonResponse.pricingModel
            taxCategory = addonResponse.taxCategory
            trialBilling = addonResponse.trialBilling
            updatedAt = addonResponse.updatedAt
            description = addonResponse.description
            image = addonResponse.image
            maxQuantity = addonResponse.maxQuantity
            priceTiers = addonResponse.priceTiers.map { it.toMutableList() }
            additionalProperties = addonResponse.additionalProperties.toMutableMap()
        }

        /** id of the Addon */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Unique identifier for the business to which the addon belongs. */
        fun businessId(businessId: String) = businessId(JsonField.of(businessId))

        /**
         * Sets [Builder.businessId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.businessId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun businessId(businessId: JsonField<String>) = apply { this.businessId = businessId }

        /** Created time */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Currency of the Addon */
        fun currency(currency: Currency) = currency(JsonField.of(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [Currency] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

        /**
         * The minimum quantity of the addon for each unit of the product. A value of 1 or more
         * makes the addon required.
         */
        fun minQuantity(minQuantity: Int) = minQuantity(JsonField.of(minQuantity))

        /**
         * Sets [Builder.minQuantity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minQuantity] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun minQuantity(minQuantity: JsonField<Int>) = apply { this.minQuantity = minQuantity }

        /** Name of the Addon */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * The unit price of a flat addon. For the volume and graduated pricing models, the first
         * tier price.
         */
        fun price(price: Int) = price(JsonField.of(price))

        /**
         * Sets [Builder.price] to an arbitrary JSON value.
         *
         * You should usually call [Builder.price] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun price(price: JsonField<Int>) = apply { this.price = price }

        /** The pricing model of the addon. */
        fun pricingModel(pricingModel: AddonPricingModel) = pricingModel(JsonField.of(pricingModel))

        /**
         * Sets [Builder.pricingModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pricingModel] with a well-typed [AddonPricingModel]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun pricingModel(pricingModel: JsonField<AddonPricingModel>) = apply {
            this.pricingModel = pricingModel
        }

        /** Tax category applied to this Addon */
        fun taxCategory(taxCategory: TaxCategory) = taxCategory(JsonField.of(taxCategory))

        /**
         * Sets [Builder.taxCategory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxCategory] with a well-typed [TaxCategory] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun taxCategory(taxCategory: JsonField<TaxCategory>) = apply {
            this.taxCategory = taxCategory
        }

        /** When the addon bills in a trial of its subscription. */
        fun trialBilling(trialBilling: AddonTrialBilling) = trialBilling(JsonField.of(trialBilling))

        /**
         * Sets [Builder.trialBilling] to an arbitrary JSON value.
         *
         * You should usually call [Builder.trialBilling] with a well-typed [AddonTrialBilling]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun trialBilling(trialBilling: JsonField<AddonTrialBilling>) = apply {
            this.trialBilling = trialBilling
        }

        /** Updated time */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** Optional description of the Addon */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** Image of the Addon */
        fun image(image: String?) = image(JsonField.ofNullable(image))

        /**
         * Sets [Builder.image] to an arbitrary JSON value.
         *
         * You should usually call [Builder.image] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: JsonField<String>) = apply { this.image = image }

        /** The maximum quantity of the addon for each unit of the product. Null means no limit. */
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

        /** The tiers of a volume or a graduated addon. Absent for a flat addon. */
        fun priceTiers(priceTiers: List<AddonPriceTier>?) =
            priceTiers(JsonField.ofNullable(priceTiers))

        /**
         * Sets [Builder.priceTiers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.priceTiers] with a well-typed `List<AddonPriceTier>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun priceTiers(priceTiers: JsonField<List<AddonPriceTier>>) = apply {
            this.priceTiers = priceTiers.map { it.toMutableList() }
        }

        /**
         * Adds a single [AddonPriceTier] to [priceTiers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPriceTier(priceTier: AddonPriceTier) = apply {
            priceTiers =
                (priceTiers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("priceTiers", it).add(priceTier)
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
         * Returns an immutable instance of [AddonResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .businessId()
         * .createdAt()
         * .currency()
         * .minQuantity()
         * .name()
         * .price()
         * .pricingModel()
         * .taxCategory()
         * .trialBilling()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AddonResponse =
            AddonResponse(
                checkRequired("id", id),
                checkRequired("businessId", businessId),
                checkRequired("createdAt", createdAt),
                checkRequired("currency", currency),
                checkRequired("minQuantity", minQuantity),
                checkRequired("name", name),
                checkRequired("price", price),
                checkRequired("pricingModel", pricingModel),
                checkRequired("taxCategory", taxCategory),
                checkRequired("trialBilling", trialBilling),
                checkRequired("updatedAt", updatedAt),
                description,
                image,
                maxQuantity,
                (priceTiers ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): AddonResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        businessId()
        createdAt()
        currency().validate()
        minQuantity()
        name()
        price()
        pricingModel().validate()
        taxCategory().validate()
        trialBilling().validate()
        updatedAt()
        description()
        image()
        maxQuantity()
        priceTiers()?.forEach { it.validate() }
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
        (if (id.asKnown() == null) 0 else 1) +
            (if (businessId.asKnown() == null) 0 else 1) +
            (if (createdAt.asKnown() == null) 0 else 1) +
            (currency.asKnown()?.validity() ?: 0) +
            (if (minQuantity.asKnown() == null) 0 else 1) +
            (if (name.asKnown() == null) 0 else 1) +
            (if (price.asKnown() == null) 0 else 1) +
            (pricingModel.asKnown()?.validity() ?: 0) +
            (taxCategory.asKnown()?.validity() ?: 0) +
            (trialBilling.asKnown()?.validity() ?: 0) +
            (if (updatedAt.asKnown() == null) 0 else 1) +
            (if (description.asKnown() == null) 0 else 1) +
            (if (image.asKnown() == null) 0 else 1) +
            (if (maxQuantity.asKnown() == null) 0 else 1) +
            (priceTiers.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AddonResponse &&
            id == other.id &&
            businessId == other.businessId &&
            createdAt == other.createdAt &&
            currency == other.currency &&
            minQuantity == other.minQuantity &&
            name == other.name &&
            price == other.price &&
            pricingModel == other.pricingModel &&
            taxCategory == other.taxCategory &&
            trialBilling == other.trialBilling &&
            updatedAt == other.updatedAt &&
            description == other.description &&
            image == other.image &&
            maxQuantity == other.maxQuantity &&
            priceTiers == other.priceTiers &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            businessId,
            createdAt,
            currency,
            minQuantity,
            name,
            price,
            pricingModel,
            taxCategory,
            trialBilling,
            updatedAt,
            description,
            image,
            maxQuantity,
            priceTiers,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AddonResponse{id=$id, businessId=$businessId, createdAt=$createdAt, currency=$currency, minQuantity=$minQuantity, name=$name, price=$price, pricingModel=$pricingModel, taxCategory=$taxCategory, trialBilling=$trialBilling, updatedAt=$updatedAt, description=$description, image=$image, maxQuantity=$maxQuantity, priceTiers=$priceTiers, additionalProperties=$additionalProperties}"
}
