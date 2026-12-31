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

class UpsellDraftOffer
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val key: JsonField<String>,
    private val kind: JsonField<UpsellOfferKind>,
    private val productId: JsonField<String>,
    private val accepted: JsonField<String>,
    private val addons: JsonField<List<UpsellOfferAddon>>,
    private val condition: JsonField<UpsellOfferCondition>,
    private val declined: JsonField<String>,
    private val discountId: JsonField<String>,
    private val headline: JsonField<String>,
    private val timerSeconds: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
        @JsonProperty("kind") @ExcludeMissing kind: JsonField<UpsellOfferKind> = JsonMissing.of(),
        @JsonProperty("product_id") @ExcludeMissing productId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("accepted") @ExcludeMissing accepted: JsonField<String> = JsonMissing.of(),
        @JsonProperty("addons")
        @ExcludeMissing
        addons: JsonField<List<UpsellOfferAddon>> = JsonMissing.of(),
        @JsonProperty("condition")
        @ExcludeMissing
        condition: JsonField<UpsellOfferCondition> = JsonMissing.of(),
        @JsonProperty("declined") @ExcludeMissing declined: JsonField<String> = JsonMissing.of(),
        @JsonProperty("discount_id")
        @ExcludeMissing
        discountId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("headline") @ExcludeMissing headline: JsonField<String> = JsonMissing.of(),
        @JsonProperty("timer_seconds")
        @ExcludeMissing
        timerSeconds: JsonField<Int> = JsonMissing.of(),
    ) : this(
        key,
        kind,
        productId,
        accepted,
        addons,
        condition,
        declined,
        discountId,
        headline,
        timerSeconds,
        mutableMapOf(),
    )

    /**
     * The name of the offer in this request. The server gives each saved offer a new ID.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun key(): String = key.getRequired("key")

    /**
     * `purchase` sells one more product. `upgrade` replaces the subscription of the first payment.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun kind(): UpsellOfferKind = kind.getRequired("kind")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun productId(): String = productId.getRequired("product_id")

    /**
     * The key of the next offer after an accept. Only the first offer can have it.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun accepted(): String? = accepted.getNullable("accepted")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun addons(): List<UpsellOfferAddon>? = addons.getNullable("addons")

    /**
     * A customer who does not match the condition skips the offer.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun condition(): UpsellOfferCondition? = condition.getNullable("condition")

    /**
     * The key of the next offer after a decline, a skip or a timeout. Only the first offer can have
     * it.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun declined(): String? = declined.getNullable("declined")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun discountId(): String? = discountId.getNullable("discount_id")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun headline(): String? = headline.getNullable("headline")

    /**
     * 300, 600 or 900 seconds. `null` means that the offer has no timer.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun timerSeconds(): Int? = timerSeconds.getNullable("timer_seconds")

    /**
     * Returns the raw JSON value of [key].
     *
     * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

    /**
     * Returns the raw JSON value of [kind].
     *
     * Unlike [kind], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonField<UpsellOfferKind> = kind

    /**
     * Returns the raw JSON value of [productId].
     *
     * Unlike [productId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_id") @ExcludeMissing fun _productId(): JsonField<String> = productId

    /**
     * Returns the raw JSON value of [accepted].
     *
     * Unlike [accepted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("accepted") @ExcludeMissing fun _accepted(): JsonField<String> = accepted

    /**
     * Returns the raw JSON value of [addons].
     *
     * Unlike [addons], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("addons")
    @ExcludeMissing
    fun _addons(): JsonField<List<UpsellOfferAddon>> = addons

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("condition")
    @ExcludeMissing
    fun _condition(): JsonField<UpsellOfferCondition> = condition

    /**
     * Returns the raw JSON value of [declined].
     *
     * Unlike [declined], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("declined") @ExcludeMissing fun _declined(): JsonField<String> = declined

    /**
     * Returns the raw JSON value of [discountId].
     *
     * Unlike [discountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("discount_id") @ExcludeMissing fun _discountId(): JsonField<String> = discountId

    /**
     * Returns the raw JSON value of [headline].
     *
     * Unlike [headline], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("headline") @ExcludeMissing fun _headline(): JsonField<String> = headline

    /**
     * Returns the raw JSON value of [timerSeconds].
     *
     * Unlike [timerSeconds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("timer_seconds")
    @ExcludeMissing
    fun _timerSeconds(): JsonField<Int> = timerSeconds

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
         * Returns a mutable builder for constructing an instance of [UpsellDraftOffer].
         *
         * The following fields are required:
         * ```kotlin
         * .key()
         * .kind()
         * .productId()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellDraftOffer]. */
    class Builder internal constructor() {

        private var key: JsonField<String>? = null
        private var kind: JsonField<UpsellOfferKind>? = null
        private var productId: JsonField<String>? = null
        private var accepted: JsonField<String> = JsonMissing.of()
        private var addons: JsonField<MutableList<UpsellOfferAddon>>? = null
        private var condition: JsonField<UpsellOfferCondition> = JsonMissing.of()
        private var declined: JsonField<String> = JsonMissing.of()
        private var discountId: JsonField<String> = JsonMissing.of()
        private var headline: JsonField<String> = JsonMissing.of()
        private var timerSeconds: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellDraftOffer: UpsellDraftOffer) = apply {
            key = upsellDraftOffer.key
            kind = upsellDraftOffer.kind
            productId = upsellDraftOffer.productId
            accepted = upsellDraftOffer.accepted
            addons = upsellDraftOffer.addons.map { it.toMutableList() }
            condition = upsellDraftOffer.condition
            declined = upsellDraftOffer.declined
            discountId = upsellDraftOffer.discountId
            headline = upsellDraftOffer.headline
            timerSeconds = upsellDraftOffer.timerSeconds
            additionalProperties = upsellDraftOffer.additionalProperties.toMutableMap()
        }

        /** The name of the offer in this request. The server gives each saved offer a new ID. */
        fun key(key: String) = key(JsonField.of(key))

        /**
         * Sets [Builder.key] to an arbitrary JSON value.
         *
         * You should usually call [Builder.key] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun key(key: JsonField<String>) = apply { this.key = key }

        /**
         * `purchase` sells one more product. `upgrade` replaces the subscription of the first
         * payment.
         */
        fun kind(kind: UpsellOfferKind) = kind(JsonField.of(kind))

        /**
         * Sets [Builder.kind] to an arbitrary JSON value.
         *
         * You should usually call [Builder.kind] with a well-typed [UpsellOfferKind] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun kind(kind: JsonField<UpsellOfferKind>) = apply { this.kind = kind }

        fun productId(productId: String) = productId(JsonField.of(productId))

        /**
         * Sets [Builder.productId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productId(productId: JsonField<String>) = apply { this.productId = productId }

        /** The key of the next offer after an accept. Only the first offer can have it. */
        fun accepted(accepted: String?) = accepted(JsonField.ofNullable(accepted))

        /**
         * Sets [Builder.accepted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accepted] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun accepted(accepted: JsonField<String>) = apply { this.accepted = accepted }

        fun addons(addons: List<UpsellOfferAddon>) = addons(JsonField.of(addons))

        /**
         * Sets [Builder.addons] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addons] with a well-typed `List<UpsellOfferAddon>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun addons(addons: JsonField<List<UpsellOfferAddon>>) = apply {
            this.addons = addons.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellOfferAddon] to [addons].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAddon(addon: UpsellOfferAddon) = apply {
            addons =
                (addons ?: JsonField.of(mutableListOf())).also {
                    checkKnown("addons", it).add(addon)
                }
        }

        /** A customer who does not match the condition skips the offer. */
        fun condition(condition: UpsellOfferCondition?) = condition(JsonField.ofNullable(condition))

        /**
         * Sets [Builder.condition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.condition] with a well-typed [UpsellOfferCondition]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun condition(condition: JsonField<UpsellOfferCondition>) = apply {
            this.condition = condition
        }

        /**
         * Alias for calling [condition] with
         * `UpsellOfferCondition.ofOneClickAvailable(oneClickAvailable)`.
         */
        fun condition(oneClickAvailable: UpsellOfferCondition.OneClickAvailable) =
            condition(UpsellOfferCondition.ofOneClickAvailable(oneClickAvailable))

        /**
         * Alias for calling [condition] with the following:
         * ```kotlin
         * UpsellOfferCondition.OneClickAvailable.builder()
         *     .params(params)
         *     .build()
         * ```
         */
        fun oneClickAvailableCondition(params: JsonValue) =
            condition(UpsellOfferCondition.OneClickAvailable.builder().params(params).build())

        /** Alias for calling [condition] with `UpsellOfferCondition.ofCountryIn(countryIn)`. */
        fun condition(countryIn: UpsellOfferCondition.CountryIn) =
            condition(UpsellOfferCondition.ofCountryIn(countryIn))

        /**
         * Alias for calling [condition] with the following:
         * ```kotlin
         * UpsellOfferCondition.CountryIn.builder()
         *     .params(params)
         *     .build()
         * ```
         */
        fun countryInCondition(params: UpsellOfferCondition.CountryIn.Params) =
            condition(UpsellOfferCondition.CountryIn.builder().params(params).build())

        /**
         * Alias for calling [condition] with
         * `UpsellOfferCondition.ofProductBoughtIn(productBoughtIn)`.
         */
        fun condition(productBoughtIn: UpsellOfferCondition.ProductBoughtIn) =
            condition(UpsellOfferCondition.ofProductBoughtIn(productBoughtIn))

        /**
         * Alias for calling [condition] with the following:
         * ```kotlin
         * UpsellOfferCondition.ProductBoughtIn.builder()
         *     .params(params)
         *     .build()
         * ```
         */
        fun productBoughtInCondition(params: UpsellOfferCondition.ProductBoughtIn.Params) =
            condition(UpsellOfferCondition.ProductBoughtIn.builder().params(params).build())

        /**
         * The key of the next offer after a decline, a skip or a timeout. Only the first offer can
         * have it.
         */
        fun declined(declined: String?) = declined(JsonField.ofNullable(declined))

        /**
         * Sets [Builder.declined] to an arbitrary JSON value.
         *
         * You should usually call [Builder.declined] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun declined(declined: JsonField<String>) = apply { this.declined = declined }

        fun discountId(discountId: String?) = discountId(JsonField.ofNullable(discountId))

        /**
         * Sets [Builder.discountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discountId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun discountId(discountId: JsonField<String>) = apply { this.discountId = discountId }

        fun headline(headline: String?) = headline(JsonField.ofNullable(headline))

        /**
         * Sets [Builder.headline] to an arbitrary JSON value.
         *
         * You should usually call [Builder.headline] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun headline(headline: JsonField<String>) = apply { this.headline = headline }

        /** 300, 600 or 900 seconds. `null` means that the offer has no timer. */
        fun timerSeconds(timerSeconds: Int?) = timerSeconds(JsonField.ofNullable(timerSeconds))

        /**
         * Alias for [Builder.timerSeconds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun timerSeconds(timerSeconds: Int) = timerSeconds(timerSeconds as Int?)

        /**
         * Sets [Builder.timerSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timerSeconds] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun timerSeconds(timerSeconds: JsonField<Int>) = apply { this.timerSeconds = timerSeconds }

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
         * Returns an immutable instance of [UpsellDraftOffer].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .key()
         * .kind()
         * .productId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellDraftOffer =
            UpsellDraftOffer(
                checkRequired("key", key),
                checkRequired("kind", kind),
                checkRequired("productId", productId),
                accepted,
                (addons ?: JsonMissing.of()).map { it.toImmutable() },
                condition,
                declined,
                discountId,
                headline,
                timerSeconds,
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
    fun validate(): UpsellDraftOffer = apply {
        if (validated) {
            return@apply
        }

        key()
        kind().validate()
        productId()
        accepted()
        addons()?.forEach { it.validate() }
        condition()?.validate()
        declined()
        discountId()
        headline()
        timerSeconds()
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
        (if (key.asKnown() == null) 0 else 1) +
            (kind.asKnown()?.validity() ?: 0) +
            (if (productId.asKnown() == null) 0 else 1) +
            (if (accepted.asKnown() == null) 0 else 1) +
            (addons.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (condition.asKnown()?.validity() ?: 0) +
            (if (declined.asKnown() == null) 0 else 1) +
            (if (discountId.asKnown() == null) 0 else 1) +
            (if (headline.asKnown() == null) 0 else 1) +
            (if (timerSeconds.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellDraftOffer &&
            key == other.key &&
            kind == other.kind &&
            productId == other.productId &&
            accepted == other.accepted &&
            addons == other.addons &&
            condition == other.condition &&
            declined == other.declined &&
            discountId == other.discountId &&
            headline == other.headline &&
            timerSeconds == other.timerSeconds &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            key,
            kind,
            productId,
            accepted,
            addons,
            condition,
            declined,
            discountId,
            headline,
            timerSeconds,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellDraftOffer{key=$key, kind=$kind, productId=$productId, accepted=$accepted, addons=$addons, condition=$condition, declined=$declined, discountId=$discountId, headline=$headline, timerSeconds=$timerSeconds, additionalProperties=$additionalProperties}"
}
