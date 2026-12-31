// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator

/** The state of one offer in a journey. */
class UpsellStepOutcome @JsonCreator private constructor(private val value: JsonField<String>) :
    Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        val SHOWN = of("shown")

        val SKIPPED = of("skipped")

        val PAYING = of("paying")

        val PROCESSING = of("processing")

        val ACCEPTED = of("accepted")

        val DECLINED = of("declined")

        val TIMED_OUT = of("timed_out")

        val FAILED = of("failed")

        fun of(value: String) = UpsellStepOutcome(JsonField.of(value))
    }

    /** An enum containing [UpsellStepOutcome]'s known values. */
    enum class Known {
        SHOWN,
        SKIPPED,
        PAYING,
        PROCESSING,
        ACCEPTED,
        DECLINED,
        TIMED_OUT,
        FAILED,
    }

    /**
     * An enum containing [UpsellStepOutcome]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [UpsellStepOutcome] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        SHOWN,
        SKIPPED,
        PAYING,
        PROCESSING,
        ACCEPTED,
        DECLINED,
        TIMED_OUT,
        FAILED,
        /**
         * An enum member indicating that [UpsellStepOutcome] was instantiated with an unknown
         * value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            SHOWN -> Value.SHOWN
            SKIPPED -> Value.SKIPPED
            PAYING -> Value.PAYING
            PROCESSING -> Value.PROCESSING
            ACCEPTED -> Value.ACCEPTED
            DECLINED -> Value.DECLINED
            TIMED_OUT -> Value.TIMED_OUT
            FAILED -> Value.FAILED
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
     *   member.
     */
    fun known(): Known =
        when (this) {
            SHOWN -> Known.SHOWN
            SKIPPED -> Known.SKIPPED
            PAYING -> Known.PAYING
            PROCESSING -> Known.PROCESSING
            ACCEPTED -> Known.ACCEPTED
            DECLINED -> Known.DECLINED
            TIMED_OUT -> Known.TIMED_OUT
            FAILED -> Known.FAILED
            else -> throw DodoPaymentsInvalidDataException("Unknown UpsellStepOutcome: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
     *   expected primitive type.
     */
    fun asString(): String =
        _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): UpsellStepOutcome = apply {
        if (validated) {
            return@apply
        }

        known()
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
    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellStepOutcome && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
