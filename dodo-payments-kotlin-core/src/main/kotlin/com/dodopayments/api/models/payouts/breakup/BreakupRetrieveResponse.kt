// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payouts.breakup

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

/**
 * Payout breakup aggregated by event type, with amounts in the payout's currency.
 *
 * The rows sum to the payout amount. The last row can be `unattributed`, which is not a ledger
 * event type. It holds the payout amount less the entries that fund it, and it takes either sign:
 * - Positive: the entries come to less than the payout, so the payout drew on the balance an
 *   earlier cycle left over. A cycle of refunds and disputes produces a large positive value.
 * - Negative: the entries come to more than the payout, and the remainder funds a later payout.
 *   This is the common case, for two reasons. The walk that claims the entries stops at the first
 *   one that reaches its target, so it passes the target by part of an entry. The target is also
 *   the gross debit, which holds the payout fee, and the fee is not a line here.
 *
 * The row is absent when the two are equal.
 */
class BreakupRetrieveResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val eventType: JsonField<String>,
    private val total: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("event_type") @ExcludeMissing eventType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("total") @ExcludeMissing total: JsonField<Long> = JsonMissing.of(),
    ) : this(eventType, total, mutableMapOf())

    /**
     * The type of balance ledger event (e.g., "payment", "refund", "dispute", "payment_fees"), or
     * `unattributed` for the payout amount the entries do not account for. A settlement batch
     * payout shows `carried_over` for its opening balance and the older entries up to the last
     * earlier payout.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun eventType(): String = eventType.getRequired("event_type")

    /**
     * Total amount for this event type in the payout's currency, in that currency's smallest unit
     * (cents for USD, yen for JPY, fils for KWD).
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun total(): Long = total.getRequired("total")

    /**
     * Returns the raw JSON value of [eventType].
     *
     * Unlike [eventType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event_type") @ExcludeMissing fun _eventType(): JsonField<String> = eventType

    /**
     * Returns the raw JSON value of [total].
     *
     * Unlike [total], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("total") @ExcludeMissing fun _total(): JsonField<Long> = total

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
         * Returns a mutable builder for constructing an instance of [BreakupRetrieveResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .eventType()
         * .total()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [BreakupRetrieveResponse]. */
    class Builder internal constructor() {

        private var eventType: JsonField<String>? = null
        private var total: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(breakupRetrieveResponse: BreakupRetrieveResponse) = apply {
            eventType = breakupRetrieveResponse.eventType
            total = breakupRetrieveResponse.total
            additionalProperties = breakupRetrieveResponse.additionalProperties.toMutableMap()
        }

        /**
         * The type of balance ledger event (e.g., "payment", "refund", "dispute", "payment_fees"),
         * or `unattributed` for the payout amount the entries do not account for. A settlement
         * batch payout shows `carried_over` for its opening balance and the older entries up to the
         * last earlier payout.
         */
        fun eventType(eventType: String) = eventType(JsonField.of(eventType))

        /**
         * Sets [Builder.eventType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun eventType(eventType: JsonField<String>) = apply { this.eventType = eventType }

        /**
         * Total amount for this event type in the payout's currency, in that currency's smallest
         * unit (cents for USD, yen for JPY, fils for KWD).
         */
        fun total(total: Long) = total(JsonField.of(total))

        /**
         * Sets [Builder.total] to an arbitrary JSON value.
         *
         * You should usually call [Builder.total] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun total(total: JsonField<Long>) = apply { this.total = total }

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
         * Returns an immutable instance of [BreakupRetrieveResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .eventType()
         * .total()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BreakupRetrieveResponse =
            BreakupRetrieveResponse(
                checkRequired("eventType", eventType),
                checkRequired("total", total),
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
    fun validate(): BreakupRetrieveResponse = apply {
        if (validated) {
            return@apply
        }

        eventType()
        total()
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
        (if (eventType.asKnown() == null) 0 else 1) + (if (total.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BreakupRetrieveResponse &&
            eventType == other.eventType &&
            total == other.total &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(eventType, total, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BreakupRetrieveResponse{eventType=$eventType, total=$total, additionalProperties=$additionalProperties}"
}
