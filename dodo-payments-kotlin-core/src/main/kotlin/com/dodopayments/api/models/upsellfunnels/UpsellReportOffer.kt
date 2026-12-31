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

class UpsellReportOffer
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val accepted: JsonField<Long>,
    private val declined: JsonField<Long>,
    private val failed: JsonField<Long>,
    private val kind: JsonField<UpsellOfferKind>,
    private val offerId: JsonField<String>,
    private val open: JsonField<Long>,
    private val productId: JsonField<String>,
    private val revenue: JsonField<List<UpsellReportRevenue>>,
    private val shown: JsonField<Long>,
    private val skipped: JsonField<Long>,
    private val timedOut: JsonField<Long>,
    private val condition: JsonField<UpsellOfferCondition>,
    private val productName: JsonField<String>,
    private val takeRate: JsonField<Double>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("accepted") @ExcludeMissing accepted: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("declined") @ExcludeMissing declined: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("failed") @ExcludeMissing failed: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("kind") @ExcludeMissing kind: JsonField<UpsellOfferKind> = JsonMissing.of(),
        @JsonProperty("offer_id") @ExcludeMissing offerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("open") @ExcludeMissing open: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("product_id") @ExcludeMissing productId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("revenue")
        @ExcludeMissing
        revenue: JsonField<List<UpsellReportRevenue>> = JsonMissing.of(),
        @JsonProperty("shown") @ExcludeMissing shown: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("skipped") @ExcludeMissing skipped: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("timed_out") @ExcludeMissing timedOut: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("condition")
        @ExcludeMissing
        condition: JsonField<UpsellOfferCondition> = JsonMissing.of(),
        @JsonProperty("product_name")
        @ExcludeMissing
        productName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("take_rate") @ExcludeMissing takeRate: JsonField<Double> = JsonMissing.of(),
    ) : this(
        accepted,
        declined,
        failed,
        kind,
        offerId,
        open,
        productId,
        revenue,
        shown,
        skipped,
        timedOut,
        condition,
        productName,
        takeRate,
        mutableMapOf(),
    )

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun accepted(): Long = accepted.getRequired("accepted")

    /**
     * How many customers selected "No thanks".
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun declined(): Long = declined.getRequired("declined")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun failed(): Long = failed.getRequired("failed")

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
    fun offerId(): String = offerId.getRequired("offer_id")

    /**
     * The offers with no result at this time.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun open(): Long = open.getRequired("open")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun productId(): String = productId.getRequired("product_id")

    /**
     * One item for each currency.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun revenue(): List<UpsellReportRevenue> = revenue.getRequired("revenue")

    /**
     * How many customers saw the offer. It includes each result other than `skipped`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun shown(): Long = shown.getRequired("shown")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun skipped(): Long = skipped.getRequired("skipped")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun timedOut(): Long = timedOut.getRequired("timed_out")

    /**
     * A customer who does not match the condition skips the offer.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun condition(): UpsellOfferCondition? = condition.getNullable("condition")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productName(): String? = productName.getNullable("product_name")

    /**
     * `accepted` divided by `shown`, from 0 to 1. `null` when no customer saw the offer.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun takeRate(): Double? = takeRate.getNullable("take_rate")

    /**
     * Returns the raw JSON value of [accepted].
     *
     * Unlike [accepted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("accepted") @ExcludeMissing fun _accepted(): JsonField<Long> = accepted

    /**
     * Returns the raw JSON value of [declined].
     *
     * Unlike [declined], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("declined") @ExcludeMissing fun _declined(): JsonField<Long> = declined

    /**
     * Returns the raw JSON value of [failed].
     *
     * Unlike [failed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("failed") @ExcludeMissing fun _failed(): JsonField<Long> = failed

    /**
     * Returns the raw JSON value of [kind].
     *
     * Unlike [kind], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonField<UpsellOfferKind> = kind

    /**
     * Returns the raw JSON value of [offerId].
     *
     * Unlike [offerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offer_id") @ExcludeMissing fun _offerId(): JsonField<String> = offerId

    /**
     * Returns the raw JSON value of [open].
     *
     * Unlike [open], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("open") @ExcludeMissing fun _open(): JsonField<Long> = open

    /**
     * Returns the raw JSON value of [productId].
     *
     * Unlike [productId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_id") @ExcludeMissing fun _productId(): JsonField<String> = productId

    /**
     * Returns the raw JSON value of [revenue].
     *
     * Unlike [revenue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("revenue")
    @ExcludeMissing
    fun _revenue(): JsonField<List<UpsellReportRevenue>> = revenue

    /**
     * Returns the raw JSON value of [shown].
     *
     * Unlike [shown], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("shown") @ExcludeMissing fun _shown(): JsonField<Long> = shown

    /**
     * Returns the raw JSON value of [skipped].
     *
     * Unlike [skipped], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skipped") @ExcludeMissing fun _skipped(): JsonField<Long> = skipped

    /**
     * Returns the raw JSON value of [timedOut].
     *
     * Unlike [timedOut], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("timed_out") @ExcludeMissing fun _timedOut(): JsonField<Long> = timedOut

    /**
     * Returns the raw JSON value of [condition].
     *
     * Unlike [condition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("condition")
    @ExcludeMissing
    fun _condition(): JsonField<UpsellOfferCondition> = condition

    /**
     * Returns the raw JSON value of [productName].
     *
     * Unlike [productName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_name")
    @ExcludeMissing
    fun _productName(): JsonField<String> = productName

    /**
     * Returns the raw JSON value of [takeRate].
     *
     * Unlike [takeRate], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("take_rate") @ExcludeMissing fun _takeRate(): JsonField<Double> = takeRate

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
         * Returns a mutable builder for constructing an instance of [UpsellReportOffer].
         *
         * The following fields are required:
         * ```kotlin
         * .accepted()
         * .declined()
         * .failed()
         * .kind()
         * .offerId()
         * .open()
         * .productId()
         * .revenue()
         * .shown()
         * .skipped()
         * .timedOut()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellReportOffer]. */
    class Builder internal constructor() {

        private var accepted: JsonField<Long>? = null
        private var declined: JsonField<Long>? = null
        private var failed: JsonField<Long>? = null
        private var kind: JsonField<UpsellOfferKind>? = null
        private var offerId: JsonField<String>? = null
        private var open: JsonField<Long>? = null
        private var productId: JsonField<String>? = null
        private var revenue: JsonField<MutableList<UpsellReportRevenue>>? = null
        private var shown: JsonField<Long>? = null
        private var skipped: JsonField<Long>? = null
        private var timedOut: JsonField<Long>? = null
        private var condition: JsonField<UpsellOfferCondition> = JsonMissing.of()
        private var productName: JsonField<String> = JsonMissing.of()
        private var takeRate: JsonField<Double> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellReportOffer: UpsellReportOffer) = apply {
            accepted = upsellReportOffer.accepted
            declined = upsellReportOffer.declined
            failed = upsellReportOffer.failed
            kind = upsellReportOffer.kind
            offerId = upsellReportOffer.offerId
            open = upsellReportOffer.open
            productId = upsellReportOffer.productId
            revenue = upsellReportOffer.revenue.map { it.toMutableList() }
            shown = upsellReportOffer.shown
            skipped = upsellReportOffer.skipped
            timedOut = upsellReportOffer.timedOut
            condition = upsellReportOffer.condition
            productName = upsellReportOffer.productName
            takeRate = upsellReportOffer.takeRate
            additionalProperties = upsellReportOffer.additionalProperties.toMutableMap()
        }

        fun accepted(accepted: Long) = accepted(JsonField.of(accepted))

        /**
         * Sets [Builder.accepted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accepted] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun accepted(accepted: JsonField<Long>) = apply { this.accepted = accepted }

        /** How many customers selected "No thanks". */
        fun declined(declined: Long) = declined(JsonField.of(declined))

        /**
         * Sets [Builder.declined] to an arbitrary JSON value.
         *
         * You should usually call [Builder.declined] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun declined(declined: JsonField<Long>) = apply { this.declined = declined }

        fun failed(failed: Long) = failed(JsonField.of(failed))

        /**
         * Sets [Builder.failed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.failed] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun failed(failed: JsonField<Long>) = apply { this.failed = failed }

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

        fun offerId(offerId: String) = offerId(JsonField.of(offerId))

        /**
         * Sets [Builder.offerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offerId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun offerId(offerId: JsonField<String>) = apply { this.offerId = offerId }

        /** The offers with no result at this time. */
        fun open(open: Long) = open(JsonField.of(open))

        /**
         * Sets [Builder.open] to an arbitrary JSON value.
         *
         * You should usually call [Builder.open] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun open(open: JsonField<Long>) = apply { this.open = open }

        fun productId(productId: String) = productId(JsonField.of(productId))

        /**
         * Sets [Builder.productId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productId(productId: JsonField<String>) = apply { this.productId = productId }

        /** One item for each currency. */
        fun revenue(revenue: List<UpsellReportRevenue>) = revenue(JsonField.of(revenue))

        /**
         * Sets [Builder.revenue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.revenue] with a well-typed `List<UpsellReportRevenue>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun revenue(revenue: JsonField<List<UpsellReportRevenue>>) = apply {
            this.revenue = revenue.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellReportRevenue] to [Builder.revenue].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRevenue(revenue: UpsellReportRevenue) = apply {
            this.revenue =
                (this.revenue ?: JsonField.of(mutableListOf())).also {
                    checkKnown("revenue", it).add(revenue)
                }
        }

        /** How many customers saw the offer. It includes each result other than `skipped`. */
        fun shown(shown: Long) = shown(JsonField.of(shown))

        /**
         * Sets [Builder.shown] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shown] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun shown(shown: JsonField<Long>) = apply { this.shown = shown }

        fun skipped(skipped: Long) = skipped(JsonField.of(skipped))

        /**
         * Sets [Builder.skipped] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skipped] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun skipped(skipped: JsonField<Long>) = apply { this.skipped = skipped }

        fun timedOut(timedOut: Long) = timedOut(JsonField.of(timedOut))

        /**
         * Sets [Builder.timedOut] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timedOut] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun timedOut(timedOut: JsonField<Long>) = apply { this.timedOut = timedOut }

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

        fun productName(productName: String?) = productName(JsonField.ofNullable(productName))

        /**
         * Sets [Builder.productName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productName(productName: JsonField<String>) = apply { this.productName = productName }

        /** `accepted` divided by `shown`, from 0 to 1. `null` when no customer saw the offer. */
        fun takeRate(takeRate: Double?) = takeRate(JsonField.ofNullable(takeRate))

        /**
         * Alias for [Builder.takeRate].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun takeRate(takeRate: Double) = takeRate(takeRate as Double?)

        /**
         * Sets [Builder.takeRate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.takeRate] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun takeRate(takeRate: JsonField<Double>) = apply { this.takeRate = takeRate }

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
         * Returns an immutable instance of [UpsellReportOffer].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .accepted()
         * .declined()
         * .failed()
         * .kind()
         * .offerId()
         * .open()
         * .productId()
         * .revenue()
         * .shown()
         * .skipped()
         * .timedOut()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellReportOffer =
            UpsellReportOffer(
                checkRequired("accepted", accepted),
                checkRequired("declined", declined),
                checkRequired("failed", failed),
                checkRequired("kind", kind),
                checkRequired("offerId", offerId),
                checkRequired("open", open),
                checkRequired("productId", productId),
                checkRequired("revenue", revenue).map { it.toImmutable() },
                checkRequired("shown", shown),
                checkRequired("skipped", skipped),
                checkRequired("timedOut", timedOut),
                condition,
                productName,
                takeRate,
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
    fun validate(): UpsellReportOffer = apply {
        if (validated) {
            return@apply
        }

        accepted()
        declined()
        failed()
        kind().validate()
        offerId()
        open()
        productId()
        revenue().forEach { it.validate() }
        shown()
        skipped()
        timedOut()
        condition()?.validate()
        productName()
        takeRate()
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
        (if (accepted.asKnown() == null) 0 else 1) +
            (if (declined.asKnown() == null) 0 else 1) +
            (if (failed.asKnown() == null) 0 else 1) +
            (kind.asKnown()?.validity() ?: 0) +
            (if (offerId.asKnown() == null) 0 else 1) +
            (if (open.asKnown() == null) 0 else 1) +
            (if (productId.asKnown() == null) 0 else 1) +
            (revenue.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (shown.asKnown() == null) 0 else 1) +
            (if (skipped.asKnown() == null) 0 else 1) +
            (if (timedOut.asKnown() == null) 0 else 1) +
            (condition.asKnown()?.validity() ?: 0) +
            (if (productName.asKnown() == null) 0 else 1) +
            (if (takeRate.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellReportOffer &&
            accepted == other.accepted &&
            declined == other.declined &&
            failed == other.failed &&
            kind == other.kind &&
            offerId == other.offerId &&
            open == other.open &&
            productId == other.productId &&
            revenue == other.revenue &&
            shown == other.shown &&
            skipped == other.skipped &&
            timedOut == other.timedOut &&
            condition == other.condition &&
            productName == other.productName &&
            takeRate == other.takeRate &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            accepted,
            declined,
            failed,
            kind,
            offerId,
            open,
            productId,
            revenue,
            shown,
            skipped,
            timedOut,
            condition,
            productName,
            takeRate,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellReportOffer{accepted=$accepted, declined=$declined, failed=$failed, kind=$kind, offerId=$offerId, open=$open, productId=$productId, revenue=$revenue, shown=$shown, skipped=$skipped, timedOut=$timedOut, condition=$condition, productName=$productName, takeRate=$takeRate, additionalProperties=$additionalProperties}"
}
