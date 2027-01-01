// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator

/** The type of an evidence file. */
class EvidenceFileType @JsonCreator private constructor(private val value: JsonField<String>) :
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

        val RECEIPT = of("receipt")

        val CUSTOMER_COMMUNICATION = of("customer_communication")

        val SHIPPING_DOCUMENTATION = of("shipping_documentation")

        val SERVICE_DOCUMENTATION = of("service_documentation")

        val REFUND_POLICY = of("refund_policy")

        val CANCELLATION_POLICY = of("cancellation_policy")

        val TERMS_OF_SERVICE = of("terms_of_service")

        val ACCESS_ACTIVITY_LOG = of("access_activity_log")

        val OTHER = of("other")

        fun of(value: String) = EvidenceFileType(JsonField.of(value))
    }

    /** An enum containing [EvidenceFileType]'s known values. */
    enum class Known {
        RECEIPT,
        CUSTOMER_COMMUNICATION,
        SHIPPING_DOCUMENTATION,
        SERVICE_DOCUMENTATION,
        REFUND_POLICY,
        CANCELLATION_POLICY,
        TERMS_OF_SERVICE,
        ACCESS_ACTIVITY_LOG,
        OTHER,
    }

    /**
     * An enum containing [EvidenceFileType]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [EvidenceFileType] can contain an unknown value in a couple of cases:
     *
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     *
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        RECEIPT,
        CUSTOMER_COMMUNICATION,
        SHIPPING_DOCUMENTATION,
        SERVICE_DOCUMENTATION,
        REFUND_POLICY,
        CANCELLATION_POLICY,
        TERMS_OF_SERVICE,
        ACCESS_ACTIVITY_LOG,
        OTHER,
        /**
         * An enum member indicating that [EvidenceFileType] was instantiated with an unknown value.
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
            RECEIPT -> Value.RECEIPT
            CUSTOMER_COMMUNICATION -> Value.CUSTOMER_COMMUNICATION
            SHIPPING_DOCUMENTATION -> Value.SHIPPING_DOCUMENTATION
            SERVICE_DOCUMENTATION -> Value.SERVICE_DOCUMENTATION
            REFUND_POLICY -> Value.REFUND_POLICY
            CANCELLATION_POLICY -> Value.CANCELLATION_POLICY
            TERMS_OF_SERVICE -> Value.TERMS_OF_SERVICE
            ACCESS_ACTIVITY_LOG -> Value.ACCESS_ACTIVITY_LOG
            OTHER -> Value.OTHER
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
            RECEIPT -> Known.RECEIPT
            CUSTOMER_COMMUNICATION -> Known.CUSTOMER_COMMUNICATION
            SHIPPING_DOCUMENTATION -> Known.SHIPPING_DOCUMENTATION
            SERVICE_DOCUMENTATION -> Known.SERVICE_DOCUMENTATION
            REFUND_POLICY -> Known.REFUND_POLICY
            CANCELLATION_POLICY -> Known.CANCELLATION_POLICY
            TERMS_OF_SERVICE -> Known.TERMS_OF_SERVICE
            ACCESS_ACTIVITY_LOG -> Known.ACCESS_ACTIVITY_LOG
            OTHER -> Known.OTHER
            else -> throw DodoPaymentsInvalidDataException("Unknown EvidenceFileType: $value")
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
    fun validate(): EvidenceFileType = apply {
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

        return other is EvidenceFileType && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
