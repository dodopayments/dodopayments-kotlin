// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

class AddonUpdateParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): String? = id

    /**
     * The currency of the Addon
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun currency(): Currency? = body.currency()

    /**
     * Description of the Addon, optional and must be at most 1000 characters.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): String? = body.description()

    /**
     * Addon image id after its uploaded to S3. Pass `null` to remove the existing image, omit to
     * keep it unchanged.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun imageId(): String? = body.imageId()

    /**
     * The maximum quantity of the addon for each unit of the product. Pass `null` to remove the
     * limit, omit to keep it unchanged. Current subscriptions do not change.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun maxQuantity(): Int? = body.maxQuantity()

    /**
     * The minimum quantity of the addon for each unit of the product. A value of 1 or more makes
     * the addon required. Omit it to keep the current value. Current subscriptions do not change.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun minQuantity(): Int? = body.minQuantity()

    /**
     * Name of the Addon, optional and must be at most 100 characters.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): String? = body.name()

    /**
     * The unit price of a flat addon. For the volume and graduated pricing models, the server
     * stores the first tier price.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun price(): Int? = body.price()

    /**
     * The tiers of a volume or a graduated addon. Omit them to keep the current tiers. A change to
     * the flat pricing model removes the tiers.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun priceTiers(): List<AddonPriceTier>? = body.priceTiers()

    /**
     * The pricing model of the addon. Omit it to keep the current model. A change applies to new
     * carts and later changes, not to renewals.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun pricingModel(): AddonPricingModel? = body.pricingModel()

    /**
     * Tax category of the Addon.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun taxCategory(): TaxCategory? = body.taxCategory()

    /**
     * When the addon bills in a trial of its subscription. Omit it to keep the current value. A
     * change applies to new signups and later changes, not to complete charges.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun trialBilling(): AddonTrialBilling? = body.trialBilling()

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _currency(): JsonField<Currency> = body._currency()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [imageId].
     *
     * Unlike [imageId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _imageId(): JsonField<String> = body._imageId()

    /**
     * Returns the raw JSON value of [maxQuantity].
     *
     * Unlike [maxQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxQuantity(): JsonField<Int> = body._maxQuantity()

    /**
     * Returns the raw JSON value of [minQuantity].
     *
     * Unlike [minQuantity], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _minQuantity(): JsonField<Int> = body._minQuantity()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [price].
     *
     * Unlike [price], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _price(): JsonField<Int> = body._price()

    /**
     * Returns the raw JSON value of [priceTiers].
     *
     * Unlike [priceTiers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _priceTiers(): JsonField<List<AddonPriceTier>> = body._priceTiers()

    /**
     * Returns the raw JSON value of [pricingModel].
     *
     * Unlike [pricingModel], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _pricingModel(): JsonField<AddonPricingModel> = body._pricingModel()

    /**
     * Returns the raw JSON value of [taxCategory].
     *
     * Unlike [taxCategory], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _taxCategory(): JsonField<TaxCategory> = body._taxCategory()

    /**
     * Returns the raw JSON value of [trialBilling].
     *
     * Unlike [trialBilling], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _trialBilling(): JsonField<AddonTrialBilling> = body._trialBilling()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): AddonUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [AddonUpdateParams]. */
        fun builder() = Builder()
    }

    /** A builder for [AddonUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(addonUpdateParams: AddonUpdateParams) = apply {
            id = addonUpdateParams.id
            body = addonUpdateParams.body.toBuilder()
            additionalHeaders = addonUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = addonUpdateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [currency]
         * - [description]
         * - [imageId]
         * - [maxQuantity]
         * - [minQuantity]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The currency of the Addon */
        fun currency(currency: Currency?) = apply { body.currency(currency) }

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [Currency] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currency(currency: JsonField<Currency>) = apply { body.currency(currency) }

        /** Description of the Addon, optional and must be at most 1000 characters. */
        fun description(description: String?) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /**
         * Addon image id after its uploaded to S3. Pass `null` to remove the existing image, omit
         * to keep it unchanged.
         */
        fun imageId(imageId: String?) = apply { body.imageId(imageId) }

        /**
         * Sets [Builder.imageId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imageId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun imageId(imageId: JsonField<String>) = apply { body.imageId(imageId) }

        /**
         * The maximum quantity of the addon for each unit of the product. Pass `null` to remove the
         * limit, omit to keep it unchanged. Current subscriptions do not change.
         */
        fun maxQuantity(maxQuantity: Int?) = apply { body.maxQuantity(maxQuantity) }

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
        fun maxQuantity(maxQuantity: JsonField<Int>) = apply { body.maxQuantity(maxQuantity) }

        /**
         * The minimum quantity of the addon for each unit of the product. A value of 1 or more
         * makes the addon required. Omit it to keep the current value. Current subscriptions do not
         * change.
         */
        fun minQuantity(minQuantity: Int?) = apply { body.minQuantity(minQuantity) }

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
        fun minQuantity(minQuantity: JsonField<Int>) = apply { body.minQuantity(minQuantity) }

        /** Name of the Addon, optional and must be at most 100 characters. */
        fun name(name: String?) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * The unit price of a flat addon. For the volume and graduated pricing models, the server
         * stores the first tier price.
         */
        fun price(price: Int?) = apply { body.price(price) }

        /**
         * Alias for [Builder.price].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun price(price: Int) = price(price as Int?)

        /**
         * Sets [Builder.price] to an arbitrary JSON value.
         *
         * You should usually call [Builder.price] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun price(price: JsonField<Int>) = apply { body.price(price) }

        /**
         * The tiers of a volume or a graduated addon. Omit them to keep the current tiers. A change
         * to the flat pricing model removes the tiers.
         */
        fun priceTiers(priceTiers: List<AddonPriceTier>?) = apply { body.priceTiers(priceTiers) }

        /**
         * Sets [Builder.priceTiers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.priceTiers] with a well-typed `List<AddonPriceTier>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun priceTiers(priceTiers: JsonField<List<AddonPriceTier>>) = apply {
            body.priceTiers(priceTiers)
        }

        /**
         * Adds a single [AddonPriceTier] to [priceTiers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPriceTier(priceTier: AddonPriceTier) = apply { body.addPriceTier(priceTier) }

        /**
         * The pricing model of the addon. Omit it to keep the current model. A change applies to
         * new carts and later changes, not to renewals.
         */
        fun pricingModel(pricingModel: AddonPricingModel?) = apply {
            body.pricingModel(pricingModel)
        }

        /**
         * Sets [Builder.pricingModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pricingModel] with a well-typed [AddonPricingModel]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun pricingModel(pricingModel: JsonField<AddonPricingModel>) = apply {
            body.pricingModel(pricingModel)
        }

        /** Tax category of the Addon. */
        fun taxCategory(taxCategory: TaxCategory?) = apply { body.taxCategory(taxCategory) }

        /**
         * Sets [Builder.taxCategory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxCategory] with a well-typed [TaxCategory] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun taxCategory(taxCategory: JsonField<TaxCategory>) = apply {
            body.taxCategory(taxCategory)
        }

        /**
         * When the addon bills in a trial of its subscription. Omit it to keep the current value. A
         * change applies to new signups and later changes, not to complete charges.
         */
        fun trialBilling(trialBilling: AddonTrialBilling?) = apply {
            body.trialBilling(trialBilling)
        }

        /**
         * Sets [Builder.trialBilling] to an arbitrary JSON value.
         *
         * You should usually call [Builder.trialBilling] with a well-typed [AddonTrialBilling]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun trialBilling(trialBilling: JsonField<AddonTrialBilling>) = apply {
            body.trialBilling(trialBilling)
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
         * Returns an immutable instance of [AddonUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AddonUpdateParams =
            AddonUpdateParams(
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

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val currency: JsonField<Currency>,
        private val description: JsonField<String>,
        private val imageId: JsonField<String>,
        private val maxQuantity: JsonField<Int>,
        private val minQuantity: JsonField<Int>,
        private val name: JsonField<String>,
        private val price: JsonField<Int>,
        private val priceTiers: JsonField<List<AddonPriceTier>>,
        private val pricingModel: JsonField<AddonPricingModel>,
        private val taxCategory: JsonField<TaxCategory>,
        private val trialBilling: JsonField<AddonTrialBilling>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("currency")
            @ExcludeMissing
            currency: JsonField<Currency> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("image_id") @ExcludeMissing imageId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("max_quantity")
            @ExcludeMissing
            maxQuantity: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("min_quantity")
            @ExcludeMissing
            minQuantity: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("price") @ExcludeMissing price: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("price_tiers")
            @ExcludeMissing
            priceTiers: JsonField<List<AddonPriceTier>> = JsonMissing.of(),
            @JsonProperty("pricing_model")
            @ExcludeMissing
            pricingModel: JsonField<AddonPricingModel> = JsonMissing.of(),
            @JsonProperty("tax_category")
            @ExcludeMissing
            taxCategory: JsonField<TaxCategory> = JsonMissing.of(),
            @JsonProperty("trial_billing")
            @ExcludeMissing
            trialBilling: JsonField<AddonTrialBilling> = JsonMissing.of(),
        ) : this(
            currency,
            description,
            imageId,
            maxQuantity,
            minQuantity,
            name,
            price,
            priceTiers,
            pricingModel,
            taxCategory,
            trialBilling,
            mutableMapOf(),
        )

        /**
         * The currency of the Addon
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun currency(): Currency? = currency.getNullable("currency")

        /**
         * Description of the Addon, optional and must be at most 1000 characters.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): String? = description.getNullable("description")

        /**
         * Addon image id after its uploaded to S3. Pass `null` to remove the existing image, omit
         * to keep it unchanged.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun imageId(): String? = imageId.getNullable("image_id")

        /**
         * The maximum quantity of the addon for each unit of the product. Pass `null` to remove the
         * limit, omit to keep it unchanged. Current subscriptions do not change.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun maxQuantity(): Int? = maxQuantity.getNullable("max_quantity")

        /**
         * The minimum quantity of the addon for each unit of the product. A value of 1 or more
         * makes the addon required. Omit it to keep the current value. Current subscriptions do not
         * change.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun minQuantity(): Int? = minQuantity.getNullable("min_quantity")

        /**
         * Name of the Addon, optional and must be at most 100 characters.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): String? = name.getNullable("name")

        /**
         * The unit price of a flat addon. For the volume and graduated pricing models, the server
         * stores the first tier price.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun price(): Int? = price.getNullable("price")

        /**
         * The tiers of a volume or a graduated addon. Omit them to keep the current tiers. A change
         * to the flat pricing model removes the tiers.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun priceTiers(): List<AddonPriceTier>? = priceTiers.getNullable("price_tiers")

        /**
         * The pricing model of the addon. Omit it to keep the current model. A change applies to
         * new carts and later changes, not to renewals.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun pricingModel(): AddonPricingModel? = pricingModel.getNullable("pricing_model")

        /**
         * Tax category of the Addon.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun taxCategory(): TaxCategory? = taxCategory.getNullable("tax_category")

        /**
         * When the addon bills in a trial of its subscription. Omit it to keep the current value. A
         * change applies to new signups and later changes, not to complete charges.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun trialBilling(): AddonTrialBilling? = trialBilling.getNullable("trial_billing")

        /**
         * Returns the raw JSON value of [currency].
         *
         * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<Currency> = currency

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [imageId].
         *
         * Unlike [imageId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image_id") @ExcludeMissing fun _imageId(): JsonField<String> = imageId

        /**
         * Returns the raw JSON value of [maxQuantity].
         *
         * Unlike [maxQuantity], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("max_quantity")
        @ExcludeMissing
        fun _maxQuantity(): JsonField<Int> = maxQuantity

        /**
         * Returns the raw JSON value of [minQuantity].
         *
         * Unlike [minQuantity], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("min_quantity")
        @ExcludeMissing
        fun _minQuantity(): JsonField<Int> = minQuantity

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
         * Returns the raw JSON value of [priceTiers].
         *
         * Unlike [priceTiers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("price_tiers")
        @ExcludeMissing
        fun _priceTiers(): JsonField<List<AddonPriceTier>> = priceTiers

        /**
         * Returns the raw JSON value of [pricingModel].
         *
         * Unlike [pricingModel], this method doesn't throw if the JSON field has an unexpected
         * type.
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
         * Unlike [trialBilling], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("trial_billing")
        @ExcludeMissing
        fun _trialBilling(): JsonField<AddonTrialBilling> = trialBilling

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var currency: JsonField<Currency> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var imageId: JsonField<String> = JsonMissing.of()
            private var maxQuantity: JsonField<Int> = JsonMissing.of()
            private var minQuantity: JsonField<Int> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var price: JsonField<Int> = JsonMissing.of()
            private var priceTiers: JsonField<MutableList<AddonPriceTier>>? = null
            private var pricingModel: JsonField<AddonPricingModel> = JsonMissing.of()
            private var taxCategory: JsonField<TaxCategory> = JsonMissing.of()
            private var trialBilling: JsonField<AddonTrialBilling> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                currency = body.currency
                description = body.description
                imageId = body.imageId
                maxQuantity = body.maxQuantity
                minQuantity = body.minQuantity
                name = body.name
                price = body.price
                priceTiers = body.priceTiers.map { it.toMutableList() }
                pricingModel = body.pricingModel
                taxCategory = body.taxCategory
                trialBilling = body.trialBilling
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The currency of the Addon */
            fun currency(currency: Currency?) = currency(JsonField.ofNullable(currency))

            /**
             * Sets [Builder.currency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currency] with a well-typed [Currency] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

            /** Description of the Addon, optional and must be at most 1000 characters. */
            fun description(description: String?) = description(JsonField.ofNullable(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /**
             * Addon image id after its uploaded to S3. Pass `null` to remove the existing image,
             * omit to keep it unchanged.
             */
            fun imageId(imageId: String?) = imageId(JsonField.ofNullable(imageId))

            /**
             * Sets [Builder.imageId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.imageId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun imageId(imageId: JsonField<String>) = apply { this.imageId = imageId }

            /**
             * The maximum quantity of the addon for each unit of the product. Pass `null` to remove
             * the limit, omit to keep it unchanged. Current subscriptions do not change.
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
             * You should usually call [Builder.maxQuantity] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxQuantity(maxQuantity: JsonField<Int>) = apply { this.maxQuantity = maxQuantity }

            /**
             * The minimum quantity of the addon for each unit of the product. A value of 1 or more
             * makes the addon required. Omit it to keep the current value. Current subscriptions do
             * not change.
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
             * You should usually call [Builder.minQuantity] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun minQuantity(minQuantity: JsonField<Int>) = apply { this.minQuantity = minQuantity }

            /** Name of the Addon, optional and must be at most 100 characters. */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * The unit price of a flat addon. For the volume and graduated pricing models, the
             * server stores the first tier price.
             */
            fun price(price: Int?) = price(JsonField.ofNullable(price))

            /**
             * Alias for [Builder.price].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun price(price: Int) = price(price as Int?)

            /**
             * Sets [Builder.price] to an arbitrary JSON value.
             *
             * You should usually call [Builder.price] with a well-typed [Int] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun price(price: JsonField<Int>) = apply { this.price = price }

            /**
             * The tiers of a volume or a graduated addon. Omit them to keep the current tiers. A
             * change to the flat pricing model removes the tiers.
             */
            fun priceTiers(priceTiers: List<AddonPriceTier>?) =
                priceTiers(JsonField.ofNullable(priceTiers))

            /**
             * Sets [Builder.priceTiers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.priceTiers] with a well-typed `List<AddonPriceTier>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            /**
             * The pricing model of the addon. Omit it to keep the current model. A change applies
             * to new carts and later changes, not to renewals.
             */
            fun pricingModel(pricingModel: AddonPricingModel?) =
                pricingModel(JsonField.ofNullable(pricingModel))

            /**
             * Sets [Builder.pricingModel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pricingModel] with a well-typed [AddonPricingModel]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun pricingModel(pricingModel: JsonField<AddonPricingModel>) = apply {
                this.pricingModel = pricingModel
            }

            /** Tax category of the Addon. */
            fun taxCategory(taxCategory: TaxCategory?) =
                taxCategory(JsonField.ofNullable(taxCategory))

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

            /**
             * When the addon bills in a trial of its subscription. Omit it to keep the current
             * value. A change applies to new signups and later changes, not to complete charges.
             */
            fun trialBilling(trialBilling: AddonTrialBilling?) =
                trialBilling(JsonField.ofNullable(trialBilling))

            /**
             * Sets [Builder.trialBilling] to an arbitrary JSON value.
             *
             * You should usually call [Builder.trialBilling] with a well-typed [AddonTrialBilling]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun trialBilling(trialBilling: JsonField<AddonTrialBilling>) = apply {
                this.trialBilling = trialBilling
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
             */
            fun build(): Body =
                Body(
                    currency,
                    description,
                    imageId,
                    maxQuantity,
                    minQuantity,
                    name,
                    price,
                    (priceTiers ?: JsonMissing.of()).map { it.toImmutable() },
                    pricingModel,
                    taxCategory,
                    trialBilling,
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

            currency()?.validate()
            description()
            imageId()
            maxQuantity()
            minQuantity()
            name()
            price()
            priceTiers()?.forEach { it.validate() }
            pricingModel()?.validate()
            taxCategory()?.validate()
            trialBilling()?.validate()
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
            (currency.asKnown()?.validity() ?: 0) +
                (if (description.asKnown() == null) 0 else 1) +
                (if (imageId.asKnown() == null) 0 else 1) +
                (if (maxQuantity.asKnown() == null) 0 else 1) +
                (if (minQuantity.asKnown() == null) 0 else 1) +
                (if (name.asKnown() == null) 0 else 1) +
                (if (price.asKnown() == null) 0 else 1) +
                (priceTiers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                (pricingModel.asKnown()?.validity() ?: 0) +
                (taxCategory.asKnown()?.validity() ?: 0) +
                (trialBilling.asKnown()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                currency == other.currency &&
                description == other.description &&
                imageId == other.imageId &&
                maxQuantity == other.maxQuantity &&
                minQuantity == other.minQuantity &&
                name == other.name &&
                price == other.price &&
                priceTiers == other.priceTiers &&
                pricingModel == other.pricingModel &&
                taxCategory == other.taxCategory &&
                trialBilling == other.trialBilling &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                currency,
                description,
                imageId,
                maxQuantity,
                minQuantity,
                name,
                price,
                priceTiers,
                pricingModel,
                taxCategory,
                trialBilling,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{currency=$currency, description=$description, imageId=$imageId, maxQuantity=$maxQuantity, minQuantity=$minQuantity, name=$name, price=$price, priceTiers=$priceTiers, pricingModel=$pricingModel, taxCategory=$taxCategory, trialBilling=$trialBilling, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AddonUpdateParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "AddonUpdateParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
