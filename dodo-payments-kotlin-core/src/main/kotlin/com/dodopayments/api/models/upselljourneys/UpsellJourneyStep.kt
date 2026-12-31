// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class UpsellJourneyStep
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val createdAt: JsonField<OffsetDateTime>,
    private val currency: JsonField<Currency>,
    private val offerId: JsonField<String>,
    private val outcome: JsonField<UpsellStepOutcome>,
    private val paymentIds: JsonField<List<String>>,
    private val seq: JsonField<Int>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val payMode: JsonField<UpsellPayMode>,
    private val quoteTotal: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<Currency> = JsonMissing.of(),
        @JsonProperty("offer_id") @ExcludeMissing offerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("outcome")
        @ExcludeMissing
        outcome: JsonField<UpsellStepOutcome> = JsonMissing.of(),
        @JsonProperty("payment_ids")
        @ExcludeMissing
        paymentIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("seq") @ExcludeMissing seq: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("pay_mode")
        @ExcludeMissing
        payMode: JsonField<UpsellPayMode> = JsonMissing.of(),
        @JsonProperty("quote_total") @ExcludeMissing quoteTotal: JsonField<Long> = JsonMissing.of(),
    ) : this(
        createdAt,
        currency,
        offerId,
        outcome,
        paymentIds,
        seq,
        updatedAt,
        payMode,
        quoteTotal,
        mutableMapOf(),
    )

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The currency of the first payment.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currency(): Currency = currency.getRequired("currency")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun offerId(): String = offerId.getRequired("offer_id")

    /**
     * The state of one offer in a journey.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun outcome(): UpsellStepOutcome = outcome.getRequired("outcome")

    /**
     * Each payment of the offer, also a failed one. The oldest comes first.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentIds(): List<String> = paymentIds.getRequired("payment_ids")

    /**
     * The position of the offer in the journey. The first offer has `1`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun seq(): Int = seq.getRequired("seq")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * `null` for an offer that the customer did not see.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun payMode(): UpsellPayMode? = payMode.getNullable("pay_mode")

    /**
     * The price that the customer saw, with tax, in the smallest unit of `currency`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun quoteTotal(): Long? = quoteTotal.getNullable("quote_total")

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
     * Returns the raw JSON value of [offerId].
     *
     * Unlike [offerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offer_id") @ExcludeMissing fun _offerId(): JsonField<String> = offerId

    /**
     * Returns the raw JSON value of [outcome].
     *
     * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outcome") @ExcludeMissing fun _outcome(): JsonField<UpsellStepOutcome> = outcome

    /**
     * Returns the raw JSON value of [paymentIds].
     *
     * Unlike [paymentIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_ids")
    @ExcludeMissing
    fun _paymentIds(): JsonField<List<String>> = paymentIds

    /**
     * Returns the raw JSON value of [seq].
     *
     * Unlike [seq], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("seq") @ExcludeMissing fun _seq(): JsonField<Int> = seq

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [payMode].
     *
     * Unlike [payMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("pay_mode") @ExcludeMissing fun _payMode(): JsonField<UpsellPayMode> = payMode

    /**
     * Returns the raw JSON value of [quoteTotal].
     *
     * Unlike [quoteTotal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("quote_total") @ExcludeMissing fun _quoteTotal(): JsonField<Long> = quoteTotal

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
         * Returns a mutable builder for constructing an instance of [UpsellJourneyStep].
         *
         * The following fields are required:
         * ```kotlin
         * .createdAt()
         * .currency()
         * .offerId()
         * .outcome()
         * .paymentIds()
         * .seq()
         * .updatedAt()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellJourneyStep]. */
    class Builder internal constructor() {

        private var createdAt: JsonField<OffsetDateTime>? = null
        private var currency: JsonField<Currency>? = null
        private var offerId: JsonField<String>? = null
        private var outcome: JsonField<UpsellStepOutcome>? = null
        private var paymentIds: JsonField<MutableList<String>>? = null
        private var seq: JsonField<Int>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var payMode: JsonField<UpsellPayMode> = JsonMissing.of()
        private var quoteTotal: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellJourneyStep: UpsellJourneyStep) = apply {
            createdAt = upsellJourneyStep.createdAt
            currency = upsellJourneyStep.currency
            offerId = upsellJourneyStep.offerId
            outcome = upsellJourneyStep.outcome
            paymentIds = upsellJourneyStep.paymentIds.map { it.toMutableList() }
            seq = upsellJourneyStep.seq
            updatedAt = upsellJourneyStep.updatedAt
            payMode = upsellJourneyStep.payMode
            quoteTotal = upsellJourneyStep.quoteTotal
            additionalProperties = upsellJourneyStep.additionalProperties.toMutableMap()
        }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The currency of the first payment. */
        fun currency(currency: Currency) = currency(JsonField.of(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [Currency] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

        fun offerId(offerId: String) = offerId(JsonField.of(offerId))

        /**
         * Sets [Builder.offerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offerId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun offerId(offerId: JsonField<String>) = apply { this.offerId = offerId }

        /** The state of one offer in a journey. */
        fun outcome(outcome: UpsellStepOutcome) = outcome(JsonField.of(outcome))

        /**
         * Sets [Builder.outcome] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcome] with a well-typed [UpsellStepOutcome] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outcome(outcome: JsonField<UpsellStepOutcome>) = apply { this.outcome = outcome }

        /** Each payment of the offer, also a failed one. The oldest comes first. */
        fun paymentIds(paymentIds: List<String>) = paymentIds(JsonField.of(paymentIds))

        /**
         * Sets [Builder.paymentIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun paymentIds(paymentIds: JsonField<List<String>>) = apply {
            this.paymentIds = paymentIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [paymentIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPaymentId(paymentId: String) = apply {
            paymentIds =
                (paymentIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("paymentIds", it).add(paymentId)
                }
        }

        /** The position of the offer in the journey. The first offer has `1`. */
        fun seq(seq: Int) = seq(JsonField.of(seq))

        /**
         * Sets [Builder.seq] to an arbitrary JSON value.
         *
         * You should usually call [Builder.seq] with a well-typed [Int] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun seq(seq: JsonField<Int>) = apply { this.seq = seq }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** `null` for an offer that the customer did not see. */
        fun payMode(payMode: UpsellPayMode?) = payMode(JsonField.ofNullable(payMode))

        /**
         * Sets [Builder.payMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.payMode] with a well-typed [UpsellPayMode] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun payMode(payMode: JsonField<UpsellPayMode>) = apply { this.payMode = payMode }

        /** The price that the customer saw, with tax, in the smallest unit of `currency`. */
        fun quoteTotal(quoteTotal: Long?) = quoteTotal(JsonField.ofNullable(quoteTotal))

        /**
         * Alias for [Builder.quoteTotal].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun quoteTotal(quoteTotal: Long) = quoteTotal(quoteTotal as Long?)

        /**
         * Sets [Builder.quoteTotal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.quoteTotal] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun quoteTotal(quoteTotal: JsonField<Long>) = apply { this.quoteTotal = quoteTotal }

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
         * Returns an immutable instance of [UpsellJourneyStep].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .createdAt()
         * .currency()
         * .offerId()
         * .outcome()
         * .paymentIds()
         * .seq()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellJourneyStep =
            UpsellJourneyStep(
                checkRequired("createdAt", createdAt),
                checkRequired("currency", currency),
                checkRequired("offerId", offerId),
                checkRequired("outcome", outcome),
                checkRequired("paymentIds", paymentIds).map { it.toImmutable() },
                checkRequired("seq", seq),
                checkRequired("updatedAt", updatedAt),
                payMode,
                quoteTotal,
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
    fun validate(): UpsellJourneyStep = apply {
        if (validated) {
            return@apply
        }

        createdAt()
        currency().validate()
        offerId()
        outcome().validate()
        paymentIds()
        seq()
        updatedAt()
        payMode()?.validate()
        quoteTotal()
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
        (if (createdAt.asKnown() == null) 0 else 1) +
            (currency.asKnown()?.validity() ?: 0) +
            (if (offerId.asKnown() == null) 0 else 1) +
            (outcome.asKnown()?.validity() ?: 0) +
            (paymentIds.asKnown()?.size ?: 0) +
            (if (seq.asKnown() == null) 0 else 1) +
            (if (updatedAt.asKnown() == null) 0 else 1) +
            (payMode.asKnown()?.validity() ?: 0) +
            (if (quoteTotal.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellJourneyStep &&
            createdAt == other.createdAt &&
            currency == other.currency &&
            offerId == other.offerId &&
            outcome == other.outcome &&
            paymentIds == other.paymentIds &&
            seq == other.seq &&
            updatedAt == other.updatedAt &&
            payMode == other.payMode &&
            quoteTotal == other.quoteTotal &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            createdAt,
            currency,
            offerId,
            outcome,
            paymentIds,
            seq,
            updatedAt,
            payMode,
            quoteTotal,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellJourneyStep{createdAt=$createdAt, currency=$currency, offerId=$offerId, outcome=$outcome, paymentIds=$paymentIds, seq=$seq, updatedAt=$updatedAt, payMode=$payMode, quoteTotal=$quoteTotal, additionalProperties=$additionalProperties}"
}
