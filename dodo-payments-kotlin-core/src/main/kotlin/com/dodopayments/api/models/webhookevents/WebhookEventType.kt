// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhookevents

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator

/** Event types for Dodo events */
class WebhookEventType @JsonCreator private constructor(private val value: JsonField<String>) :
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

        val PAYMENT_SUCCEEDED = of("payment.succeeded")

        val PAYMENT_FAILED = of("payment.failed")

        val PAYMENT_PROCESSING = of("payment.processing")

        val PAYMENT_CANCELLED = of("payment.cancelled")

        val REFUND_SUCCEEDED = of("refund.succeeded")

        val REFUND_FAILED = of("refund.failed")

        val DISPUTE_OPENED = of("dispute.opened")

        val DISPUTE_EXPIRED = of("dispute.expired")

        val DISPUTE_ACCEPTED = of("dispute.accepted")

        val DISPUTE_CANCELLED = of("dispute.cancelled")

        val DISPUTE_CHALLENGED = of("dispute.challenged")

        val DISPUTE_WON = of("dispute.won")

        val DISPUTE_LOST = of("dispute.lost")

        val SUBSCRIPTION_ACTIVE = of("subscription.active")

        val SUBSCRIPTION_RENEWED = of("subscription.renewed")

        val SUBSCRIPTION_ON_HOLD = of("subscription.on_hold")

        val SUBSCRIPTION_PAST_DUE = of("subscription.past_due")

        val SUBSCRIPTION_PAUSED = of("subscription.paused")

        val SUBSCRIPTION_UNPAUSED = of("subscription.unpaused")

        val SUBSCRIPTION_CANCELLED = of("subscription.cancelled")

        val SUBSCRIPTION_FAILED = of("subscription.failed")

        val SUBSCRIPTION_EXPIRED = of("subscription.expired")

        val SUBSCRIPTION_PLAN_CHANGED = of("subscription.plan_changed")

        val SUBSCRIPTION_UPDATED = of("subscription.updated")

        val SUBSCRIPTION_UPDATE_PAYMENT_METHOD = of("subscription.update_payment_method")

        val SUBSCRIPTION_PAYMENT_METHOD_INACTIVE = of("subscription.payment_method_inactive")

        val SUBSCRIPTION_UPCOMING_RESUME = of("subscription.upcoming_resume")

        val INVOICE_FINALIZED = of("invoice.finalized")

        val INVOICE_SENT = of("invoice.sent")

        val INVOICE_PAID = of("invoice.paid")

        val INVOICE_PAYMENT_FAILED = of("invoice.payment_failed")

        val INVOICE_PAST_DUE = of("invoice.past_due")

        val INVOICE_REOPENED = of("invoice.reopened")

        val INVOICE_VOIDED = of("invoice.voided")

        val INVOICE_MARKED_UNCOLLECTABLE = of("invoice.marked_uncollectable")

        val LICENSE_KEY_CREATED = of("license_key.created")

        val PAYOUT_CREATED = of("payout.created")

        val PAYOUT_ON_HOLD = of("payout.on_hold")

        val PAYOUT_IN_PROGRESS = of("payout.in_progress")

        val PAYOUT_FAILED = of("payout.failed")

        val PAYOUT_SUCCESS = of("payout.success")

        val CREDIT_ADDED = of("credit.added")

        val CREDIT_DEDUCTED = of("credit.deducted")

        val CREDIT_EXPIRED = of("credit.expired")

        val CREDIT_ROLLED_OVER = of("credit.rolled_over")

        val CREDIT_ROLLOVER_FORFEITED = of("credit.rollover_forfeited")

        val CREDIT_OVERAGE_CHARGED = of("credit.overage_charged")

        val CREDIT_OVERAGE_RESET = of("credit.overage_reset")

        val CREDIT_MANUAL_ADJUSTMENT = of("credit.manual_adjustment")

        val CREDIT_BALANCE_LOW = of("credit.balance_low")

        val CREDIT_AUTO_TOP_UP_SUCCEEDED = of("credit.auto_top_up.succeeded")

        val CREDIT_AUTO_TOP_UP_FAILED = of("credit.auto_top_up.failed")

        val ABANDONED_CHECKOUT_DETECTED = of("abandoned_checkout.detected")

        val ABANDONED_CHECKOUT_RECOVERED = of("abandoned_checkout.recovered")

        val CHECKOUT_SESSION_BLOCKED = of("checkout_session.blocked")

        val CHECKOUT_SESSION_CREATED = of("checkout_session.created")

        val CHECKOUT_SESSION_UPDATED = of("checkout_session.updated")

        val CHECKOUT_SESSION_EXPIRED = of("checkout_session.expired")

        val CUSTOMER_CREATED = of("customer.created")

        val CUSTOMER_UPDATED = of("customer.updated")

        val PRODUCT_CREATED = of("product.created")

        val PRODUCT_UPDATED = of("product.updated")

        val DISCOUNT_CREATED = of("discount.created")

        val DISCOUNT_UPDATED = of("discount.updated")

        val DISCOUNT_DELETED = of("discount.deleted")

        val SUBSCRIPTION_REACTIVATED = of("subscription.reactivated")

        val DUNNING_STARTED = of("dunning.started")

        val DUNNING_RECOVERED = of("dunning.recovered")

        val ENTITLEMENT_GRANT_CREATED = of("entitlement_grant.created")

        val ENTITLEMENT_GRANT_DELIVERED = of("entitlement_grant.delivered")

        val ENTITLEMENT_GRANT_FAILED = of("entitlement_grant.failed")

        val ENTITLEMENT_GRANT_REVOKED = of("entitlement_grant.revoked")

        fun of(value: String) = WebhookEventType(JsonField.of(value))
    }

    /** An enum containing [WebhookEventType]'s known values. */
    enum class Known {
        PAYMENT_SUCCEEDED,
        PAYMENT_FAILED,
        PAYMENT_PROCESSING,
        PAYMENT_CANCELLED,
        REFUND_SUCCEEDED,
        REFUND_FAILED,
        DISPUTE_OPENED,
        DISPUTE_EXPIRED,
        DISPUTE_ACCEPTED,
        DISPUTE_CANCELLED,
        DISPUTE_CHALLENGED,
        DISPUTE_WON,
        DISPUTE_LOST,
        SUBSCRIPTION_ACTIVE,
        SUBSCRIPTION_RENEWED,
        SUBSCRIPTION_ON_HOLD,
        SUBSCRIPTION_PAST_DUE,
        SUBSCRIPTION_PAUSED,
        SUBSCRIPTION_UNPAUSED,
        SUBSCRIPTION_CANCELLED,
        SUBSCRIPTION_FAILED,
        SUBSCRIPTION_EXPIRED,
        SUBSCRIPTION_PLAN_CHANGED,
        SUBSCRIPTION_UPDATED,
        SUBSCRIPTION_UPDATE_PAYMENT_METHOD,
        SUBSCRIPTION_PAYMENT_METHOD_INACTIVE,
        SUBSCRIPTION_UPCOMING_RESUME,
        INVOICE_FINALIZED,
        INVOICE_SENT,
        INVOICE_PAID,
        INVOICE_PAYMENT_FAILED,
        INVOICE_PAST_DUE,
        INVOICE_REOPENED,
        INVOICE_VOIDED,
        INVOICE_MARKED_UNCOLLECTABLE,
        LICENSE_KEY_CREATED,
        PAYOUT_CREATED,
        PAYOUT_ON_HOLD,
        PAYOUT_IN_PROGRESS,
        PAYOUT_FAILED,
        PAYOUT_SUCCESS,
        CREDIT_ADDED,
        CREDIT_DEDUCTED,
        CREDIT_EXPIRED,
        CREDIT_ROLLED_OVER,
        CREDIT_ROLLOVER_FORFEITED,
        CREDIT_OVERAGE_CHARGED,
        CREDIT_OVERAGE_RESET,
        CREDIT_MANUAL_ADJUSTMENT,
        CREDIT_BALANCE_LOW,
        CREDIT_AUTO_TOP_UP_SUCCEEDED,
        CREDIT_AUTO_TOP_UP_FAILED,
        ABANDONED_CHECKOUT_DETECTED,
        ABANDONED_CHECKOUT_RECOVERED,
        CHECKOUT_SESSION_BLOCKED,
        CHECKOUT_SESSION_CREATED,
        CHECKOUT_SESSION_UPDATED,
        CHECKOUT_SESSION_EXPIRED,
        CUSTOMER_CREATED,
        CUSTOMER_UPDATED,
        PRODUCT_CREATED,
        PRODUCT_UPDATED,
        DISCOUNT_CREATED,
        DISCOUNT_UPDATED,
        DISCOUNT_DELETED,
        SUBSCRIPTION_REACTIVATED,
        DUNNING_STARTED,
        DUNNING_RECOVERED,
        ENTITLEMENT_GRANT_CREATED,
        ENTITLEMENT_GRANT_DELIVERED,
        ENTITLEMENT_GRANT_FAILED,
        ENTITLEMENT_GRANT_REVOKED,
    }

    /**
     * An enum containing [WebhookEventType]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [WebhookEventType] can contain an unknown value in a couple of cases:
     *
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     *
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        PAYMENT_SUCCEEDED,
        PAYMENT_FAILED,
        PAYMENT_PROCESSING,
        PAYMENT_CANCELLED,
        REFUND_SUCCEEDED,
        REFUND_FAILED,
        DISPUTE_OPENED,
        DISPUTE_EXPIRED,
        DISPUTE_ACCEPTED,
        DISPUTE_CANCELLED,
        DISPUTE_CHALLENGED,
        DISPUTE_WON,
        DISPUTE_LOST,
        SUBSCRIPTION_ACTIVE,
        SUBSCRIPTION_RENEWED,
        SUBSCRIPTION_ON_HOLD,
        SUBSCRIPTION_PAST_DUE,
        SUBSCRIPTION_PAUSED,
        SUBSCRIPTION_UNPAUSED,
        SUBSCRIPTION_CANCELLED,
        SUBSCRIPTION_FAILED,
        SUBSCRIPTION_EXPIRED,
        SUBSCRIPTION_PLAN_CHANGED,
        SUBSCRIPTION_UPDATED,
        SUBSCRIPTION_UPDATE_PAYMENT_METHOD,
        SUBSCRIPTION_PAYMENT_METHOD_INACTIVE,
        SUBSCRIPTION_UPCOMING_RESUME,
        INVOICE_FINALIZED,
        INVOICE_SENT,
        INVOICE_PAID,
        INVOICE_PAYMENT_FAILED,
        INVOICE_PAST_DUE,
        INVOICE_REOPENED,
        INVOICE_VOIDED,
        INVOICE_MARKED_UNCOLLECTABLE,
        LICENSE_KEY_CREATED,
        PAYOUT_CREATED,
        PAYOUT_ON_HOLD,
        PAYOUT_IN_PROGRESS,
        PAYOUT_FAILED,
        PAYOUT_SUCCESS,
        CREDIT_ADDED,
        CREDIT_DEDUCTED,
        CREDIT_EXPIRED,
        CREDIT_ROLLED_OVER,
        CREDIT_ROLLOVER_FORFEITED,
        CREDIT_OVERAGE_CHARGED,
        CREDIT_OVERAGE_RESET,
        CREDIT_MANUAL_ADJUSTMENT,
        CREDIT_BALANCE_LOW,
        CREDIT_AUTO_TOP_UP_SUCCEEDED,
        CREDIT_AUTO_TOP_UP_FAILED,
        ABANDONED_CHECKOUT_DETECTED,
        ABANDONED_CHECKOUT_RECOVERED,
        CHECKOUT_SESSION_BLOCKED,
        CHECKOUT_SESSION_CREATED,
        CHECKOUT_SESSION_UPDATED,
        CHECKOUT_SESSION_EXPIRED,
        CUSTOMER_CREATED,
        CUSTOMER_UPDATED,
        PRODUCT_CREATED,
        PRODUCT_UPDATED,
        DISCOUNT_CREATED,
        DISCOUNT_UPDATED,
        DISCOUNT_DELETED,
        SUBSCRIPTION_REACTIVATED,
        DUNNING_STARTED,
        DUNNING_RECOVERED,
        ENTITLEMENT_GRANT_CREATED,
        ENTITLEMENT_GRANT_DELIVERED,
        ENTITLEMENT_GRANT_FAILED,
        ENTITLEMENT_GRANT_REVOKED,
        /**
         * An enum member indicating that [WebhookEventType] was instantiated with an unknown value.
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
            PAYMENT_SUCCEEDED -> Value.PAYMENT_SUCCEEDED
            PAYMENT_FAILED -> Value.PAYMENT_FAILED
            PAYMENT_PROCESSING -> Value.PAYMENT_PROCESSING
            PAYMENT_CANCELLED -> Value.PAYMENT_CANCELLED
            REFUND_SUCCEEDED -> Value.REFUND_SUCCEEDED
            REFUND_FAILED -> Value.REFUND_FAILED
            DISPUTE_OPENED -> Value.DISPUTE_OPENED
            DISPUTE_EXPIRED -> Value.DISPUTE_EXPIRED
            DISPUTE_ACCEPTED -> Value.DISPUTE_ACCEPTED
            DISPUTE_CANCELLED -> Value.DISPUTE_CANCELLED
            DISPUTE_CHALLENGED -> Value.DISPUTE_CHALLENGED
            DISPUTE_WON -> Value.DISPUTE_WON
            DISPUTE_LOST -> Value.DISPUTE_LOST
            SUBSCRIPTION_ACTIVE -> Value.SUBSCRIPTION_ACTIVE
            SUBSCRIPTION_RENEWED -> Value.SUBSCRIPTION_RENEWED
            SUBSCRIPTION_ON_HOLD -> Value.SUBSCRIPTION_ON_HOLD
            SUBSCRIPTION_PAST_DUE -> Value.SUBSCRIPTION_PAST_DUE
            SUBSCRIPTION_PAUSED -> Value.SUBSCRIPTION_PAUSED
            SUBSCRIPTION_UNPAUSED -> Value.SUBSCRIPTION_UNPAUSED
            SUBSCRIPTION_CANCELLED -> Value.SUBSCRIPTION_CANCELLED
            SUBSCRIPTION_FAILED -> Value.SUBSCRIPTION_FAILED
            SUBSCRIPTION_EXPIRED -> Value.SUBSCRIPTION_EXPIRED
            SUBSCRIPTION_PLAN_CHANGED -> Value.SUBSCRIPTION_PLAN_CHANGED
            SUBSCRIPTION_UPDATED -> Value.SUBSCRIPTION_UPDATED
            SUBSCRIPTION_UPDATE_PAYMENT_METHOD -> Value.SUBSCRIPTION_UPDATE_PAYMENT_METHOD
            SUBSCRIPTION_PAYMENT_METHOD_INACTIVE -> Value.SUBSCRIPTION_PAYMENT_METHOD_INACTIVE
            SUBSCRIPTION_UPCOMING_RESUME -> Value.SUBSCRIPTION_UPCOMING_RESUME
            INVOICE_FINALIZED -> Value.INVOICE_FINALIZED
            INVOICE_SENT -> Value.INVOICE_SENT
            INVOICE_PAID -> Value.INVOICE_PAID
            INVOICE_PAYMENT_FAILED -> Value.INVOICE_PAYMENT_FAILED
            INVOICE_PAST_DUE -> Value.INVOICE_PAST_DUE
            INVOICE_REOPENED -> Value.INVOICE_REOPENED
            INVOICE_VOIDED -> Value.INVOICE_VOIDED
            INVOICE_MARKED_UNCOLLECTABLE -> Value.INVOICE_MARKED_UNCOLLECTABLE
            LICENSE_KEY_CREATED -> Value.LICENSE_KEY_CREATED
            PAYOUT_CREATED -> Value.PAYOUT_CREATED
            PAYOUT_ON_HOLD -> Value.PAYOUT_ON_HOLD
            PAYOUT_IN_PROGRESS -> Value.PAYOUT_IN_PROGRESS
            PAYOUT_FAILED -> Value.PAYOUT_FAILED
            PAYOUT_SUCCESS -> Value.PAYOUT_SUCCESS
            CREDIT_ADDED -> Value.CREDIT_ADDED
            CREDIT_DEDUCTED -> Value.CREDIT_DEDUCTED
            CREDIT_EXPIRED -> Value.CREDIT_EXPIRED
            CREDIT_ROLLED_OVER -> Value.CREDIT_ROLLED_OVER
            CREDIT_ROLLOVER_FORFEITED -> Value.CREDIT_ROLLOVER_FORFEITED
            CREDIT_OVERAGE_CHARGED -> Value.CREDIT_OVERAGE_CHARGED
            CREDIT_OVERAGE_RESET -> Value.CREDIT_OVERAGE_RESET
            CREDIT_MANUAL_ADJUSTMENT -> Value.CREDIT_MANUAL_ADJUSTMENT
            CREDIT_BALANCE_LOW -> Value.CREDIT_BALANCE_LOW
            CREDIT_AUTO_TOP_UP_SUCCEEDED -> Value.CREDIT_AUTO_TOP_UP_SUCCEEDED
            CREDIT_AUTO_TOP_UP_FAILED -> Value.CREDIT_AUTO_TOP_UP_FAILED
            ABANDONED_CHECKOUT_DETECTED -> Value.ABANDONED_CHECKOUT_DETECTED
            ABANDONED_CHECKOUT_RECOVERED -> Value.ABANDONED_CHECKOUT_RECOVERED
            CHECKOUT_SESSION_BLOCKED -> Value.CHECKOUT_SESSION_BLOCKED
            CHECKOUT_SESSION_CREATED -> Value.CHECKOUT_SESSION_CREATED
            CHECKOUT_SESSION_UPDATED -> Value.CHECKOUT_SESSION_UPDATED
            CHECKOUT_SESSION_EXPIRED -> Value.CHECKOUT_SESSION_EXPIRED
            CUSTOMER_CREATED -> Value.CUSTOMER_CREATED
            CUSTOMER_UPDATED -> Value.CUSTOMER_UPDATED
            PRODUCT_CREATED -> Value.PRODUCT_CREATED
            PRODUCT_UPDATED -> Value.PRODUCT_UPDATED
            DISCOUNT_CREATED -> Value.DISCOUNT_CREATED
            DISCOUNT_UPDATED -> Value.DISCOUNT_UPDATED
            DISCOUNT_DELETED -> Value.DISCOUNT_DELETED
            SUBSCRIPTION_REACTIVATED -> Value.SUBSCRIPTION_REACTIVATED
            DUNNING_STARTED -> Value.DUNNING_STARTED
            DUNNING_RECOVERED -> Value.DUNNING_RECOVERED
            ENTITLEMENT_GRANT_CREATED -> Value.ENTITLEMENT_GRANT_CREATED
            ENTITLEMENT_GRANT_DELIVERED -> Value.ENTITLEMENT_GRANT_DELIVERED
            ENTITLEMENT_GRANT_FAILED -> Value.ENTITLEMENT_GRANT_FAILED
            ENTITLEMENT_GRANT_REVOKED -> Value.ENTITLEMENT_GRANT_REVOKED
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
            PAYMENT_SUCCEEDED -> Known.PAYMENT_SUCCEEDED
            PAYMENT_FAILED -> Known.PAYMENT_FAILED
            PAYMENT_PROCESSING -> Known.PAYMENT_PROCESSING
            PAYMENT_CANCELLED -> Known.PAYMENT_CANCELLED
            REFUND_SUCCEEDED -> Known.REFUND_SUCCEEDED
            REFUND_FAILED -> Known.REFUND_FAILED
            DISPUTE_OPENED -> Known.DISPUTE_OPENED
            DISPUTE_EXPIRED -> Known.DISPUTE_EXPIRED
            DISPUTE_ACCEPTED -> Known.DISPUTE_ACCEPTED
            DISPUTE_CANCELLED -> Known.DISPUTE_CANCELLED
            DISPUTE_CHALLENGED -> Known.DISPUTE_CHALLENGED
            DISPUTE_WON -> Known.DISPUTE_WON
            DISPUTE_LOST -> Known.DISPUTE_LOST
            SUBSCRIPTION_ACTIVE -> Known.SUBSCRIPTION_ACTIVE
            SUBSCRIPTION_RENEWED -> Known.SUBSCRIPTION_RENEWED
            SUBSCRIPTION_ON_HOLD -> Known.SUBSCRIPTION_ON_HOLD
            SUBSCRIPTION_PAST_DUE -> Known.SUBSCRIPTION_PAST_DUE
            SUBSCRIPTION_PAUSED -> Known.SUBSCRIPTION_PAUSED
            SUBSCRIPTION_UNPAUSED -> Known.SUBSCRIPTION_UNPAUSED
            SUBSCRIPTION_CANCELLED -> Known.SUBSCRIPTION_CANCELLED
            SUBSCRIPTION_FAILED -> Known.SUBSCRIPTION_FAILED
            SUBSCRIPTION_EXPIRED -> Known.SUBSCRIPTION_EXPIRED
            SUBSCRIPTION_PLAN_CHANGED -> Known.SUBSCRIPTION_PLAN_CHANGED
            SUBSCRIPTION_UPDATED -> Known.SUBSCRIPTION_UPDATED
            SUBSCRIPTION_UPDATE_PAYMENT_METHOD -> Known.SUBSCRIPTION_UPDATE_PAYMENT_METHOD
            SUBSCRIPTION_PAYMENT_METHOD_INACTIVE -> Known.SUBSCRIPTION_PAYMENT_METHOD_INACTIVE
            SUBSCRIPTION_UPCOMING_RESUME -> Known.SUBSCRIPTION_UPCOMING_RESUME
            INVOICE_FINALIZED -> Known.INVOICE_FINALIZED
            INVOICE_SENT -> Known.INVOICE_SENT
            INVOICE_PAID -> Known.INVOICE_PAID
            INVOICE_PAYMENT_FAILED -> Known.INVOICE_PAYMENT_FAILED
            INVOICE_PAST_DUE -> Known.INVOICE_PAST_DUE
            INVOICE_REOPENED -> Known.INVOICE_REOPENED
            INVOICE_VOIDED -> Known.INVOICE_VOIDED
            INVOICE_MARKED_UNCOLLECTABLE -> Known.INVOICE_MARKED_UNCOLLECTABLE
            LICENSE_KEY_CREATED -> Known.LICENSE_KEY_CREATED
            PAYOUT_CREATED -> Known.PAYOUT_CREATED
            PAYOUT_ON_HOLD -> Known.PAYOUT_ON_HOLD
            PAYOUT_IN_PROGRESS -> Known.PAYOUT_IN_PROGRESS
            PAYOUT_FAILED -> Known.PAYOUT_FAILED
            PAYOUT_SUCCESS -> Known.PAYOUT_SUCCESS
            CREDIT_ADDED -> Known.CREDIT_ADDED
            CREDIT_DEDUCTED -> Known.CREDIT_DEDUCTED
            CREDIT_EXPIRED -> Known.CREDIT_EXPIRED
            CREDIT_ROLLED_OVER -> Known.CREDIT_ROLLED_OVER
            CREDIT_ROLLOVER_FORFEITED -> Known.CREDIT_ROLLOVER_FORFEITED
            CREDIT_OVERAGE_CHARGED -> Known.CREDIT_OVERAGE_CHARGED
            CREDIT_OVERAGE_RESET -> Known.CREDIT_OVERAGE_RESET
            CREDIT_MANUAL_ADJUSTMENT -> Known.CREDIT_MANUAL_ADJUSTMENT
            CREDIT_BALANCE_LOW -> Known.CREDIT_BALANCE_LOW
            CREDIT_AUTO_TOP_UP_SUCCEEDED -> Known.CREDIT_AUTO_TOP_UP_SUCCEEDED
            CREDIT_AUTO_TOP_UP_FAILED -> Known.CREDIT_AUTO_TOP_UP_FAILED
            ABANDONED_CHECKOUT_DETECTED -> Known.ABANDONED_CHECKOUT_DETECTED
            ABANDONED_CHECKOUT_RECOVERED -> Known.ABANDONED_CHECKOUT_RECOVERED
            CHECKOUT_SESSION_BLOCKED -> Known.CHECKOUT_SESSION_BLOCKED
            CHECKOUT_SESSION_CREATED -> Known.CHECKOUT_SESSION_CREATED
            CHECKOUT_SESSION_UPDATED -> Known.CHECKOUT_SESSION_UPDATED
            CHECKOUT_SESSION_EXPIRED -> Known.CHECKOUT_SESSION_EXPIRED
            CUSTOMER_CREATED -> Known.CUSTOMER_CREATED
            CUSTOMER_UPDATED -> Known.CUSTOMER_UPDATED
            PRODUCT_CREATED -> Known.PRODUCT_CREATED
            PRODUCT_UPDATED -> Known.PRODUCT_UPDATED
            DISCOUNT_CREATED -> Known.DISCOUNT_CREATED
            DISCOUNT_UPDATED -> Known.DISCOUNT_UPDATED
            DISCOUNT_DELETED -> Known.DISCOUNT_DELETED
            SUBSCRIPTION_REACTIVATED -> Known.SUBSCRIPTION_REACTIVATED
            DUNNING_STARTED -> Known.DUNNING_STARTED
            DUNNING_RECOVERED -> Known.DUNNING_RECOVERED
            ENTITLEMENT_GRANT_CREATED -> Known.ENTITLEMENT_GRANT_CREATED
            ENTITLEMENT_GRANT_DELIVERED -> Known.ENTITLEMENT_GRANT_DELIVERED
            ENTITLEMENT_GRANT_FAILED -> Known.ENTITLEMENT_GRANT_FAILED
            ENTITLEMENT_GRANT_REVOKED -> Known.ENTITLEMENT_GRANT_REVOKED
            else -> throw DodoPaymentsInvalidDataException("Unknown WebhookEventType: $value")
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
    fun validate(): WebhookEventType = apply {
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

        return other is WebhookEventType && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
