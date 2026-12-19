// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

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
import java.time.LocalDate
import java.util.Collections
import java.util.Objects

/** One block of renewals at the same amount. A new block starts each time a code ends. */
class FuturePayment
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val amount: JsonField<Long>,
    private val startsAt: JsonField<LocalDate>,
    private val tax: JsonField<Long>,
    private val cycles: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("amount") @ExcludeMissing amount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("starts_at")
        @ExcludeMissing
        startsAt: JsonField<LocalDate> = JsonMissing.of(),
        @JsonProperty("tax") @ExcludeMissing tax: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("cycles") @ExcludeMissing cycles: JsonField<Int> = JsonMissing.of(),
    ) : this(amount, startsAt, tax, cycles, mutableMapOf())

    /**
     * The amount of each renewal, including tax, in the response currency. A block after a code
     * ends is an estimate: that renewal can round the price again, for example to a charm price.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amount(): Long = amount.getRequired("amount")

    /**
     * The date of the first renewal of the block.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun startsAt(): LocalDate = startsAt.getRequired("starts_at")

    /**
     * The tax in `amount`. It is an estimate when `amount` is an estimate.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun tax(): Long = tax.getRequired("tax")

    /**
     * The number of renewals at this amount. `None` has no end.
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
    @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Long> = amount

    /**
     * Returns the raw JSON value of [startsAt].
     *
     * Unlike [startsAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("starts_at") @ExcludeMissing fun _startsAt(): JsonField<LocalDate> = startsAt

    /**
     * Returns the raw JSON value of [tax].
     *
     * Unlike [tax], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tax") @ExcludeMissing fun _tax(): JsonField<Long> = tax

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
         * Returns a mutable builder for constructing an instance of [FuturePayment].
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .startsAt()
         * .tax()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [FuturePayment]. */
    class Builder internal constructor() {

        private var amount: JsonField<Long>? = null
        private var startsAt: JsonField<LocalDate>? = null
        private var tax: JsonField<Long>? = null
        private var cycles: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(futurePayment: FuturePayment) = apply {
            amount = futurePayment.amount
            startsAt = futurePayment.startsAt
            tax = futurePayment.tax
            cycles = futurePayment.cycles
            additionalProperties = futurePayment.additionalProperties.toMutableMap()
        }

        /**
         * The amount of each renewal, including tax, in the response currency. A block after a code
         * ends is an estimate: that renewal can round the price again, for example to a charm
         * price.
         */
        fun amount(amount: Long) = amount(JsonField.of(amount))

        /**
         * Sets [Builder.amount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amount] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<Long>) = apply { this.amount = amount }

        /** The date of the first renewal of the block. */
        fun startsAt(startsAt: LocalDate) = startsAt(JsonField.of(startsAt))

        /**
         * Sets [Builder.startsAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startsAt] with a well-typed [LocalDate] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun startsAt(startsAt: JsonField<LocalDate>) = apply { this.startsAt = startsAt }

        /** The tax in `amount`. It is an estimate when `amount` is an estimate. */
        fun tax(tax: Long) = tax(JsonField.of(tax))

        /**
         * Sets [Builder.tax] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tax] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tax(tax: JsonField<Long>) = apply { this.tax = tax }

        /** The number of renewals at this amount. `None` has no end. */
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
         * Returns an immutable instance of [FuturePayment].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .startsAt()
         * .tax()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): FuturePayment =
            FuturePayment(
                checkRequired("amount", amount),
                checkRequired("startsAt", startsAt),
                checkRequired("tax", tax),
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
    fun validate(): FuturePayment = apply {
        if (validated) {
            return@apply
        }

        amount()
        startsAt()
        tax()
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
            (if (startsAt.asKnown() == null) 0 else 1) +
            (if (tax.asKnown() == null) 0 else 1) +
            (if (cycles.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FuturePayment &&
            amount == other.amount &&
            startsAt == other.startsAt &&
            tax == other.tax &&
            cycles == other.cycles &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(amount, startsAt, tax, cycles, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "FuturePayment{amount=$amount, startsAt=$startsAt, tax=$tax, cycles=$cycles, additionalProperties=$additionalProperties}"
}
