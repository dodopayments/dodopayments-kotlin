// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.discounts.DiscountType
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

/** One code that changed a line, for the quote. */
class AppliedDiscount
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val amount: JsonField<Int>,
    private val amountSaved: JsonField<Long>,
    private val code: JsonField<String>,
    private val discountId: JsonField<String>,
    private val type: JsonField<DiscountType>,
    private val cycles: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("amount") @ExcludeMissing amount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("amount_saved")
        @ExcludeMissing
        amountSaved: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of(),
        @JsonProperty("discount_id")
        @ExcludeMissing
        discountId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<DiscountType> = JsonMissing.of(),
        @JsonProperty("cycles") @ExcludeMissing cycles: JsonField<Int> = JsonMissing.of(),
    ) : this(amount, amountSaved, code, discountId, type, cycles, mutableMapOf())

    /**
     * The amount of the code: basis points for `percentage`, subunits for `flat`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amount(): Int = amount.getRequired("amount")

    /**
     * The deduction of this code on this line, in the response currency. The quote rounds each
     * deduction alone. After a currency conversion or an adaptive fee, the sum can differ from the
     * line discount by the rounding of the unit prices.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amountSaved(): Long = amountSaved.getRequired("amount_saved")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun code(): String = code.getRequired("code")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun discountId(): String = discountId.getRequired("discount_id")

    /**
     * `percentage` or `flat`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): DiscountType = type.getRequired("type")

    /**
     * The number of cycles of the code. `None` applies to each renewal.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cycles(): Int? = cycles.getNullable("cycles")

    /**
     * Returns the raw JSON value of [amount].
     *
     * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Int> = amount

    /**
     * Returns the raw JSON value of [amountSaved].
     *
     * Unlike [amountSaved], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("amount_saved") @ExcludeMissing fun _amountSaved(): JsonField<Long> = amountSaved

    /**
     * Returns the raw JSON value of [code].
     *
     * Unlike [code], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

    /**
     * Returns the raw JSON value of [discountId].
     *
     * Unlike [discountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("discount_id") @ExcludeMissing fun _discountId(): JsonField<String> = discountId

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<DiscountType> = type

    /**
     * Returns the raw JSON value of [cycles].
     *
     * Unlike [cycles], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cycles") @ExcludeMissing fun _cycles(): JsonField<Int> = cycles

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
         * Returns a mutable builder for constructing an instance of [AppliedDiscount].
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .amountSaved()
         * .code()
         * .discountId()
         * .type()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [AppliedDiscount]. */
    class Builder internal constructor() {

        private var amount: JsonField<Int>? = null
        private var amountSaved: JsonField<Long>? = null
        private var code: JsonField<String>? = null
        private var discountId: JsonField<String>? = null
        private var type: JsonField<DiscountType>? = null
        private var cycles: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(appliedDiscount: AppliedDiscount) = apply {
            amount = appliedDiscount.amount
            amountSaved = appliedDiscount.amountSaved
            code = appliedDiscount.code
            discountId = appliedDiscount.discountId
            type = appliedDiscount.type
            cycles = appliedDiscount.cycles
            additionalProperties = appliedDiscount.additionalProperties.toMutableMap()
        }

        /** The amount of the code: basis points for `percentage`, subunits for `flat`. */
        fun amount(amount: Int) = amount(JsonField.of(amount))

        /**
         * Sets [Builder.amount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amount] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<Int>) = apply { this.amount = amount }

        /**
         * The deduction of this code on this line, in the response currency. The quote rounds each
         * deduction alone. After a currency conversion or an adaptive fee, the sum can differ from
         * the line discount by the rounding of the unit prices.
         */
        fun amountSaved(amountSaved: Long) = amountSaved(JsonField.of(amountSaved))

        /**
         * Sets [Builder.amountSaved] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amountSaved] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun amountSaved(amountSaved: JsonField<Long>) = apply { this.amountSaved = amountSaved }

        fun code(code: String) = code(JsonField.of(code))

        /**
         * Sets [Builder.code] to an arbitrary JSON value.
         *
         * You should usually call [Builder.code] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun code(code: JsonField<String>) = apply { this.code = code }

        fun discountId(discountId: String) = discountId(JsonField.of(discountId))

        /**
         * Sets [Builder.discountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discountId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun discountId(discountId: JsonField<String>) = apply { this.discountId = discountId }

        /** `percentage` or `flat`. */
        fun type(type: DiscountType) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [DiscountType] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonField<DiscountType>) = apply { this.type = type }

        /** The number of cycles of the code. `None` applies to each renewal. */
        fun cycles(cycles: Int?) = cycles(JsonField.ofNullable(cycles))

        /**
         * Alias for [Builder.cycles].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun cycles(cycles: Int) = cycles(cycles as Int?)

        /**
         * Sets [Builder.cycles] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cycles] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cycles(cycles: JsonField<Int>) = apply { this.cycles = cycles }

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
         * Returns an immutable instance of [AppliedDiscount].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .amountSaved()
         * .code()
         * .discountId()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AppliedDiscount =
            AppliedDiscount(
                checkRequired("amount", amount),
                checkRequired("amountSaved", amountSaved),
                checkRequired("code", code),
                checkRequired("discountId", discountId),
                checkRequired("type", type),
                cycles,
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
    fun validate(): AppliedDiscount = apply {
        if (validated) {
            return@apply
        }

        amount()
        amountSaved()
        code()
        discountId()
        type().validate()
        cycles()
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
        (if (amount.asKnown() == null) 0 else 1) +
            (if (amountSaved.asKnown() == null) 0 else 1) +
            (if (code.asKnown() == null) 0 else 1) +
            (if (discountId.asKnown() == null) 0 else 1) +
            (type.asKnown()?.validity() ?: 0) +
            (if (cycles.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AppliedDiscount &&
            amount == other.amount &&
            amountSaved == other.amountSaved &&
            code == other.code &&
            discountId == other.discountId &&
            type == other.type &&
            cycles == other.cycles &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(amount, amountSaved, code, discountId, type, cycles, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AppliedDiscount{amount=$amount, amountSaved=$amountSaved, code=$code, discountId=$discountId, type=$type, cycles=$cycles, additionalProperties=$additionalProperties}"
}
