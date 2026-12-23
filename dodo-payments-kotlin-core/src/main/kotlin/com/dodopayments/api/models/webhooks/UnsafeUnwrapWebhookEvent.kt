// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.BaseDeserializer
import com.dodopayments.api.core.BaseSerializer
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.getOrThrow
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects

@JsonDeserialize(using = UnsafeUnwrapWebhookEvent.Deserializer::class)
@JsonSerialize(using = UnsafeUnwrapWebhookEvent.Serializer::class)
class UnsafeUnwrapWebhookEvent
private constructor(
    private val abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent? = null,
    private val abandonedCheckoutRecovered: AbandonedCheckoutRecoveredWebhookEvent? = null,
    private val checkoutSessionBlocked: CheckoutSessionBlockedWebhookEvent? = null,
    private val checkoutSessionCreated: CheckoutSessionCreatedWebhookEvent? = null,
    private val checkoutSessionExpired: CheckoutSessionExpiredWebhookEvent? = null,
    private val checkoutSessionUpdated: CheckoutSessionUpdatedWebhookEvent? = null,
    private val creditAdded: CreditAddedWebhookEvent? = null,
    private val creditAutoTopUpFailed: CreditAutoTopUpFailedWebhookEvent? = null,
    private val creditAutoTopUpSucceeded: CreditAutoTopUpSucceededWebhookEvent? = null,
    private val creditBalanceLow: CreditBalanceLowWebhookEvent? = null,
    private val creditDeducted: CreditDeductedWebhookEvent? = null,
    private val creditExpired: CreditExpiredWebhookEvent? = null,
    private val creditManualAdjustment: CreditManualAdjustmentWebhookEvent? = null,
    private val creditOverageCharged: CreditOverageChargedWebhookEvent? = null,
    private val creditOverageReset: CreditOverageResetWebhookEvent? = null,
    private val creditRolledOver: CreditRolledOverWebhookEvent? = null,
    private val creditRolloverForfeited: CreditRolloverForfeitedWebhookEvent? = null,
    private val customerCreated: CustomerCreatedWebhookEvent? = null,
    private val customerUpdated: CustomerUpdatedWebhookEvent? = null,
    private val discountCreated: DiscountCreatedWebhookEvent? = null,
    private val discountDeleted: DiscountDeletedWebhookEvent? = null,
    private val discountUpdated: DiscountUpdatedWebhookEvent? = null,
    private val disputeAccepted: DisputeAcceptedWebhookEvent? = null,
    private val disputeCancelled: DisputeCancelledWebhookEvent? = null,
    private val disputeChallenged: DisputeChallengedWebhookEvent? = null,
    private val disputeExpired: DisputeExpiredWebhookEvent? = null,
    private val disputeLost: DisputeLostWebhookEvent? = null,
    private val disputeOpened: DisputeOpenedWebhookEvent? = null,
    private val disputeWon: DisputeWonWebhookEvent? = null,
    private val dunningRecovered: DunningRecoveredWebhookEvent? = null,
    private val dunningStarted: DunningStartedWebhookEvent? = null,
    private val entitlementGrantCreated: EntitlementGrantCreatedWebhookEvent? = null,
    private val entitlementGrantDelivered: EntitlementGrantDeliveredWebhookEvent? = null,
    private val entitlementGrantFailed: EntitlementGrantFailedWebhookEvent? = null,
    private val entitlementGrantRevoked: EntitlementGrantRevokedWebhookEvent? = null,
    private val invoiceFinalized: InvoiceFinalizedWebhookEvent? = null,
    private val invoiceMarkedUncollectable: InvoiceMarkedUncollectableWebhookEvent? = null,
    private val invoicePaid: InvoicePaidWebhookEvent? = null,
    private val invoicePastDue: InvoicePastDueWebhookEvent? = null,
    private val invoicePaymentFailed: InvoicePaymentFailedWebhookEvent? = null,
    private val invoiceReopened: InvoiceReopenedWebhookEvent? = null,
    private val invoiceSent: InvoiceSentWebhookEvent? = null,
    private val invoiceVoided: InvoiceVoidedWebhookEvent? = null,
    private val licenseKeyCreated: LicenseKeyCreatedWebhookEvent? = null,
    private val paymentCancelled: PaymentCancelledWebhookEvent? = null,
    private val paymentFailed: PaymentFailedWebhookEvent? = null,
    private val paymentProcessing: PaymentProcessingWebhookEvent? = null,
    private val paymentSucceeded: PaymentSucceededWebhookEvent? = null,
    private val payoutCreated: PayoutCreatedWebhookEvent? = null,
    private val payoutFailed: PayoutFailedWebhookEvent? = null,
    private val payoutInProgress: PayoutInProgressWebhookEvent? = null,
    private val payoutOnHold: PayoutOnHoldWebhookEvent? = null,
    private val payoutSuccess: PayoutSuccessWebhookEvent? = null,
    private val productCreated: ProductCreatedWebhookEvent? = null,
    private val productUpdated: ProductUpdatedWebhookEvent? = null,
    private val refundFailed: RefundFailedWebhookEvent? = null,
    private val refundSucceeded: RefundSucceededWebhookEvent? = null,
    private val subscriptionActive: SubscriptionActiveWebhookEvent? = null,
    private val subscriptionCancelled: SubscriptionCancelledWebhookEvent? = null,
    private val subscriptionExpired: SubscriptionExpiredWebhookEvent? = null,
    private val subscriptionFailed: SubscriptionFailedWebhookEvent? = null,
    private val subscriptionOnHold: SubscriptionOnHoldWebhookEvent? = null,
    private val subscriptionPastDue: SubscriptionPastDueWebhookEvent? = null,
    private val subscriptionPaused: SubscriptionPausedWebhookEvent? = null,
    private val subscriptionPaymentMethodInactive: SubscriptionPaymentMethodInactiveWebhookEvent? =
        null,
    private val subscriptionPlanChanged: SubscriptionPlanChangedWebhookEvent? = null,
    private val subscriptionReactivated: SubscriptionReactivatedWebhookEvent? = null,
    private val subscriptionRenewed: SubscriptionRenewedWebhookEvent? = null,
    private val subscriptionUnpaused: SubscriptionUnpausedWebhookEvent? = null,
    private val subscriptionUpcomingResume: SubscriptionUpcomingResumeWebhookEvent? = null,
    private val subscriptionUpdatePaymentMethod: SubscriptionUpdatePaymentMethodWebhookEvent? =
        null,
    private val subscriptionUpdated: SubscriptionUpdatedWebhookEvent? = null,
    private val _json: JsonValue? = null,
) {

    fun abandonedCheckoutDetected(): AbandonedCheckoutDetectedWebhookEvent? =
        abandonedCheckoutDetected

    fun abandonedCheckoutRecovered(): AbandonedCheckoutRecoveredWebhookEvent? =
        abandonedCheckoutRecovered

    fun checkoutSessionBlocked(): CheckoutSessionBlockedWebhookEvent? = checkoutSessionBlocked

    fun checkoutSessionCreated(): CheckoutSessionCreatedWebhookEvent? = checkoutSessionCreated

    fun checkoutSessionExpired(): CheckoutSessionExpiredWebhookEvent? = checkoutSessionExpired

    fun checkoutSessionUpdated(): CheckoutSessionUpdatedWebhookEvent? = checkoutSessionUpdated

    fun creditAdded(): CreditAddedWebhookEvent? = creditAdded

    fun creditAutoTopUpFailed(): CreditAutoTopUpFailedWebhookEvent? = creditAutoTopUpFailed

    fun creditAutoTopUpSucceeded(): CreditAutoTopUpSucceededWebhookEvent? = creditAutoTopUpSucceeded

    fun creditBalanceLow(): CreditBalanceLowWebhookEvent? = creditBalanceLow

    fun creditDeducted(): CreditDeductedWebhookEvent? = creditDeducted

    fun creditExpired(): CreditExpiredWebhookEvent? = creditExpired

    fun creditManualAdjustment(): CreditManualAdjustmentWebhookEvent? = creditManualAdjustment

    fun creditOverageCharged(): CreditOverageChargedWebhookEvent? = creditOverageCharged

    fun creditOverageReset(): CreditOverageResetWebhookEvent? = creditOverageReset

    fun creditRolledOver(): CreditRolledOverWebhookEvent? = creditRolledOver

    fun creditRolloverForfeited(): CreditRolloverForfeitedWebhookEvent? = creditRolloverForfeited

    fun customerCreated(): CustomerCreatedWebhookEvent? = customerCreated

    fun customerUpdated(): CustomerUpdatedWebhookEvent? = customerUpdated

    fun discountCreated(): DiscountCreatedWebhookEvent? = discountCreated

    fun discountDeleted(): DiscountDeletedWebhookEvent? = discountDeleted

    fun discountUpdated(): DiscountUpdatedWebhookEvent? = discountUpdated

    fun disputeAccepted(): DisputeAcceptedWebhookEvent? = disputeAccepted

    fun disputeCancelled(): DisputeCancelledWebhookEvent? = disputeCancelled

    fun disputeChallenged(): DisputeChallengedWebhookEvent? = disputeChallenged

    fun disputeExpired(): DisputeExpiredWebhookEvent? = disputeExpired

    fun disputeLost(): DisputeLostWebhookEvent? = disputeLost

    fun disputeOpened(): DisputeOpenedWebhookEvent? = disputeOpened

    fun disputeWon(): DisputeWonWebhookEvent? = disputeWon

    fun dunningRecovered(): DunningRecoveredWebhookEvent? = dunningRecovered

    fun dunningStarted(): DunningStartedWebhookEvent? = dunningStarted

    fun entitlementGrantCreated(): EntitlementGrantCreatedWebhookEvent? = entitlementGrantCreated

    fun entitlementGrantDelivered(): EntitlementGrantDeliveredWebhookEvent? =
        entitlementGrantDelivered

    fun entitlementGrantFailed(): EntitlementGrantFailedWebhookEvent? = entitlementGrantFailed

    fun entitlementGrantRevoked(): EntitlementGrantRevokedWebhookEvent? = entitlementGrantRevoked

    fun invoiceFinalized(): InvoiceFinalizedWebhookEvent? = invoiceFinalized

    fun invoiceMarkedUncollectable(): InvoiceMarkedUncollectableWebhookEvent? =
        invoiceMarkedUncollectable

    fun invoicePaid(): InvoicePaidWebhookEvent? = invoicePaid

    fun invoicePastDue(): InvoicePastDueWebhookEvent? = invoicePastDue

    fun invoicePaymentFailed(): InvoicePaymentFailedWebhookEvent? = invoicePaymentFailed

    fun invoiceReopened(): InvoiceReopenedWebhookEvent? = invoiceReopened

    fun invoiceSent(): InvoiceSentWebhookEvent? = invoiceSent

    fun invoiceVoided(): InvoiceVoidedWebhookEvent? = invoiceVoided

    fun licenseKeyCreated(): LicenseKeyCreatedWebhookEvent? = licenseKeyCreated

    fun paymentCancelled(): PaymentCancelledWebhookEvent? = paymentCancelled

    fun paymentFailed(): PaymentFailedWebhookEvent? = paymentFailed

    fun paymentProcessing(): PaymentProcessingWebhookEvent? = paymentProcessing

    fun paymentSucceeded(): PaymentSucceededWebhookEvent? = paymentSucceeded

    fun payoutCreated(): PayoutCreatedWebhookEvent? = payoutCreated

    fun payoutFailed(): PayoutFailedWebhookEvent? = payoutFailed

    fun payoutInProgress(): PayoutInProgressWebhookEvent? = payoutInProgress

    fun payoutOnHold(): PayoutOnHoldWebhookEvent? = payoutOnHold

    fun payoutSuccess(): PayoutSuccessWebhookEvent? = payoutSuccess

    fun productCreated(): ProductCreatedWebhookEvent? = productCreated

    fun productUpdated(): ProductUpdatedWebhookEvent? = productUpdated

    fun refundFailed(): RefundFailedWebhookEvent? = refundFailed

    fun refundSucceeded(): RefundSucceededWebhookEvent? = refundSucceeded

    fun subscriptionActive(): SubscriptionActiveWebhookEvent? = subscriptionActive

    fun subscriptionCancelled(): SubscriptionCancelledWebhookEvent? = subscriptionCancelled

    fun subscriptionExpired(): SubscriptionExpiredWebhookEvent? = subscriptionExpired

    fun subscriptionFailed(): SubscriptionFailedWebhookEvent? = subscriptionFailed

    fun subscriptionOnHold(): SubscriptionOnHoldWebhookEvent? = subscriptionOnHold

    fun subscriptionPastDue(): SubscriptionPastDueWebhookEvent? = subscriptionPastDue

    fun subscriptionPaused(): SubscriptionPausedWebhookEvent? = subscriptionPaused

    fun subscriptionPaymentMethodInactive(): SubscriptionPaymentMethodInactiveWebhookEvent? =
        subscriptionPaymentMethodInactive

    fun subscriptionPlanChanged(): SubscriptionPlanChangedWebhookEvent? = subscriptionPlanChanged

    fun subscriptionReactivated(): SubscriptionReactivatedWebhookEvent? = subscriptionReactivated

    fun subscriptionRenewed(): SubscriptionRenewedWebhookEvent? = subscriptionRenewed

    fun subscriptionUnpaused(): SubscriptionUnpausedWebhookEvent? = subscriptionUnpaused

    fun subscriptionUpcomingResume(): SubscriptionUpcomingResumeWebhookEvent? =
        subscriptionUpcomingResume

    fun subscriptionUpdatePaymentMethod(): SubscriptionUpdatePaymentMethodWebhookEvent? =
        subscriptionUpdatePaymentMethod

    fun subscriptionUpdated(): SubscriptionUpdatedWebhookEvent? = subscriptionUpdated

    fun isAbandonedCheckoutDetected(): Boolean = abandonedCheckoutDetected != null

    fun isAbandonedCheckoutRecovered(): Boolean = abandonedCheckoutRecovered != null

    fun isCheckoutSessionBlocked(): Boolean = checkoutSessionBlocked != null

    fun isCheckoutSessionCreated(): Boolean = checkoutSessionCreated != null

    fun isCheckoutSessionExpired(): Boolean = checkoutSessionExpired != null

    fun isCheckoutSessionUpdated(): Boolean = checkoutSessionUpdated != null

    fun isCreditAdded(): Boolean = creditAdded != null

    fun isCreditAutoTopUpFailed(): Boolean = creditAutoTopUpFailed != null

    fun isCreditAutoTopUpSucceeded(): Boolean = creditAutoTopUpSucceeded != null

    fun isCreditBalanceLow(): Boolean = creditBalanceLow != null

    fun isCreditDeducted(): Boolean = creditDeducted != null

    fun isCreditExpired(): Boolean = creditExpired != null

    fun isCreditManualAdjustment(): Boolean = creditManualAdjustment != null

    fun isCreditOverageCharged(): Boolean = creditOverageCharged != null

    fun isCreditOverageReset(): Boolean = creditOverageReset != null

    fun isCreditRolledOver(): Boolean = creditRolledOver != null

    fun isCreditRolloverForfeited(): Boolean = creditRolloverForfeited != null

    fun isCustomerCreated(): Boolean = customerCreated != null

    fun isCustomerUpdated(): Boolean = customerUpdated != null

    fun isDiscountCreated(): Boolean = discountCreated != null

    fun isDiscountDeleted(): Boolean = discountDeleted != null

    fun isDiscountUpdated(): Boolean = discountUpdated != null

    fun isDisputeAccepted(): Boolean = disputeAccepted != null

    fun isDisputeCancelled(): Boolean = disputeCancelled != null

    fun isDisputeChallenged(): Boolean = disputeChallenged != null

    fun isDisputeExpired(): Boolean = disputeExpired != null

    fun isDisputeLost(): Boolean = disputeLost != null

    fun isDisputeOpened(): Boolean = disputeOpened != null

    fun isDisputeWon(): Boolean = disputeWon != null

    fun isDunningRecovered(): Boolean = dunningRecovered != null

    fun isDunningStarted(): Boolean = dunningStarted != null

    fun isEntitlementGrantCreated(): Boolean = entitlementGrantCreated != null

    fun isEntitlementGrantDelivered(): Boolean = entitlementGrantDelivered != null

    fun isEntitlementGrantFailed(): Boolean = entitlementGrantFailed != null

    fun isEntitlementGrantRevoked(): Boolean = entitlementGrantRevoked != null

    fun isInvoiceFinalized(): Boolean = invoiceFinalized != null

    fun isInvoiceMarkedUncollectable(): Boolean = invoiceMarkedUncollectable != null

    fun isInvoicePaid(): Boolean = invoicePaid != null

    fun isInvoicePastDue(): Boolean = invoicePastDue != null

    fun isInvoicePaymentFailed(): Boolean = invoicePaymentFailed != null

    fun isInvoiceReopened(): Boolean = invoiceReopened != null

    fun isInvoiceSent(): Boolean = invoiceSent != null

    fun isInvoiceVoided(): Boolean = invoiceVoided != null

    fun isLicenseKeyCreated(): Boolean = licenseKeyCreated != null

    fun isPaymentCancelled(): Boolean = paymentCancelled != null

    fun isPaymentFailed(): Boolean = paymentFailed != null

    fun isPaymentProcessing(): Boolean = paymentProcessing != null

    fun isPaymentSucceeded(): Boolean = paymentSucceeded != null

    fun isPayoutCreated(): Boolean = payoutCreated != null

    fun isPayoutFailed(): Boolean = payoutFailed != null

    fun isPayoutInProgress(): Boolean = payoutInProgress != null

    fun isPayoutOnHold(): Boolean = payoutOnHold != null

    fun isPayoutSuccess(): Boolean = payoutSuccess != null

    fun isProductCreated(): Boolean = productCreated != null

    fun isProductUpdated(): Boolean = productUpdated != null

    fun isRefundFailed(): Boolean = refundFailed != null

    fun isRefundSucceeded(): Boolean = refundSucceeded != null

    fun isSubscriptionActive(): Boolean = subscriptionActive != null

    fun isSubscriptionCancelled(): Boolean = subscriptionCancelled != null

    fun isSubscriptionExpired(): Boolean = subscriptionExpired != null

    fun isSubscriptionFailed(): Boolean = subscriptionFailed != null

    fun isSubscriptionOnHold(): Boolean = subscriptionOnHold != null

    fun isSubscriptionPastDue(): Boolean = subscriptionPastDue != null

    fun isSubscriptionPaused(): Boolean = subscriptionPaused != null

    fun isSubscriptionPaymentMethodInactive(): Boolean = subscriptionPaymentMethodInactive != null

    fun isSubscriptionPlanChanged(): Boolean = subscriptionPlanChanged != null

    fun isSubscriptionReactivated(): Boolean = subscriptionReactivated != null

    fun isSubscriptionRenewed(): Boolean = subscriptionRenewed != null

    fun isSubscriptionUnpaused(): Boolean = subscriptionUnpaused != null

    fun isSubscriptionUpcomingResume(): Boolean = subscriptionUpcomingResume != null

    fun isSubscriptionUpdatePaymentMethod(): Boolean = subscriptionUpdatePaymentMethod != null

    fun isSubscriptionUpdated(): Boolean = subscriptionUpdated != null

    fun asAbandonedCheckoutDetected(): AbandonedCheckoutDetectedWebhookEvent =
        abandonedCheckoutDetected.getOrThrow("abandonedCheckoutDetected")

    fun asAbandonedCheckoutRecovered(): AbandonedCheckoutRecoveredWebhookEvent =
        abandonedCheckoutRecovered.getOrThrow("abandonedCheckoutRecovered")

    fun asCheckoutSessionBlocked(): CheckoutSessionBlockedWebhookEvent =
        checkoutSessionBlocked.getOrThrow("checkoutSessionBlocked")

    fun asCheckoutSessionCreated(): CheckoutSessionCreatedWebhookEvent =
        checkoutSessionCreated.getOrThrow("checkoutSessionCreated")

    fun asCheckoutSessionExpired(): CheckoutSessionExpiredWebhookEvent =
        checkoutSessionExpired.getOrThrow("checkoutSessionExpired")

    fun asCheckoutSessionUpdated(): CheckoutSessionUpdatedWebhookEvent =
        checkoutSessionUpdated.getOrThrow("checkoutSessionUpdated")

    fun asCreditAdded(): CreditAddedWebhookEvent = creditAdded.getOrThrow("creditAdded")

    fun asCreditAutoTopUpFailed(): CreditAutoTopUpFailedWebhookEvent =
        creditAutoTopUpFailed.getOrThrow("creditAutoTopUpFailed")

    fun asCreditAutoTopUpSucceeded(): CreditAutoTopUpSucceededWebhookEvent =
        creditAutoTopUpSucceeded.getOrThrow("creditAutoTopUpSucceeded")

    fun asCreditBalanceLow(): CreditBalanceLowWebhookEvent =
        creditBalanceLow.getOrThrow("creditBalanceLow")

    fun asCreditDeducted(): CreditDeductedWebhookEvent = creditDeducted.getOrThrow("creditDeducted")

    fun asCreditExpired(): CreditExpiredWebhookEvent = creditExpired.getOrThrow("creditExpired")

    fun asCreditManualAdjustment(): CreditManualAdjustmentWebhookEvent =
        creditManualAdjustment.getOrThrow("creditManualAdjustment")

    fun asCreditOverageCharged(): CreditOverageChargedWebhookEvent =
        creditOverageCharged.getOrThrow("creditOverageCharged")

    fun asCreditOverageReset(): CreditOverageResetWebhookEvent =
        creditOverageReset.getOrThrow("creditOverageReset")

    fun asCreditRolledOver(): CreditRolledOverWebhookEvent =
        creditRolledOver.getOrThrow("creditRolledOver")

    fun asCreditRolloverForfeited(): CreditRolloverForfeitedWebhookEvent =
        creditRolloverForfeited.getOrThrow("creditRolloverForfeited")

    fun asCustomerCreated(): CustomerCreatedWebhookEvent =
        customerCreated.getOrThrow("customerCreated")

    fun asCustomerUpdated(): CustomerUpdatedWebhookEvent =
        customerUpdated.getOrThrow("customerUpdated")

    fun asDiscountCreated(): DiscountCreatedWebhookEvent =
        discountCreated.getOrThrow("discountCreated")

    fun asDiscountDeleted(): DiscountDeletedWebhookEvent =
        discountDeleted.getOrThrow("discountDeleted")

    fun asDiscountUpdated(): DiscountUpdatedWebhookEvent =
        discountUpdated.getOrThrow("discountUpdated")

    fun asDisputeAccepted(): DisputeAcceptedWebhookEvent =
        disputeAccepted.getOrThrow("disputeAccepted")

    fun asDisputeCancelled(): DisputeCancelledWebhookEvent =
        disputeCancelled.getOrThrow("disputeCancelled")

    fun asDisputeChallenged(): DisputeChallengedWebhookEvent =
        disputeChallenged.getOrThrow("disputeChallenged")

    fun asDisputeExpired(): DisputeExpiredWebhookEvent = disputeExpired.getOrThrow("disputeExpired")

    fun asDisputeLost(): DisputeLostWebhookEvent = disputeLost.getOrThrow("disputeLost")

    fun asDisputeOpened(): DisputeOpenedWebhookEvent = disputeOpened.getOrThrow("disputeOpened")

    fun asDisputeWon(): DisputeWonWebhookEvent = disputeWon.getOrThrow("disputeWon")

    fun asDunningRecovered(): DunningRecoveredWebhookEvent =
        dunningRecovered.getOrThrow("dunningRecovered")

    fun asDunningStarted(): DunningStartedWebhookEvent = dunningStarted.getOrThrow("dunningStarted")

    fun asEntitlementGrantCreated(): EntitlementGrantCreatedWebhookEvent =
        entitlementGrantCreated.getOrThrow("entitlementGrantCreated")

    fun asEntitlementGrantDelivered(): EntitlementGrantDeliveredWebhookEvent =
        entitlementGrantDelivered.getOrThrow("entitlementGrantDelivered")

    fun asEntitlementGrantFailed(): EntitlementGrantFailedWebhookEvent =
        entitlementGrantFailed.getOrThrow("entitlementGrantFailed")

    fun asEntitlementGrantRevoked(): EntitlementGrantRevokedWebhookEvent =
        entitlementGrantRevoked.getOrThrow("entitlementGrantRevoked")

    fun asInvoiceFinalized(): InvoiceFinalizedWebhookEvent =
        invoiceFinalized.getOrThrow("invoiceFinalized")

    fun asInvoiceMarkedUncollectable(): InvoiceMarkedUncollectableWebhookEvent =
        invoiceMarkedUncollectable.getOrThrow("invoiceMarkedUncollectable")

    fun asInvoicePaid(): InvoicePaidWebhookEvent = invoicePaid.getOrThrow("invoicePaid")

    fun asInvoicePastDue(): InvoicePastDueWebhookEvent = invoicePastDue.getOrThrow("invoicePastDue")

    fun asInvoicePaymentFailed(): InvoicePaymentFailedWebhookEvent =
        invoicePaymentFailed.getOrThrow("invoicePaymentFailed")

    fun asInvoiceReopened(): InvoiceReopenedWebhookEvent =
        invoiceReopened.getOrThrow("invoiceReopened")

    fun asInvoiceSent(): InvoiceSentWebhookEvent = invoiceSent.getOrThrow("invoiceSent")

    fun asInvoiceVoided(): InvoiceVoidedWebhookEvent = invoiceVoided.getOrThrow("invoiceVoided")

    fun asLicenseKeyCreated(): LicenseKeyCreatedWebhookEvent =
        licenseKeyCreated.getOrThrow("licenseKeyCreated")

    fun asPaymentCancelled(): PaymentCancelledWebhookEvent =
        paymentCancelled.getOrThrow("paymentCancelled")

    fun asPaymentFailed(): PaymentFailedWebhookEvent = paymentFailed.getOrThrow("paymentFailed")

    fun asPaymentProcessing(): PaymentProcessingWebhookEvent =
        paymentProcessing.getOrThrow("paymentProcessing")

    fun asPaymentSucceeded(): PaymentSucceededWebhookEvent =
        paymentSucceeded.getOrThrow("paymentSucceeded")

    fun asPayoutCreated(): PayoutCreatedWebhookEvent = payoutCreated.getOrThrow("payoutCreated")

    fun asPayoutFailed(): PayoutFailedWebhookEvent = payoutFailed.getOrThrow("payoutFailed")

    fun asPayoutInProgress(): PayoutInProgressWebhookEvent =
        payoutInProgress.getOrThrow("payoutInProgress")

    fun asPayoutOnHold(): PayoutOnHoldWebhookEvent = payoutOnHold.getOrThrow("payoutOnHold")

    fun asPayoutSuccess(): PayoutSuccessWebhookEvent = payoutSuccess.getOrThrow("payoutSuccess")

    fun asProductCreated(): ProductCreatedWebhookEvent = productCreated.getOrThrow("productCreated")

    fun asProductUpdated(): ProductUpdatedWebhookEvent = productUpdated.getOrThrow("productUpdated")

    fun asRefundFailed(): RefundFailedWebhookEvent = refundFailed.getOrThrow("refundFailed")

    fun asRefundSucceeded(): RefundSucceededWebhookEvent =
        refundSucceeded.getOrThrow("refundSucceeded")

    fun asSubscriptionActive(): SubscriptionActiveWebhookEvent =
        subscriptionActive.getOrThrow("subscriptionActive")

    fun asSubscriptionCancelled(): SubscriptionCancelledWebhookEvent =
        subscriptionCancelled.getOrThrow("subscriptionCancelled")

    fun asSubscriptionExpired(): SubscriptionExpiredWebhookEvent =
        subscriptionExpired.getOrThrow("subscriptionExpired")

    fun asSubscriptionFailed(): SubscriptionFailedWebhookEvent =
        subscriptionFailed.getOrThrow("subscriptionFailed")

    fun asSubscriptionOnHold(): SubscriptionOnHoldWebhookEvent =
        subscriptionOnHold.getOrThrow("subscriptionOnHold")

    fun asSubscriptionPastDue(): SubscriptionPastDueWebhookEvent =
        subscriptionPastDue.getOrThrow("subscriptionPastDue")

    fun asSubscriptionPaused(): SubscriptionPausedWebhookEvent =
        subscriptionPaused.getOrThrow("subscriptionPaused")

    fun asSubscriptionPaymentMethodInactive(): SubscriptionPaymentMethodInactiveWebhookEvent =
        subscriptionPaymentMethodInactive.getOrThrow("subscriptionPaymentMethodInactive")

    fun asSubscriptionPlanChanged(): SubscriptionPlanChangedWebhookEvent =
        subscriptionPlanChanged.getOrThrow("subscriptionPlanChanged")

    fun asSubscriptionReactivated(): SubscriptionReactivatedWebhookEvent =
        subscriptionReactivated.getOrThrow("subscriptionReactivated")

    fun asSubscriptionRenewed(): SubscriptionRenewedWebhookEvent =
        subscriptionRenewed.getOrThrow("subscriptionRenewed")

    fun asSubscriptionUnpaused(): SubscriptionUnpausedWebhookEvent =
        subscriptionUnpaused.getOrThrow("subscriptionUnpaused")

    fun asSubscriptionUpcomingResume(): SubscriptionUpcomingResumeWebhookEvent =
        subscriptionUpcomingResume.getOrThrow("subscriptionUpcomingResume")

    fun asSubscriptionUpdatePaymentMethod(): SubscriptionUpdatePaymentMethodWebhookEvent =
        subscriptionUpdatePaymentMethod.getOrThrow("subscriptionUpdatePaymentMethod")

    fun asSubscriptionUpdated(): SubscriptionUpdatedWebhookEvent =
        subscriptionUpdated.getOrThrow("subscriptionUpdated")

    fun _json(): JsonValue? = _json

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```kotlin
     * import com.dodopayments.api.core.JsonValue
     *
     * val result: String? = unsafeUnwrapWebhookEvent.accept(object : UnsafeUnwrapWebhookEvent.Visitor<String?> {
     *     override fun visitAbandonedCheckoutDetected(abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent): String? = abandonedCheckoutDetected.toString()
     *
     *     // ...
     *
     *     override fun unknown(json: JsonValue?): String? {
     *         // Or inspect the `json`.
     *         return null
     *     }
     * })
     * ```
     *
     * @throws DodoPaymentsInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
     *   and the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            abandonedCheckoutDetected != null ->
                visitor.visitAbandonedCheckoutDetected(abandonedCheckoutDetected)
            abandonedCheckoutRecovered != null ->
                visitor.visitAbandonedCheckoutRecovered(abandonedCheckoutRecovered)
            checkoutSessionBlocked != null ->
                visitor.visitCheckoutSessionBlocked(checkoutSessionBlocked)
            checkoutSessionCreated != null ->
                visitor.visitCheckoutSessionCreated(checkoutSessionCreated)
            checkoutSessionExpired != null ->
                visitor.visitCheckoutSessionExpired(checkoutSessionExpired)
            checkoutSessionUpdated != null ->
                visitor.visitCheckoutSessionUpdated(checkoutSessionUpdated)
            creditAdded != null -> visitor.visitCreditAdded(creditAdded)
            creditAutoTopUpFailed != null ->
                visitor.visitCreditAutoTopUpFailed(creditAutoTopUpFailed)
            creditAutoTopUpSucceeded != null ->
                visitor.visitCreditAutoTopUpSucceeded(creditAutoTopUpSucceeded)
            creditBalanceLow != null -> visitor.visitCreditBalanceLow(creditBalanceLow)
            creditDeducted != null -> visitor.visitCreditDeducted(creditDeducted)
            creditExpired != null -> visitor.visitCreditExpired(creditExpired)
            creditManualAdjustment != null ->
                visitor.visitCreditManualAdjustment(creditManualAdjustment)
            creditOverageCharged != null -> visitor.visitCreditOverageCharged(creditOverageCharged)
            creditOverageReset != null -> visitor.visitCreditOverageReset(creditOverageReset)
            creditRolledOver != null -> visitor.visitCreditRolledOver(creditRolledOver)
            creditRolloverForfeited != null ->
                visitor.visitCreditRolloverForfeited(creditRolloverForfeited)
            customerCreated != null -> visitor.visitCustomerCreated(customerCreated)
            customerUpdated != null -> visitor.visitCustomerUpdated(customerUpdated)
            discountCreated != null -> visitor.visitDiscountCreated(discountCreated)
            discountDeleted != null -> visitor.visitDiscountDeleted(discountDeleted)
            discountUpdated != null -> visitor.visitDiscountUpdated(discountUpdated)
            disputeAccepted != null -> visitor.visitDisputeAccepted(disputeAccepted)
            disputeCancelled != null -> visitor.visitDisputeCancelled(disputeCancelled)
            disputeChallenged != null -> visitor.visitDisputeChallenged(disputeChallenged)
            disputeExpired != null -> visitor.visitDisputeExpired(disputeExpired)
            disputeLost != null -> visitor.visitDisputeLost(disputeLost)
            disputeOpened != null -> visitor.visitDisputeOpened(disputeOpened)
            disputeWon != null -> visitor.visitDisputeWon(disputeWon)
            dunningRecovered != null -> visitor.visitDunningRecovered(dunningRecovered)
            dunningStarted != null -> visitor.visitDunningStarted(dunningStarted)
            entitlementGrantCreated != null ->
                visitor.visitEntitlementGrantCreated(entitlementGrantCreated)
            entitlementGrantDelivered != null ->
                visitor.visitEntitlementGrantDelivered(entitlementGrantDelivered)
            entitlementGrantFailed != null ->
                visitor.visitEntitlementGrantFailed(entitlementGrantFailed)
            entitlementGrantRevoked != null ->
                visitor.visitEntitlementGrantRevoked(entitlementGrantRevoked)
            invoiceFinalized != null -> visitor.visitInvoiceFinalized(invoiceFinalized)
            invoiceMarkedUncollectable != null ->
                visitor.visitInvoiceMarkedUncollectable(invoiceMarkedUncollectable)
            invoicePaid != null -> visitor.visitInvoicePaid(invoicePaid)
            invoicePastDue != null -> visitor.visitInvoicePastDue(invoicePastDue)
            invoicePaymentFailed != null -> visitor.visitInvoicePaymentFailed(invoicePaymentFailed)
            invoiceReopened != null -> visitor.visitInvoiceReopened(invoiceReopened)
            invoiceSent != null -> visitor.visitInvoiceSent(invoiceSent)
            invoiceVoided != null -> visitor.visitInvoiceVoided(invoiceVoided)
            licenseKeyCreated != null -> visitor.visitLicenseKeyCreated(licenseKeyCreated)
            paymentCancelled != null -> visitor.visitPaymentCancelled(paymentCancelled)
            paymentFailed != null -> visitor.visitPaymentFailed(paymentFailed)
            paymentProcessing != null -> visitor.visitPaymentProcessing(paymentProcessing)
            paymentSucceeded != null -> visitor.visitPaymentSucceeded(paymentSucceeded)
            payoutCreated != null -> visitor.visitPayoutCreated(payoutCreated)
            payoutFailed != null -> visitor.visitPayoutFailed(payoutFailed)
            payoutInProgress != null -> visitor.visitPayoutInProgress(payoutInProgress)
            payoutOnHold != null -> visitor.visitPayoutOnHold(payoutOnHold)
            payoutSuccess != null -> visitor.visitPayoutSuccess(payoutSuccess)
            productCreated != null -> visitor.visitProductCreated(productCreated)
            productUpdated != null -> visitor.visitProductUpdated(productUpdated)
            refundFailed != null -> visitor.visitRefundFailed(refundFailed)
            refundSucceeded != null -> visitor.visitRefundSucceeded(refundSucceeded)
            subscriptionActive != null -> visitor.visitSubscriptionActive(subscriptionActive)
            subscriptionCancelled != null ->
                visitor.visitSubscriptionCancelled(subscriptionCancelled)
            subscriptionExpired != null -> visitor.visitSubscriptionExpired(subscriptionExpired)
            subscriptionFailed != null -> visitor.visitSubscriptionFailed(subscriptionFailed)
            subscriptionOnHold != null -> visitor.visitSubscriptionOnHold(subscriptionOnHold)
            subscriptionPastDue != null -> visitor.visitSubscriptionPastDue(subscriptionPastDue)
            subscriptionPaused != null -> visitor.visitSubscriptionPaused(subscriptionPaused)
            subscriptionPaymentMethodInactive != null ->
                visitor.visitSubscriptionPaymentMethodInactive(subscriptionPaymentMethodInactive)
            subscriptionPlanChanged != null ->
                visitor.visitSubscriptionPlanChanged(subscriptionPlanChanged)
            subscriptionReactivated != null ->
                visitor.visitSubscriptionReactivated(subscriptionReactivated)
            subscriptionRenewed != null -> visitor.visitSubscriptionRenewed(subscriptionRenewed)
            subscriptionUnpaused != null -> visitor.visitSubscriptionUnpaused(subscriptionUnpaused)
            subscriptionUpcomingResume != null ->
                visitor.visitSubscriptionUpcomingResume(subscriptionUpcomingResume)
            subscriptionUpdatePaymentMethod != null ->
                visitor.visitSubscriptionUpdatePaymentMethod(subscriptionUpdatePaymentMethod)
            subscriptionUpdated != null -> visitor.visitSubscriptionUpdated(subscriptionUpdated)
            else -> visitor.unknown(_json)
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
    fun validate(): UnsafeUnwrapWebhookEvent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitAbandonedCheckoutDetected(
                    abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent
                ) {
                    abandonedCheckoutDetected.validate()
                }

                override fun visitAbandonedCheckoutRecovered(
                    abandonedCheckoutRecovered: AbandonedCheckoutRecoveredWebhookEvent
                ) {
                    abandonedCheckoutRecovered.validate()
                }

                override fun visitCheckoutSessionBlocked(
                    checkoutSessionBlocked: CheckoutSessionBlockedWebhookEvent
                ) {
                    checkoutSessionBlocked.validate()
                }

                override fun visitCheckoutSessionCreated(
                    checkoutSessionCreated: CheckoutSessionCreatedWebhookEvent
                ) {
                    checkoutSessionCreated.validate()
                }

                override fun visitCheckoutSessionExpired(
                    checkoutSessionExpired: CheckoutSessionExpiredWebhookEvent
                ) {
                    checkoutSessionExpired.validate()
                }

                override fun visitCheckoutSessionUpdated(
                    checkoutSessionUpdated: CheckoutSessionUpdatedWebhookEvent
                ) {
                    checkoutSessionUpdated.validate()
                }

                override fun visitCreditAdded(creditAdded: CreditAddedWebhookEvent) {
                    creditAdded.validate()
                }

                override fun visitCreditAutoTopUpFailed(
                    creditAutoTopUpFailed: CreditAutoTopUpFailedWebhookEvent
                ) {
                    creditAutoTopUpFailed.validate()
                }

                override fun visitCreditAutoTopUpSucceeded(
                    creditAutoTopUpSucceeded: CreditAutoTopUpSucceededWebhookEvent
                ) {
                    creditAutoTopUpSucceeded.validate()
                }

                override fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLowWebhookEvent) {
                    creditBalanceLow.validate()
                }

                override fun visitCreditDeducted(creditDeducted: CreditDeductedWebhookEvent) {
                    creditDeducted.validate()
                }

                override fun visitCreditExpired(creditExpired: CreditExpiredWebhookEvent) {
                    creditExpired.validate()
                }

                override fun visitCreditManualAdjustment(
                    creditManualAdjustment: CreditManualAdjustmentWebhookEvent
                ) {
                    creditManualAdjustment.validate()
                }

                override fun visitCreditOverageCharged(
                    creditOverageCharged: CreditOverageChargedWebhookEvent
                ) {
                    creditOverageCharged.validate()
                }

                override fun visitCreditOverageReset(
                    creditOverageReset: CreditOverageResetWebhookEvent
                ) {
                    creditOverageReset.validate()
                }

                override fun visitCreditRolledOver(creditRolledOver: CreditRolledOverWebhookEvent) {
                    creditRolledOver.validate()
                }

                override fun visitCreditRolloverForfeited(
                    creditRolloverForfeited: CreditRolloverForfeitedWebhookEvent
                ) {
                    creditRolloverForfeited.validate()
                }

                override fun visitCustomerCreated(customerCreated: CustomerCreatedWebhookEvent) {
                    customerCreated.validate()
                }

                override fun visitCustomerUpdated(customerUpdated: CustomerUpdatedWebhookEvent) {
                    customerUpdated.validate()
                }

                override fun visitDiscountCreated(discountCreated: DiscountCreatedWebhookEvent) {
                    discountCreated.validate()
                }

                override fun visitDiscountDeleted(discountDeleted: DiscountDeletedWebhookEvent) {
                    discountDeleted.validate()
                }

                override fun visitDiscountUpdated(discountUpdated: DiscountUpdatedWebhookEvent) {
                    discountUpdated.validate()
                }

                override fun visitDisputeAccepted(disputeAccepted: DisputeAcceptedWebhookEvent) {
                    disputeAccepted.validate()
                }

                override fun visitDisputeCancelled(disputeCancelled: DisputeCancelledWebhookEvent) {
                    disputeCancelled.validate()
                }

                override fun visitDisputeChallenged(
                    disputeChallenged: DisputeChallengedWebhookEvent
                ) {
                    disputeChallenged.validate()
                }

                override fun visitDisputeExpired(disputeExpired: DisputeExpiredWebhookEvent) {
                    disputeExpired.validate()
                }

                override fun visitDisputeLost(disputeLost: DisputeLostWebhookEvent) {
                    disputeLost.validate()
                }

                override fun visitDisputeOpened(disputeOpened: DisputeOpenedWebhookEvent) {
                    disputeOpened.validate()
                }

                override fun visitDisputeWon(disputeWon: DisputeWonWebhookEvent) {
                    disputeWon.validate()
                }

                override fun visitDunningRecovered(dunningRecovered: DunningRecoveredWebhookEvent) {
                    dunningRecovered.validate()
                }

                override fun visitDunningStarted(dunningStarted: DunningStartedWebhookEvent) {
                    dunningStarted.validate()
                }

                override fun visitEntitlementGrantCreated(
                    entitlementGrantCreated: EntitlementGrantCreatedWebhookEvent
                ) {
                    entitlementGrantCreated.validate()
                }

                override fun visitEntitlementGrantDelivered(
                    entitlementGrantDelivered: EntitlementGrantDeliveredWebhookEvent
                ) {
                    entitlementGrantDelivered.validate()
                }

                override fun visitEntitlementGrantFailed(
                    entitlementGrantFailed: EntitlementGrantFailedWebhookEvent
                ) {
                    entitlementGrantFailed.validate()
                }

                override fun visitEntitlementGrantRevoked(
                    entitlementGrantRevoked: EntitlementGrantRevokedWebhookEvent
                ) {
                    entitlementGrantRevoked.validate()
                }

                override fun visitInvoiceFinalized(invoiceFinalized: InvoiceFinalizedWebhookEvent) {
                    invoiceFinalized.validate()
                }

                override fun visitInvoiceMarkedUncollectable(
                    invoiceMarkedUncollectable: InvoiceMarkedUncollectableWebhookEvent
                ) {
                    invoiceMarkedUncollectable.validate()
                }

                override fun visitInvoicePaid(invoicePaid: InvoicePaidWebhookEvent) {
                    invoicePaid.validate()
                }

                override fun visitInvoicePastDue(invoicePastDue: InvoicePastDueWebhookEvent) {
                    invoicePastDue.validate()
                }

                override fun visitInvoicePaymentFailed(
                    invoicePaymentFailed: InvoicePaymentFailedWebhookEvent
                ) {
                    invoicePaymentFailed.validate()
                }

                override fun visitInvoiceReopened(invoiceReopened: InvoiceReopenedWebhookEvent) {
                    invoiceReopened.validate()
                }

                override fun visitInvoiceSent(invoiceSent: InvoiceSentWebhookEvent) {
                    invoiceSent.validate()
                }

                override fun visitInvoiceVoided(invoiceVoided: InvoiceVoidedWebhookEvent) {
                    invoiceVoided.validate()
                }

                override fun visitLicenseKeyCreated(
                    licenseKeyCreated: LicenseKeyCreatedWebhookEvent
                ) {
                    licenseKeyCreated.validate()
                }

                override fun visitPaymentCancelled(paymentCancelled: PaymentCancelledWebhookEvent) {
                    paymentCancelled.validate()
                }

                override fun visitPaymentFailed(paymentFailed: PaymentFailedWebhookEvent) {
                    paymentFailed.validate()
                }

                override fun visitPaymentProcessing(
                    paymentProcessing: PaymentProcessingWebhookEvent
                ) {
                    paymentProcessing.validate()
                }

                override fun visitPaymentSucceeded(paymentSucceeded: PaymentSucceededWebhookEvent) {
                    paymentSucceeded.validate()
                }

                override fun visitPayoutCreated(payoutCreated: PayoutCreatedWebhookEvent) {
                    payoutCreated.validate()
                }

                override fun visitPayoutFailed(payoutFailed: PayoutFailedWebhookEvent) {
                    payoutFailed.validate()
                }

                override fun visitPayoutInProgress(payoutInProgress: PayoutInProgressWebhookEvent) {
                    payoutInProgress.validate()
                }

                override fun visitPayoutOnHold(payoutOnHold: PayoutOnHoldWebhookEvent) {
                    payoutOnHold.validate()
                }

                override fun visitPayoutSuccess(payoutSuccess: PayoutSuccessWebhookEvent) {
                    payoutSuccess.validate()
                }

                override fun visitProductCreated(productCreated: ProductCreatedWebhookEvent) {
                    productCreated.validate()
                }

                override fun visitProductUpdated(productUpdated: ProductUpdatedWebhookEvent) {
                    productUpdated.validate()
                }

                override fun visitRefundFailed(refundFailed: RefundFailedWebhookEvent) {
                    refundFailed.validate()
                }

                override fun visitRefundSucceeded(refundSucceeded: RefundSucceededWebhookEvent) {
                    refundSucceeded.validate()
                }

                override fun visitSubscriptionActive(
                    subscriptionActive: SubscriptionActiveWebhookEvent
                ) {
                    subscriptionActive.validate()
                }

                override fun visitSubscriptionCancelled(
                    subscriptionCancelled: SubscriptionCancelledWebhookEvent
                ) {
                    subscriptionCancelled.validate()
                }

                override fun visitSubscriptionExpired(
                    subscriptionExpired: SubscriptionExpiredWebhookEvent
                ) {
                    subscriptionExpired.validate()
                }

                override fun visitSubscriptionFailed(
                    subscriptionFailed: SubscriptionFailedWebhookEvent
                ) {
                    subscriptionFailed.validate()
                }

                override fun visitSubscriptionOnHold(
                    subscriptionOnHold: SubscriptionOnHoldWebhookEvent
                ) {
                    subscriptionOnHold.validate()
                }

                override fun visitSubscriptionPastDue(
                    subscriptionPastDue: SubscriptionPastDueWebhookEvent
                ) {
                    subscriptionPastDue.validate()
                }

                override fun visitSubscriptionPaused(
                    subscriptionPaused: SubscriptionPausedWebhookEvent
                ) {
                    subscriptionPaused.validate()
                }

                override fun visitSubscriptionPaymentMethodInactive(
                    subscriptionPaymentMethodInactive: SubscriptionPaymentMethodInactiveWebhookEvent
                ) {
                    subscriptionPaymentMethodInactive.validate()
                }

                override fun visitSubscriptionPlanChanged(
                    subscriptionPlanChanged: SubscriptionPlanChangedWebhookEvent
                ) {
                    subscriptionPlanChanged.validate()
                }

                override fun visitSubscriptionReactivated(
                    subscriptionReactivated: SubscriptionReactivatedWebhookEvent
                ) {
                    subscriptionReactivated.validate()
                }

                override fun visitSubscriptionRenewed(
                    subscriptionRenewed: SubscriptionRenewedWebhookEvent
                ) {
                    subscriptionRenewed.validate()
                }

                override fun visitSubscriptionUnpaused(
                    subscriptionUnpaused: SubscriptionUnpausedWebhookEvent
                ) {
                    subscriptionUnpaused.validate()
                }

                override fun visitSubscriptionUpcomingResume(
                    subscriptionUpcomingResume: SubscriptionUpcomingResumeWebhookEvent
                ) {
                    subscriptionUpcomingResume.validate()
                }

                override fun visitSubscriptionUpdatePaymentMethod(
                    subscriptionUpdatePaymentMethod: SubscriptionUpdatePaymentMethodWebhookEvent
                ) {
                    subscriptionUpdatePaymentMethod.validate()
                }

                override fun visitSubscriptionUpdated(
                    subscriptionUpdated: SubscriptionUpdatedWebhookEvent
                ) {
                    subscriptionUpdated.validate()
                }
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitAbandonedCheckoutDetected(
                    abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent
                ) = abandonedCheckoutDetected.validity()

                override fun visitAbandonedCheckoutRecovered(
                    abandonedCheckoutRecovered: AbandonedCheckoutRecoveredWebhookEvent
                ) = abandonedCheckoutRecovered.validity()

                override fun visitCheckoutSessionBlocked(
                    checkoutSessionBlocked: CheckoutSessionBlockedWebhookEvent
                ) = checkoutSessionBlocked.validity()

                override fun visitCheckoutSessionCreated(
                    checkoutSessionCreated: CheckoutSessionCreatedWebhookEvent
                ) = checkoutSessionCreated.validity()

                override fun visitCheckoutSessionExpired(
                    checkoutSessionExpired: CheckoutSessionExpiredWebhookEvent
                ) = checkoutSessionExpired.validity()

                override fun visitCheckoutSessionUpdated(
                    checkoutSessionUpdated: CheckoutSessionUpdatedWebhookEvent
                ) = checkoutSessionUpdated.validity()

                override fun visitCreditAdded(creditAdded: CreditAddedWebhookEvent) =
                    creditAdded.validity()

                override fun visitCreditAutoTopUpFailed(
                    creditAutoTopUpFailed: CreditAutoTopUpFailedWebhookEvent
                ) = creditAutoTopUpFailed.validity()

                override fun visitCreditAutoTopUpSucceeded(
                    creditAutoTopUpSucceeded: CreditAutoTopUpSucceededWebhookEvent
                ) = creditAutoTopUpSucceeded.validity()

                override fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLowWebhookEvent) =
                    creditBalanceLow.validity()

                override fun visitCreditDeducted(creditDeducted: CreditDeductedWebhookEvent) =
                    creditDeducted.validity()

                override fun visitCreditExpired(creditExpired: CreditExpiredWebhookEvent) =
                    creditExpired.validity()

                override fun visitCreditManualAdjustment(
                    creditManualAdjustment: CreditManualAdjustmentWebhookEvent
                ) = creditManualAdjustment.validity()

                override fun visitCreditOverageCharged(
                    creditOverageCharged: CreditOverageChargedWebhookEvent
                ) = creditOverageCharged.validity()

                override fun visitCreditOverageReset(
                    creditOverageReset: CreditOverageResetWebhookEvent
                ) = creditOverageReset.validity()

                override fun visitCreditRolledOver(creditRolledOver: CreditRolledOverWebhookEvent) =
                    creditRolledOver.validity()

                override fun visitCreditRolloverForfeited(
                    creditRolloverForfeited: CreditRolloverForfeitedWebhookEvent
                ) = creditRolloverForfeited.validity()

                override fun visitCustomerCreated(customerCreated: CustomerCreatedWebhookEvent) =
                    customerCreated.validity()

                override fun visitCustomerUpdated(customerUpdated: CustomerUpdatedWebhookEvent) =
                    customerUpdated.validity()

                override fun visitDiscountCreated(discountCreated: DiscountCreatedWebhookEvent) =
                    discountCreated.validity()

                override fun visitDiscountDeleted(discountDeleted: DiscountDeletedWebhookEvent) =
                    discountDeleted.validity()

                override fun visitDiscountUpdated(discountUpdated: DiscountUpdatedWebhookEvent) =
                    discountUpdated.validity()

                override fun visitDisputeAccepted(disputeAccepted: DisputeAcceptedWebhookEvent) =
                    disputeAccepted.validity()

                override fun visitDisputeCancelled(disputeCancelled: DisputeCancelledWebhookEvent) =
                    disputeCancelled.validity()

                override fun visitDisputeChallenged(
                    disputeChallenged: DisputeChallengedWebhookEvent
                ) = disputeChallenged.validity()

                override fun visitDisputeExpired(disputeExpired: DisputeExpiredWebhookEvent) =
                    disputeExpired.validity()

                override fun visitDisputeLost(disputeLost: DisputeLostWebhookEvent) =
                    disputeLost.validity()

                override fun visitDisputeOpened(disputeOpened: DisputeOpenedWebhookEvent) =
                    disputeOpened.validity()

                override fun visitDisputeWon(disputeWon: DisputeWonWebhookEvent) =
                    disputeWon.validity()

                override fun visitDunningRecovered(dunningRecovered: DunningRecoveredWebhookEvent) =
                    dunningRecovered.validity()

                override fun visitDunningStarted(dunningStarted: DunningStartedWebhookEvent) =
                    dunningStarted.validity()

                override fun visitEntitlementGrantCreated(
                    entitlementGrantCreated: EntitlementGrantCreatedWebhookEvent
                ) = entitlementGrantCreated.validity()

                override fun visitEntitlementGrantDelivered(
                    entitlementGrantDelivered: EntitlementGrantDeliveredWebhookEvent
                ) = entitlementGrantDelivered.validity()

                override fun visitEntitlementGrantFailed(
                    entitlementGrantFailed: EntitlementGrantFailedWebhookEvent
                ) = entitlementGrantFailed.validity()

                override fun visitEntitlementGrantRevoked(
                    entitlementGrantRevoked: EntitlementGrantRevokedWebhookEvent
                ) = entitlementGrantRevoked.validity()

                override fun visitInvoiceFinalized(invoiceFinalized: InvoiceFinalizedWebhookEvent) =
                    invoiceFinalized.validity()

                override fun visitInvoiceMarkedUncollectable(
                    invoiceMarkedUncollectable: InvoiceMarkedUncollectableWebhookEvent
                ) = invoiceMarkedUncollectable.validity()

                override fun visitInvoicePaid(invoicePaid: InvoicePaidWebhookEvent) =
                    invoicePaid.validity()

                override fun visitInvoicePastDue(invoicePastDue: InvoicePastDueWebhookEvent) =
                    invoicePastDue.validity()

                override fun visitInvoicePaymentFailed(
                    invoicePaymentFailed: InvoicePaymentFailedWebhookEvent
                ) = invoicePaymentFailed.validity()

                override fun visitInvoiceReopened(invoiceReopened: InvoiceReopenedWebhookEvent) =
                    invoiceReopened.validity()

                override fun visitInvoiceSent(invoiceSent: InvoiceSentWebhookEvent) =
                    invoiceSent.validity()

                override fun visitInvoiceVoided(invoiceVoided: InvoiceVoidedWebhookEvent) =
                    invoiceVoided.validity()

                override fun visitLicenseKeyCreated(
                    licenseKeyCreated: LicenseKeyCreatedWebhookEvent
                ) = licenseKeyCreated.validity()

                override fun visitPaymentCancelled(paymentCancelled: PaymentCancelledWebhookEvent) =
                    paymentCancelled.validity()

                override fun visitPaymentFailed(paymentFailed: PaymentFailedWebhookEvent) =
                    paymentFailed.validity()

                override fun visitPaymentProcessing(
                    paymentProcessing: PaymentProcessingWebhookEvent
                ) = paymentProcessing.validity()

                override fun visitPaymentSucceeded(paymentSucceeded: PaymentSucceededWebhookEvent) =
                    paymentSucceeded.validity()

                override fun visitPayoutCreated(payoutCreated: PayoutCreatedWebhookEvent) =
                    payoutCreated.validity()

                override fun visitPayoutFailed(payoutFailed: PayoutFailedWebhookEvent) =
                    payoutFailed.validity()

                override fun visitPayoutInProgress(payoutInProgress: PayoutInProgressWebhookEvent) =
                    payoutInProgress.validity()

                override fun visitPayoutOnHold(payoutOnHold: PayoutOnHoldWebhookEvent) =
                    payoutOnHold.validity()

                override fun visitPayoutSuccess(payoutSuccess: PayoutSuccessWebhookEvent) =
                    payoutSuccess.validity()

                override fun visitProductCreated(productCreated: ProductCreatedWebhookEvent) =
                    productCreated.validity()

                override fun visitProductUpdated(productUpdated: ProductUpdatedWebhookEvent) =
                    productUpdated.validity()

                override fun visitRefundFailed(refundFailed: RefundFailedWebhookEvent) =
                    refundFailed.validity()

                override fun visitRefundSucceeded(refundSucceeded: RefundSucceededWebhookEvent) =
                    refundSucceeded.validity()

                override fun visitSubscriptionActive(
                    subscriptionActive: SubscriptionActiveWebhookEvent
                ) = subscriptionActive.validity()

                override fun visitSubscriptionCancelled(
                    subscriptionCancelled: SubscriptionCancelledWebhookEvent
                ) = subscriptionCancelled.validity()

                override fun visitSubscriptionExpired(
                    subscriptionExpired: SubscriptionExpiredWebhookEvent
                ) = subscriptionExpired.validity()

                override fun visitSubscriptionFailed(
                    subscriptionFailed: SubscriptionFailedWebhookEvent
                ) = subscriptionFailed.validity()

                override fun visitSubscriptionOnHold(
                    subscriptionOnHold: SubscriptionOnHoldWebhookEvent
                ) = subscriptionOnHold.validity()

                override fun visitSubscriptionPastDue(
                    subscriptionPastDue: SubscriptionPastDueWebhookEvent
                ) = subscriptionPastDue.validity()

                override fun visitSubscriptionPaused(
                    subscriptionPaused: SubscriptionPausedWebhookEvent
                ) = subscriptionPaused.validity()

                override fun visitSubscriptionPaymentMethodInactive(
                    subscriptionPaymentMethodInactive: SubscriptionPaymentMethodInactiveWebhookEvent
                ) = subscriptionPaymentMethodInactive.validity()

                override fun visitSubscriptionPlanChanged(
                    subscriptionPlanChanged: SubscriptionPlanChangedWebhookEvent
                ) = subscriptionPlanChanged.validity()

                override fun visitSubscriptionReactivated(
                    subscriptionReactivated: SubscriptionReactivatedWebhookEvent
                ) = subscriptionReactivated.validity()

                override fun visitSubscriptionRenewed(
                    subscriptionRenewed: SubscriptionRenewedWebhookEvent
                ) = subscriptionRenewed.validity()

                override fun visitSubscriptionUnpaused(
                    subscriptionUnpaused: SubscriptionUnpausedWebhookEvent
                ) = subscriptionUnpaused.validity()

                override fun visitSubscriptionUpcomingResume(
                    subscriptionUpcomingResume: SubscriptionUpcomingResumeWebhookEvent
                ) = subscriptionUpcomingResume.validity()

                override fun visitSubscriptionUpdatePaymentMethod(
                    subscriptionUpdatePaymentMethod: SubscriptionUpdatePaymentMethodWebhookEvent
                ) = subscriptionUpdatePaymentMethod.validity()

                override fun visitSubscriptionUpdated(
                    subscriptionUpdated: SubscriptionUpdatedWebhookEvent
                ) = subscriptionUpdated.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UnsafeUnwrapWebhookEvent &&
            abandonedCheckoutDetected == other.abandonedCheckoutDetected &&
            abandonedCheckoutRecovered == other.abandonedCheckoutRecovered &&
            checkoutSessionBlocked == other.checkoutSessionBlocked &&
            checkoutSessionCreated == other.checkoutSessionCreated &&
            checkoutSessionExpired == other.checkoutSessionExpired &&
            checkoutSessionUpdated == other.checkoutSessionUpdated &&
            creditAdded == other.creditAdded &&
            creditAutoTopUpFailed == other.creditAutoTopUpFailed &&
            creditAutoTopUpSucceeded == other.creditAutoTopUpSucceeded &&
            creditBalanceLow == other.creditBalanceLow &&
            creditDeducted == other.creditDeducted &&
            creditExpired == other.creditExpired &&
            creditManualAdjustment == other.creditManualAdjustment &&
            creditOverageCharged == other.creditOverageCharged &&
            creditOverageReset == other.creditOverageReset &&
            creditRolledOver == other.creditRolledOver &&
            creditRolloverForfeited == other.creditRolloverForfeited &&
            customerCreated == other.customerCreated &&
            customerUpdated == other.customerUpdated &&
            discountCreated == other.discountCreated &&
            discountDeleted == other.discountDeleted &&
            discountUpdated == other.discountUpdated &&
            disputeAccepted == other.disputeAccepted &&
            disputeCancelled == other.disputeCancelled &&
            disputeChallenged == other.disputeChallenged &&
            disputeExpired == other.disputeExpired &&
            disputeLost == other.disputeLost &&
            disputeOpened == other.disputeOpened &&
            disputeWon == other.disputeWon &&
            dunningRecovered == other.dunningRecovered &&
            dunningStarted == other.dunningStarted &&
            entitlementGrantCreated == other.entitlementGrantCreated &&
            entitlementGrantDelivered == other.entitlementGrantDelivered &&
            entitlementGrantFailed == other.entitlementGrantFailed &&
            entitlementGrantRevoked == other.entitlementGrantRevoked &&
            invoiceFinalized == other.invoiceFinalized &&
            invoiceMarkedUncollectable == other.invoiceMarkedUncollectable &&
            invoicePaid == other.invoicePaid &&
            invoicePastDue == other.invoicePastDue &&
            invoicePaymentFailed == other.invoicePaymentFailed &&
            invoiceReopened == other.invoiceReopened &&
            invoiceSent == other.invoiceSent &&
            invoiceVoided == other.invoiceVoided &&
            licenseKeyCreated == other.licenseKeyCreated &&
            paymentCancelled == other.paymentCancelled &&
            paymentFailed == other.paymentFailed &&
            paymentProcessing == other.paymentProcessing &&
            paymentSucceeded == other.paymentSucceeded &&
            payoutCreated == other.payoutCreated &&
            payoutFailed == other.payoutFailed &&
            payoutInProgress == other.payoutInProgress &&
            payoutOnHold == other.payoutOnHold &&
            payoutSuccess == other.payoutSuccess &&
            productCreated == other.productCreated &&
            productUpdated == other.productUpdated &&
            refundFailed == other.refundFailed &&
            refundSucceeded == other.refundSucceeded &&
            subscriptionActive == other.subscriptionActive &&
            subscriptionCancelled == other.subscriptionCancelled &&
            subscriptionExpired == other.subscriptionExpired &&
            subscriptionFailed == other.subscriptionFailed &&
            subscriptionOnHold == other.subscriptionOnHold &&
            subscriptionPastDue == other.subscriptionPastDue &&
            subscriptionPaused == other.subscriptionPaused &&
            subscriptionPaymentMethodInactive == other.subscriptionPaymentMethodInactive &&
            subscriptionPlanChanged == other.subscriptionPlanChanged &&
            subscriptionReactivated == other.subscriptionReactivated &&
            subscriptionRenewed == other.subscriptionRenewed &&
            subscriptionUnpaused == other.subscriptionUnpaused &&
            subscriptionUpcomingResume == other.subscriptionUpcomingResume &&
            subscriptionUpdatePaymentMethod == other.subscriptionUpdatePaymentMethod &&
            subscriptionUpdated == other.subscriptionUpdated
    }

    override fun hashCode(): Int =
        Objects.hash(
            abandonedCheckoutDetected,
            abandonedCheckoutRecovered,
            checkoutSessionBlocked,
            checkoutSessionCreated,
            checkoutSessionExpired,
            checkoutSessionUpdated,
            creditAdded,
            creditAutoTopUpFailed,
            creditAutoTopUpSucceeded,
            creditBalanceLow,
            creditDeducted,
            creditExpired,
            creditManualAdjustment,
            creditOverageCharged,
            creditOverageReset,
            creditRolledOver,
            creditRolloverForfeited,
            customerCreated,
            customerUpdated,
            discountCreated,
            discountDeleted,
            discountUpdated,
            disputeAccepted,
            disputeCancelled,
            disputeChallenged,
            disputeExpired,
            disputeLost,
            disputeOpened,
            disputeWon,
            dunningRecovered,
            dunningStarted,
            entitlementGrantCreated,
            entitlementGrantDelivered,
            entitlementGrantFailed,
            entitlementGrantRevoked,
            invoiceFinalized,
            invoiceMarkedUncollectable,
            invoicePaid,
            invoicePastDue,
            invoicePaymentFailed,
            invoiceReopened,
            invoiceSent,
            invoiceVoided,
            licenseKeyCreated,
            paymentCancelled,
            paymentFailed,
            paymentProcessing,
            paymentSucceeded,
            payoutCreated,
            payoutFailed,
            payoutInProgress,
            payoutOnHold,
            payoutSuccess,
            productCreated,
            productUpdated,
            refundFailed,
            refundSucceeded,
            subscriptionActive,
            subscriptionCancelled,
            subscriptionExpired,
            subscriptionFailed,
            subscriptionOnHold,
            subscriptionPastDue,
            subscriptionPaused,
            subscriptionPaymentMethodInactive,
            subscriptionPlanChanged,
            subscriptionReactivated,
            subscriptionRenewed,
            subscriptionUnpaused,
            subscriptionUpcomingResume,
            subscriptionUpdatePaymentMethod,
            subscriptionUpdated,
        )

    override fun toString(): String =
        when {
            abandonedCheckoutDetected != null ->
                "UnsafeUnwrapWebhookEvent{abandonedCheckoutDetected=$abandonedCheckoutDetected}"
            abandonedCheckoutRecovered != null ->
                "UnsafeUnwrapWebhookEvent{abandonedCheckoutRecovered=$abandonedCheckoutRecovered}"
            checkoutSessionBlocked != null ->
                "UnsafeUnwrapWebhookEvent{checkoutSessionBlocked=$checkoutSessionBlocked}"
            checkoutSessionCreated != null ->
                "UnsafeUnwrapWebhookEvent{checkoutSessionCreated=$checkoutSessionCreated}"
            checkoutSessionExpired != null ->
                "UnsafeUnwrapWebhookEvent{checkoutSessionExpired=$checkoutSessionExpired}"
            checkoutSessionUpdated != null ->
                "UnsafeUnwrapWebhookEvent{checkoutSessionUpdated=$checkoutSessionUpdated}"
            creditAdded != null -> "UnsafeUnwrapWebhookEvent{creditAdded=$creditAdded}"
            creditAutoTopUpFailed != null ->
                "UnsafeUnwrapWebhookEvent{creditAutoTopUpFailed=$creditAutoTopUpFailed}"
            creditAutoTopUpSucceeded != null ->
                "UnsafeUnwrapWebhookEvent{creditAutoTopUpSucceeded=$creditAutoTopUpSucceeded}"
            creditBalanceLow != null ->
                "UnsafeUnwrapWebhookEvent{creditBalanceLow=$creditBalanceLow}"
            creditDeducted != null -> "UnsafeUnwrapWebhookEvent{creditDeducted=$creditDeducted}"
            creditExpired != null -> "UnsafeUnwrapWebhookEvent{creditExpired=$creditExpired}"
            creditManualAdjustment != null ->
                "UnsafeUnwrapWebhookEvent{creditManualAdjustment=$creditManualAdjustment}"
            creditOverageCharged != null ->
                "UnsafeUnwrapWebhookEvent{creditOverageCharged=$creditOverageCharged}"
            creditOverageReset != null ->
                "UnsafeUnwrapWebhookEvent{creditOverageReset=$creditOverageReset}"
            creditRolledOver != null ->
                "UnsafeUnwrapWebhookEvent{creditRolledOver=$creditRolledOver}"
            creditRolloverForfeited != null ->
                "UnsafeUnwrapWebhookEvent{creditRolloverForfeited=$creditRolloverForfeited}"
            customerCreated != null -> "UnsafeUnwrapWebhookEvent{customerCreated=$customerCreated}"
            customerUpdated != null -> "UnsafeUnwrapWebhookEvent{customerUpdated=$customerUpdated}"
            discountCreated != null -> "UnsafeUnwrapWebhookEvent{discountCreated=$discountCreated}"
            discountDeleted != null -> "UnsafeUnwrapWebhookEvent{discountDeleted=$discountDeleted}"
            discountUpdated != null -> "UnsafeUnwrapWebhookEvent{discountUpdated=$discountUpdated}"
            disputeAccepted != null -> "UnsafeUnwrapWebhookEvent{disputeAccepted=$disputeAccepted}"
            disputeCancelled != null ->
                "UnsafeUnwrapWebhookEvent{disputeCancelled=$disputeCancelled}"
            disputeChallenged != null ->
                "UnsafeUnwrapWebhookEvent{disputeChallenged=$disputeChallenged}"
            disputeExpired != null -> "UnsafeUnwrapWebhookEvent{disputeExpired=$disputeExpired}"
            disputeLost != null -> "UnsafeUnwrapWebhookEvent{disputeLost=$disputeLost}"
            disputeOpened != null -> "UnsafeUnwrapWebhookEvent{disputeOpened=$disputeOpened}"
            disputeWon != null -> "UnsafeUnwrapWebhookEvent{disputeWon=$disputeWon}"
            dunningRecovered != null ->
                "UnsafeUnwrapWebhookEvent{dunningRecovered=$dunningRecovered}"
            dunningStarted != null -> "UnsafeUnwrapWebhookEvent{dunningStarted=$dunningStarted}"
            entitlementGrantCreated != null ->
                "UnsafeUnwrapWebhookEvent{entitlementGrantCreated=$entitlementGrantCreated}"
            entitlementGrantDelivered != null ->
                "UnsafeUnwrapWebhookEvent{entitlementGrantDelivered=$entitlementGrantDelivered}"
            entitlementGrantFailed != null ->
                "UnsafeUnwrapWebhookEvent{entitlementGrantFailed=$entitlementGrantFailed}"
            entitlementGrantRevoked != null ->
                "UnsafeUnwrapWebhookEvent{entitlementGrantRevoked=$entitlementGrantRevoked}"
            invoiceFinalized != null ->
                "UnsafeUnwrapWebhookEvent{invoiceFinalized=$invoiceFinalized}"
            invoiceMarkedUncollectable != null ->
                "UnsafeUnwrapWebhookEvent{invoiceMarkedUncollectable=$invoiceMarkedUncollectable}"
            invoicePaid != null -> "UnsafeUnwrapWebhookEvent{invoicePaid=$invoicePaid}"
            invoicePastDue != null -> "UnsafeUnwrapWebhookEvent{invoicePastDue=$invoicePastDue}"
            invoicePaymentFailed != null ->
                "UnsafeUnwrapWebhookEvent{invoicePaymentFailed=$invoicePaymentFailed}"
            invoiceReopened != null -> "UnsafeUnwrapWebhookEvent{invoiceReopened=$invoiceReopened}"
            invoiceSent != null -> "UnsafeUnwrapWebhookEvent{invoiceSent=$invoiceSent}"
            invoiceVoided != null -> "UnsafeUnwrapWebhookEvent{invoiceVoided=$invoiceVoided}"
            licenseKeyCreated != null ->
                "UnsafeUnwrapWebhookEvent{licenseKeyCreated=$licenseKeyCreated}"
            paymentCancelled != null ->
                "UnsafeUnwrapWebhookEvent{paymentCancelled=$paymentCancelled}"
            paymentFailed != null -> "UnsafeUnwrapWebhookEvent{paymentFailed=$paymentFailed}"
            paymentProcessing != null ->
                "UnsafeUnwrapWebhookEvent{paymentProcessing=$paymentProcessing}"
            paymentSucceeded != null ->
                "UnsafeUnwrapWebhookEvent{paymentSucceeded=$paymentSucceeded}"
            payoutCreated != null -> "UnsafeUnwrapWebhookEvent{payoutCreated=$payoutCreated}"
            payoutFailed != null -> "UnsafeUnwrapWebhookEvent{payoutFailed=$payoutFailed}"
            payoutInProgress != null ->
                "UnsafeUnwrapWebhookEvent{payoutInProgress=$payoutInProgress}"
            payoutOnHold != null -> "UnsafeUnwrapWebhookEvent{payoutOnHold=$payoutOnHold}"
            payoutSuccess != null -> "UnsafeUnwrapWebhookEvent{payoutSuccess=$payoutSuccess}"
            productCreated != null -> "UnsafeUnwrapWebhookEvent{productCreated=$productCreated}"
            productUpdated != null -> "UnsafeUnwrapWebhookEvent{productUpdated=$productUpdated}"
            refundFailed != null -> "UnsafeUnwrapWebhookEvent{refundFailed=$refundFailed}"
            refundSucceeded != null -> "UnsafeUnwrapWebhookEvent{refundSucceeded=$refundSucceeded}"
            subscriptionActive != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionActive=$subscriptionActive}"
            subscriptionCancelled != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionCancelled=$subscriptionCancelled}"
            subscriptionExpired != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionExpired=$subscriptionExpired}"
            subscriptionFailed != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionFailed=$subscriptionFailed}"
            subscriptionOnHold != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionOnHold=$subscriptionOnHold}"
            subscriptionPastDue != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionPastDue=$subscriptionPastDue}"
            subscriptionPaused != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionPaused=$subscriptionPaused}"
            subscriptionPaymentMethodInactive != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionPaymentMethodInactive=$subscriptionPaymentMethodInactive}"
            subscriptionPlanChanged != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionPlanChanged=$subscriptionPlanChanged}"
            subscriptionReactivated != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionReactivated=$subscriptionReactivated}"
            subscriptionRenewed != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionRenewed=$subscriptionRenewed}"
            subscriptionUnpaused != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionUnpaused=$subscriptionUnpaused}"
            subscriptionUpcomingResume != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionUpcomingResume=$subscriptionUpcomingResume}"
            subscriptionUpdatePaymentMethod != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionUpdatePaymentMethod=$subscriptionUpdatePaymentMethod}"
            subscriptionUpdated != null ->
                "UnsafeUnwrapWebhookEvent{subscriptionUpdated=$subscriptionUpdated}"
            _json != null -> "UnsafeUnwrapWebhookEvent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid UnsafeUnwrapWebhookEvent")
        }

    companion object {

        fun ofAbandonedCheckoutDetected(
            abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(abandonedCheckoutDetected = abandonedCheckoutDetected)

        fun ofAbandonedCheckoutRecovered(
            abandonedCheckoutRecovered: AbandonedCheckoutRecoveredWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(abandonedCheckoutRecovered = abandonedCheckoutRecovered)

        fun ofCheckoutSessionBlocked(checkoutSessionBlocked: CheckoutSessionBlockedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(checkoutSessionBlocked = checkoutSessionBlocked)

        fun ofCheckoutSessionCreated(checkoutSessionCreated: CheckoutSessionCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(checkoutSessionCreated = checkoutSessionCreated)

        fun ofCheckoutSessionExpired(checkoutSessionExpired: CheckoutSessionExpiredWebhookEvent) =
            UnsafeUnwrapWebhookEvent(checkoutSessionExpired = checkoutSessionExpired)

        fun ofCheckoutSessionUpdated(checkoutSessionUpdated: CheckoutSessionUpdatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(checkoutSessionUpdated = checkoutSessionUpdated)

        fun ofCreditAdded(creditAdded: CreditAddedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditAdded = creditAdded)

        fun ofCreditAutoTopUpFailed(creditAutoTopUpFailed: CreditAutoTopUpFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditAutoTopUpFailed = creditAutoTopUpFailed)

        fun ofCreditAutoTopUpSucceeded(
            creditAutoTopUpSucceeded: CreditAutoTopUpSucceededWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(creditAutoTopUpSucceeded = creditAutoTopUpSucceeded)

        fun ofCreditBalanceLow(creditBalanceLow: CreditBalanceLowWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditBalanceLow = creditBalanceLow)

        fun ofCreditDeducted(creditDeducted: CreditDeductedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditDeducted = creditDeducted)

        fun ofCreditExpired(creditExpired: CreditExpiredWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditExpired = creditExpired)

        fun ofCreditManualAdjustment(creditManualAdjustment: CreditManualAdjustmentWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditManualAdjustment = creditManualAdjustment)

        fun ofCreditOverageCharged(creditOverageCharged: CreditOverageChargedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditOverageCharged = creditOverageCharged)

        fun ofCreditOverageReset(creditOverageReset: CreditOverageResetWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditOverageReset = creditOverageReset)

        fun ofCreditRolledOver(creditRolledOver: CreditRolledOverWebhookEvent) =
            UnsafeUnwrapWebhookEvent(creditRolledOver = creditRolledOver)

        fun ofCreditRolloverForfeited(
            creditRolloverForfeited: CreditRolloverForfeitedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(creditRolloverForfeited = creditRolloverForfeited)

        fun ofCustomerCreated(customerCreated: CustomerCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(customerCreated = customerCreated)

        fun ofCustomerUpdated(customerUpdated: CustomerUpdatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(customerUpdated = customerUpdated)

        fun ofDiscountCreated(discountCreated: DiscountCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(discountCreated = discountCreated)

        fun ofDiscountDeleted(discountDeleted: DiscountDeletedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(discountDeleted = discountDeleted)

        fun ofDiscountUpdated(discountUpdated: DiscountUpdatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(discountUpdated = discountUpdated)

        fun ofDisputeAccepted(disputeAccepted: DisputeAcceptedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeAccepted = disputeAccepted)

        fun ofDisputeCancelled(disputeCancelled: DisputeCancelledWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeCancelled = disputeCancelled)

        fun ofDisputeChallenged(disputeChallenged: DisputeChallengedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeChallenged = disputeChallenged)

        fun ofDisputeExpired(disputeExpired: DisputeExpiredWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeExpired = disputeExpired)

        fun ofDisputeLost(disputeLost: DisputeLostWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeLost = disputeLost)

        fun ofDisputeOpened(disputeOpened: DisputeOpenedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeOpened = disputeOpened)

        fun ofDisputeWon(disputeWon: DisputeWonWebhookEvent) =
            UnsafeUnwrapWebhookEvent(disputeWon = disputeWon)

        fun ofDunningRecovered(dunningRecovered: DunningRecoveredWebhookEvent) =
            UnsafeUnwrapWebhookEvent(dunningRecovered = dunningRecovered)

        fun ofDunningStarted(dunningStarted: DunningStartedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(dunningStarted = dunningStarted)

        fun ofEntitlementGrantCreated(
            entitlementGrantCreated: EntitlementGrantCreatedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(entitlementGrantCreated = entitlementGrantCreated)

        fun ofEntitlementGrantDelivered(
            entitlementGrantDelivered: EntitlementGrantDeliveredWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(entitlementGrantDelivered = entitlementGrantDelivered)

        fun ofEntitlementGrantFailed(entitlementGrantFailed: EntitlementGrantFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(entitlementGrantFailed = entitlementGrantFailed)

        fun ofEntitlementGrantRevoked(
            entitlementGrantRevoked: EntitlementGrantRevokedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(entitlementGrantRevoked = entitlementGrantRevoked)

        fun ofInvoiceFinalized(invoiceFinalized: InvoiceFinalizedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoiceFinalized = invoiceFinalized)

        fun ofInvoiceMarkedUncollectable(
            invoiceMarkedUncollectable: InvoiceMarkedUncollectableWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(invoiceMarkedUncollectable = invoiceMarkedUncollectable)

        fun ofInvoicePaid(invoicePaid: InvoicePaidWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoicePaid = invoicePaid)

        fun ofInvoicePastDue(invoicePastDue: InvoicePastDueWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoicePastDue = invoicePastDue)

        fun ofInvoicePaymentFailed(invoicePaymentFailed: InvoicePaymentFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoicePaymentFailed = invoicePaymentFailed)

        fun ofInvoiceReopened(invoiceReopened: InvoiceReopenedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoiceReopened = invoiceReopened)

        fun ofInvoiceSent(invoiceSent: InvoiceSentWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoiceSent = invoiceSent)

        fun ofInvoiceVoided(invoiceVoided: InvoiceVoidedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(invoiceVoided = invoiceVoided)

        fun ofLicenseKeyCreated(licenseKeyCreated: LicenseKeyCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(licenseKeyCreated = licenseKeyCreated)

        fun ofPaymentCancelled(paymentCancelled: PaymentCancelledWebhookEvent) =
            UnsafeUnwrapWebhookEvent(paymentCancelled = paymentCancelled)

        fun ofPaymentFailed(paymentFailed: PaymentFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(paymentFailed = paymentFailed)

        fun ofPaymentProcessing(paymentProcessing: PaymentProcessingWebhookEvent) =
            UnsafeUnwrapWebhookEvent(paymentProcessing = paymentProcessing)

        fun ofPaymentSucceeded(paymentSucceeded: PaymentSucceededWebhookEvent) =
            UnsafeUnwrapWebhookEvent(paymentSucceeded = paymentSucceeded)

        fun ofPayoutCreated(payoutCreated: PayoutCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(payoutCreated = payoutCreated)

        fun ofPayoutFailed(payoutFailed: PayoutFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(payoutFailed = payoutFailed)

        fun ofPayoutInProgress(payoutInProgress: PayoutInProgressWebhookEvent) =
            UnsafeUnwrapWebhookEvent(payoutInProgress = payoutInProgress)

        fun ofPayoutOnHold(payoutOnHold: PayoutOnHoldWebhookEvent) =
            UnsafeUnwrapWebhookEvent(payoutOnHold = payoutOnHold)

        fun ofPayoutSuccess(payoutSuccess: PayoutSuccessWebhookEvent) =
            UnsafeUnwrapWebhookEvent(payoutSuccess = payoutSuccess)

        fun ofProductCreated(productCreated: ProductCreatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(productCreated = productCreated)

        fun ofProductUpdated(productUpdated: ProductUpdatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(productUpdated = productUpdated)

        fun ofRefundFailed(refundFailed: RefundFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(refundFailed = refundFailed)

        fun ofRefundSucceeded(refundSucceeded: RefundSucceededWebhookEvent) =
            UnsafeUnwrapWebhookEvent(refundSucceeded = refundSucceeded)

        fun ofSubscriptionActive(subscriptionActive: SubscriptionActiveWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionActive = subscriptionActive)

        fun ofSubscriptionCancelled(subscriptionCancelled: SubscriptionCancelledWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionCancelled = subscriptionCancelled)

        fun ofSubscriptionExpired(subscriptionExpired: SubscriptionExpiredWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionExpired = subscriptionExpired)

        fun ofSubscriptionFailed(subscriptionFailed: SubscriptionFailedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionFailed = subscriptionFailed)

        fun ofSubscriptionOnHold(subscriptionOnHold: SubscriptionOnHoldWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionOnHold = subscriptionOnHold)

        fun ofSubscriptionPastDue(subscriptionPastDue: SubscriptionPastDueWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionPastDue = subscriptionPastDue)

        fun ofSubscriptionPaused(subscriptionPaused: SubscriptionPausedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionPaused = subscriptionPaused)

        fun ofSubscriptionPaymentMethodInactive(
            subscriptionPaymentMethodInactive: SubscriptionPaymentMethodInactiveWebhookEvent
        ) =
            UnsafeUnwrapWebhookEvent(
                subscriptionPaymentMethodInactive = subscriptionPaymentMethodInactive
            )

        fun ofSubscriptionPlanChanged(
            subscriptionPlanChanged: SubscriptionPlanChangedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(subscriptionPlanChanged = subscriptionPlanChanged)

        fun ofSubscriptionReactivated(
            subscriptionReactivated: SubscriptionReactivatedWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(subscriptionReactivated = subscriptionReactivated)

        fun ofSubscriptionRenewed(subscriptionRenewed: SubscriptionRenewedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionRenewed = subscriptionRenewed)

        fun ofSubscriptionUnpaused(subscriptionUnpaused: SubscriptionUnpausedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionUnpaused = subscriptionUnpaused)

        fun ofSubscriptionUpcomingResume(
            subscriptionUpcomingResume: SubscriptionUpcomingResumeWebhookEvent
        ) = UnsafeUnwrapWebhookEvent(subscriptionUpcomingResume = subscriptionUpcomingResume)

        fun ofSubscriptionUpdatePaymentMethod(
            subscriptionUpdatePaymentMethod: SubscriptionUpdatePaymentMethodWebhookEvent
        ) =
            UnsafeUnwrapWebhookEvent(
                subscriptionUpdatePaymentMethod = subscriptionUpdatePaymentMethod
            )

        fun ofSubscriptionUpdated(subscriptionUpdated: SubscriptionUpdatedWebhookEvent) =
            UnsafeUnwrapWebhookEvent(subscriptionUpdated = subscriptionUpdated)
    }

    /**
     * An interface that defines how to map each variant of [UnsafeUnwrapWebhookEvent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        fun visitAbandonedCheckoutDetected(
            abandonedCheckoutDetected: AbandonedCheckoutDetectedWebhookEvent
        ): T

        fun visitAbandonedCheckoutRecovered(
            abandonedCheckoutRecovered: AbandonedCheckoutRecoveredWebhookEvent
        ): T

        fun visitCheckoutSessionBlocked(
            checkoutSessionBlocked: CheckoutSessionBlockedWebhookEvent
        ): T

        fun visitCheckoutSessionCreated(
            checkoutSessionCreated: CheckoutSessionCreatedWebhookEvent
        ): T

        fun visitCheckoutSessionExpired(
            checkoutSessionExpired: CheckoutSessionExpiredWebhookEvent
        ): T

        fun visitCheckoutSessionUpdated(
            checkoutSessionUpdated: CheckoutSessionUpdatedWebhookEvent
        ): T

        fun visitCreditAdded(creditAdded: CreditAddedWebhookEvent): T

        fun visitCreditAutoTopUpFailed(creditAutoTopUpFailed: CreditAutoTopUpFailedWebhookEvent): T

        fun visitCreditAutoTopUpSucceeded(
            creditAutoTopUpSucceeded: CreditAutoTopUpSucceededWebhookEvent
        ): T

        fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLowWebhookEvent): T

        fun visitCreditDeducted(creditDeducted: CreditDeductedWebhookEvent): T

        fun visitCreditExpired(creditExpired: CreditExpiredWebhookEvent): T

        fun visitCreditManualAdjustment(
            creditManualAdjustment: CreditManualAdjustmentWebhookEvent
        ): T

        fun visitCreditOverageCharged(creditOverageCharged: CreditOverageChargedWebhookEvent): T

        fun visitCreditOverageReset(creditOverageReset: CreditOverageResetWebhookEvent): T

        fun visitCreditRolledOver(creditRolledOver: CreditRolledOverWebhookEvent): T

        fun visitCreditRolloverForfeited(
            creditRolloverForfeited: CreditRolloverForfeitedWebhookEvent
        ): T

        fun visitCustomerCreated(customerCreated: CustomerCreatedWebhookEvent): T

        fun visitCustomerUpdated(customerUpdated: CustomerUpdatedWebhookEvent): T

        fun visitDiscountCreated(discountCreated: DiscountCreatedWebhookEvent): T

        fun visitDiscountDeleted(discountDeleted: DiscountDeletedWebhookEvent): T

        fun visitDiscountUpdated(discountUpdated: DiscountUpdatedWebhookEvent): T

        fun visitDisputeAccepted(disputeAccepted: DisputeAcceptedWebhookEvent): T

        fun visitDisputeCancelled(disputeCancelled: DisputeCancelledWebhookEvent): T

        fun visitDisputeChallenged(disputeChallenged: DisputeChallengedWebhookEvent): T

        fun visitDisputeExpired(disputeExpired: DisputeExpiredWebhookEvent): T

        fun visitDisputeLost(disputeLost: DisputeLostWebhookEvent): T

        fun visitDisputeOpened(disputeOpened: DisputeOpenedWebhookEvent): T

        fun visitDisputeWon(disputeWon: DisputeWonWebhookEvent): T

        fun visitDunningRecovered(dunningRecovered: DunningRecoveredWebhookEvent): T

        fun visitDunningStarted(dunningStarted: DunningStartedWebhookEvent): T

        fun visitEntitlementGrantCreated(
            entitlementGrantCreated: EntitlementGrantCreatedWebhookEvent
        ): T

        fun visitEntitlementGrantDelivered(
            entitlementGrantDelivered: EntitlementGrantDeliveredWebhookEvent
        ): T

        fun visitEntitlementGrantFailed(
            entitlementGrantFailed: EntitlementGrantFailedWebhookEvent
        ): T

        fun visitEntitlementGrantRevoked(
            entitlementGrantRevoked: EntitlementGrantRevokedWebhookEvent
        ): T

        fun visitInvoiceFinalized(invoiceFinalized: InvoiceFinalizedWebhookEvent): T

        fun visitInvoiceMarkedUncollectable(
            invoiceMarkedUncollectable: InvoiceMarkedUncollectableWebhookEvent
        ): T

        fun visitInvoicePaid(invoicePaid: InvoicePaidWebhookEvent): T

        fun visitInvoicePastDue(invoicePastDue: InvoicePastDueWebhookEvent): T

        fun visitInvoicePaymentFailed(invoicePaymentFailed: InvoicePaymentFailedWebhookEvent): T

        fun visitInvoiceReopened(invoiceReopened: InvoiceReopenedWebhookEvent): T

        fun visitInvoiceSent(invoiceSent: InvoiceSentWebhookEvent): T

        fun visitInvoiceVoided(invoiceVoided: InvoiceVoidedWebhookEvent): T

        fun visitLicenseKeyCreated(licenseKeyCreated: LicenseKeyCreatedWebhookEvent): T

        fun visitPaymentCancelled(paymentCancelled: PaymentCancelledWebhookEvent): T

        fun visitPaymentFailed(paymentFailed: PaymentFailedWebhookEvent): T

        fun visitPaymentProcessing(paymentProcessing: PaymentProcessingWebhookEvent): T

        fun visitPaymentSucceeded(paymentSucceeded: PaymentSucceededWebhookEvent): T

        fun visitPayoutCreated(payoutCreated: PayoutCreatedWebhookEvent): T

        fun visitPayoutFailed(payoutFailed: PayoutFailedWebhookEvent): T

        fun visitPayoutInProgress(payoutInProgress: PayoutInProgressWebhookEvent): T

        fun visitPayoutOnHold(payoutOnHold: PayoutOnHoldWebhookEvent): T

        fun visitPayoutSuccess(payoutSuccess: PayoutSuccessWebhookEvent): T

        fun visitProductCreated(productCreated: ProductCreatedWebhookEvent): T

        fun visitProductUpdated(productUpdated: ProductUpdatedWebhookEvent): T

        fun visitRefundFailed(refundFailed: RefundFailedWebhookEvent): T

        fun visitRefundSucceeded(refundSucceeded: RefundSucceededWebhookEvent): T

        fun visitSubscriptionActive(subscriptionActive: SubscriptionActiveWebhookEvent): T

        fun visitSubscriptionCancelled(subscriptionCancelled: SubscriptionCancelledWebhookEvent): T

        fun visitSubscriptionExpired(subscriptionExpired: SubscriptionExpiredWebhookEvent): T

        fun visitSubscriptionFailed(subscriptionFailed: SubscriptionFailedWebhookEvent): T

        fun visitSubscriptionOnHold(subscriptionOnHold: SubscriptionOnHoldWebhookEvent): T

        fun visitSubscriptionPastDue(subscriptionPastDue: SubscriptionPastDueWebhookEvent): T

        fun visitSubscriptionPaused(subscriptionPaused: SubscriptionPausedWebhookEvent): T

        fun visitSubscriptionPaymentMethodInactive(
            subscriptionPaymentMethodInactive: SubscriptionPaymentMethodInactiveWebhookEvent
        ): T

        fun visitSubscriptionPlanChanged(
            subscriptionPlanChanged: SubscriptionPlanChangedWebhookEvent
        ): T

        fun visitSubscriptionReactivated(
            subscriptionReactivated: SubscriptionReactivatedWebhookEvent
        ): T

        fun visitSubscriptionRenewed(subscriptionRenewed: SubscriptionRenewedWebhookEvent): T

        fun visitSubscriptionUnpaused(subscriptionUnpaused: SubscriptionUnpausedWebhookEvent): T

        fun visitSubscriptionUpcomingResume(
            subscriptionUpcomingResume: SubscriptionUpcomingResumeWebhookEvent
        ): T

        fun visitSubscriptionUpdatePaymentMethod(
            subscriptionUpdatePaymentMethod: SubscriptionUpdatePaymentMethodWebhookEvent
        ): T

        fun visitSubscriptionUpdated(subscriptionUpdated: SubscriptionUpdatedWebhookEvent): T

        /**
         * Maps an unknown variant of [UnsafeUnwrapWebhookEvent] to a value of type [T].
         *
         * An instance of [UnsafeUnwrapWebhookEvent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws DodoPaymentsInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw DodoPaymentsInvalidDataException("Unknown UnsafeUnwrapWebhookEvent: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<UnsafeUnwrapWebhookEvent>(UnsafeUnwrapWebhookEvent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): UnsafeUnwrapWebhookEvent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject()?.get("type")?.asString()

            when (type) {
                "abandoned_checkout.detected" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<AbandonedCheckoutDetectedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(abandonedCheckoutDetected = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "abandoned_checkout.recovered" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<AbandonedCheckoutRecoveredWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(abandonedCheckoutRecovered = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "checkout_session.blocked" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CheckoutSessionBlockedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(checkoutSessionBlocked = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "checkout_session.created" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CheckoutSessionCreatedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(checkoutSessionCreated = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "checkout_session.expired" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CheckoutSessionExpiredWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(checkoutSessionExpired = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "checkout_session.updated" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CheckoutSessionUpdatedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(checkoutSessionUpdated = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.added" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditAddedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(creditAdded = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.auto_top_up.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditAutoTopUpFailedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(creditAutoTopUpFailed = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.auto_top_up.succeeded" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CreditAutoTopUpSucceededWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(creditAutoTopUpSucceeded = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.balance_low" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditBalanceLowWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(creditBalanceLow = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.deducted" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditDeductedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(creditDeducted = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.expired" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditExpiredWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(creditExpired = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.manual_adjustment" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CreditManualAdjustmentWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(creditManualAdjustment = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.overage_charged" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditOverageChargedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(creditOverageCharged = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.overage_reset" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditOverageResetWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(creditOverageReset = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.rolled_over" -> {
                    return tryDeserialize(node, jacksonTypeRef<CreditRolledOverWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(creditRolledOver = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "credit.rollover_forfeited" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<CreditRolloverForfeitedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(creditRolloverForfeited = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "customer.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<CustomerCreatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(customerCreated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "customer.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<CustomerUpdatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(customerUpdated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "discount.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<DiscountCreatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(discountCreated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "discount.deleted" -> {
                    return tryDeserialize(node, jacksonTypeRef<DiscountDeletedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(discountDeleted = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "discount.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<DiscountUpdatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(discountUpdated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.accepted" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeAcceptedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(disputeAccepted = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.cancelled" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeCancelledWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(disputeCancelled = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.challenged" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeChallengedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(disputeChallenged = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.expired" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeExpiredWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(disputeExpired = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.lost" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeLostWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(disputeLost = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.opened" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeOpenedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(disputeOpened = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dispute.won" -> {
                    return tryDeserialize(node, jacksonTypeRef<DisputeWonWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(disputeWon = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dunning.recovered" -> {
                    return tryDeserialize(node, jacksonTypeRef<DunningRecoveredWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(dunningRecovered = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "dunning.started" -> {
                    return tryDeserialize(node, jacksonTypeRef<DunningStartedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(dunningStarted = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "entitlement_grant.created" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<EntitlementGrantCreatedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(entitlementGrantCreated = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "entitlement_grant.delivered" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<EntitlementGrantDeliveredWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(entitlementGrantDelivered = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "entitlement_grant.failed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<EntitlementGrantFailedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(entitlementGrantFailed = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "entitlement_grant.revoked" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<EntitlementGrantRevokedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(entitlementGrantRevoked = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.finalized" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoiceFinalizedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(invoiceFinalized = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.marked_uncollectable" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<InvoiceMarkedUncollectableWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(invoiceMarkedUncollectable = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.paid" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoicePaidWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(invoicePaid = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.past_due" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoicePastDueWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(invoicePastDue = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.payment_failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoicePaymentFailedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(invoicePaymentFailed = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.reopened" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoiceReopenedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(invoiceReopened = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.sent" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoiceSentWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(invoiceSent = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "invoice.voided" -> {
                    return tryDeserialize(node, jacksonTypeRef<InvoiceVoidedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(invoiceVoided = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "license_key.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<LicenseKeyCreatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(licenseKeyCreated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payment.cancelled" -> {
                    return tryDeserialize(node, jacksonTypeRef<PaymentCancelledWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(paymentCancelled = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payment.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<PaymentFailedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(paymentFailed = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payment.processing" -> {
                    return tryDeserialize(node, jacksonTypeRef<PaymentProcessingWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(paymentProcessing = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payment.succeeded" -> {
                    return tryDeserialize(node, jacksonTypeRef<PaymentSucceededWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(paymentSucceeded = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payout.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<PayoutCreatedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(payoutCreated = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payout.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<PayoutFailedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(payoutFailed = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payout.in_progress" -> {
                    return tryDeserialize(node, jacksonTypeRef<PayoutInProgressWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(payoutInProgress = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payout.on_hold" -> {
                    return tryDeserialize(node, jacksonTypeRef<PayoutOnHoldWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(payoutOnHold = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "payout.success" -> {
                    return tryDeserialize(node, jacksonTypeRef<PayoutSuccessWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(payoutSuccess = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "product.created" -> {
                    return tryDeserialize(node, jacksonTypeRef<ProductCreatedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(productCreated = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "product.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<ProductUpdatedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(productUpdated = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "refund.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<RefundFailedWebhookEvent>())?.let {
                        UnsafeUnwrapWebhookEvent(refundFailed = it, _json = json)
                    } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "refund.succeeded" -> {
                    return tryDeserialize(node, jacksonTypeRef<RefundSucceededWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(refundSucceeded = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.active" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionActiveWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionActive = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.cancelled" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionCancelledWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionCancelled = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.expired" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionExpiredWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionExpired = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.failed" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionFailedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionFailed = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.on_hold" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionOnHoldWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionOnHold = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.past_due" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionPastDueWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionPastDue = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.paused" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionPausedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionPaused = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.payment_method_inactive" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SubscriptionPaymentMethodInactiveWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(
                                subscriptionPaymentMethodInactive = it,
                                _json = json,
                            )
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.plan_changed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SubscriptionPlanChangedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(subscriptionPlanChanged = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.reactivated" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SubscriptionReactivatedWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(subscriptionReactivated = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.renewed" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionRenewedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionRenewed = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.unpaused" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionUnpausedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionUnpaused = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.upcoming_resume" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SubscriptionUpcomingResumeWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(subscriptionUpcomingResume = it, _json = json)
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.update_payment_method" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SubscriptionUpdatePaymentMethodWebhookEvent>(),
                        )
                        ?.let {
                            UnsafeUnwrapWebhookEvent(
                                subscriptionUpdatePaymentMethod = it,
                                _json = json,
                            )
                        } ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
                "subscription.updated" -> {
                    return tryDeserialize(node, jacksonTypeRef<SubscriptionUpdatedWebhookEvent>())
                        ?.let { UnsafeUnwrapWebhookEvent(subscriptionUpdated = it, _json = json) }
                        ?: UnsafeUnwrapWebhookEvent(_json = json)
                }
            }

            return UnsafeUnwrapWebhookEvent(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<UnsafeUnwrapWebhookEvent>(UnsafeUnwrapWebhookEvent::class) {

        override fun serialize(
            value: UnsafeUnwrapWebhookEvent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.abandonedCheckoutDetected != null ->
                    generator.writeObject(value.abandonedCheckoutDetected)
                value.abandonedCheckoutRecovered != null ->
                    generator.writeObject(value.abandonedCheckoutRecovered)
                value.checkoutSessionBlocked != null ->
                    generator.writeObject(value.checkoutSessionBlocked)
                value.checkoutSessionCreated != null ->
                    generator.writeObject(value.checkoutSessionCreated)
                value.checkoutSessionExpired != null ->
                    generator.writeObject(value.checkoutSessionExpired)
                value.checkoutSessionUpdated != null ->
                    generator.writeObject(value.checkoutSessionUpdated)
                value.creditAdded != null -> generator.writeObject(value.creditAdded)
                value.creditAutoTopUpFailed != null ->
                    generator.writeObject(value.creditAutoTopUpFailed)
                value.creditAutoTopUpSucceeded != null ->
                    generator.writeObject(value.creditAutoTopUpSucceeded)
                value.creditBalanceLow != null -> generator.writeObject(value.creditBalanceLow)
                value.creditDeducted != null -> generator.writeObject(value.creditDeducted)
                value.creditExpired != null -> generator.writeObject(value.creditExpired)
                value.creditManualAdjustment != null ->
                    generator.writeObject(value.creditManualAdjustment)
                value.creditOverageCharged != null ->
                    generator.writeObject(value.creditOverageCharged)
                value.creditOverageReset != null -> generator.writeObject(value.creditOverageReset)
                value.creditRolledOver != null -> generator.writeObject(value.creditRolledOver)
                value.creditRolloverForfeited != null ->
                    generator.writeObject(value.creditRolloverForfeited)
                value.customerCreated != null -> generator.writeObject(value.customerCreated)
                value.customerUpdated != null -> generator.writeObject(value.customerUpdated)
                value.discountCreated != null -> generator.writeObject(value.discountCreated)
                value.discountDeleted != null -> generator.writeObject(value.discountDeleted)
                value.discountUpdated != null -> generator.writeObject(value.discountUpdated)
                value.disputeAccepted != null -> generator.writeObject(value.disputeAccepted)
                value.disputeCancelled != null -> generator.writeObject(value.disputeCancelled)
                value.disputeChallenged != null -> generator.writeObject(value.disputeChallenged)
                value.disputeExpired != null -> generator.writeObject(value.disputeExpired)
                value.disputeLost != null -> generator.writeObject(value.disputeLost)
                value.disputeOpened != null -> generator.writeObject(value.disputeOpened)
                value.disputeWon != null -> generator.writeObject(value.disputeWon)
                value.dunningRecovered != null -> generator.writeObject(value.dunningRecovered)
                value.dunningStarted != null -> generator.writeObject(value.dunningStarted)
                value.entitlementGrantCreated != null ->
                    generator.writeObject(value.entitlementGrantCreated)
                value.entitlementGrantDelivered != null ->
                    generator.writeObject(value.entitlementGrantDelivered)
                value.entitlementGrantFailed != null ->
                    generator.writeObject(value.entitlementGrantFailed)
                value.entitlementGrantRevoked != null ->
                    generator.writeObject(value.entitlementGrantRevoked)
                value.invoiceFinalized != null -> generator.writeObject(value.invoiceFinalized)
                value.invoiceMarkedUncollectable != null ->
                    generator.writeObject(value.invoiceMarkedUncollectable)
                value.invoicePaid != null -> generator.writeObject(value.invoicePaid)
                value.invoicePastDue != null -> generator.writeObject(value.invoicePastDue)
                value.invoicePaymentFailed != null ->
                    generator.writeObject(value.invoicePaymentFailed)
                value.invoiceReopened != null -> generator.writeObject(value.invoiceReopened)
                value.invoiceSent != null -> generator.writeObject(value.invoiceSent)
                value.invoiceVoided != null -> generator.writeObject(value.invoiceVoided)
                value.licenseKeyCreated != null -> generator.writeObject(value.licenseKeyCreated)
                value.paymentCancelled != null -> generator.writeObject(value.paymentCancelled)
                value.paymentFailed != null -> generator.writeObject(value.paymentFailed)
                value.paymentProcessing != null -> generator.writeObject(value.paymentProcessing)
                value.paymentSucceeded != null -> generator.writeObject(value.paymentSucceeded)
                value.payoutCreated != null -> generator.writeObject(value.payoutCreated)
                value.payoutFailed != null -> generator.writeObject(value.payoutFailed)
                value.payoutInProgress != null -> generator.writeObject(value.payoutInProgress)
                value.payoutOnHold != null -> generator.writeObject(value.payoutOnHold)
                value.payoutSuccess != null -> generator.writeObject(value.payoutSuccess)
                value.productCreated != null -> generator.writeObject(value.productCreated)
                value.productUpdated != null -> generator.writeObject(value.productUpdated)
                value.refundFailed != null -> generator.writeObject(value.refundFailed)
                value.refundSucceeded != null -> generator.writeObject(value.refundSucceeded)
                value.subscriptionActive != null -> generator.writeObject(value.subscriptionActive)
                value.subscriptionCancelled != null ->
                    generator.writeObject(value.subscriptionCancelled)
                value.subscriptionExpired != null ->
                    generator.writeObject(value.subscriptionExpired)
                value.subscriptionFailed != null -> generator.writeObject(value.subscriptionFailed)
                value.subscriptionOnHold != null -> generator.writeObject(value.subscriptionOnHold)
                value.subscriptionPastDue != null ->
                    generator.writeObject(value.subscriptionPastDue)
                value.subscriptionPaused != null -> generator.writeObject(value.subscriptionPaused)
                value.subscriptionPaymentMethodInactive != null ->
                    generator.writeObject(value.subscriptionPaymentMethodInactive)
                value.subscriptionPlanChanged != null ->
                    generator.writeObject(value.subscriptionPlanChanged)
                value.subscriptionReactivated != null ->
                    generator.writeObject(value.subscriptionReactivated)
                value.subscriptionRenewed != null ->
                    generator.writeObject(value.subscriptionRenewed)
                value.subscriptionUnpaused != null ->
                    generator.writeObject(value.subscriptionUnpaused)
                value.subscriptionUpcomingResume != null ->
                    generator.writeObject(value.subscriptionUpcomingResume)
                value.subscriptionUpdatePaymentMethod != null ->
                    generator.writeObject(value.subscriptionUpdatePaymentMethod)
                value.subscriptionUpdated != null ->
                    generator.writeObject(value.subscriptionUpdated)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid UnsafeUnwrapWebhookEvent")
            }
        }
    }
}
