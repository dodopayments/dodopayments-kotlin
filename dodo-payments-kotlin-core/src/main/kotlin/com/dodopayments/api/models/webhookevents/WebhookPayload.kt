// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhookevents

import com.dodopayments.api.core.BaseDeserializer
import com.dodopayments.api.core.BaseSerializer
import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.getOrThrow
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry
import com.dodopayments.api.models.discounts.DiscountDetail
import com.dodopayments.api.models.disputes.Dispute as GlobalDispute
import com.dodopayments.api.models.disputes.DisputeStage
import com.dodopayments.api.models.disputes.DisputeStatus
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.models.entitlements.EntitlementIntegrationType
import com.dodopayments.api.models.entitlements.Feature
import com.dodopayments.api.models.entitlements.grants.EntitlementGrant
import com.dodopayments.api.models.entitlements.grants.LicenseKeyGrant
import com.dodopayments.api.models.invoices.CollectionMethod
import com.dodopayments.api.models.invoices.DunningState
import com.dodopayments.api.models.invoices.Invoice
import com.dodopayments.api.models.invoices.InvoiceLine
import com.dodopayments.api.models.invoices.InvoiceStatus
import com.dodopayments.api.models.licensekeys.LicenseKey
import com.dodopayments.api.models.licensekeys.LicenseKeyStatus
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.FeeAmount
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AcceptedPolicy
import com.dodopayments.api.models.payments.BillingAddress
import com.dodopayments.api.models.payments.ChargeType
import com.dodopayments.api.models.payments.CustomFieldResponse
import com.dodopayments.api.models.payments.CustomerLimitedDetails
import com.dodopayments.api.models.payments.IntentStatus
import com.dodopayments.api.models.payments.Payment
import com.dodopayments.api.models.payments.PaymentRefundStatus
import com.dodopayments.api.models.payments.RefundListItem
import com.dodopayments.api.models.payments.SubscriptionServicePeriod
import com.dodopayments.api.models.payments.ThreeDSFlow
import com.dodopayments.api.models.payments.ThreeDSStatus
import com.dodopayments.api.models.products.DigitalProductDelivery
import com.dodopayments.api.models.refunds.Refund
import com.dodopayments.api.models.refunds.RefundNetworkReferenceType
import com.dodopayments.api.models.refunds.RefundStatus
import com.dodopayments.api.models.subscriptions.AddonCartResponseItem
import com.dodopayments.api.models.subscriptions.CancellationFeedback
import com.dodopayments.api.models.subscriptions.CreditEntitlementCartResponse
import com.dodopayments.api.models.subscriptions.MeterCartResponseItem
import com.dodopayments.api.models.subscriptions.MeterCreditEntitlementCartResponse
import com.dodopayments.api.models.subscriptions.ScheduledPlanChange
import com.dodopayments.api.models.subscriptions.Subscription
import com.dodopayments.api.models.subscriptions.SubscriptionCancelledBy
import com.dodopayments.api.models.subscriptions.SubscriptionStatus
import com.dodopayments.api.models.subscriptions.TimeInterval
import com.dodopayments.api.models.subscriptions.UsageThresholdFailureAction
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class WebhookPayload
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val businessId: JsonField<String>,
    private val data: JsonField<Data>,
    private val timestamp: JsonField<OffsetDateTime>,
    private val type: JsonField<WebhookEventType>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("business_id")
        @ExcludeMissing
        businessId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("timestamp")
        @ExcludeMissing
        timestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<WebhookEventType> = JsonMissing.of(),
    ) : this(businessId, data, timestamp, type, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun businessId(): String = businessId.getRequired("business_id")

    /**
     * The latest data at the time of delivery attempt
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): Data = data.getRequired("data")

    /**
     * The timestamp of when the event occurred (not necessarily the same of when it was delivered)
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun timestamp(): OffsetDateTime = timestamp.getRequired("timestamp")

    /**
     * Event types for Dodo events
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): WebhookEventType = type.getRequired("type")

    /**
     * Returns the raw JSON value of [businessId].
     *
     * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("business_id") @ExcludeMissing fun _businessId(): JsonField<String> = businessId

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

    /**
     * Returns the raw JSON value of [timestamp].
     *
     * Unlike [timestamp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("timestamp")
    @ExcludeMissing
    fun _timestamp(): JsonField<OffsetDateTime> = timestamp

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<WebhookEventType> = type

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
         * Returns a mutable builder for constructing an instance of [WebhookPayload].
         *
         * The following fields are required:
         * ```kotlin
         * .businessId()
         * .data()
         * .timestamp()
         * .type()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [WebhookPayload]. */
    class Builder internal constructor() {

        private var businessId: JsonField<String>? = null
        private var data: JsonField<Data>? = null
        private var timestamp: JsonField<OffsetDateTime>? = null
        private var type: JsonField<WebhookEventType>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(webhookPayload: WebhookPayload) = apply {
            businessId = webhookPayload.businessId
            data = webhookPayload.data
            timestamp = webhookPayload.timestamp
            type = webhookPayload.type
            additionalProperties = webhookPayload.additionalProperties.toMutableMap()
        }

        fun businessId(businessId: String) = businessId(JsonField.of(businessId))

        /**
         * Sets [Builder.businessId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.businessId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun businessId(businessId: JsonField<String>) = apply { this.businessId = businessId }

        /** The latest data at the time of delivery attempt */
        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

        /** Alias for calling [data] with `Data.ofPayment(payment)`. */
        fun data(payment: Data.Payment) = data(Data.ofPayment(payment))

        /** Alias for calling [data] with `Data.ofSubscription(subscription)`. */
        fun data(subscription: Data.Subscription) = data(Data.ofSubscription(subscription))

        /** Alias for calling [data] with `Data.ofRefund(refund)`. */
        fun data(refund: Data.Refund) = data(Data.ofRefund(refund))

        /** Alias for calling [data] with `Data.ofDispute(dispute)`. */
        fun data(dispute: Data.Dispute) = data(Data.ofDispute(dispute))

        /** Alias for calling [data] with `Data.ofLicenseKey(licenseKey)`. */
        fun data(licenseKey: Data.LicenseKey) = data(Data.ofLicenseKey(licenseKey))

        /** Alias for calling [data] with `Data.ofPayout(payout)`. */
        fun data(payout: Data.Payout) = data(Data.ofPayout(payout))

        /** Alias for calling [data] with `Data.ofCreditLedgerEntry(creditLedgerEntry)`. */
        fun data(creditLedgerEntry: Data.CreditLedgerEntry) =
            data(Data.ofCreditLedgerEntry(creditLedgerEntry))

        /** Alias for calling [data] with `Data.ofCreditBalanceLow(creditBalanceLow)`. */
        fun data(creditBalanceLow: Data.CreditBalanceLow) =
            data(Data.ofCreditBalanceLow(creditBalanceLow))

        /** Alias for calling [data] with `Data.ofCreditAutoTopUp(creditAutoTopUp)`. */
        fun data(creditAutoTopUp: Data.CreditAutoTopUp) =
            data(Data.ofCreditAutoTopUp(creditAutoTopUp))

        /** Alias for calling [data] with `Data.ofAbandonedCheckout(abandonedCheckout)`. */
        fun data(abandonedCheckout: Data.AbandonedCheckout) =
            data(Data.ofAbandonedCheckout(abandonedCheckout))

        /** Alias for calling [data] with `Data.ofDunningAttempt(dunningAttempt)`. */
        fun data(dunningAttempt: Data.DunningAttempt) = data(Data.ofDunningAttempt(dunningAttempt))

        /** Alias for calling [data] with `Data.ofEntitlementGrant(entitlementGrant)`. */
        fun data(entitlementGrant: Data.EntitlementGrant) =
            data(Data.ofEntitlementGrant(entitlementGrant))

        /** Alias for calling [data] with `Data.ofInvoice(invoice)`. */
        fun data(invoice: Data.Invoice) = data(Data.ofInvoice(invoice))

        /**
         * Alias for calling [data] with `Data.ofCheckoutSessionBlocked(checkoutSessionBlocked)`.
         */
        fun data(checkoutSessionBlocked: Data.CheckoutSessionBlocked) =
            data(Data.ofCheckoutSessionBlocked(checkoutSessionBlocked))

        /**
         * The timestamp of when the event occurred (not necessarily the same of when it was
         * delivered)
         */
        fun timestamp(timestamp: OffsetDateTime) = timestamp(JsonField.of(timestamp))

        /**
         * Sets [Builder.timestamp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timestamp] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun timestamp(timestamp: JsonField<OffsetDateTime>) = apply { this.timestamp = timestamp }

        /** Event types for Dodo events */
        fun type(type: WebhookEventType) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [WebhookEventType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun type(type: JsonField<WebhookEventType>) = apply { this.type = type }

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
         * Returns an immutable instance of [WebhookPayload].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .businessId()
         * .data()
         * .timestamp()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookPayload =
            WebhookPayload(
                checkRequired("businessId", businessId),
                checkRequired("data", data),
                checkRequired("timestamp", timestamp),
                checkRequired("type", type),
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
    fun validate(): WebhookPayload = apply {
        if (validated) {
            return@apply
        }

        businessId()
        data().validate()
        timestamp()
        type().validate()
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
        (if (businessId.asKnown() == null) 0 else 1) +
            (data.asKnown()?.validity() ?: 0) +
            (if (timestamp.asKnown() == null) 0 else 1) +
            (type.asKnown()?.validity() ?: 0)

    /** The latest data at the time of delivery attempt */
    @JsonDeserialize(using = Data.Deserializer::class)
    @JsonSerialize(using = Data.Serializer::class)
    class Data
    private constructor(
        private val payment: Payment? = null,
        private val subscription: Subscription? = null,
        private val refund: Refund? = null,
        private val dispute: Dispute? = null,
        private val licenseKey: LicenseKey? = null,
        private val payout: Payout? = null,
        private val creditLedgerEntry: CreditLedgerEntry? = null,
        private val creditBalanceLow: CreditBalanceLow? = null,
        private val creditAutoTopUp: CreditAutoTopUp? = null,
        private val abandonedCheckout: AbandonedCheckout? = null,
        private val dunningAttempt: DunningAttempt? = null,
        private val entitlementGrant: EntitlementGrant? = null,
        private val invoice: Invoice? = null,
        private val checkoutSessionBlocked: CheckoutSessionBlocked? = null,
        private val _json: JsonValue? = null,
    ) {

        fun payment(): Payment? = payment

        /** Response struct representing subscription details */
        fun subscription(): Subscription? = subscription

        fun refund(): Refund? = refund

        fun dispute(): Dispute? = dispute

        fun licenseKey(): LicenseKey? = licenseKey

        fun payout(): Payout? = payout

        /** Response for a ledger entry */
        fun creditLedgerEntry(): CreditLedgerEntry? = creditLedgerEntry

        fun creditBalanceLow(): CreditBalanceLow? = creditBalanceLow

        fun creditAutoTopUp(): CreditAutoTopUp? = creditAutoTopUp

        fun abandonedCheckout(): AbandonedCheckout? = abandonedCheckout

        fun dunningAttempt(): DunningAttempt? = dunningAttempt

        /**
         * Detailed view of a single entitlement grant: who it's for, its lifecycle state, and any
         * integration-specific delivery payload.
         */
        fun entitlementGrant(): EntitlementGrant? = entitlementGrant

        /** An invoice-led invoice. Every read and every `invoice.*` webhook uses this schema. */
        fun invoice(): Invoice? = invoice

        fun checkoutSessionBlocked(): CheckoutSessionBlocked? = checkoutSessionBlocked

        fun isPayment(): Boolean = payment != null

        fun isSubscription(): Boolean = subscription != null

        fun isRefund(): Boolean = refund != null

        fun isDispute(): Boolean = dispute != null

        fun isLicenseKey(): Boolean = licenseKey != null

        fun isPayout(): Boolean = payout != null

        fun isCreditLedgerEntry(): Boolean = creditLedgerEntry != null

        fun isCreditBalanceLow(): Boolean = creditBalanceLow != null

        fun isCreditAutoTopUp(): Boolean = creditAutoTopUp != null

        fun isAbandonedCheckout(): Boolean = abandonedCheckout != null

        fun isDunningAttempt(): Boolean = dunningAttempt != null

        fun isEntitlementGrant(): Boolean = entitlementGrant != null

        fun isInvoice(): Boolean = invoice != null

        fun isCheckoutSessionBlocked(): Boolean = checkoutSessionBlocked != null

        fun asPayment(): Payment = payment.getOrThrow("payment")

        /** Response struct representing subscription details */
        fun asSubscription(): Subscription = subscription.getOrThrow("subscription")

        fun asRefund(): Refund = refund.getOrThrow("refund")

        fun asDispute(): Dispute = dispute.getOrThrow("dispute")

        fun asLicenseKey(): LicenseKey = licenseKey.getOrThrow("licenseKey")

        fun asPayout(): Payout = payout.getOrThrow("payout")

        /** Response for a ledger entry */
        fun asCreditLedgerEntry(): CreditLedgerEntry =
            creditLedgerEntry.getOrThrow("creditLedgerEntry")

        fun asCreditBalanceLow(): CreditBalanceLow = creditBalanceLow.getOrThrow("creditBalanceLow")

        fun asCreditAutoTopUp(): CreditAutoTopUp = creditAutoTopUp.getOrThrow("creditAutoTopUp")

        fun asAbandonedCheckout(): AbandonedCheckout =
            abandonedCheckout.getOrThrow("abandonedCheckout")

        fun asDunningAttempt(): DunningAttempt = dunningAttempt.getOrThrow("dunningAttempt")

        /**
         * Detailed view of a single entitlement grant: who it's for, its lifecycle state, and any
         * integration-specific delivery payload.
         */
        fun asEntitlementGrant(): EntitlementGrant = entitlementGrant.getOrThrow("entitlementGrant")

        /** An invoice-led invoice. Every read and every `invoice.*` webhook uses this schema. */
        fun asInvoice(): Invoice = invoice.getOrThrow("invoice")

        fun asCheckoutSessionBlocked(): CheckoutSessionBlocked =
            checkoutSessionBlocked.getOrThrow("checkoutSessionBlocked")

        fun _json(): JsonValue? = _json

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```kotlin
         * import com.dodopayments.api.core.JsonValue
         *
         * val result: String? = data.accept(object : Data.Visitor<String?> {
         *     override fun visitPayment(payment: Payment): String? = payment.toString()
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
         * @throws DodoPaymentsInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                payment != null -> visitor.visitPayment(payment)
                subscription != null -> visitor.visitSubscription(subscription)
                refund != null -> visitor.visitRefund(refund)
                dispute != null -> visitor.visitDispute(dispute)
                licenseKey != null -> visitor.visitLicenseKey(licenseKey)
                payout != null -> visitor.visitPayout(payout)
                creditLedgerEntry != null -> visitor.visitCreditLedgerEntry(creditLedgerEntry)
                creditBalanceLow != null -> visitor.visitCreditBalanceLow(creditBalanceLow)
                creditAutoTopUp != null -> visitor.visitCreditAutoTopUp(creditAutoTopUp)
                abandonedCheckout != null -> visitor.visitAbandonedCheckout(abandonedCheckout)
                dunningAttempt != null -> visitor.visitDunningAttempt(dunningAttempt)
                entitlementGrant != null -> visitor.visitEntitlementGrant(entitlementGrant)
                invoice != null -> visitor.visitInvoice(invoice)
                checkoutSessionBlocked != null ->
                    visitor.visitCheckoutSessionBlocked(checkoutSessionBlocked)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitPayment(payment: Payment) {
                        payment.validate()
                    }

                    override fun visitSubscription(subscription: Subscription) {
                        subscription.validate()
                    }

                    override fun visitRefund(refund: Refund) {
                        refund.validate()
                    }

                    override fun visitDispute(dispute: Dispute) {
                        dispute.validate()
                    }

                    override fun visitLicenseKey(licenseKey: LicenseKey) {
                        licenseKey.validate()
                    }

                    override fun visitPayout(payout: Payout) {
                        payout.validate()
                    }

                    override fun visitCreditLedgerEntry(creditLedgerEntry: CreditLedgerEntry) {
                        creditLedgerEntry.validate()
                    }

                    override fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLow) {
                        creditBalanceLow.validate()
                    }

                    override fun visitCreditAutoTopUp(creditAutoTopUp: CreditAutoTopUp) {
                        creditAutoTopUp.validate()
                    }

                    override fun visitAbandonedCheckout(abandonedCheckout: AbandonedCheckout) {
                        abandonedCheckout.validate()
                    }

                    override fun visitDunningAttempt(dunningAttempt: DunningAttempt) {
                        dunningAttempt.validate()
                    }

                    override fun visitEntitlementGrant(entitlementGrant: EntitlementGrant) {
                        entitlementGrant.validate()
                    }

                    override fun visitInvoice(invoice: Invoice) {
                        invoice.validate()
                    }

                    override fun visitCheckoutSessionBlocked(
                        checkoutSessionBlocked: CheckoutSessionBlocked
                    ) {
                        checkoutSessionBlocked.validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitPayment(payment: Payment) = payment.validity()

                    override fun visitSubscription(subscription: Subscription) =
                        subscription.validity()

                    override fun visitRefund(refund: Refund) = refund.validity()

                    override fun visitDispute(dispute: Dispute) = dispute.validity()

                    override fun visitLicenseKey(licenseKey: LicenseKey) = licenseKey.validity()

                    override fun visitPayout(payout: Payout) = payout.validity()

                    override fun visitCreditLedgerEntry(creditLedgerEntry: CreditLedgerEntry) =
                        creditLedgerEntry.validity()

                    override fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLow) =
                        creditBalanceLow.validity()

                    override fun visitCreditAutoTopUp(creditAutoTopUp: CreditAutoTopUp) =
                        creditAutoTopUp.validity()

                    override fun visitAbandonedCheckout(abandonedCheckout: AbandonedCheckout) =
                        abandonedCheckout.validity()

                    override fun visitDunningAttempt(dunningAttempt: DunningAttempt) =
                        dunningAttempt.validity()

                    override fun visitEntitlementGrant(entitlementGrant: EntitlementGrant) =
                        entitlementGrant.validity()

                    override fun visitInvoice(invoice: Invoice) = invoice.validity()

                    override fun visitCheckoutSessionBlocked(
                        checkoutSessionBlocked: CheckoutSessionBlocked
                    ) = checkoutSessionBlocked.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                payment == other.payment &&
                subscription == other.subscription &&
                refund == other.refund &&
                dispute == other.dispute &&
                licenseKey == other.licenseKey &&
                payout == other.payout &&
                creditLedgerEntry == other.creditLedgerEntry &&
                creditBalanceLow == other.creditBalanceLow &&
                creditAutoTopUp == other.creditAutoTopUp &&
                abandonedCheckout == other.abandonedCheckout &&
                dunningAttempt == other.dunningAttempt &&
                entitlementGrant == other.entitlementGrant &&
                invoice == other.invoice &&
                checkoutSessionBlocked == other.checkoutSessionBlocked
        }

        override fun hashCode(): Int =
            Objects.hash(
                payment,
                subscription,
                refund,
                dispute,
                licenseKey,
                payout,
                creditLedgerEntry,
                creditBalanceLow,
                creditAutoTopUp,
                abandonedCheckout,
                dunningAttempt,
                entitlementGrant,
                invoice,
                checkoutSessionBlocked,
            )

        override fun toString(): String =
            when {
                payment != null -> "Data{payment=$payment}"
                subscription != null -> "Data{subscription=$subscription}"
                refund != null -> "Data{refund=$refund}"
                dispute != null -> "Data{dispute=$dispute}"
                licenseKey != null -> "Data{licenseKey=$licenseKey}"
                payout != null -> "Data{payout=$payout}"
                creditLedgerEntry != null -> "Data{creditLedgerEntry=$creditLedgerEntry}"
                creditBalanceLow != null -> "Data{creditBalanceLow=$creditBalanceLow}"
                creditAutoTopUp != null -> "Data{creditAutoTopUp=$creditAutoTopUp}"
                abandonedCheckout != null -> "Data{abandonedCheckout=$abandonedCheckout}"
                dunningAttempt != null -> "Data{dunningAttempt=$dunningAttempt}"
                entitlementGrant != null -> "Data{entitlementGrant=$entitlementGrant}"
                invoice != null -> "Data{invoice=$invoice}"
                checkoutSessionBlocked != null ->
                    "Data{checkoutSessionBlocked=$checkoutSessionBlocked}"
                _json != null -> "Data{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Data")
            }

        companion object {

            fun ofPayment(payment: Payment) = Data(payment = payment)

            /** Response struct representing subscription details */
            fun ofSubscription(subscription: Subscription) = Data(subscription = subscription)

            fun ofRefund(refund: Refund) = Data(refund = refund)

            fun ofDispute(dispute: Dispute) = Data(dispute = dispute)

            fun ofLicenseKey(licenseKey: LicenseKey) = Data(licenseKey = licenseKey)

            fun ofPayout(payout: Payout) = Data(payout = payout)

            /** Response for a ledger entry */
            fun ofCreditLedgerEntry(creditLedgerEntry: CreditLedgerEntry) =
                Data(creditLedgerEntry = creditLedgerEntry)

            fun ofCreditBalanceLow(creditBalanceLow: CreditBalanceLow) =
                Data(creditBalanceLow = creditBalanceLow)

            fun ofCreditAutoTopUp(creditAutoTopUp: CreditAutoTopUp) =
                Data(creditAutoTopUp = creditAutoTopUp)

            fun ofAbandonedCheckout(abandonedCheckout: AbandonedCheckout) =
                Data(abandonedCheckout = abandonedCheckout)

            fun ofDunningAttempt(dunningAttempt: DunningAttempt) =
                Data(dunningAttempt = dunningAttempt)

            /**
             * Detailed view of a single entitlement grant: who it's for, its lifecycle state, and
             * any integration-specific delivery payload.
             */
            fun ofEntitlementGrant(entitlementGrant: EntitlementGrant) =
                Data(entitlementGrant = entitlementGrant)

            /**
             * An invoice-led invoice. Every read and every `invoice.*` webhook uses this schema.
             */
            fun ofInvoice(invoice: Invoice) = Data(invoice = invoice)

            fun ofCheckoutSessionBlocked(checkoutSessionBlocked: CheckoutSessionBlocked) =
                Data(checkoutSessionBlocked = checkoutSessionBlocked)
        }

        /** An interface that defines how to map each variant of [Data] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitPayment(payment: Payment): T

            /** Response struct representing subscription details */
            fun visitSubscription(subscription: Subscription): T

            fun visitRefund(refund: Refund): T

            fun visitDispute(dispute: Dispute): T

            fun visitLicenseKey(licenseKey: LicenseKey): T

            fun visitPayout(payout: Payout): T

            /** Response for a ledger entry */
            fun visitCreditLedgerEntry(creditLedgerEntry: CreditLedgerEntry): T

            fun visitCreditBalanceLow(creditBalanceLow: CreditBalanceLow): T

            fun visitCreditAutoTopUp(creditAutoTopUp: CreditAutoTopUp): T

            fun visitAbandonedCheckout(abandonedCheckout: AbandonedCheckout): T

            fun visitDunningAttempt(dunningAttempt: DunningAttempt): T

            /**
             * Detailed view of a single entitlement grant: who it's for, its lifecycle state, and
             * any integration-specific delivery payload.
             */
            fun visitEntitlementGrant(entitlementGrant: EntitlementGrant): T

            /**
             * An invoice-led invoice. Every read and every `invoice.*` webhook uses this schema.
             */
            fun visitInvoice(invoice: Invoice): T

            fun visitCheckoutSessionBlocked(checkoutSessionBlocked: CheckoutSessionBlocked): T

            /**
             * Maps an unknown variant of [Data] to a value of type [T].
             *
             * An instance of [Data] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws DodoPaymentsInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw DodoPaymentsInvalidDataException("Unknown Data: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Data>(Data::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Data {
                val json = JsonValue.fromJsonNode(node)
                val payloadType = json.asObject()?.get("payload_type")?.asString()

                when (payloadType) {
                    "Payment" -> {
                        return tryDeserialize(node, jacksonTypeRef<Payment>())?.let {
                            Data(payment = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "Subscription" -> {
                        return tryDeserialize(node, jacksonTypeRef<Subscription>())?.let {
                            Data(subscription = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "Refund" -> {
                        return tryDeserialize(node, jacksonTypeRef<Refund>())?.let {
                            Data(refund = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "Dispute" -> {
                        return tryDeserialize(node, jacksonTypeRef<Dispute>())?.let {
                            Data(dispute = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "LicenseKey" -> {
                        return tryDeserialize(node, jacksonTypeRef<LicenseKey>())?.let {
                            Data(licenseKey = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "Payout" -> {
                        return tryDeserialize(node, jacksonTypeRef<Payout>())?.let {
                            Data(payout = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "CreditLedgerEntry" -> {
                        return tryDeserialize(node, jacksonTypeRef<CreditLedgerEntry>())?.let {
                            Data(creditLedgerEntry = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "CreditBalanceLow" -> {
                        return tryDeserialize(node, jacksonTypeRef<CreditBalanceLow>())?.let {
                            Data(creditBalanceLow = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "CreditAutoTopUp" -> {
                        return tryDeserialize(node, jacksonTypeRef<CreditAutoTopUp>())?.let {
                            Data(creditAutoTopUp = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "AbandonedCheckout" -> {
                        return tryDeserialize(node, jacksonTypeRef<AbandonedCheckout>())?.let {
                            Data(abandonedCheckout = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "DunningAttempt" -> {
                        return tryDeserialize(node, jacksonTypeRef<DunningAttempt>())?.let {
                            Data(dunningAttempt = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "EntitlementGrant" -> {
                        return tryDeserialize(node, jacksonTypeRef<EntitlementGrant>())?.let {
                            Data(entitlementGrant = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "Invoice" -> {
                        return tryDeserialize(node, jacksonTypeRef<Invoice>())?.let {
                            Data(invoice = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "CheckoutSessionBlocked" -> {
                        return tryDeserialize(node, jacksonTypeRef<CheckoutSessionBlocked>())?.let {
                            Data(checkoutSessionBlocked = it, _json = json)
                        } ?: Data(_json = json)
                    }
                }

                return Data(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Data>(Data::class) {

            override fun serialize(
                value: Data,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.payment != null -> generator.writeObject(value.payment)
                    value.subscription != null -> generator.writeObject(value.subscription)
                    value.refund != null -> generator.writeObject(value.refund)
                    value.dispute != null -> generator.writeObject(value.dispute)
                    value.licenseKey != null -> generator.writeObject(value.licenseKey)
                    value.payout != null -> generator.writeObject(value.payout)
                    value.creditLedgerEntry != null ->
                        generator.writeObject(value.creditLedgerEntry)
                    value.creditBalanceLow != null -> generator.writeObject(value.creditBalanceLow)
                    value.creditAutoTopUp != null -> generator.writeObject(value.creditAutoTopUp)
                    value.abandonedCheckout != null ->
                        generator.writeObject(value.abandonedCheckout)
                    value.dunningAttempt != null -> generator.writeObject(value.dunningAttempt)
                    value.entitlementGrant != null -> generator.writeObject(value.entitlementGrant)
                    value.invoice != null -> generator.writeObject(value.invoice)
                    value.checkoutSessionBlocked != null ->
                        generator.writeObject(value.checkoutSessionBlocked)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Data")
                }
            }
        }

        class Payment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val acceptedPolicies: JsonField<List<AcceptedPolicy>>,
            private val billing: JsonField<BillingAddress>,
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val currency: JsonField<Currency>,
            private val customer: JsonField<CustomerLimitedDetails>,
            private val digitalProductsDelivered: JsonField<Boolean>,
            private val disputes: JsonField<List<GlobalDispute>>,
            private val includesUsage: JsonField<Boolean>,
            private val isMultiSubscription: JsonField<Boolean>,
            private val isUpdatePaymentMethod: JsonField<Boolean>,
            private val metadata: JsonField<Metadata>,
            private val paymentId: JsonField<String>,
            private val paymentProvider:
                JsonField<com.dodopayments.api.models.payments.Payment.PaymentProvider>,
            private val refunds: JsonField<List<RefundListItem>>,
            private val retryAttempt: JsonField<Int>,
            private val servicePeriods: JsonField<List<SubscriptionServicePeriod>>,
            private val settlementAmount: JsonField<Int>,
            private val settlementCurrency: JsonField<Currency>,
            private val subscriptionIds: JsonField<List<String>>,
            private val termsAccepted: JsonField<Boolean>,
            private val totalAmount: JsonField<Int>,
            private val cardExpMonth: JsonField<String>,
            private val cardExpYear: JsonField<String>,
            private val cardHolderName: JsonField<String>,
            private val cardIssuingCountry: JsonField<CountryCode>,
            private val cardLastFour: JsonField<String>,
            private val cardNetwork: JsonField<String>,
            private val cardType: JsonField<String>,
            private val chargeType: JsonField<ChargeType>,
            private val checkoutSessionId: JsonField<String>,
            private val customFieldResponses: JsonField<List<CustomFieldResponse>>,
            private val discountId: JsonField<String>,
            private val discounts: JsonField<List<DiscountDetail>>,
            private val errorCode: JsonField<String>,
            private val errorMessage: JsonField<String>,
            private val invoiceId: JsonField<String>,
            private val invoiceUrl: JsonField<String>,
            private val paymentLink: JsonField<String>,
            private val paymentMethod: JsonField<String>,
            private val paymentMethodId: JsonField<String>,
            private val paymentMethodType: JsonField<String>,
            private val productCart:
                JsonField<List<com.dodopayments.api.models.payments.Payment.ProductCart>>,
            private val refundStatus: JsonField<PaymentRefundStatus>,
            private val settlementFee: JsonField<Long>,
            private val settlementTax: JsonField<Int>,
            private val status: JsonField<IntentStatus>,
            private val subscriptionId: JsonField<String>,
            private val tax: JsonField<Int>,
            private val termsAcceptedAt: JsonField<OffsetDateTime>,
            private val threeDSFlow: JsonField<ThreeDSFlow>,
            private val threeDSStatus: JsonField<ThreeDSStatus>,
            private val threeDSVersion: JsonField<String>,
            private val updatedAt: JsonField<OffsetDateTime>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("accepted_policies")
                @ExcludeMissing
                acceptedPolicies: JsonField<List<AcceptedPolicy>> = JsonMissing.of(),
                @JsonProperty("billing")
                @ExcludeMissing
                billing: JsonField<BillingAddress> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("customer")
                @ExcludeMissing
                customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
                @JsonProperty("digital_products_delivered")
                @ExcludeMissing
                digitalProductsDelivered: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("disputes")
                @ExcludeMissing
                disputes: JsonField<List<GlobalDispute>> = JsonMissing.of(),
                @JsonProperty("includes_usage")
                @ExcludeMissing
                includesUsage: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("is_multi_subscription")
                @ExcludeMissing
                isMultiSubscription: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("is_update_payment_method")
                @ExcludeMissing
                isUpdatePaymentMethod: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_provider")
                @ExcludeMissing
                paymentProvider:
                    JsonField<com.dodopayments.api.models.payments.Payment.PaymentProvider> =
                    JsonMissing.of(),
                @JsonProperty("refunds")
                @ExcludeMissing
                refunds: JsonField<List<RefundListItem>> = JsonMissing.of(),
                @JsonProperty("retry_attempt")
                @ExcludeMissing
                retryAttempt: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("service_periods")
                @ExcludeMissing
                servicePeriods: JsonField<List<SubscriptionServicePeriod>> = JsonMissing.of(),
                @JsonProperty("settlement_amount")
                @ExcludeMissing
                settlementAmount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("settlement_currency")
                @ExcludeMissing
                settlementCurrency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("subscription_ids")
                @ExcludeMissing
                subscriptionIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("terms_accepted")
                @ExcludeMissing
                termsAccepted: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("total_amount")
                @ExcludeMissing
                totalAmount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("card_exp_month")
                @ExcludeMissing
                cardExpMonth: JsonField<String> = JsonMissing.of(),
                @JsonProperty("card_exp_year")
                @ExcludeMissing
                cardExpYear: JsonField<String> = JsonMissing.of(),
                @JsonProperty("card_holder_name")
                @ExcludeMissing
                cardHolderName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("card_issuing_country")
                @ExcludeMissing
                cardIssuingCountry: JsonField<CountryCode> = JsonMissing.of(),
                @JsonProperty("card_last_four")
                @ExcludeMissing
                cardLastFour: JsonField<String> = JsonMissing.of(),
                @JsonProperty("card_network")
                @ExcludeMissing
                cardNetwork: JsonField<String> = JsonMissing.of(),
                @JsonProperty("card_type")
                @ExcludeMissing
                cardType: JsonField<String> = JsonMissing.of(),
                @JsonProperty("charge_type")
                @ExcludeMissing
                chargeType: JsonField<ChargeType> = JsonMissing.of(),
                @JsonProperty("checkout_session_id")
                @ExcludeMissing
                checkoutSessionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("custom_field_responses")
                @ExcludeMissing
                customFieldResponses: JsonField<List<CustomFieldResponse>> = JsonMissing.of(),
                @JsonProperty("discount_id")
                @ExcludeMissing
                discountId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("discounts")
                @ExcludeMissing
                discounts: JsonField<List<DiscountDetail>> = JsonMissing.of(),
                @JsonProperty("error_code")
                @ExcludeMissing
                errorCode: JsonField<String> = JsonMissing.of(),
                @JsonProperty("error_message")
                @ExcludeMissing
                errorMessage: JsonField<String> = JsonMissing.of(),
                @JsonProperty("invoice_id")
                @ExcludeMissing
                invoiceId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("invoice_url")
                @ExcludeMissing
                invoiceUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_link")
                @ExcludeMissing
                paymentLink: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_method")
                @ExcludeMissing
                paymentMethod: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_method_id")
                @ExcludeMissing
                paymentMethodId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_method_type")
                @ExcludeMissing
                paymentMethodType: JsonField<String> = JsonMissing.of(),
                @JsonProperty("product_cart")
                @ExcludeMissing
                productCart:
                    JsonField<List<com.dodopayments.api.models.payments.Payment.ProductCart>> =
                    JsonMissing.of(),
                @JsonProperty("refund_status")
                @ExcludeMissing
                refundStatus: JsonField<PaymentRefundStatus> = JsonMissing.of(),
                @JsonProperty("settlement_fee")
                @ExcludeMissing
                settlementFee: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("settlement_tax")
                @ExcludeMissing
                settlementTax: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<IntentStatus> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tax") @ExcludeMissing tax: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("terms_accepted_at")
                @ExcludeMissing
                termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("three_ds_flow")
                @ExcludeMissing
                threeDSFlow: JsonField<ThreeDSFlow> = JsonMissing.of(),
                @JsonProperty("three_ds_status")
                @ExcludeMissing
                threeDSStatus: JsonField<ThreeDSStatus> = JsonMissing.of(),
                @JsonProperty("three_ds_version")
                @ExcludeMissing
                threeDSVersion: JsonField<String> = JsonMissing.of(),
                @JsonProperty("updated_at")
                @ExcludeMissing
                updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                acceptedPolicies,
                billing,
                brandId,
                businessId,
                createdAt,
                currency,
                customer,
                digitalProductsDelivered,
                disputes,
                includesUsage,
                isMultiSubscription,
                isUpdatePaymentMethod,
                metadata,
                paymentId,
                paymentProvider,
                refunds,
                retryAttempt,
                servicePeriods,
                settlementAmount,
                settlementCurrency,
                subscriptionIds,
                termsAccepted,
                totalAmount,
                cardExpMonth,
                cardExpYear,
                cardHolderName,
                cardIssuingCountry,
                cardLastFour,
                cardNetwork,
                cardType,
                chargeType,
                checkoutSessionId,
                customFieldResponses,
                discountId,
                discounts,
                errorCode,
                errorMessage,
                invoiceId,
                invoiceUrl,
                paymentLink,
                paymentMethod,
                paymentMethodId,
                paymentMethodType,
                productCart,
                refundStatus,
                settlementFee,
                settlementTax,
                status,
                subscriptionId,
                tax,
                termsAcceptedAt,
                threeDSFlow,
                threeDSStatus,
                threeDSVersion,
                updatedAt,
                payloadType,
                mutableMapOf(),
            )

            fun toPayment(): Payment =
                Payment.builder()
                    .acceptedPolicies(acceptedPolicies)
                    .billing(billing)
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .currency(currency)
                    .customer(customer)
                    .digitalProductsDelivered(digitalProductsDelivered)
                    .disputes(disputes)
                    .includesUsage(includesUsage)
                    .isMultiSubscription(isMultiSubscription)
                    .isUpdatePaymentMethod(isUpdatePaymentMethod)
                    .metadata(metadata)
                    .paymentId(paymentId)
                    .paymentProvider(paymentProvider)
                    .refunds(refunds)
                    .retryAttempt(retryAttempt)
                    .servicePeriods(servicePeriods)
                    .settlementAmount(settlementAmount)
                    .settlementCurrency(settlementCurrency)
                    .subscriptionIds(subscriptionIds)
                    .termsAccepted(termsAccepted)
                    .totalAmount(totalAmount)
                    .cardExpMonth(cardExpMonth)
                    .cardExpYear(cardExpYear)
                    .cardHolderName(cardHolderName)
                    .cardIssuingCountry(cardIssuingCountry)
                    .cardLastFour(cardLastFour)
                    .cardNetwork(cardNetwork)
                    .cardType(cardType)
                    .chargeType(chargeType)
                    .checkoutSessionId(checkoutSessionId)
                    .customFieldResponses(customFieldResponses)
                    .discountId(discountId)
                    .discounts(discounts)
                    .errorCode(errorCode)
                    .errorMessage(errorMessage)
                    .invoiceId(invoiceId)
                    .invoiceUrl(invoiceUrl)
                    .paymentLink(paymentLink)
                    .paymentMethod(paymentMethod)
                    .paymentMethodId(paymentMethodId)
                    .paymentMethodType(paymentMethodType)
                    .productCart(productCart)
                    .refundStatus(refundStatus)
                    .settlementFee(settlementFee)
                    .settlementTax(settlementTax)
                    .status(status)
                    .subscriptionId(subscriptionId)
                    .tax(tax)
                    .termsAcceptedAt(termsAcceptedAt)
                    .threeDSFlow(threeDSFlow)
                    .threeDSStatus(threeDSStatus)
                    .threeDSVersion(threeDSVersion)
                    .updatedAt(updatedAt)
                    .build()

            /**
             * The policy links that the customer accepted, one item for each brand. Empty when
             * `terms_accepted` is false.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun acceptedPolicies(): List<AcceptedPolicy> =
                acceptedPolicies.getRequired("accepted_policies")

            /**
             * Billing address details for payments
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun billing(): BillingAddress = billing.getRequired("billing")

            /**
             * brand id this payment belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * Identifier of the business associated with the payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * Timestamp when the payment was created
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * Currency used for the payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): Currency = currency.getRequired("currency")

            /**
             * Details about the customer who made the payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

            /**
             * Whether the digital products purchased in this payment have been delivered.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun digitalProductsDelivered(): Boolean =
                digitalProductsDelivered.getRequired("digital_products_delivered")

            /**
             * List of disputes associated with this payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun disputes(): List<GlobalDispute> = disputes.getRequired("disputes")

            /**
             * True when this payment also bills metered usage or credit overage. The usage is for
             * the billing cycle before the service period, not for the service period. The value is
             * set for each payment status. It is false when `charge_type` is null.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun includesUsage(): Boolean = includesUsage.getRequired("includes_usage")

            /**
             * True when one payment starts more than one subscription. Read this field to find the
             * payment type. Do not read the length of `subscription_ids`. Do not read
             * `subscription_id` for null.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isMultiSubscription(): Boolean =
                isMultiSubscription.getRequired("is_multi_subscription")

            /**
             * Whether this payment was created solely to update a subscription's payment method (a
             * zero-/setup-amount charge). `false` for normal charges.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isUpdatePaymentMethod(): Boolean =
                isUpdatePaymentMethod.getRequired("is_update_payment_method")

            /**
             * Additional custom data associated with the payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun metadata(): Metadata = metadata.getRequired("metadata")

            /**
             * Unique identifier for the payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentId(): String = paymentId.getRequired("payment_id")

            /**
             * Which processor handled this payment. `stripe` / `adyen` for BYOP routes (the
             * merchant's own payment connector); `dodo` for everything Dodo processed itself.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentProvider(): com.dodopayments.api.models.payments.Payment.PaymentProvider =
                paymentProvider.getRequired("payment_provider")

            /**
             * List of refunds issued for this payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun refunds(): List<RefundListItem> = refunds.getRequired("refunds")

            /**
             * Retry attempt number for subscription renewal payments. `0` for the original payment,
             * `1`+ for each scheduled off-session retry after a failed renewal. Always `0` for
             * non-subscription payments.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun retryAttempt(): Int = retryAttempt.getRequired("retry_attempt")

            /**
             * The service period of each subscription that this payment pays for. The order is the
             * same as `subscription_ids`. For a plan change charge, the period starts at the plan
             * change and ends at the next billing date. The list is empty unless the payment status
             * is `succeeded`. The list is also empty for a one-time payment, an on-demand charge,
             * or a payment method update. The list is set for `new`, `renewal` and `plan_change`
             * charges that succeeded. It can be empty for some zero-amount payments. A `renewal`
             * with no entry for its subscription bills usage only. That payment does not extend the
             * service period.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun servicePeriods(): List<SubscriptionServicePeriod> =
                servicePeriods.getRequired("service_periods")

            /**
             * The amount that will be credited to your Dodo balance after currency conversion and
             * processing. Especially relevant for adaptive pricing where the customer's payment
             * currency differs from your settlement currency.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun settlementAmount(): Int = settlementAmount.getRequired("settlement_amount")

            /**
             * The currency in which the settlement_amount will be credited to your Dodo balance.
             * This may differ from the customer's payment currency in adaptive pricing scenarios.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun settlementCurrency(): Currency =
                settlementCurrency.getRequired("settlement_currency")

            /**
             * Every subscription that this payment starts or charges, in a stable order. It is
             * empty for a one-time payment. It holds the value of `subscription_id` when the
             * payment names one subscription.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionIds(): List<String> = subscriptionIds.getRequired("subscription_ids")

            /**
             * True when the customer accepted the policy links of the merchant at checkout. A later
             * payment of the same subscription (a renewal, a retry or a plan change) shows the
             * acceptance of the first payment of the subscription.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun termsAccepted(): Boolean = termsAccepted.getRequired("terms_accepted")

            /**
             * Total amount charged to the customer including tax, in the currency's smallest unit
             * (e.g. cents for USD, yen for JPY, fils for KWD — see the currency's decimal places)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun totalAmount(): Int = totalAmount.getRequired("total_amount")

            /**
             * Expiry month of the card, as two digits from `01` to `12`. For Apple Pay and Google
             * Pay, this is the expiry of the wallet token, which can differ from the expiry of the
             * physical card.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardExpMonth(): String? = cardExpMonth.getNullable("card_exp_month")

            /**
             * Expiry year of the card, as four digits, for example `2029`. For Apple Pay and Google
             * Pay, this is the expiry of the wallet token, which can differ from the expiry of the
             * physical card.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardExpYear(): String? = cardExpYear.getNullable("card_exp_year")

            /**
             * Cardholder name
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardHolderName(): String? = cardHolderName.getNullable("card_holder_name")

            /**
             * ISO2 country code of the card
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardIssuingCountry(): CountryCode? =
                cardIssuingCountry.getNullable("card_issuing_country")

            /**
             * The last four digits of the card
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardLastFour(): String? = cardLastFour.getNullable("card_last_four")

            /**
             * Card network, in lowercase, for example `visa`, `mastercard` or `amex`. Older
             * payments can carry other casing.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardNetwork(): String? = cardNetwork.getNullable("card_network")

            /**
             * The type of card, in lowercase: `credit`, `debit` or `prepaid`. Older payments can
             * carry other casing.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cardType(): String? = cardType.getNullable("card_type")

            /**
             * The type of subscription charge that this payment is for. Refer to `ChargeType`. The
             * value is set for each payment status, not only for `succeeded`. The value is null
             * when this payment charges no subscription.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun chargeType(): ChargeType? = chargeType.getNullable("charge_type")

            /**
             * If payment is made using a checkout session, this field is set to the id of the
             * session.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun checkoutSessionId(): String? = checkoutSessionId.getNullable("checkout_session_id")

            /**
             * Customer's responses to custom fields collected during checkout
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun customFieldResponses(): List<CustomFieldResponse>? =
                customFieldResponses.getNullable("custom_field_responses")

            /**
             * DEPRECATED: Use discounts instead. Returns the first discount's ID if present.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            @Deprecated("Use `discounts` instead.")
            fun discountId(): String? = discountId.getNullable("discount_id")

            /**
             * All stacked discounts applied, ordered by position
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun discounts(): List<DiscountDetail>? = discounts.getNullable("discounts")

            /**
             * An error code if the payment failed
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun errorCode(): String? = errorCode.getNullable("error_code")

            /**
             * An error message if the payment failed. When `error_code` is a recognised unified
             * code, this is the merchant-facing headline + recommended action (Payment Details
             * copy) rather than the raw connector text.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun errorMessage(): String? = errorMessage.getNullable("error_message")

            /**
             * Invoice ID for this payment. Uses India-specific invoice ID if available.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun invoiceId(): String? = invoiceId.getNullable("invoice_id")

            /**
             * DEPRECATED: Use `GET /invoices/payments/{payment_id}` with an API key. URL to
             * download the invoice PDF for this payment. The URL has no signed token. If the
             * business asks for a credential on its invoice links, the URL needs an API key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
            fun invoiceUrl(): String? = invoiceUrl.getNullable("invoice_url")

            /**
             * Checkout URL
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentLink(): String? = paymentLink.getNullable("payment_link")

            /**
             * Payment method used by customer (e.g. "card", "bank_transfer")
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentMethod(): String? = paymentMethod.getNullable("payment_method")

            /**
             * Identifier of the saved payment method used for this payment, if any.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentMethodId(): String? = paymentMethodId.getNullable("payment_method_id")

            /**
             * Specific type of payment method (e.g. "visa", "mastercard")
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentMethodType(): String? = paymentMethodType.getNullable("payment_method_type")

            /**
             * List of products purchased in a one-time payment
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun productCart(): List<com.dodopayments.api.models.payments.Payment.ProductCart>? =
                productCart.getNullable("product_cart")

            /**
             * Summary of the refund status for this payment. None if no succeeded refunds exist.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun refundStatus(): PaymentRefundStatus? = refundStatus.getNullable("refund_status")

            /**
             * Dodo's fees for this payment, less any fee credit, in `settlement_currency`. It is
             * null until the fees are posted. Normally they are posted when the payment succeeds.
             * For IC++ pricing, it is null until the processor settles the payment. It is also null
             * when a fee row is in another currency, for example the USD BYOP fee of a payment that
             * settles in another currency.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun settlementFee(): Long? = settlementFee.getNullable("settlement_fee")

            /**
             * This represents the portion of settlement_amount that corresponds to taxes collected.
             * Especially relevant for adaptive pricing where the tax component must be tracked
             * separately in your Dodo balance.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun settlementTax(): Int? = settlementTax.getNullable("settlement_tax")

            /**
             * Current status of the payment intent
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun status(): IntentStatus? = status.getNullable("status")

            /**
             * Identifier of the subscription if payment is part of a subscription. A
             * multi-subscription payment leaves this null, because no single subscription owns the
             * payment. Read `subscription_ids` for those.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun subscriptionId(): String? = subscriptionId.getNullable("subscription_id")

            /**
             * Amount of tax collected in the currency's smallest unit (e.g. cents for USD, yen for
             * JPY, fils for KWD)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun tax(): Int? = tax.getNullable("tax")

            /**
             * The time when the customer accepted the policy links. Null when `terms_accepted` is
             * false.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun termsAcceptedAt(): OffsetDateTime? =
                termsAcceptedAt.getNullable("terms_accepted_at")

            /**
             * How the cardholder completed the 3DS authentication. The value is null when the
             * processor does not report it.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun threeDSFlow(): ThreeDSFlow? = threeDSFlow.getNullable("three_ds_flow")

            /**
             * The result of the 3DS authentication, as the processor reports it. The value is null
             * when the processor reports no 3DS data, for example when the payment did not use 3DS.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun threeDSStatus(): ThreeDSStatus? = threeDSStatus.getNullable("three_ds_status")

            /**
             * The 3DS protocol version, for example `2.2.0`. The value is null when the processor
             * does not report it.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun threeDSVersion(): String? = threeDSVersion.getNullable("three_ds_version")

            /**
             * Timestamp when the payment was last updated
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun updatedAt(): OffsetDateTime? = updatedAt.getNullable("updated_at")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Payment")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [acceptedPolicies].
             *
             * Unlike [acceptedPolicies], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("accepted_policies")
            @ExcludeMissing
            fun _acceptedPolicies(): JsonField<List<AcceptedPolicy>> = acceptedPolicies

            /**
             * Returns the raw JSON value of [billing].
             *
             * Unlike [billing], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("billing")
            @ExcludeMissing
            fun _billing(): JsonField<BillingAddress> = billing

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [customer].
             *
             * Unlike [customer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer")
            @ExcludeMissing
            fun _customer(): JsonField<CustomerLimitedDetails> = customer

            /**
             * Returns the raw JSON value of [digitalProductsDelivered].
             *
             * Unlike [digitalProductsDelivered], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("digital_products_delivered")
            @ExcludeMissing
            fun _digitalProductsDelivered(): JsonField<Boolean> = digitalProductsDelivered

            /**
             * Returns the raw JSON value of [disputes].
             *
             * Unlike [disputes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("disputes")
            @ExcludeMissing
            fun _disputes(): JsonField<List<GlobalDispute>> = disputes

            /**
             * Returns the raw JSON value of [includesUsage].
             *
             * Unlike [includesUsage], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("includes_usage")
            @ExcludeMissing
            fun _includesUsage(): JsonField<Boolean> = includesUsage

            /**
             * Returns the raw JSON value of [isMultiSubscription].
             *
             * Unlike [isMultiSubscription], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("is_multi_subscription")
            @ExcludeMissing
            fun _isMultiSubscription(): JsonField<Boolean> = isMultiSubscription

            /**
             * Returns the raw JSON value of [isUpdatePaymentMethod].
             *
             * Unlike [isUpdatePaymentMethod], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("is_update_payment_method")
            @ExcludeMissing
            fun _isUpdatePaymentMethod(): JsonField<Boolean> = isUpdatePaymentMethod

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [paymentProvider].
             *
             * Unlike [paymentProvider], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_provider")
            @ExcludeMissing
            fun _paymentProvider():
                JsonField<com.dodopayments.api.models.payments.Payment.PaymentProvider> =
                paymentProvider

            /**
             * Returns the raw JSON value of [refunds].
             *
             * Unlike [refunds], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("refunds")
            @ExcludeMissing
            fun _refunds(): JsonField<List<RefundListItem>> = refunds

            /**
             * Returns the raw JSON value of [retryAttempt].
             *
             * Unlike [retryAttempt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("retry_attempt")
            @ExcludeMissing
            fun _retryAttempt(): JsonField<Int> = retryAttempt

            /**
             * Returns the raw JSON value of [servicePeriods].
             *
             * Unlike [servicePeriods], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("service_periods")
            @ExcludeMissing
            fun _servicePeriods(): JsonField<List<SubscriptionServicePeriod>> = servicePeriods

            /**
             * Returns the raw JSON value of [settlementAmount].
             *
             * Unlike [settlementAmount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("settlement_amount")
            @ExcludeMissing
            fun _settlementAmount(): JsonField<Int> = settlementAmount

            /**
             * Returns the raw JSON value of [settlementCurrency].
             *
             * Unlike [settlementCurrency], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("settlement_currency")
            @ExcludeMissing
            fun _settlementCurrency(): JsonField<Currency> = settlementCurrency

            /**
             * Returns the raw JSON value of [subscriptionIds].
             *
             * Unlike [subscriptionIds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_ids")
            @ExcludeMissing
            fun _subscriptionIds(): JsonField<List<String>> = subscriptionIds

            /**
             * Returns the raw JSON value of [termsAccepted].
             *
             * Unlike [termsAccepted], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("terms_accepted")
            @ExcludeMissing
            fun _termsAccepted(): JsonField<Boolean> = termsAccepted

            /**
             * Returns the raw JSON value of [totalAmount].
             *
             * Unlike [totalAmount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("total_amount")
            @ExcludeMissing
            fun _totalAmount(): JsonField<Int> = totalAmount

            /**
             * Returns the raw JSON value of [cardExpMonth].
             *
             * Unlike [cardExpMonth], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("card_exp_month")
            @ExcludeMissing
            fun _cardExpMonth(): JsonField<String> = cardExpMonth

            /**
             * Returns the raw JSON value of [cardExpYear].
             *
             * Unlike [cardExpYear], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("card_exp_year")
            @ExcludeMissing
            fun _cardExpYear(): JsonField<String> = cardExpYear

            /**
             * Returns the raw JSON value of [cardHolderName].
             *
             * Unlike [cardHolderName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("card_holder_name")
            @ExcludeMissing
            fun _cardHolderName(): JsonField<String> = cardHolderName

            /**
             * Returns the raw JSON value of [cardIssuingCountry].
             *
             * Unlike [cardIssuingCountry], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("card_issuing_country")
            @ExcludeMissing
            fun _cardIssuingCountry(): JsonField<CountryCode> = cardIssuingCountry

            /**
             * Returns the raw JSON value of [cardLastFour].
             *
             * Unlike [cardLastFour], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("card_last_four")
            @ExcludeMissing
            fun _cardLastFour(): JsonField<String> = cardLastFour

            /**
             * Returns the raw JSON value of [cardNetwork].
             *
             * Unlike [cardNetwork], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("card_network")
            @ExcludeMissing
            fun _cardNetwork(): JsonField<String> = cardNetwork

            /**
             * Returns the raw JSON value of [cardType].
             *
             * Unlike [cardType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("card_type") @ExcludeMissing fun _cardType(): JsonField<String> = cardType

            /**
             * Returns the raw JSON value of [chargeType].
             *
             * Unlike [chargeType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("charge_type")
            @ExcludeMissing
            fun _chargeType(): JsonField<ChargeType> = chargeType

            /**
             * Returns the raw JSON value of [checkoutSessionId].
             *
             * Unlike [checkoutSessionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("checkout_session_id")
            @ExcludeMissing
            fun _checkoutSessionId(): JsonField<String> = checkoutSessionId

            /**
             * Returns the raw JSON value of [customFieldResponses].
             *
             * Unlike [customFieldResponses], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("custom_field_responses")
            @ExcludeMissing
            fun _customFieldResponses(): JsonField<List<CustomFieldResponse>> = customFieldResponses

            /**
             * Returns the raw JSON value of [discountId].
             *
             * Unlike [discountId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @Deprecated("Use `discounts` instead.")
            @JsonProperty("discount_id")
            @ExcludeMissing
            fun _discountId(): JsonField<String> = discountId

            /**
             * Returns the raw JSON value of [discounts].
             *
             * Unlike [discounts], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("discounts")
            @ExcludeMissing
            fun _discounts(): JsonField<List<DiscountDetail>> = discounts

            /**
             * Returns the raw JSON value of [errorCode].
             *
             * Unlike [errorCode], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("error_code")
            @ExcludeMissing
            fun _errorCode(): JsonField<String> = errorCode

            /**
             * Returns the raw JSON value of [errorMessage].
             *
             * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("error_message")
            @ExcludeMissing
            fun _errorMessage(): JsonField<String> = errorMessage

            /**
             * Returns the raw JSON value of [invoiceId].
             *
             * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("invoice_id")
            @ExcludeMissing
            fun _invoiceId(): JsonField<String> = invoiceId

            /**
             * Returns the raw JSON value of [invoiceUrl].
             *
             * Unlike [invoiceUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
            @JsonProperty("invoice_url")
            @ExcludeMissing
            fun _invoiceUrl(): JsonField<String> = invoiceUrl

            /**
             * Returns the raw JSON value of [paymentLink].
             *
             * Unlike [paymentLink], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_link")
            @ExcludeMissing
            fun _paymentLink(): JsonField<String> = paymentLink

            /**
             * Returns the raw JSON value of [paymentMethod].
             *
             * Unlike [paymentMethod], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_method")
            @ExcludeMissing
            fun _paymentMethod(): JsonField<String> = paymentMethod

            /**
             * Returns the raw JSON value of [paymentMethodId].
             *
             * Unlike [paymentMethodId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_method_id")
            @ExcludeMissing
            fun _paymentMethodId(): JsonField<String> = paymentMethodId

            /**
             * Returns the raw JSON value of [paymentMethodType].
             *
             * Unlike [paymentMethodType], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_method_type")
            @ExcludeMissing
            fun _paymentMethodType(): JsonField<String> = paymentMethodType

            /**
             * Returns the raw JSON value of [productCart].
             *
             * Unlike [productCart], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("product_cart")
            @ExcludeMissing
            fun _productCart():
                JsonField<List<com.dodopayments.api.models.payments.Payment.ProductCart>> =
                productCart

            /**
             * Returns the raw JSON value of [refundStatus].
             *
             * Unlike [refundStatus], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("refund_status")
            @ExcludeMissing
            fun _refundStatus(): JsonField<PaymentRefundStatus> = refundStatus

            /**
             * Returns the raw JSON value of [settlementFee].
             *
             * Unlike [settlementFee], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("settlement_fee")
            @ExcludeMissing
            fun _settlementFee(): JsonField<Long> = settlementFee

            /**
             * Returns the raw JSON value of [settlementTax].
             *
             * Unlike [settlementTax], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("settlement_tax")
            @ExcludeMissing
            fun _settlementTax(): JsonField<Int> = settlementTax

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<IntentStatus> = status

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

            /**
             * Returns the raw JSON value of [tax].
             *
             * Unlike [tax], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tax") @ExcludeMissing fun _tax(): JsonField<Int> = tax

            /**
             * Returns the raw JSON value of [termsAcceptedAt].
             *
             * Unlike [termsAcceptedAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("terms_accepted_at")
            @ExcludeMissing
            fun _termsAcceptedAt(): JsonField<OffsetDateTime> = termsAcceptedAt

            /**
             * Returns the raw JSON value of [threeDSFlow].
             *
             * Unlike [threeDSFlow], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("three_ds_flow")
            @ExcludeMissing
            fun _threeDSFlow(): JsonField<ThreeDSFlow> = threeDSFlow

            /**
             * Returns the raw JSON value of [threeDSStatus].
             *
             * Unlike [threeDSStatus], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("three_ds_status")
            @ExcludeMissing
            fun _threeDSStatus(): JsonField<ThreeDSStatus> = threeDSStatus

            /**
             * Returns the raw JSON value of [threeDSVersion].
             *
             * Unlike [threeDSVersion], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("three_ds_version")
            @ExcludeMissing
            fun _threeDSVersion(): JsonField<String> = threeDSVersion

            /**
             * Returns the raw JSON value of [updatedAt].
             *
             * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("updated_at")
            @ExcludeMissing
            fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
                 * Returns a mutable builder for constructing an instance of [Payment].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .acceptedPolicies()
                 * .billing()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .currency()
                 * .customer()
                 * .digitalProductsDelivered()
                 * .disputes()
                 * .includesUsage()
                 * .isMultiSubscription()
                 * .isUpdatePaymentMethod()
                 * .metadata()
                 * .paymentId()
                 * .paymentProvider()
                 * .refunds()
                 * .retryAttempt()
                 * .servicePeriods()
                 * .settlementAmount()
                 * .settlementCurrency()
                 * .subscriptionIds()
                 * .termsAccepted()
                 * .totalAmount()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Payment]. */
            class Builder internal constructor() {

                private var acceptedPolicies: JsonField<MutableList<AcceptedPolicy>>? = null
                private var billing: JsonField<BillingAddress>? = null
                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var currency: JsonField<Currency>? = null
                private var customer: JsonField<CustomerLimitedDetails>? = null
                private var digitalProductsDelivered: JsonField<Boolean>? = null
                private var disputes: JsonField<MutableList<GlobalDispute>>? = null
                private var includesUsage: JsonField<Boolean>? = null
                private var isMultiSubscription: JsonField<Boolean>? = null
                private var isUpdatePaymentMethod: JsonField<Boolean>? = null
                private var metadata: JsonField<Metadata>? = null
                private var paymentId: JsonField<String>? = null
                private var paymentProvider:
                    JsonField<com.dodopayments.api.models.payments.Payment.PaymentProvider>? =
                    null
                private var refunds: JsonField<MutableList<RefundListItem>>? = null
                private var retryAttempt: JsonField<Int>? = null
                private var servicePeriods: JsonField<MutableList<SubscriptionServicePeriod>>? =
                    null
                private var settlementAmount: JsonField<Int>? = null
                private var settlementCurrency: JsonField<Currency>? = null
                private var subscriptionIds: JsonField<MutableList<String>>? = null
                private var termsAccepted: JsonField<Boolean>? = null
                private var totalAmount: JsonField<Int>? = null
                private var cardExpMonth: JsonField<String> = JsonMissing.of()
                private var cardExpYear: JsonField<String> = JsonMissing.of()
                private var cardHolderName: JsonField<String> = JsonMissing.of()
                private var cardIssuingCountry: JsonField<CountryCode> = JsonMissing.of()
                private var cardLastFour: JsonField<String> = JsonMissing.of()
                private var cardNetwork: JsonField<String> = JsonMissing.of()
                private var cardType: JsonField<String> = JsonMissing.of()
                private var chargeType: JsonField<ChargeType> = JsonMissing.of()
                private var checkoutSessionId: JsonField<String> = JsonMissing.of()
                private var customFieldResponses: JsonField<MutableList<CustomFieldResponse>>? =
                    null
                private var discountId: JsonField<String> = JsonMissing.of()
                private var discounts: JsonField<MutableList<DiscountDetail>>? = null
                private var errorCode: JsonField<String> = JsonMissing.of()
                private var errorMessage: JsonField<String> = JsonMissing.of()
                private var invoiceId: JsonField<String> = JsonMissing.of()
                private var invoiceUrl: JsonField<String> = JsonMissing.of()
                private var paymentLink: JsonField<String> = JsonMissing.of()
                private var paymentMethod: JsonField<String> = JsonMissing.of()
                private var paymentMethodId: JsonField<String> = JsonMissing.of()
                private var paymentMethodType: JsonField<String> = JsonMissing.of()
                private var productCart:
                    JsonField<
                        MutableList<com.dodopayments.api.models.payments.Payment.ProductCart>
                    >? =
                    null
                private var refundStatus: JsonField<PaymentRefundStatus> = JsonMissing.of()
                private var settlementFee: JsonField<Long> = JsonMissing.of()
                private var settlementTax: JsonField<Int> = JsonMissing.of()
                private var status: JsonField<IntentStatus> = JsonMissing.of()
                private var subscriptionId: JsonField<String> = JsonMissing.of()
                private var tax: JsonField<Int> = JsonMissing.of()
                private var termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var threeDSFlow: JsonField<ThreeDSFlow> = JsonMissing.of()
                private var threeDSStatus: JsonField<ThreeDSStatus> = JsonMissing.of()
                private var threeDSVersion: JsonField<String> = JsonMissing.of()
                private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("Payment")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(payment: Payment) = apply {
                    acceptedPolicies = payment.acceptedPolicies.map { it.toMutableList() }
                    billing = payment.billing
                    brandId = payment.brandId
                    businessId = payment.businessId
                    createdAt = payment.createdAt
                    currency = payment.currency
                    customer = payment.customer
                    digitalProductsDelivered = payment.digitalProductsDelivered
                    disputes = payment.disputes.map { it.toMutableList() }
                    includesUsage = payment.includesUsage
                    isMultiSubscription = payment.isMultiSubscription
                    isUpdatePaymentMethod = payment.isUpdatePaymentMethod
                    metadata = payment.metadata
                    paymentId = payment.paymentId
                    paymentProvider = payment.paymentProvider
                    refunds = payment.refunds.map { it.toMutableList() }
                    retryAttempt = payment.retryAttempt
                    servicePeriods = payment.servicePeriods.map { it.toMutableList() }
                    settlementAmount = payment.settlementAmount
                    settlementCurrency = payment.settlementCurrency
                    subscriptionIds = payment.subscriptionIds.map { it.toMutableList() }
                    termsAccepted = payment.termsAccepted
                    totalAmount = payment.totalAmount
                    cardExpMonth = payment.cardExpMonth
                    cardExpYear = payment.cardExpYear
                    cardHolderName = payment.cardHolderName
                    cardIssuingCountry = payment.cardIssuingCountry
                    cardLastFour = payment.cardLastFour
                    cardNetwork = payment.cardNetwork
                    cardType = payment.cardType
                    chargeType = payment.chargeType
                    checkoutSessionId = payment.checkoutSessionId
                    customFieldResponses = payment.customFieldResponses.map { it.toMutableList() }
                    discountId = payment.discountId
                    discounts = payment.discounts.map { it.toMutableList() }
                    errorCode = payment.errorCode
                    errorMessage = payment.errorMessage
                    invoiceId = payment.invoiceId
                    invoiceUrl = payment.invoiceUrl
                    paymentLink = payment.paymentLink
                    paymentMethod = payment.paymentMethod
                    paymentMethodId = payment.paymentMethodId
                    paymentMethodType = payment.paymentMethodType
                    productCart = payment.productCart.map { it.toMutableList() }
                    refundStatus = payment.refundStatus
                    settlementFee = payment.settlementFee
                    settlementTax = payment.settlementTax
                    status = payment.status
                    subscriptionId = payment.subscriptionId
                    tax = payment.tax
                    termsAcceptedAt = payment.termsAcceptedAt
                    threeDSFlow = payment.threeDSFlow
                    threeDSStatus = payment.threeDSStatus
                    threeDSVersion = payment.threeDSVersion
                    updatedAt = payment.updatedAt
                    payloadType = payment.payloadType
                    additionalProperties = payment.additionalProperties.toMutableMap()
                }

                /**
                 * The policy links that the customer accepted, one item for each brand. Empty when
                 * `terms_accepted` is false.
                 */
                fun acceptedPolicies(acceptedPolicies: List<AcceptedPolicy>) =
                    acceptedPolicies(JsonField.of(acceptedPolicies))

                /**
                 * Sets [Builder.acceptedPolicies] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.acceptedPolicies] with a well-typed
                 * `List<AcceptedPolicy>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun acceptedPolicies(acceptedPolicies: JsonField<List<AcceptedPolicy>>) = apply {
                    this.acceptedPolicies = acceptedPolicies.map { it.toMutableList() }
                }

                /**
                 * Adds a single [AcceptedPolicy] to [acceptedPolicies].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAcceptedPolicy(acceptedPolicy: AcceptedPolicy) = apply {
                    acceptedPolicies =
                        (acceptedPolicies ?: JsonField.of(mutableListOf())).also {
                            checkKnown("acceptedPolicies", it).add(acceptedPolicy)
                        }
                }

                /** Billing address details for payments */
                fun billing(billing: BillingAddress) = billing(JsonField.of(billing))

                /**
                 * Sets [Builder.billing] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.billing] with a well-typed [BillingAddress]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun billing(billing: JsonField<BillingAddress>) = apply { this.billing = billing }

                /** brand id this payment belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** Identifier of the business associated with the payment */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** Timestamp when the payment was created */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** Currency used for the payment */
                fun currency(currency: Currency) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                /** Details about the customer who made the payment */
                fun customer(customer: CustomerLimitedDetails) = customer(JsonField.of(customer))

                /**
                 * Sets [Builder.customer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customer] with a well-typed
                 * [CustomerLimitedDetails] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun customer(customer: JsonField<CustomerLimitedDetails>) = apply {
                    this.customer = customer
                }

                /** Whether the digital products purchased in this payment have been delivered. */
                fun digitalProductsDelivered(digitalProductsDelivered: Boolean) =
                    digitalProductsDelivered(JsonField.of(digitalProductsDelivered))

                /**
                 * Sets [Builder.digitalProductsDelivered] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.digitalProductsDelivered] with a well-typed
                 * [Boolean] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun digitalProductsDelivered(digitalProductsDelivered: JsonField<Boolean>) = apply {
                    this.digitalProductsDelivered = digitalProductsDelivered
                }

                /** List of disputes associated with this payment */
                fun disputes(disputes: List<GlobalDispute>) = disputes(JsonField.of(disputes))

                /**
                 * Sets [Builder.disputes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.disputes] with a well-typed `List<Dispute>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun disputes(disputes: JsonField<List<GlobalDispute>>) = apply {
                    this.disputes = disputes.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Dispute] to [disputes].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addDispute(dispute: GlobalDispute) = apply {
                    disputes =
                        (disputes ?: JsonField.of(mutableListOf())).also {
                            checkKnown("disputes", it).add(dispute)
                        }
                }

                /**
                 * True when this payment also bills metered usage or credit overage. The usage is
                 * for the billing cycle before the service period, not for the service period. The
                 * value is set for each payment status. It is false when `charge_type` is null.
                 */
                fun includesUsage(includesUsage: Boolean) =
                    includesUsage(JsonField.of(includesUsage))

                /**
                 * Sets [Builder.includesUsage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.includesUsage] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun includesUsage(includesUsage: JsonField<Boolean>) = apply {
                    this.includesUsage = includesUsage
                }

                /**
                 * True when one payment starts more than one subscription. Read this field to find
                 * the payment type. Do not read the length of `subscription_ids`. Do not read
                 * `subscription_id` for null.
                 */
                fun isMultiSubscription(isMultiSubscription: Boolean) =
                    isMultiSubscription(JsonField.of(isMultiSubscription))

                /**
                 * Sets [Builder.isMultiSubscription] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isMultiSubscription] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun isMultiSubscription(isMultiSubscription: JsonField<Boolean>) = apply {
                    this.isMultiSubscription = isMultiSubscription
                }

                /**
                 * Whether this payment was created solely to update a subscription's payment method
                 * (a zero-/setup-amount charge). `false` for normal charges.
                 */
                fun isUpdatePaymentMethod(isUpdatePaymentMethod: Boolean) =
                    isUpdatePaymentMethod(JsonField.of(isUpdatePaymentMethod))

                /**
                 * Sets [Builder.isUpdatePaymentMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isUpdatePaymentMethod] with a well-typed
                 * [Boolean] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun isUpdatePaymentMethod(isUpdatePaymentMethod: JsonField<Boolean>) = apply {
                    this.isUpdatePaymentMethod = isUpdatePaymentMethod
                }

                /** Additional custom data associated with the payment */
                fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /** Unique identifier for the payment */
                fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                /**
                 * Which processor handled this payment. `stripe` / `adyen` for BYOP routes (the
                 * merchant's own payment connector); `dodo` for everything Dodo processed itself.
                 */
                fun paymentProvider(
                    paymentProvider: com.dodopayments.api.models.payments.Payment.PaymentProvider
                ) = paymentProvider(JsonField.of(paymentProvider))

                /**
                 * Sets [Builder.paymentProvider] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentProvider] with a well-typed
                 * [Payment.PaymentProvider] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun paymentProvider(
                    paymentProvider:
                        JsonField<com.dodopayments.api.models.payments.Payment.PaymentProvider>
                ) = apply { this.paymentProvider = paymentProvider }

                /** List of refunds issued for this payment */
                fun refunds(refunds: List<RefundListItem>) = refunds(JsonField.of(refunds))

                /**
                 * Sets [Builder.refunds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.refunds] with a well-typed
                 * `List<RefundListItem>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun refunds(refunds: JsonField<List<RefundListItem>>) = apply {
                    this.refunds = refunds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [RefundListItem] to [refunds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addRefund(refund: RefundListItem) = apply {
                    refunds =
                        (refunds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("refunds", it).add(refund)
                        }
                }

                /**
                 * Retry attempt number for subscription renewal payments. `0` for the original
                 * payment, `1`+ for each scheduled off-session retry after a failed renewal. Always
                 * `0` for non-subscription payments.
                 */
                fun retryAttempt(retryAttempt: Int) = retryAttempt(JsonField.of(retryAttempt))

                /**
                 * Sets [Builder.retryAttempt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.retryAttempt] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun retryAttempt(retryAttempt: JsonField<Int>) = apply {
                    this.retryAttempt = retryAttempt
                }

                /**
                 * The service period of each subscription that this payment pays for. The order is
                 * the same as `subscription_ids`. For a plan change charge, the period starts at
                 * the plan change and ends at the next billing date. The list is empty unless the
                 * payment status is `succeeded`. The list is also empty for a one-time payment, an
                 * on-demand charge, or a payment method update. The list is set for `new`,
                 * `renewal` and `plan_change` charges that succeeded. It can be empty for some
                 * zero-amount payments. A `renewal` with no entry for its subscription bills usage
                 * only. That payment does not extend the service period.
                 */
                fun servicePeriods(servicePeriods: List<SubscriptionServicePeriod>) =
                    servicePeriods(JsonField.of(servicePeriods))

                /**
                 * Sets [Builder.servicePeriods] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.servicePeriods] with a well-typed
                 * `List<SubscriptionServicePeriod>` value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun servicePeriods(servicePeriods: JsonField<List<SubscriptionServicePeriod>>) =
                    apply {
                        this.servicePeriods = servicePeriods.map { it.toMutableList() }
                    }

                /**
                 * Adds a single [SubscriptionServicePeriod] to [servicePeriods].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addServicePeriod(servicePeriod: SubscriptionServicePeriod) = apply {
                    servicePeriods =
                        (servicePeriods ?: JsonField.of(mutableListOf())).also {
                            checkKnown("servicePeriods", it).add(servicePeriod)
                        }
                }

                /**
                 * The amount that will be credited to your Dodo balance after currency conversion
                 * and processing. Especially relevant for adaptive pricing where the customer's
                 * payment currency differs from your settlement currency.
                 */
                fun settlementAmount(settlementAmount: Int) =
                    settlementAmount(JsonField.of(settlementAmount))

                /**
                 * Sets [Builder.settlementAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.settlementAmount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun settlementAmount(settlementAmount: JsonField<Int>) = apply {
                    this.settlementAmount = settlementAmount
                }

                /**
                 * The currency in which the settlement_amount will be credited to your Dodo
                 * balance. This may differ from the customer's payment currency in adaptive pricing
                 * scenarios.
                 */
                fun settlementCurrency(settlementCurrency: Currency) =
                    settlementCurrency(JsonField.of(settlementCurrency))

                /**
                 * Sets [Builder.settlementCurrency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.settlementCurrency] with a well-typed [Currency]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun settlementCurrency(settlementCurrency: JsonField<Currency>) = apply {
                    this.settlementCurrency = settlementCurrency
                }

                /**
                 * Every subscription that this payment starts or charges, in a stable order. It is
                 * empty for a one-time payment. It holds the value of `subscription_id` when the
                 * payment names one subscription.
                 */
                fun subscriptionIds(subscriptionIds: List<String>) =
                    subscriptionIds(JsonField.of(subscriptionIds))

                /**
                 * Sets [Builder.subscriptionIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionIds] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun subscriptionIds(subscriptionIds: JsonField<List<String>>) = apply {
                    this.subscriptionIds = subscriptionIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [subscriptionIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSubscriptionId(subscriptionId: String) = apply {
                    subscriptionIds =
                        (subscriptionIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("subscriptionIds", it).add(subscriptionId)
                        }
                }

                /**
                 * True when the customer accepted the policy links of the merchant at checkout. A
                 * later payment of the same subscription (a renewal, a retry or a plan change)
                 * shows the acceptance of the first payment of the subscription.
                 */
                fun termsAccepted(termsAccepted: Boolean) =
                    termsAccepted(JsonField.of(termsAccepted))

                /**
                 * Sets [Builder.termsAccepted] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.termsAccepted] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun termsAccepted(termsAccepted: JsonField<Boolean>) = apply {
                    this.termsAccepted = termsAccepted
                }

                /**
                 * Total amount charged to the customer including tax, in the currency's smallest
                 * unit (e.g. cents for USD, yen for JPY, fils for KWD — see the currency's decimal
                 * places)
                 */
                fun totalAmount(totalAmount: Int) = totalAmount(JsonField.of(totalAmount))

                /**
                 * Sets [Builder.totalAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.totalAmount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun totalAmount(totalAmount: JsonField<Int>) = apply {
                    this.totalAmount = totalAmount
                }

                /**
                 * Expiry month of the card, as two digits from `01` to `12`. For Apple Pay and
                 * Google Pay, this is the expiry of the wallet token, which can differ from the
                 * expiry of the physical card.
                 */
                fun cardExpMonth(cardExpMonth: String?) =
                    cardExpMonth(JsonField.ofNullable(cardExpMonth))

                /**
                 * Sets [Builder.cardExpMonth] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardExpMonth] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardExpMonth(cardExpMonth: JsonField<String>) = apply {
                    this.cardExpMonth = cardExpMonth
                }

                /**
                 * Expiry year of the card, as four digits, for example `2029`. For Apple Pay and
                 * Google Pay, this is the expiry of the wallet token, which can differ from the
                 * expiry of the physical card.
                 */
                fun cardExpYear(cardExpYear: String?) =
                    cardExpYear(JsonField.ofNullable(cardExpYear))

                /**
                 * Sets [Builder.cardExpYear] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardExpYear] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardExpYear(cardExpYear: JsonField<String>) = apply {
                    this.cardExpYear = cardExpYear
                }

                /** Cardholder name */
                fun cardHolderName(cardHolderName: String?) =
                    cardHolderName(JsonField.ofNullable(cardHolderName))

                /**
                 * Sets [Builder.cardHolderName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardHolderName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardHolderName(cardHolderName: JsonField<String>) = apply {
                    this.cardHolderName = cardHolderName
                }

                /** ISO2 country code of the card */
                fun cardIssuingCountry(cardIssuingCountry: CountryCode?) =
                    cardIssuingCountry(JsonField.ofNullable(cardIssuingCountry))

                /**
                 * Sets [Builder.cardIssuingCountry] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardIssuingCountry] with a well-typed
                 * [CountryCode] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun cardIssuingCountry(cardIssuingCountry: JsonField<CountryCode>) = apply {
                    this.cardIssuingCountry = cardIssuingCountry
                }

                /** The last four digits of the card */
                fun cardLastFour(cardLastFour: String?) =
                    cardLastFour(JsonField.ofNullable(cardLastFour))

                /**
                 * Sets [Builder.cardLastFour] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardLastFour] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardLastFour(cardLastFour: JsonField<String>) = apply {
                    this.cardLastFour = cardLastFour
                }

                /**
                 * Card network, in lowercase, for example `visa`, `mastercard` or `amex`. Older
                 * payments can carry other casing.
                 */
                fun cardNetwork(cardNetwork: String?) =
                    cardNetwork(JsonField.ofNullable(cardNetwork))

                /**
                 * Sets [Builder.cardNetwork] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardNetwork] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardNetwork(cardNetwork: JsonField<String>) = apply {
                    this.cardNetwork = cardNetwork
                }

                /**
                 * The type of card, in lowercase: `credit`, `debit` or `prepaid`. Older payments
                 * can carry other casing.
                 */
                fun cardType(cardType: String?) = cardType(JsonField.ofNullable(cardType))

                /**
                 * Sets [Builder.cardType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cardType] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cardType(cardType: JsonField<String>) = apply { this.cardType = cardType }

                /**
                 * The type of subscription charge that this payment is for. Refer to `ChargeType`.
                 * The value is set for each payment status, not only for `succeeded`. The value is
                 * null when this payment charges no subscription.
                 */
                fun chargeType(chargeType: ChargeType?) =
                    chargeType(JsonField.ofNullable(chargeType))

                /**
                 * Sets [Builder.chargeType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.chargeType] with a well-typed [ChargeType] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun chargeType(chargeType: JsonField<ChargeType>) = apply {
                    this.chargeType = chargeType
                }

                /**
                 * If payment is made using a checkout session, this field is set to the id of the
                 * session.
                 */
                fun checkoutSessionId(checkoutSessionId: String?) =
                    checkoutSessionId(JsonField.ofNullable(checkoutSessionId))

                /**
                 * Sets [Builder.checkoutSessionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.checkoutSessionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun checkoutSessionId(checkoutSessionId: JsonField<String>) = apply {
                    this.checkoutSessionId = checkoutSessionId
                }

                /** Customer's responses to custom fields collected during checkout */
                fun customFieldResponses(customFieldResponses: List<CustomFieldResponse>?) =
                    customFieldResponses(JsonField.ofNullable(customFieldResponses))

                /**
                 * Sets [Builder.customFieldResponses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customFieldResponses] with a well-typed
                 * `List<CustomFieldResponse>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun customFieldResponses(
                    customFieldResponses: JsonField<List<CustomFieldResponse>>
                ) = apply {
                    this.customFieldResponses = customFieldResponses.map { it.toMutableList() }
                }

                /**
                 * Adds a single [CustomFieldResponse] to [customFieldResponses].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addCustomFieldResponse(customFieldResponse: CustomFieldResponse) = apply {
                    customFieldResponses =
                        (customFieldResponses ?: JsonField.of(mutableListOf())).also {
                            checkKnown("customFieldResponses", it).add(customFieldResponse)
                        }
                }

                /**
                 * DEPRECATED: Use discounts instead. Returns the first discount's ID if present.
                 */
                @Deprecated("Use `discounts` instead.")
                fun discountId(discountId: String?) = discountId(JsonField.ofNullable(discountId))

                /**
                 * Sets [Builder.discountId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discountId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                @Deprecated("Use `discounts` instead.")
                fun discountId(discountId: JsonField<String>) = apply {
                    this.discountId = discountId
                }

                /** All stacked discounts applied, ordered by position */
                fun discounts(discounts: List<DiscountDetail>?) =
                    discounts(JsonField.ofNullable(discounts))

                /**
                 * Sets [Builder.discounts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discounts] with a well-typed
                 * `List<DiscountDetail>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun discounts(discounts: JsonField<List<DiscountDetail>>) = apply {
                    this.discounts = discounts.map { it.toMutableList() }
                }

                /**
                 * Adds a single [DiscountDetail] to [discounts].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addDiscount(discount: DiscountDetail) = apply {
                    discounts =
                        (discounts ?: JsonField.of(mutableListOf())).also {
                            checkKnown("discounts", it).add(discount)
                        }
                }

                /** An error code if the payment failed */
                fun errorCode(errorCode: String?) = errorCode(JsonField.ofNullable(errorCode))

                /**
                 * Sets [Builder.errorCode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.errorCode] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun errorCode(errorCode: JsonField<String>) = apply { this.errorCode = errorCode }

                /**
                 * An error message if the payment failed. When `error_code` is a recognised unified
                 * code, this is the merchant-facing headline + recommended action (Payment Details
                 * copy) rather than the raw connector text.
                 */
                fun errorMessage(errorMessage: String?) =
                    errorMessage(JsonField.ofNullable(errorMessage))

                /**
                 * Sets [Builder.errorMessage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.errorMessage] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun errorMessage(errorMessage: JsonField<String>) = apply {
                    this.errorMessage = errorMessage
                }

                /** Invoice ID for this payment. Uses India-specific invoice ID if available. */
                fun invoiceId(invoiceId: String?) = invoiceId(JsonField.ofNullable(invoiceId))

                /**
                 * Sets [Builder.invoiceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun invoiceId(invoiceId: JsonField<String>) = apply { this.invoiceId = invoiceId }

                /**
                 * DEPRECATED: Use `GET /invoices/payments/{payment_id}` with an API key. URL to
                 * download the invoice PDF for this payment. The URL has no signed token. If the
                 * business asks for a credential on its invoice links, the URL needs an API key.
                 */
                @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
                fun invoiceUrl(invoiceUrl: String?) = invoiceUrl(JsonField.ofNullable(invoiceUrl))

                /**
                 * Sets [Builder.invoiceUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
                fun invoiceUrl(invoiceUrl: JsonField<String>) = apply {
                    this.invoiceUrl = invoiceUrl
                }

                /** Checkout URL */
                fun paymentLink(paymentLink: String?) =
                    paymentLink(JsonField.ofNullable(paymentLink))

                /**
                 * Sets [Builder.paymentLink] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentLink] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentLink(paymentLink: JsonField<String>) = apply {
                    this.paymentLink = paymentLink
                }

                /** Payment method used by customer (e.g. "card", "bank_transfer") */
                fun paymentMethod(paymentMethod: String?) =
                    paymentMethod(JsonField.ofNullable(paymentMethod))

                /**
                 * Sets [Builder.paymentMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethod] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentMethod(paymentMethod: JsonField<String>) = apply {
                    this.paymentMethod = paymentMethod
                }

                /** Identifier of the saved payment method used for this payment, if any. */
                fun paymentMethodId(paymentMethodId: String?) =
                    paymentMethodId(JsonField.ofNullable(paymentMethodId))

                /**
                 * Sets [Builder.paymentMethodId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethodId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentMethodId(paymentMethodId: JsonField<String>) = apply {
                    this.paymentMethodId = paymentMethodId
                }

                /** Specific type of payment method (e.g. "visa", "mastercard") */
                fun paymentMethodType(paymentMethodType: String?) =
                    paymentMethodType(JsonField.ofNullable(paymentMethodType))

                /**
                 * Sets [Builder.paymentMethodType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethodType] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentMethodType(paymentMethodType: JsonField<String>) = apply {
                    this.paymentMethodType = paymentMethodType
                }

                /** List of products purchased in a one-time payment */
                fun productCart(
                    productCart: List<com.dodopayments.api.models.payments.Payment.ProductCart>?
                ) = productCart(JsonField.ofNullable(productCart))

                /**
                 * Sets [Builder.productCart] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.productCart] with a well-typed
                 * `List<Payment.ProductCart>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun productCart(
                    productCart:
                        JsonField<List<com.dodopayments.api.models.payments.Payment.ProductCart>>
                ) = apply { this.productCart = productCart.map { it.toMutableList() } }

                /**
                 * Adds a single [Payment.ProductCart] to [Builder.productCart].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addProductCart(
                    productCart: com.dodopayments.api.models.payments.Payment.ProductCart
                ) = apply {
                    this.productCart =
                        (this.productCart ?: JsonField.of(mutableListOf())).also {
                            checkKnown("productCart", it).add(productCart)
                        }
                }

                /**
                 * Summary of the refund status for this payment. None if no succeeded refunds
                 * exist.
                 */
                fun refundStatus(refundStatus: PaymentRefundStatus?) =
                    refundStatus(JsonField.ofNullable(refundStatus))

                /**
                 * Sets [Builder.refundStatus] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.refundStatus] with a well-typed
                 * [PaymentRefundStatus] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun refundStatus(refundStatus: JsonField<PaymentRefundStatus>) = apply {
                    this.refundStatus = refundStatus
                }

                /**
                 * Dodo's fees for this payment, less any fee credit, in `settlement_currency`. It
                 * is null until the fees are posted. Normally they are posted when the payment
                 * succeeds. For IC++ pricing, it is null until the processor settles the payment.
                 * It is also null when a fee row is in another currency, for example the USD BYOP
                 * fee of a payment that settles in another currency.
                 */
                fun settlementFee(settlementFee: Long?) =
                    settlementFee(JsonField.ofNullable(settlementFee))

                /**
                 * Alias for [Builder.settlementFee].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun settlementFee(settlementFee: Long) = settlementFee(settlementFee as Long?)

                /**
                 * Sets [Builder.settlementFee] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.settlementFee] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun settlementFee(settlementFee: JsonField<Long>) = apply {
                    this.settlementFee = settlementFee
                }

                /**
                 * This represents the portion of settlement_amount that corresponds to taxes
                 * collected. Especially relevant for adaptive pricing where the tax component must
                 * be tracked separately in your Dodo balance.
                 */
                fun settlementTax(settlementTax: Int?) =
                    settlementTax(JsonField.ofNullable(settlementTax))

                /**
                 * Alias for [Builder.settlementTax].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun settlementTax(settlementTax: Int) = settlementTax(settlementTax as Int?)

                /**
                 * Sets [Builder.settlementTax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.settlementTax] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun settlementTax(settlementTax: JsonField<Int>) = apply {
                    this.settlementTax = settlementTax
                }

                /** Current status of the payment intent */
                fun status(status: IntentStatus?) = status(JsonField.ofNullable(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [IntentStatus] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<IntentStatus>) = apply { this.status = status }

                /**
                 * Identifier of the subscription if payment is part of a subscription. A
                 * multi-subscription payment leaves this null, because no single subscription owns
                 * the payment. Read `subscription_ids` for those.
                 */
                fun subscriptionId(subscriptionId: String?) =
                    subscriptionId(JsonField.ofNullable(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                /**
                 * Amount of tax collected in the currency's smallest unit (e.g. cents for USD, yen
                 * for JPY, fils for KWD)
                 */
                fun tax(tax: Int?) = tax(JsonField.ofNullable(tax))

                /**
                 * Alias for [Builder.tax].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun tax(tax: Int) = tax(tax as Int?)

                /**
                 * Sets [Builder.tax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tax] with a well-typed [Int] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun tax(tax: JsonField<Int>) = apply { this.tax = tax }

                /**
                 * The time when the customer accepted the policy links. Null when `terms_accepted`
                 * is false.
                 */
                fun termsAcceptedAt(termsAcceptedAt: OffsetDateTime?) =
                    termsAcceptedAt(JsonField.ofNullable(termsAcceptedAt))

                /**
                 * Sets [Builder.termsAcceptedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.termsAcceptedAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun termsAcceptedAt(termsAcceptedAt: JsonField<OffsetDateTime>) = apply {
                    this.termsAcceptedAt = termsAcceptedAt
                }

                /**
                 * How the cardholder completed the 3DS authentication. The value is null when the
                 * processor does not report it.
                 */
                fun threeDSFlow(threeDSFlow: ThreeDSFlow?) =
                    threeDSFlow(JsonField.ofNullable(threeDSFlow))

                /**
                 * Sets [Builder.threeDSFlow] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threeDSFlow] with a well-typed [ThreeDSFlow]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun threeDSFlow(threeDSFlow: JsonField<ThreeDSFlow>) = apply {
                    this.threeDSFlow = threeDSFlow
                }

                /**
                 * The result of the 3DS authentication, as the processor reports it. The value is
                 * null when the processor reports no 3DS data, for example when the payment did not
                 * use 3DS.
                 */
                fun threeDSStatus(threeDSStatus: ThreeDSStatus?) =
                    threeDSStatus(JsonField.ofNullable(threeDSStatus))

                /**
                 * Sets [Builder.threeDSStatus] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threeDSStatus] with a well-typed [ThreeDSStatus]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun threeDSStatus(threeDSStatus: JsonField<ThreeDSStatus>) = apply {
                    this.threeDSStatus = threeDSStatus
                }

                /**
                 * The 3DS protocol version, for example `2.2.0`. The value is null when the
                 * processor does not report it.
                 */
                fun threeDSVersion(threeDSVersion: String?) =
                    threeDSVersion(JsonField.ofNullable(threeDSVersion))

                /**
                 * Sets [Builder.threeDSVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threeDSVersion] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threeDSVersion(threeDSVersion: JsonField<String>) = apply {
                    this.threeDSVersion = threeDSVersion
                }

                /** Timestamp when the payment was last updated */
                fun updatedAt(updatedAt: OffsetDateTime?) =
                    updatedAt(JsonField.ofNullable(updatedAt))

                /**
                 * Sets [Builder.updatedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply {
                    this.updatedAt = updatedAt
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Payment")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Payment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .acceptedPolicies()
                 * .billing()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .currency()
                 * .customer()
                 * .digitalProductsDelivered()
                 * .disputes()
                 * .includesUsage()
                 * .isMultiSubscription()
                 * .isUpdatePaymentMethod()
                 * .metadata()
                 * .paymentId()
                 * .paymentProvider()
                 * .refunds()
                 * .retryAttempt()
                 * .servicePeriods()
                 * .settlementAmount()
                 * .settlementCurrency()
                 * .subscriptionIds()
                 * .termsAccepted()
                 * .totalAmount()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Payment =
                    Payment(
                        checkRequired("acceptedPolicies", acceptedPolicies).map {
                            it.toImmutable()
                        },
                        checkRequired("billing", billing),
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("currency", currency),
                        checkRequired("customer", customer),
                        checkRequired("digitalProductsDelivered", digitalProductsDelivered),
                        checkRequired("disputes", disputes).map { it.toImmutable() },
                        checkRequired("includesUsage", includesUsage),
                        checkRequired("isMultiSubscription", isMultiSubscription),
                        checkRequired("isUpdatePaymentMethod", isUpdatePaymentMethod),
                        checkRequired("metadata", metadata),
                        checkRequired("paymentId", paymentId),
                        checkRequired("paymentProvider", paymentProvider),
                        checkRequired("refunds", refunds).map { it.toImmutable() },
                        checkRequired("retryAttempt", retryAttempt),
                        checkRequired("servicePeriods", servicePeriods).map { it.toImmutable() },
                        checkRequired("settlementAmount", settlementAmount),
                        checkRequired("settlementCurrency", settlementCurrency),
                        checkRequired("subscriptionIds", subscriptionIds).map { it.toImmutable() },
                        checkRequired("termsAccepted", termsAccepted),
                        checkRequired("totalAmount", totalAmount),
                        cardExpMonth,
                        cardExpYear,
                        cardHolderName,
                        cardIssuingCountry,
                        cardLastFour,
                        cardNetwork,
                        cardType,
                        chargeType,
                        checkoutSessionId,
                        (customFieldResponses ?: JsonMissing.of()).map { it.toImmutable() },
                        discountId,
                        (discounts ?: JsonMissing.of()).map { it.toImmutable() },
                        errorCode,
                        errorMessage,
                        invoiceId,
                        invoiceUrl,
                        paymentLink,
                        paymentMethod,
                        paymentMethodId,
                        paymentMethodType,
                        (productCart ?: JsonMissing.of()).map { it.toImmutable() },
                        refundStatus,
                        settlementFee,
                        settlementTax,
                        status,
                        subscriptionId,
                        tax,
                        termsAcceptedAt,
                        threeDSFlow,
                        threeDSStatus,
                        threeDSVersion,
                        updatedAt,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Payment = apply {
                if (validated) {
                    return@apply
                }

                acceptedPolicies().forEach { it.validate() }
                billing().validate()
                brandId()
                businessId()
                createdAt()
                currency().validate()
                customer().validate()
                digitalProductsDelivered()
                disputes().forEach { it.validate() }
                includesUsage()
                isMultiSubscription()
                isUpdatePaymentMethod()
                metadata().validate()
                paymentId()
                paymentProvider().validate()
                refunds().forEach { it.validate() }
                retryAttempt()
                servicePeriods().forEach { it.validate() }
                settlementAmount()
                settlementCurrency().validate()
                subscriptionIds()
                termsAccepted()
                totalAmount()
                cardExpMonth()
                cardExpYear()
                cardHolderName()
                cardIssuingCountry()?.validate()
                cardLastFour()
                cardNetwork()
                cardType()
                chargeType()?.validate()
                checkoutSessionId()
                customFieldResponses()?.forEach { it.validate() }
                discountId()
                discounts()?.forEach { it.validate() }
                errorCode()
                errorMessage()
                invoiceId()
                invoiceUrl()
                paymentLink()
                paymentMethod()
                paymentMethodId()
                paymentMethodType()
                productCart()?.forEach { it.validate() }
                refundStatus()?.validate()
                settlementFee()
                settlementTax()
                status()?.validate()
                subscriptionId()
                tax()
                termsAcceptedAt()
                threeDSFlow()?.validate()
                threeDSStatus()?.validate()
                threeDSVersion()
                updatedAt()
                _payloadType().let {
                    if (it != JsonValue.from("Payment")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (acceptedPolicies.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (billing.asKnown()?.validity() ?: 0) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (customer.asKnown()?.validity() ?: 0) +
                    (if (digitalProductsDelivered.asKnown() == null) 0 else 1) +
                    (disputes.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (includesUsage.asKnown() == null) 0 else 1) +
                    (if (isMultiSubscription.asKnown() == null) 0 else 1) +
                    (if (isUpdatePaymentMethod.asKnown() == null) 0 else 1) +
                    (metadata.asKnown()?.validity() ?: 0) +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (paymentProvider.asKnown()?.validity() ?: 0) +
                    (refunds.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (retryAttempt.asKnown() == null) 0 else 1) +
                    (servicePeriods.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (settlementAmount.asKnown() == null) 0 else 1) +
                    (settlementCurrency.asKnown()?.validity() ?: 0) +
                    (subscriptionIds.asKnown()?.size ?: 0) +
                    (if (termsAccepted.asKnown() == null) 0 else 1) +
                    (if (totalAmount.asKnown() == null) 0 else 1) +
                    (if (cardExpMonth.asKnown() == null) 0 else 1) +
                    (if (cardExpYear.asKnown() == null) 0 else 1) +
                    (if (cardHolderName.asKnown() == null) 0 else 1) +
                    (cardIssuingCountry.asKnown()?.validity() ?: 0) +
                    (if (cardLastFour.asKnown() == null) 0 else 1) +
                    (if (cardNetwork.asKnown() == null) 0 else 1) +
                    (if (cardType.asKnown() == null) 0 else 1) +
                    (chargeType.asKnown()?.validity() ?: 0) +
                    (if (checkoutSessionId.asKnown() == null) 0 else 1) +
                    (customFieldResponses.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (discountId.asKnown() == null) 0 else 1) +
                    (discounts.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (errorCode.asKnown() == null) 0 else 1) +
                    (if (errorMessage.asKnown() == null) 0 else 1) +
                    (if (invoiceId.asKnown() == null) 0 else 1) +
                    (if (invoiceUrl.asKnown() == null) 0 else 1) +
                    (if (paymentLink.asKnown() == null) 0 else 1) +
                    (if (paymentMethod.asKnown() == null) 0 else 1) +
                    (if (paymentMethodId.asKnown() == null) 0 else 1) +
                    (if (paymentMethodType.asKnown() == null) 0 else 1) +
                    (productCart.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (refundStatus.asKnown()?.validity() ?: 0) +
                    (if (settlementFee.asKnown() == null) 0 else 1) +
                    (if (settlementTax.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    (if (tax.asKnown() == null) 0 else 1) +
                    (if (termsAcceptedAt.asKnown() == null) 0 else 1) +
                    (threeDSFlow.asKnown()?.validity() ?: 0) +
                    (threeDSStatus.asKnown()?.validity() ?: 0) +
                    (if (threeDSVersion.asKnown() == null) 0 else 1) +
                    (if (updatedAt.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("Payment")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Payment &&
                    acceptedPolicies == other.acceptedPolicies &&
                    billing == other.billing &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    currency == other.currency &&
                    customer == other.customer &&
                    digitalProductsDelivered == other.digitalProductsDelivered &&
                    disputes == other.disputes &&
                    includesUsage == other.includesUsage &&
                    isMultiSubscription == other.isMultiSubscription &&
                    isUpdatePaymentMethod == other.isUpdatePaymentMethod &&
                    metadata == other.metadata &&
                    paymentId == other.paymentId &&
                    paymentProvider == other.paymentProvider &&
                    refunds == other.refunds &&
                    retryAttempt == other.retryAttempt &&
                    servicePeriods == other.servicePeriods &&
                    settlementAmount == other.settlementAmount &&
                    settlementCurrency == other.settlementCurrency &&
                    subscriptionIds == other.subscriptionIds &&
                    termsAccepted == other.termsAccepted &&
                    totalAmount == other.totalAmount &&
                    cardExpMonth == other.cardExpMonth &&
                    cardExpYear == other.cardExpYear &&
                    cardHolderName == other.cardHolderName &&
                    cardIssuingCountry == other.cardIssuingCountry &&
                    cardLastFour == other.cardLastFour &&
                    cardNetwork == other.cardNetwork &&
                    cardType == other.cardType &&
                    chargeType == other.chargeType &&
                    checkoutSessionId == other.checkoutSessionId &&
                    customFieldResponses == other.customFieldResponses &&
                    discountId == other.discountId &&
                    discounts == other.discounts &&
                    errorCode == other.errorCode &&
                    errorMessage == other.errorMessage &&
                    invoiceId == other.invoiceId &&
                    invoiceUrl == other.invoiceUrl &&
                    paymentLink == other.paymentLink &&
                    paymentMethod == other.paymentMethod &&
                    paymentMethodId == other.paymentMethodId &&
                    paymentMethodType == other.paymentMethodType &&
                    productCart == other.productCart &&
                    refundStatus == other.refundStatus &&
                    settlementFee == other.settlementFee &&
                    settlementTax == other.settlementTax &&
                    status == other.status &&
                    subscriptionId == other.subscriptionId &&
                    tax == other.tax &&
                    termsAcceptedAt == other.termsAcceptedAt &&
                    threeDSFlow == other.threeDSFlow &&
                    threeDSStatus == other.threeDSStatus &&
                    threeDSVersion == other.threeDSVersion &&
                    updatedAt == other.updatedAt &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    acceptedPolicies,
                    billing,
                    brandId,
                    businessId,
                    createdAt,
                    currency,
                    customer,
                    digitalProductsDelivered,
                    disputes,
                    includesUsage,
                    isMultiSubscription,
                    isUpdatePaymentMethod,
                    metadata,
                    paymentId,
                    paymentProvider,
                    refunds,
                    retryAttempt,
                    servicePeriods,
                    settlementAmount,
                    settlementCurrency,
                    subscriptionIds,
                    termsAccepted,
                    totalAmount,
                    cardExpMonth,
                    cardExpYear,
                    cardHolderName,
                    cardIssuingCountry,
                    cardLastFour,
                    cardNetwork,
                    cardType,
                    chargeType,
                    checkoutSessionId,
                    customFieldResponses,
                    discountId,
                    discounts,
                    errorCode,
                    errorMessage,
                    invoiceId,
                    invoiceUrl,
                    paymentLink,
                    paymentMethod,
                    paymentMethodId,
                    paymentMethodType,
                    productCart,
                    refundStatus,
                    settlementFee,
                    settlementTax,
                    status,
                    subscriptionId,
                    tax,
                    termsAcceptedAt,
                    threeDSFlow,
                    threeDSStatus,
                    threeDSVersion,
                    updatedAt,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Payment{acceptedPolicies=$acceptedPolicies, billing=$billing, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, currency=$currency, customer=$customer, digitalProductsDelivered=$digitalProductsDelivered, disputes=$disputes, includesUsage=$includesUsage, isMultiSubscription=$isMultiSubscription, isUpdatePaymentMethod=$isUpdatePaymentMethod, metadata=$metadata, paymentId=$paymentId, paymentProvider=$paymentProvider, refunds=$refunds, retryAttempt=$retryAttempt, servicePeriods=$servicePeriods, settlementAmount=$settlementAmount, settlementCurrency=$settlementCurrency, subscriptionIds=$subscriptionIds, termsAccepted=$termsAccepted, totalAmount=$totalAmount, cardExpMonth=$cardExpMonth, cardExpYear=$cardExpYear, cardHolderName=$cardHolderName, cardIssuingCountry=$cardIssuingCountry, cardLastFour=$cardLastFour, cardNetwork=$cardNetwork, cardType=$cardType, chargeType=$chargeType, checkoutSessionId=$checkoutSessionId, customFieldResponses=$customFieldResponses, discountId=$discountId, discounts=$discounts, errorCode=$errorCode, errorMessage=$errorMessage, invoiceId=$invoiceId, invoiceUrl=$invoiceUrl, paymentLink=$paymentLink, paymentMethod=$paymentMethod, paymentMethodId=$paymentMethodId, paymentMethodType=$paymentMethodType, productCart=$productCart, refundStatus=$refundStatus, settlementFee=$settlementFee, settlementTax=$settlementTax, status=$status, subscriptionId=$subscriptionId, tax=$tax, termsAcceptedAt=$termsAcceptedAt, threeDSFlow=$threeDSFlow, threeDSStatus=$threeDSStatus, threeDSVersion=$threeDSVersion, updatedAt=$updatedAt, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        /** Response struct representing subscription details */
        class Subscription
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val addons: JsonField<List<AddonCartResponseItem>>,
            private val billing: JsonField<BillingAddress>,
            private val billingMode:
                JsonField<com.dodopayments.api.models.subscriptions.Subscription.BillingMode>,
            private val brandId: JsonField<String>,
            private val cancelAtNextBillingDate: JsonField<Boolean>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val creditEntitlementCart: JsonField<List<CreditEntitlementCartResponse>>,
            private val currency: JsonField<Currency>,
            private val customer: JsonField<CustomerLimitedDetails>,
            private val hasPaymentMethod: JsonField<Boolean>,
            private val metadata: JsonField<Metadata>,
            private val meterCreditEntitlementCart:
                JsonField<List<MeterCreditEntitlementCartResponse>>,
            private val meters: JsonField<List<MeterCartResponseItem>>,
            private val nextBillingDate: JsonField<OffsetDateTime>,
            private val onDemand: JsonField<Boolean>,
            private val paymentFrequencyCount: JsonField<Int>,
            private val paymentFrequencyInterval: JsonField<TimeInterval>,
            private val previousBillingDate: JsonField<OffsetDateTime>,
            private val productId: JsonField<String>,
            private val quantity: JsonField<Int>,
            private val recurringPreTaxAmount: JsonField<Int>,
            private val status: JsonField<SubscriptionStatus>,
            private val subscriptionId: JsonField<String>,
            private val subscriptionPeriodCount: JsonField<Int>,
            private val subscriptionPeriodInterval: JsonField<TimeInterval>,
            private val taxInclusive: JsonField<Boolean>,
            private val trialPeriodDays: JsonField<Int>,
            private val cancellationComment: JsonField<String>,
            private val cancellationFeedback: JsonField<CancellationFeedback>,
            private val cancelledAt: JsonField<OffsetDateTime>,
            private val cancelledBy: JsonField<SubscriptionCancelledBy>,
            private val collectionMethod: JsonField<CollectionMethod>,
            private val customFieldResponses: JsonField<List<CustomFieldResponse>>,
            private val customerBusinessName: JsonField<String>,
            private val discountCyclesRemaining: JsonField<Int>,
            private val discountId: JsonField<String>,
            private val discounts: JsonField<List<DiscountDetail>>,
            private val expiresAt: JsonField<OffsetDateTime>,
            private val pausedAt: JsonField<OffsetDateTime>,
            private val paymentMethodId: JsonField<String>,
            private val paymentTermsDays: JsonField<Int>,
            private val scheduledChange: JsonField<ScheduledPlanChange>,
            private val taxId: JsonField<String>,
            private val trialAmount: JsonField<Int>,
            private val usageThresholdAmount: JsonField<Long>,
            private val usageThresholdFailureAction: JsonField<UsageThresholdFailureAction>,
            private val payloadType: JsonValue,
            private val pastDueEndsAt: JsonField<OffsetDateTime>,
            private val paymentId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("addons")
                @ExcludeMissing
                addons: JsonField<List<AddonCartResponseItem>> = JsonMissing.of(),
                @JsonProperty("billing")
                @ExcludeMissing
                billing: JsonField<BillingAddress> = JsonMissing.of(),
                @JsonProperty("billing_mode")
                @ExcludeMissing
                billingMode:
                    JsonField<com.dodopayments.api.models.subscriptions.Subscription.BillingMode> =
                    JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("cancel_at_next_billing_date")
                @ExcludeMissing
                cancelAtNextBillingDate: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_cart")
                @ExcludeMissing
                creditEntitlementCart: JsonField<List<CreditEntitlementCartResponse>> =
                    JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("customer")
                @ExcludeMissing
                customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
                @JsonProperty("has_payment_method")
                @ExcludeMissing
                hasPaymentMethod: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("meter_credit_entitlement_cart")
                @ExcludeMissing
                meterCreditEntitlementCart: JsonField<List<MeterCreditEntitlementCartResponse>> =
                    JsonMissing.of(),
                @JsonProperty("meters")
                @ExcludeMissing
                meters: JsonField<List<MeterCartResponseItem>> = JsonMissing.of(),
                @JsonProperty("next_billing_date")
                @ExcludeMissing
                nextBillingDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("on_demand")
                @ExcludeMissing
                onDemand: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("payment_frequency_count")
                @ExcludeMissing
                paymentFrequencyCount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("payment_frequency_interval")
                @ExcludeMissing
                paymentFrequencyInterval: JsonField<TimeInterval> = JsonMissing.of(),
                @JsonProperty("previous_billing_date")
                @ExcludeMissing
                previousBillingDate: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("product_id")
                @ExcludeMissing
                productId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("quantity")
                @ExcludeMissing
                quantity: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("recurring_pre_tax_amount")
                @ExcludeMissing
                recurringPreTaxAmount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<SubscriptionStatus> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("subscription_period_count")
                @ExcludeMissing
                subscriptionPeriodCount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("subscription_period_interval")
                @ExcludeMissing
                subscriptionPeriodInterval: JsonField<TimeInterval> = JsonMissing.of(),
                @JsonProperty("tax_inclusive")
                @ExcludeMissing
                taxInclusive: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("trial_period_days")
                @ExcludeMissing
                trialPeriodDays: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("cancellation_comment")
                @ExcludeMissing
                cancellationComment: JsonField<String> = JsonMissing.of(),
                @JsonProperty("cancellation_feedback")
                @ExcludeMissing
                cancellationFeedback: JsonField<CancellationFeedback> = JsonMissing.of(),
                @JsonProperty("cancelled_at")
                @ExcludeMissing
                cancelledAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("cancelled_by")
                @ExcludeMissing
                cancelledBy: JsonField<SubscriptionCancelledBy> = JsonMissing.of(),
                @JsonProperty("collection_method")
                @ExcludeMissing
                collectionMethod: JsonField<CollectionMethod> = JsonMissing.of(),
                @JsonProperty("custom_field_responses")
                @ExcludeMissing
                customFieldResponses: JsonField<List<CustomFieldResponse>> = JsonMissing.of(),
                @JsonProperty("customer_business_name")
                @ExcludeMissing
                customerBusinessName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("discount_cycles_remaining")
                @ExcludeMissing
                discountCyclesRemaining: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("discount_id")
                @ExcludeMissing
                discountId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("discounts")
                @ExcludeMissing
                discounts: JsonField<List<DiscountDetail>> = JsonMissing.of(),
                @JsonProperty("expires_at")
                @ExcludeMissing
                expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("paused_at")
                @ExcludeMissing
                pausedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payment_method_id")
                @ExcludeMissing
                paymentMethodId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_terms_days")
                @ExcludeMissing
                paymentTermsDays: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("scheduled_change")
                @ExcludeMissing
                scheduledChange: JsonField<ScheduledPlanChange> = JsonMissing.of(),
                @JsonProperty("tax_id") @ExcludeMissing taxId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("trial_amount")
                @ExcludeMissing
                trialAmount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("usage_threshold_amount")
                @ExcludeMissing
                usageThresholdAmount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("usage_threshold_failure_action")
                @ExcludeMissing
                usageThresholdFailureAction: JsonField<UsageThresholdFailureAction> =
                    JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("past_due_ends_at")
                @ExcludeMissing
                pastDueEndsAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
            ) : this(
                addons,
                billing,
                billingMode,
                brandId,
                cancelAtNextBillingDate,
                createdAt,
                creditEntitlementCart,
                currency,
                customer,
                hasPaymentMethod,
                metadata,
                meterCreditEntitlementCart,
                meters,
                nextBillingDate,
                onDemand,
                paymentFrequencyCount,
                paymentFrequencyInterval,
                previousBillingDate,
                productId,
                quantity,
                recurringPreTaxAmount,
                status,
                subscriptionId,
                subscriptionPeriodCount,
                subscriptionPeriodInterval,
                taxInclusive,
                trialPeriodDays,
                cancellationComment,
                cancellationFeedback,
                cancelledAt,
                cancelledBy,
                collectionMethod,
                customFieldResponses,
                customerBusinessName,
                discountCyclesRemaining,
                discountId,
                discounts,
                expiresAt,
                pausedAt,
                paymentMethodId,
                paymentTermsDays,
                scheduledChange,
                taxId,
                trialAmount,
                usageThresholdAmount,
                usageThresholdFailureAction,
                payloadType,
                pastDueEndsAt,
                paymentId,
                mutableMapOf(),
            )

            fun toSubscription(): Subscription =
                Subscription.builder()
                    .addons(addons)
                    .billing(billing)
                    .billingMode(billingMode)
                    .brandId(brandId)
                    .cancelAtNextBillingDate(cancelAtNextBillingDate)
                    .createdAt(createdAt)
                    .creditEntitlementCart(creditEntitlementCart)
                    .currency(currency)
                    .customer(customer)
                    .hasPaymentMethod(hasPaymentMethod)
                    .metadata(metadata)
                    .meterCreditEntitlementCart(meterCreditEntitlementCart)
                    .meters(meters)
                    .nextBillingDate(nextBillingDate)
                    .onDemand(onDemand)
                    .paymentFrequencyCount(paymentFrequencyCount)
                    .paymentFrequencyInterval(paymentFrequencyInterval)
                    .previousBillingDate(previousBillingDate)
                    .productId(productId)
                    .quantity(quantity)
                    .recurringPreTaxAmount(recurringPreTaxAmount)
                    .status(status)
                    .subscriptionId(subscriptionId)
                    .subscriptionPeriodCount(subscriptionPeriodCount)
                    .subscriptionPeriodInterval(subscriptionPeriodInterval)
                    .taxInclusive(taxInclusive)
                    .trialPeriodDays(trialPeriodDays)
                    .cancellationComment(cancellationComment)
                    .cancellationFeedback(cancellationFeedback)
                    .cancelledAt(cancelledAt)
                    .cancelledBy(cancelledBy)
                    .collectionMethod(collectionMethod)
                    .customFieldResponses(customFieldResponses)
                    .customerBusinessName(customerBusinessName)
                    .discountCyclesRemaining(discountCyclesRemaining)
                    .discountId(discountId)
                    .discounts(discounts)
                    .expiresAt(expiresAt)
                    .pausedAt(pausedAt)
                    .paymentMethodId(paymentMethodId)
                    .paymentTermsDays(paymentTermsDays)
                    .scheduledChange(scheduledChange)
                    .taxId(taxId)
                    .trialAmount(trialAmount)
                    .usageThresholdAmount(usageThresholdAmount)
                    .usageThresholdFailureAction(usageThresholdFailureAction)
                    .build()

            /**
             * Addons associated with this subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun addons(): List<AddonCartResponseItem> = addons.getRequired("addons")

            /**
             * Billing address details for payments
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun billing(): BillingAddress = billing.getRequired("billing")

            /**
             * `invoice_led` when invoices bill the subscription. `normal` otherwise.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun billingMode(): com.dodopayments.api.models.subscriptions.Subscription.BillingMode =
                billingMode.getRequired("billing_mode")

            /**
             * Brand id this subscription belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * Indicates if the subscription will cancel at the next billing date
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun cancelAtNextBillingDate(): Boolean =
                cancelAtNextBillingDate.getRequired("cancel_at_next_billing_date")

            /**
             * Timestamp when the subscription was created
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * Credit entitlement cart settings for this subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementCart(): List<CreditEntitlementCartResponse> =
                creditEntitlementCart.getRequired("credit_entitlement_cart")

            /**
             * Currency used for the subscription payments
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): Currency = currency.getRequired("currency")

            /**
             * Customer details associated with the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

            /**
             * Whether a payment method is on file. False while a card-optional subscription waits
             * for the customer to add one.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun hasPaymentMethod(): Boolean = hasPaymentMethod.getRequired("has_payment_method")

            /**
             * Additional custom data associated with the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun metadata(): Metadata = metadata.getRequired("metadata")

            /**
             * Meter credit entitlement cart settings for this subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun meterCreditEntitlementCart(): List<MeterCreditEntitlementCartResponse> =
                meterCreditEntitlementCart.getRequired("meter_credit_entitlement_cart")

            /**
             * Meters associated with this subscription (for usage-based billing)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun meters(): List<MeterCartResponseItem> = meters.getRequired("meters")

            /**
             * Timestamp of the next scheduled billing. Indicates the end of current billing period
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun nextBillingDate(): OffsetDateTime = nextBillingDate.getRequired("next_billing_date")

            /**
             * Wether the subscription is on-demand or not
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun onDemand(): Boolean = onDemand.getRequired("on_demand")

            /**
             * Number of payment frequency intervals
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentFrequencyCount(): Int =
                paymentFrequencyCount.getRequired("payment_frequency_count")

            /**
             * Time interval for payment frequency (e.g. month, year)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentFrequencyInterval(): TimeInterval =
                paymentFrequencyInterval.getRequired("payment_frequency_interval")

            /**
             * Timestamp of the last payment. Indicates the start of current billing period
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun previousBillingDate(): OffsetDateTime =
                previousBillingDate.getRequired("previous_billing_date")

            /**
             * Identifier of the product associated with this subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun productId(): String = productId.getRequired("product_id")

            /**
             * Number of units/items included in the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun quantity(): Int = quantity.getRequired("quantity")

            /**
             * Amount charged before tax for each recurring payment in the currency's smallest unit
             * (cents for USD, yen for JPY, fils for KWD)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun recurringPreTaxAmount(): Int =
                recurringPreTaxAmount.getRequired("recurring_pre_tax_amount")

            /**
             * Current status of the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): SubscriptionStatus = status.getRequired("status")

            /**
             * Unique identifier for the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionId(): String = subscriptionId.getRequired("subscription_id")

            /**
             * Number of subscription period intervals
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionPeriodCount(): Int =
                subscriptionPeriodCount.getRequired("subscription_period_count")

            /**
             * Time interval for the subscription period (e.g. month, year)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionPeriodInterval(): TimeInterval =
                subscriptionPeriodInterval.getRequired("subscription_period_interval")

            /**
             * Indicates if the recurring_pre_tax_amount is tax inclusive
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun taxInclusive(): Boolean = taxInclusive.getRequired("tax_inclusive")

            /**
             * Number of days in the trial period (0 if no trial)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun trialPeriodDays(): Int = trialPeriodDays.getRequired("trial_period_days")

            /**
             * Free-text cancellation comment, if any
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cancellationComment(): String? =
                cancellationComment.getNullable("cancellation_comment")

            /**
             * Customer-supplied churn reason, if any
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cancellationFeedback(): CancellationFeedback? =
                cancellationFeedback.getNullable("cancellation_feedback")

            /**
             * Cancelled timestamp if the subscription is cancelled
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cancelledAt(): OffsetDateTime? = cancelledAt.getNullable("cancelled_at")

            /**
             * The caller that cancelled the subscription or scheduled its cancel. `null` when no
             * caller is known, for example when the system cancelled the subscription.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cancelledBy(): SubscriptionCancelledBy? = cancelledBy.getNullable("cancelled_by")

            /**
             * How an invoice-led subscription collects each invoice. `null` for `normal`.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun collectionMethod(): CollectionMethod? =
                collectionMethod.getNullable("collection_method")

            /**
             * Customer's responses to custom fields collected during checkout
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun customFieldResponses(): List<CustomFieldResponse>? =
                customFieldResponses.getNullable("custom_field_responses")

            /**
             * Business / legal name associated with the tax id (B2B). When set this is used on the
             * invoice in place of the customer's personal name.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun customerBusinessName(): String? =
                customerBusinessName.getNullable("customer_business_name")

            /**
             * DEPRECATED: Use discounts[].cycles_remaining instead.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun discountCyclesRemaining(): Int? =
                discountCyclesRemaining.getNullable("discount_cycles_remaining")

            /**
             * DEPRECATED: Use discounts instead. Returns the first discount's ID if present.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun discountId(): String? = discountId.getNullable("discount_id")

            /**
             * All stacked discounts applied, ordered by position
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun discounts(): List<DiscountDetail>? = discounts.getNullable("discounts")

            /**
             * Timestamp when the subscription will expire
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun expiresAt(): OffsetDateTime? = expiresAt.getNullable("expires_at")

            /**
             * Timestamp when the subscription was paused, if it currently is (or is `OnHold` due to
             * an unresolved pause settlement). `null` otherwise.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pausedAt(): OffsetDateTime? = pausedAt.getNullable("paused_at")

            /**
             * Saved payment method id used for recurring charges
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentMethodId(): String? = paymentMethodId.getNullable("payment_method_id")

            /**
             * Days from the invoice date to the due date. `null` for `normal`.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentTermsDays(): Int? = paymentTermsDays.getNullable("payment_terms_days")

            /**
             * Scheduled plan change details, if any
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun scheduledChange(): ScheduledPlanChange? =
                scheduledChange.getNullable("scheduled_change")

            /**
             * Tax identifier provided for this subscription (if applicable)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun taxId(): String? = taxId.getNullable("tax_id")

            /**
             * Per-unit trial amount after discounts, snapshotted at subscription creation (price
             * currency minor units, pre-quantity, pre-tax). Null for a free trial or no trial.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun trialAmount(): Int? = trialAmount.getNullable("trial_amount")

            /**
             * When the unbilled usage reaches this amount, Dodo Payments charges the unbilled usage
             * at once. Represented in the lowest denomination of the subscription currency. `null`
             * when the subscription has no usage threshold.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun usageThresholdAmount(): Long? =
                usageThresholdAmount.getNullable("usage_threshold_amount")

            /**
             * The subscription status after a failed threshold payment. `null` when the
             * subscription has no usage threshold.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun usageThresholdFailureAction(): UsageThresholdFailureAction? =
                usageThresholdFailureAction.getNullable("usage_threshold_failure_action")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Subscription")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Time when the grace period ends. The subscription moves to `on_hold` or to
             * `cancelled` at this time.
             *
             * Read in the same query as the rest of the payload, so it always comes from the row
             * snapshot that produced `status`. It is set whenever the subscription sits in a window
             * at that moment. A delayed event of another type therefore carries the deadline too,
             * next to a `past_due` status.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pastDueEndsAt(): OffsetDateTime? = pastDueEndsAt.getNullable("past_due_ends_at")

            /**
             * Identifier of the payment that caused this event. It is set only for
             * `subscription.renewed`. It is null for all other subscription events.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentId(): String? = paymentId.getNullable("payment_id")

            /**
             * Returns the raw JSON value of [addons].
             *
             * Unlike [addons], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("addons")
            @ExcludeMissing
            fun _addons(): JsonField<List<AddonCartResponseItem>> = addons

            /**
             * Returns the raw JSON value of [billing].
             *
             * Unlike [billing], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("billing")
            @ExcludeMissing
            fun _billing(): JsonField<BillingAddress> = billing

            /**
             * Returns the raw JSON value of [billingMode].
             *
             * Unlike [billingMode], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("billing_mode")
            @ExcludeMissing
            fun _billingMode():
                JsonField<com.dodopayments.api.models.subscriptions.Subscription.BillingMode> =
                billingMode

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [cancelAtNextBillingDate].
             *
             * Unlike [cancelAtNextBillingDate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("cancel_at_next_billing_date")
            @ExcludeMissing
            fun _cancelAtNextBillingDate(): JsonField<Boolean> = cancelAtNextBillingDate

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [creditEntitlementCart].
             *
             * Unlike [creditEntitlementCart], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_cart")
            @ExcludeMissing
            fun _creditEntitlementCart(): JsonField<List<CreditEntitlementCartResponse>> =
                creditEntitlementCart

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [customer].
             *
             * Unlike [customer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer")
            @ExcludeMissing
            fun _customer(): JsonField<CustomerLimitedDetails> = customer

            /**
             * Returns the raw JSON value of [hasPaymentMethod].
             *
             * Unlike [hasPaymentMethod], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("has_payment_method")
            @ExcludeMissing
            fun _hasPaymentMethod(): JsonField<Boolean> = hasPaymentMethod

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [meterCreditEntitlementCart].
             *
             * Unlike [meterCreditEntitlementCart], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("meter_credit_entitlement_cart")
            @ExcludeMissing
            fun _meterCreditEntitlementCart(): JsonField<List<MeterCreditEntitlementCartResponse>> =
                meterCreditEntitlementCart

            /**
             * Returns the raw JSON value of [meters].
             *
             * Unlike [meters], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("meters")
            @ExcludeMissing
            fun _meters(): JsonField<List<MeterCartResponseItem>> = meters

            /**
             * Returns the raw JSON value of [nextBillingDate].
             *
             * Unlike [nextBillingDate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("next_billing_date")
            @ExcludeMissing
            fun _nextBillingDate(): JsonField<OffsetDateTime> = nextBillingDate

            /**
             * Returns the raw JSON value of [onDemand].
             *
             * Unlike [onDemand], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("on_demand")
            @ExcludeMissing
            fun _onDemand(): JsonField<Boolean> = onDemand

            /**
             * Returns the raw JSON value of [paymentFrequencyCount].
             *
             * Unlike [paymentFrequencyCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_frequency_count")
            @ExcludeMissing
            fun _paymentFrequencyCount(): JsonField<Int> = paymentFrequencyCount

            /**
             * Returns the raw JSON value of [paymentFrequencyInterval].
             *
             * Unlike [paymentFrequencyInterval], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_frequency_interval")
            @ExcludeMissing
            fun _paymentFrequencyInterval(): JsonField<TimeInterval> = paymentFrequencyInterval

            /**
             * Returns the raw JSON value of [previousBillingDate].
             *
             * Unlike [previousBillingDate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("previous_billing_date")
            @ExcludeMissing
            fun _previousBillingDate(): JsonField<OffsetDateTime> = previousBillingDate

            /**
             * Returns the raw JSON value of [productId].
             *
             * Unlike [productId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("product_id")
            @ExcludeMissing
            fun _productId(): JsonField<String> = productId

            /**
             * Returns the raw JSON value of [quantity].
             *
             * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("quantity") @ExcludeMissing fun _quantity(): JsonField<Int> = quantity

            /**
             * Returns the raw JSON value of [recurringPreTaxAmount].
             *
             * Unlike [recurringPreTaxAmount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("recurring_pre_tax_amount")
            @ExcludeMissing
            fun _recurringPreTaxAmount(): JsonField<Int> = recurringPreTaxAmount

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status")
            @ExcludeMissing
            fun _status(): JsonField<SubscriptionStatus> = status

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

            /**
             * Returns the raw JSON value of [subscriptionPeriodCount].
             *
             * Unlike [subscriptionPeriodCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_period_count")
            @ExcludeMissing
            fun _subscriptionPeriodCount(): JsonField<Int> = subscriptionPeriodCount

            /**
             * Returns the raw JSON value of [subscriptionPeriodInterval].
             *
             * Unlike [subscriptionPeriodInterval], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("subscription_period_interval")
            @ExcludeMissing
            fun _subscriptionPeriodInterval(): JsonField<TimeInterval> = subscriptionPeriodInterval

            /**
             * Returns the raw JSON value of [taxInclusive].
             *
             * Unlike [taxInclusive], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("tax_inclusive")
            @ExcludeMissing
            fun _taxInclusive(): JsonField<Boolean> = taxInclusive

            /**
             * Returns the raw JSON value of [trialPeriodDays].
             *
             * Unlike [trialPeriodDays], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("trial_period_days")
            @ExcludeMissing
            fun _trialPeriodDays(): JsonField<Int> = trialPeriodDays

            /**
             * Returns the raw JSON value of [cancellationComment].
             *
             * Unlike [cancellationComment], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("cancellation_comment")
            @ExcludeMissing
            fun _cancellationComment(): JsonField<String> = cancellationComment

            /**
             * Returns the raw JSON value of [cancellationFeedback].
             *
             * Unlike [cancellationFeedback], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("cancellation_feedback")
            @ExcludeMissing
            fun _cancellationFeedback(): JsonField<CancellationFeedback> = cancellationFeedback

            /**
             * Returns the raw JSON value of [cancelledAt].
             *
             * Unlike [cancelledAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cancelled_at")
            @ExcludeMissing
            fun _cancelledAt(): JsonField<OffsetDateTime> = cancelledAt

            /**
             * Returns the raw JSON value of [cancelledBy].
             *
             * Unlike [cancelledBy], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cancelled_by")
            @ExcludeMissing
            fun _cancelledBy(): JsonField<SubscriptionCancelledBy> = cancelledBy

            /**
             * Returns the raw JSON value of [collectionMethod].
             *
             * Unlike [collectionMethod], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("collection_method")
            @ExcludeMissing
            fun _collectionMethod(): JsonField<CollectionMethod> = collectionMethod

            /**
             * Returns the raw JSON value of [customFieldResponses].
             *
             * Unlike [customFieldResponses], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("custom_field_responses")
            @ExcludeMissing
            fun _customFieldResponses(): JsonField<List<CustomFieldResponse>> = customFieldResponses

            /**
             * Returns the raw JSON value of [customerBusinessName].
             *
             * Unlike [customerBusinessName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("customer_business_name")
            @ExcludeMissing
            fun _customerBusinessName(): JsonField<String> = customerBusinessName

            /**
             * Returns the raw JSON value of [discountCyclesRemaining].
             *
             * Unlike [discountCyclesRemaining], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("discount_cycles_remaining")
            @ExcludeMissing
            fun _discountCyclesRemaining(): JsonField<Int> = discountCyclesRemaining

            /**
             * Returns the raw JSON value of [discountId].
             *
             * Unlike [discountId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("discount_id")
            @ExcludeMissing
            fun _discountId(): JsonField<String> = discountId

            /**
             * Returns the raw JSON value of [discounts].
             *
             * Unlike [discounts], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("discounts")
            @ExcludeMissing
            fun _discounts(): JsonField<List<DiscountDetail>> = discounts

            /**
             * Returns the raw JSON value of [expiresAt].
             *
             * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("expires_at")
            @ExcludeMissing
            fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

            /**
             * Returns the raw JSON value of [pausedAt].
             *
             * Unlike [pausedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("paused_at")
            @ExcludeMissing
            fun _pausedAt(): JsonField<OffsetDateTime> = pausedAt

            /**
             * Returns the raw JSON value of [paymentMethodId].
             *
             * Unlike [paymentMethodId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_method_id")
            @ExcludeMissing
            fun _paymentMethodId(): JsonField<String> = paymentMethodId

            /**
             * Returns the raw JSON value of [paymentTermsDays].
             *
             * Unlike [paymentTermsDays], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_terms_days")
            @ExcludeMissing
            fun _paymentTermsDays(): JsonField<Int> = paymentTermsDays

            /**
             * Returns the raw JSON value of [scheduledChange].
             *
             * Unlike [scheduledChange], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("scheduled_change")
            @ExcludeMissing
            fun _scheduledChange(): JsonField<ScheduledPlanChange> = scheduledChange

            /**
             * Returns the raw JSON value of [taxId].
             *
             * Unlike [taxId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tax_id") @ExcludeMissing fun _taxId(): JsonField<String> = taxId

            /**
             * Returns the raw JSON value of [trialAmount].
             *
             * Unlike [trialAmount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("trial_amount")
            @ExcludeMissing
            fun _trialAmount(): JsonField<Int> = trialAmount

            /**
             * Returns the raw JSON value of [usageThresholdAmount].
             *
             * Unlike [usageThresholdAmount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("usage_threshold_amount")
            @ExcludeMissing
            fun _usageThresholdAmount(): JsonField<Long> = usageThresholdAmount

            /**
             * Returns the raw JSON value of [usageThresholdFailureAction].
             *
             * Unlike [usageThresholdFailureAction], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("usage_threshold_failure_action")
            @ExcludeMissing
            fun _usageThresholdFailureAction(): JsonField<UsageThresholdFailureAction> =
                usageThresholdFailureAction

            /**
             * Returns the raw JSON value of [pastDueEndsAt].
             *
             * Unlike [pastDueEndsAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("past_due_ends_at")
            @ExcludeMissing
            fun _pastDueEndsAt(): JsonField<OffsetDateTime> = pastDueEndsAt

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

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
                 * Returns a mutable builder for constructing an instance of [Subscription].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .addons()
                 * .billing()
                 * .billingMode()
                 * .brandId()
                 * .cancelAtNextBillingDate()
                 * .createdAt()
                 * .creditEntitlementCart()
                 * .currency()
                 * .customer()
                 * .hasPaymentMethod()
                 * .metadata()
                 * .meterCreditEntitlementCart()
                 * .meters()
                 * .nextBillingDate()
                 * .onDemand()
                 * .paymentFrequencyCount()
                 * .paymentFrequencyInterval()
                 * .previousBillingDate()
                 * .productId()
                 * .quantity()
                 * .recurringPreTaxAmount()
                 * .status()
                 * .subscriptionId()
                 * .subscriptionPeriodCount()
                 * .subscriptionPeriodInterval()
                 * .taxInclusive()
                 * .trialPeriodDays()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Subscription]. */
            class Builder internal constructor() {

                private var addons: JsonField<MutableList<AddonCartResponseItem>>? = null
                private var billing: JsonField<BillingAddress>? = null
                private var billingMode:
                    JsonField<com.dodopayments.api.models.subscriptions.Subscription.BillingMode>? =
                    null
                private var brandId: JsonField<String>? = null
                private var cancelAtNextBillingDate: JsonField<Boolean>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var creditEntitlementCart:
                    JsonField<MutableList<CreditEntitlementCartResponse>>? =
                    null
                private var currency: JsonField<Currency>? = null
                private var customer: JsonField<CustomerLimitedDetails>? = null
                private var hasPaymentMethod: JsonField<Boolean>? = null
                private var metadata: JsonField<Metadata>? = null
                private var meterCreditEntitlementCart:
                    JsonField<MutableList<MeterCreditEntitlementCartResponse>>? =
                    null
                private var meters: JsonField<MutableList<MeterCartResponseItem>>? = null
                private var nextBillingDate: JsonField<OffsetDateTime>? = null
                private var onDemand: JsonField<Boolean>? = null
                private var paymentFrequencyCount: JsonField<Int>? = null
                private var paymentFrequencyInterval: JsonField<TimeInterval>? = null
                private var previousBillingDate: JsonField<OffsetDateTime>? = null
                private var productId: JsonField<String>? = null
                private var quantity: JsonField<Int>? = null
                private var recurringPreTaxAmount: JsonField<Int>? = null
                private var status: JsonField<SubscriptionStatus>? = null
                private var subscriptionId: JsonField<String>? = null
                private var subscriptionPeriodCount: JsonField<Int>? = null
                private var subscriptionPeriodInterval: JsonField<TimeInterval>? = null
                private var taxInclusive: JsonField<Boolean>? = null
                private var trialPeriodDays: JsonField<Int>? = null
                private var cancellationComment: JsonField<String> = JsonMissing.of()
                private var cancellationFeedback: JsonField<CancellationFeedback> = JsonMissing.of()
                private var cancelledAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var cancelledBy: JsonField<SubscriptionCancelledBy> = JsonMissing.of()
                private var collectionMethod: JsonField<CollectionMethod> = JsonMissing.of()
                private var customFieldResponses: JsonField<MutableList<CustomFieldResponse>>? =
                    null
                private var customerBusinessName: JsonField<String> = JsonMissing.of()
                private var discountCyclesRemaining: JsonField<Int> = JsonMissing.of()
                private var discountId: JsonField<String> = JsonMissing.of()
                private var discounts: JsonField<MutableList<DiscountDetail>>? = null
                private var expiresAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var pausedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var paymentMethodId: JsonField<String> = JsonMissing.of()
                private var paymentTermsDays: JsonField<Int> = JsonMissing.of()
                private var scheduledChange: JsonField<ScheduledPlanChange> = JsonMissing.of()
                private var taxId: JsonField<String> = JsonMissing.of()
                private var trialAmount: JsonField<Int> = JsonMissing.of()
                private var usageThresholdAmount: JsonField<Long> = JsonMissing.of()
                private var usageThresholdFailureAction: JsonField<UsageThresholdFailureAction> =
                    JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("Subscription")
                private var pastDueEndsAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var paymentId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(subscription: Subscription) = apply {
                    addons = subscription.addons.map { it.toMutableList() }
                    billing = subscription.billing
                    billingMode = subscription.billingMode
                    brandId = subscription.brandId
                    cancelAtNextBillingDate = subscription.cancelAtNextBillingDate
                    createdAt = subscription.createdAt
                    creditEntitlementCart =
                        subscription.creditEntitlementCart.map { it.toMutableList() }
                    currency = subscription.currency
                    customer = subscription.customer
                    hasPaymentMethod = subscription.hasPaymentMethod
                    metadata = subscription.metadata
                    meterCreditEntitlementCart =
                        subscription.meterCreditEntitlementCart.map { it.toMutableList() }
                    meters = subscription.meters.map { it.toMutableList() }
                    nextBillingDate = subscription.nextBillingDate
                    onDemand = subscription.onDemand
                    paymentFrequencyCount = subscription.paymentFrequencyCount
                    paymentFrequencyInterval = subscription.paymentFrequencyInterval
                    previousBillingDate = subscription.previousBillingDate
                    productId = subscription.productId
                    quantity = subscription.quantity
                    recurringPreTaxAmount = subscription.recurringPreTaxAmount
                    status = subscription.status
                    subscriptionId = subscription.subscriptionId
                    subscriptionPeriodCount = subscription.subscriptionPeriodCount
                    subscriptionPeriodInterval = subscription.subscriptionPeriodInterval
                    taxInclusive = subscription.taxInclusive
                    trialPeriodDays = subscription.trialPeriodDays
                    cancellationComment = subscription.cancellationComment
                    cancellationFeedback = subscription.cancellationFeedback
                    cancelledAt = subscription.cancelledAt
                    cancelledBy = subscription.cancelledBy
                    collectionMethod = subscription.collectionMethod
                    customFieldResponses =
                        subscription.customFieldResponses.map { it.toMutableList() }
                    customerBusinessName = subscription.customerBusinessName
                    discountCyclesRemaining = subscription.discountCyclesRemaining
                    discountId = subscription.discountId
                    discounts = subscription.discounts.map { it.toMutableList() }
                    expiresAt = subscription.expiresAt
                    pausedAt = subscription.pausedAt
                    paymentMethodId = subscription.paymentMethodId
                    paymentTermsDays = subscription.paymentTermsDays
                    scheduledChange = subscription.scheduledChange
                    taxId = subscription.taxId
                    trialAmount = subscription.trialAmount
                    usageThresholdAmount = subscription.usageThresholdAmount
                    usageThresholdFailureAction = subscription.usageThresholdFailureAction
                    payloadType = subscription.payloadType
                    pastDueEndsAt = subscription.pastDueEndsAt
                    paymentId = subscription.paymentId
                    additionalProperties = subscription.additionalProperties.toMutableMap()
                }

                /** Addons associated with this subscription */
                fun addons(addons: List<AddonCartResponseItem>) = addons(JsonField.of(addons))

                /**
                 * Sets [Builder.addons] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.addons] with a well-typed
                 * `List<AddonCartResponseItem>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun addons(addons: JsonField<List<AddonCartResponseItem>>) = apply {
                    this.addons = addons.map { it.toMutableList() }
                }

                /**
                 * Adds a single [AddonCartResponseItem] to [addons].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAddon(addon: AddonCartResponseItem) = apply {
                    addons =
                        (addons ?: JsonField.of(mutableListOf())).also {
                            checkKnown("addons", it).add(addon)
                        }
                }

                /** Billing address details for payments */
                fun billing(billing: BillingAddress) = billing(JsonField.of(billing))

                /**
                 * Sets [Builder.billing] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.billing] with a well-typed [BillingAddress]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun billing(billing: JsonField<BillingAddress>) = apply { this.billing = billing }

                /** `invoice_led` when invoices bill the subscription. `normal` otherwise. */
                fun billingMode(
                    billingMode: com.dodopayments.api.models.subscriptions.Subscription.BillingMode
                ) = billingMode(JsonField.of(billingMode))

                /**
                 * Sets [Builder.billingMode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.billingMode] with a well-typed
                 * [Subscription.BillingMode] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun billingMode(
                    billingMode:
                        JsonField<
                            com.dodopayments.api.models.subscriptions.Subscription.BillingMode
                        >
                ) = apply { this.billingMode = billingMode }

                /** Brand id this subscription belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** Indicates if the subscription will cancel at the next billing date */
                fun cancelAtNextBillingDate(cancelAtNextBillingDate: Boolean) =
                    cancelAtNextBillingDate(JsonField.of(cancelAtNextBillingDate))

                /**
                 * Sets [Builder.cancelAtNextBillingDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cancelAtNextBillingDate] with a well-typed
                 * [Boolean] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun cancelAtNextBillingDate(cancelAtNextBillingDate: JsonField<Boolean>) = apply {
                    this.cancelAtNextBillingDate = cancelAtNextBillingDate
                }

                /** Timestamp when the subscription was created */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** Credit entitlement cart settings for this subscription */
                fun creditEntitlementCart(
                    creditEntitlementCart: List<CreditEntitlementCartResponse>
                ) = creditEntitlementCart(JsonField.of(creditEntitlementCart))

                /**
                 * Sets [Builder.creditEntitlementCart] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementCart] with a well-typed
                 * `List<CreditEntitlementCartResponse>` value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun creditEntitlementCart(
                    creditEntitlementCart: JsonField<List<CreditEntitlementCartResponse>>
                ) = apply {
                    this.creditEntitlementCart = creditEntitlementCart.map { it.toMutableList() }
                }

                /**
                 * Adds a single [CreditEntitlementCartResponse] to [Builder.creditEntitlementCart].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addCreditEntitlementCart(creditEntitlementCart: CreditEntitlementCartResponse) =
                    apply {
                        this.creditEntitlementCart =
                            (this.creditEntitlementCart ?: JsonField.of(mutableListOf())).also {
                                checkKnown("creditEntitlementCart", it).add(creditEntitlementCart)
                            }
                    }

                /** Currency used for the subscription payments */
                fun currency(currency: Currency) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                /** Customer details associated with the subscription */
                fun customer(customer: CustomerLimitedDetails) = customer(JsonField.of(customer))

                /**
                 * Sets [Builder.customer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customer] with a well-typed
                 * [CustomerLimitedDetails] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun customer(customer: JsonField<CustomerLimitedDetails>) = apply {
                    this.customer = customer
                }

                /**
                 * Whether a payment method is on file. False while a card-optional subscription
                 * waits for the customer to add one.
                 */
                fun hasPaymentMethod(hasPaymentMethod: Boolean) =
                    hasPaymentMethod(JsonField.of(hasPaymentMethod))

                /**
                 * Sets [Builder.hasPaymentMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.hasPaymentMethod] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun hasPaymentMethod(hasPaymentMethod: JsonField<Boolean>) = apply {
                    this.hasPaymentMethod = hasPaymentMethod
                }

                /** Additional custom data associated with the subscription */
                fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /** Meter credit entitlement cart settings for this subscription */
                fun meterCreditEntitlementCart(
                    meterCreditEntitlementCart: List<MeterCreditEntitlementCartResponse>
                ) = meterCreditEntitlementCart(JsonField.of(meterCreditEntitlementCart))

                /**
                 * Sets [Builder.meterCreditEntitlementCart] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.meterCreditEntitlementCart] with a well-typed
                 * `List<MeterCreditEntitlementCartResponse>` value instead. This method is
                 * primarily for setting the field to an undocumented or not yet supported value.
                 */
                fun meterCreditEntitlementCart(
                    meterCreditEntitlementCart: JsonField<List<MeterCreditEntitlementCartResponse>>
                ) = apply {
                    this.meterCreditEntitlementCart =
                        meterCreditEntitlementCart.map { it.toMutableList() }
                }

                /**
                 * Adds a single [MeterCreditEntitlementCartResponse] to
                 * [Builder.meterCreditEntitlementCart].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addMeterCreditEntitlementCart(
                    meterCreditEntitlementCart: MeterCreditEntitlementCartResponse
                ) = apply {
                    this.meterCreditEntitlementCart =
                        (this.meterCreditEntitlementCart ?: JsonField.of(mutableListOf())).also {
                            checkKnown("meterCreditEntitlementCart", it)
                                .add(meterCreditEntitlementCart)
                        }
                }

                /** Meters associated with this subscription (for usage-based billing) */
                fun meters(meters: List<MeterCartResponseItem>) = meters(JsonField.of(meters))

                /**
                 * Sets [Builder.meters] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.meters] with a well-typed
                 * `List<MeterCartResponseItem>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun meters(meters: JsonField<List<MeterCartResponseItem>>) = apply {
                    this.meters = meters.map { it.toMutableList() }
                }

                /**
                 * Adds a single [MeterCartResponseItem] to [meters].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addMeter(meter: MeterCartResponseItem) = apply {
                    meters =
                        (meters ?: JsonField.of(mutableListOf())).also {
                            checkKnown("meters", it).add(meter)
                        }
                }

                /**
                 * Timestamp of the next scheduled billing. Indicates the end of current billing
                 * period
                 */
                fun nextBillingDate(nextBillingDate: OffsetDateTime) =
                    nextBillingDate(JsonField.of(nextBillingDate))

                /**
                 * Sets [Builder.nextBillingDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.nextBillingDate] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun nextBillingDate(nextBillingDate: JsonField<OffsetDateTime>) = apply {
                    this.nextBillingDate = nextBillingDate
                }

                /** Wether the subscription is on-demand or not */
                fun onDemand(onDemand: Boolean) = onDemand(JsonField.of(onDemand))

                /**
                 * Sets [Builder.onDemand] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.onDemand] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun onDemand(onDemand: JsonField<Boolean>) = apply { this.onDemand = onDemand }

                /** Number of payment frequency intervals */
                fun paymentFrequencyCount(paymentFrequencyCount: Int) =
                    paymentFrequencyCount(JsonField.of(paymentFrequencyCount))

                /**
                 * Sets [Builder.paymentFrequencyCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentFrequencyCount] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentFrequencyCount(paymentFrequencyCount: JsonField<Int>) = apply {
                    this.paymentFrequencyCount = paymentFrequencyCount
                }

                /** Time interval for payment frequency (e.g. month, year) */
                fun paymentFrequencyInterval(paymentFrequencyInterval: TimeInterval) =
                    paymentFrequencyInterval(JsonField.of(paymentFrequencyInterval))

                /**
                 * Sets [Builder.paymentFrequencyInterval] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentFrequencyInterval] with a well-typed
                 * [TimeInterval] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun paymentFrequencyInterval(paymentFrequencyInterval: JsonField<TimeInterval>) =
                    apply {
                        this.paymentFrequencyInterval = paymentFrequencyInterval
                    }

                /** Timestamp of the last payment. Indicates the start of current billing period */
                fun previousBillingDate(previousBillingDate: OffsetDateTime) =
                    previousBillingDate(JsonField.of(previousBillingDate))

                /**
                 * Sets [Builder.previousBillingDate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.previousBillingDate] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun previousBillingDate(previousBillingDate: JsonField<OffsetDateTime>) = apply {
                    this.previousBillingDate = previousBillingDate
                }

                /** Identifier of the product associated with this subscription */
                fun productId(productId: String) = productId(JsonField.of(productId))

                /**
                 * Sets [Builder.productId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.productId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun productId(productId: JsonField<String>) = apply { this.productId = productId }

                /** Number of units/items included in the subscription */
                fun quantity(quantity: Int) = quantity(JsonField.of(quantity))

                /**
                 * Sets [Builder.quantity] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.quantity] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun quantity(quantity: JsonField<Int>) = apply { this.quantity = quantity }

                /**
                 * Amount charged before tax for each recurring payment in the currency's smallest
                 * unit (cents for USD, yen for JPY, fils for KWD)
                 */
                fun recurringPreTaxAmount(recurringPreTaxAmount: Int) =
                    recurringPreTaxAmount(JsonField.of(recurringPreTaxAmount))

                /**
                 * Sets [Builder.recurringPreTaxAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.recurringPreTaxAmount] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun recurringPreTaxAmount(recurringPreTaxAmount: JsonField<Int>) = apply {
                    this.recurringPreTaxAmount = recurringPreTaxAmount
                }

                /** Current status of the subscription */
                fun status(status: SubscriptionStatus) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [SubscriptionStatus]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun status(status: JsonField<SubscriptionStatus>) = apply { this.status = status }

                /** Unique identifier for the subscription */
                fun subscriptionId(subscriptionId: String) =
                    subscriptionId(JsonField.of(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                /** Number of subscription period intervals */
                fun subscriptionPeriodCount(subscriptionPeriodCount: Int) =
                    subscriptionPeriodCount(JsonField.of(subscriptionPeriodCount))

                /**
                 * Sets [Builder.subscriptionPeriodCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionPeriodCount] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun subscriptionPeriodCount(subscriptionPeriodCount: JsonField<Int>) = apply {
                    this.subscriptionPeriodCount = subscriptionPeriodCount
                }

                /** Time interval for the subscription period (e.g. month, year) */
                fun subscriptionPeriodInterval(subscriptionPeriodInterval: TimeInterval) =
                    subscriptionPeriodInterval(JsonField.of(subscriptionPeriodInterval))

                /**
                 * Sets [Builder.subscriptionPeriodInterval] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionPeriodInterval] with a well-typed
                 * [TimeInterval] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun subscriptionPeriodInterval(
                    subscriptionPeriodInterval: JsonField<TimeInterval>
                ) = apply { this.subscriptionPeriodInterval = subscriptionPeriodInterval }

                /** Indicates if the recurring_pre_tax_amount is tax inclusive */
                fun taxInclusive(taxInclusive: Boolean) = taxInclusive(JsonField.of(taxInclusive))

                /**
                 * Sets [Builder.taxInclusive] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxInclusive] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun taxInclusive(taxInclusive: JsonField<Boolean>) = apply {
                    this.taxInclusive = taxInclusive
                }

                /** Number of days in the trial period (0 if no trial) */
                fun trialPeriodDays(trialPeriodDays: Int) =
                    trialPeriodDays(JsonField.of(trialPeriodDays))

                /**
                 * Sets [Builder.trialPeriodDays] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.trialPeriodDays] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun trialPeriodDays(trialPeriodDays: JsonField<Int>) = apply {
                    this.trialPeriodDays = trialPeriodDays
                }

                /** Free-text cancellation comment, if any */
                fun cancellationComment(cancellationComment: String?) =
                    cancellationComment(JsonField.ofNullable(cancellationComment))

                /**
                 * Sets [Builder.cancellationComment] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cancellationComment] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun cancellationComment(cancellationComment: JsonField<String>) = apply {
                    this.cancellationComment = cancellationComment
                }

                /** Customer-supplied churn reason, if any */
                fun cancellationFeedback(cancellationFeedback: CancellationFeedback?) =
                    cancellationFeedback(JsonField.ofNullable(cancellationFeedback))

                /**
                 * Sets [Builder.cancellationFeedback] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cancellationFeedback] with a well-typed
                 * [CancellationFeedback] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun cancellationFeedback(cancellationFeedback: JsonField<CancellationFeedback>) =
                    apply {
                        this.cancellationFeedback = cancellationFeedback
                    }

                /** Cancelled timestamp if the subscription is cancelled */
                fun cancelledAt(cancelledAt: OffsetDateTime?) =
                    cancelledAt(JsonField.ofNullable(cancelledAt))

                /**
                 * Sets [Builder.cancelledAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cancelledAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun cancelledAt(cancelledAt: JsonField<OffsetDateTime>) = apply {
                    this.cancelledAt = cancelledAt
                }

                /**
                 * The caller that cancelled the subscription or scheduled its cancel. `null` when
                 * no caller is known, for example when the system cancelled the subscription.
                 */
                fun cancelledBy(cancelledBy: SubscriptionCancelledBy?) =
                    cancelledBy(JsonField.ofNullable(cancelledBy))

                /**
                 * Sets [Builder.cancelledBy] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cancelledBy] with a well-typed
                 * [SubscriptionCancelledBy] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun cancelledBy(cancelledBy: JsonField<SubscriptionCancelledBy>) = apply {
                    this.cancelledBy = cancelledBy
                }

                /** How an invoice-led subscription collects each invoice. `null` for `normal`. */
                fun collectionMethod(collectionMethod: CollectionMethod?) =
                    collectionMethod(JsonField.ofNullable(collectionMethod))

                /**
                 * Sets [Builder.collectionMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.collectionMethod] with a well-typed
                 * [CollectionMethod] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun collectionMethod(collectionMethod: JsonField<CollectionMethod>) = apply {
                    this.collectionMethod = collectionMethod
                }

                /** Customer's responses to custom fields collected during checkout */
                fun customFieldResponses(customFieldResponses: List<CustomFieldResponse>?) =
                    customFieldResponses(JsonField.ofNullable(customFieldResponses))

                /**
                 * Sets [Builder.customFieldResponses] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customFieldResponses] with a well-typed
                 * `List<CustomFieldResponse>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun customFieldResponses(
                    customFieldResponses: JsonField<List<CustomFieldResponse>>
                ) = apply {
                    this.customFieldResponses = customFieldResponses.map { it.toMutableList() }
                }

                /**
                 * Adds a single [CustomFieldResponse] to [customFieldResponses].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addCustomFieldResponse(customFieldResponse: CustomFieldResponse) = apply {
                    customFieldResponses =
                        (customFieldResponses ?: JsonField.of(mutableListOf())).also {
                            checkKnown("customFieldResponses", it).add(customFieldResponse)
                        }
                }

                /**
                 * Business / legal name associated with the tax id (B2B). When set this is used on
                 * the invoice in place of the customer's personal name.
                 */
                fun customerBusinessName(customerBusinessName: String?) =
                    customerBusinessName(JsonField.ofNullable(customerBusinessName))

                /**
                 * Sets [Builder.customerBusinessName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerBusinessName] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun customerBusinessName(customerBusinessName: JsonField<String>) = apply {
                    this.customerBusinessName = customerBusinessName
                }

                /** DEPRECATED: Use discounts[].cycles_remaining instead. */
                fun discountCyclesRemaining(discountCyclesRemaining: Int?) =
                    discountCyclesRemaining(JsonField.ofNullable(discountCyclesRemaining))

                /**
                 * Alias for [Builder.discountCyclesRemaining].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun discountCyclesRemaining(discountCyclesRemaining: Int) =
                    discountCyclesRemaining(discountCyclesRemaining as Int?)

                /**
                 * Sets [Builder.discountCyclesRemaining] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discountCyclesRemaining] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun discountCyclesRemaining(discountCyclesRemaining: JsonField<Int>) = apply {
                    this.discountCyclesRemaining = discountCyclesRemaining
                }

                /**
                 * DEPRECATED: Use discounts instead. Returns the first discount's ID if present.
                 */
                fun discountId(discountId: String?) = discountId(JsonField.ofNullable(discountId))

                /**
                 * Sets [Builder.discountId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discountId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun discountId(discountId: JsonField<String>) = apply {
                    this.discountId = discountId
                }

                /** All stacked discounts applied, ordered by position */
                fun discounts(discounts: List<DiscountDetail>?) =
                    discounts(JsonField.ofNullable(discounts))

                /**
                 * Sets [Builder.discounts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discounts] with a well-typed
                 * `List<DiscountDetail>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun discounts(discounts: JsonField<List<DiscountDetail>>) = apply {
                    this.discounts = discounts.map { it.toMutableList() }
                }

                /**
                 * Adds a single [DiscountDetail] to [discounts].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addDiscount(discount: DiscountDetail) = apply {
                    discounts =
                        (discounts ?: JsonField.of(mutableListOf())).also {
                            checkKnown("discounts", it).add(discount)
                        }
                }

                /** Timestamp when the subscription will expire */
                fun expiresAt(expiresAt: OffsetDateTime?) =
                    expiresAt(JsonField.ofNullable(expiresAt))

                /**
                 * Sets [Builder.expiresAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply {
                    this.expiresAt = expiresAt
                }

                /**
                 * Timestamp when the subscription was paused, if it currently is (or is `OnHold`
                 * due to an unresolved pause settlement). `null` otherwise.
                 */
                fun pausedAt(pausedAt: OffsetDateTime?) = pausedAt(JsonField.ofNullable(pausedAt))

                /**
                 * Sets [Builder.pausedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pausedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun pausedAt(pausedAt: JsonField<OffsetDateTime>) = apply {
                    this.pausedAt = pausedAt
                }

                /** Saved payment method id used for recurring charges */
                fun paymentMethodId(paymentMethodId: String?) =
                    paymentMethodId(JsonField.ofNullable(paymentMethodId))

                /**
                 * Sets [Builder.paymentMethodId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethodId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentMethodId(paymentMethodId: JsonField<String>) = apply {
                    this.paymentMethodId = paymentMethodId
                }

                /** Days from the invoice date to the due date. `null` for `normal`. */
                fun paymentTermsDays(paymentTermsDays: Int?) =
                    paymentTermsDays(JsonField.ofNullable(paymentTermsDays))

                /**
                 * Alias for [Builder.paymentTermsDays].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun paymentTermsDays(paymentTermsDays: Int) =
                    paymentTermsDays(paymentTermsDays as Int?)

                /**
                 * Sets [Builder.paymentTermsDays] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentTermsDays] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentTermsDays(paymentTermsDays: JsonField<Int>) = apply {
                    this.paymentTermsDays = paymentTermsDays
                }

                /** Scheduled plan change details, if any */
                fun scheduledChange(scheduledChange: ScheduledPlanChange?) =
                    scheduledChange(JsonField.ofNullable(scheduledChange))

                /**
                 * Sets [Builder.scheduledChange] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.scheduledChange] with a well-typed
                 * [ScheduledPlanChange] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun scheduledChange(scheduledChange: JsonField<ScheduledPlanChange>) = apply {
                    this.scheduledChange = scheduledChange
                }

                /** Tax identifier provided for this subscription (if applicable) */
                fun taxId(taxId: String?) = taxId(JsonField.ofNullable(taxId))

                /**
                 * Sets [Builder.taxId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.taxId] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun taxId(taxId: JsonField<String>) = apply { this.taxId = taxId }

                /**
                 * Per-unit trial amount after discounts, snapshotted at subscription creation
                 * (price currency minor units, pre-quantity, pre-tax). Null for a free trial or no
                 * trial.
                 */
                fun trialAmount(trialAmount: Int?) = trialAmount(JsonField.ofNullable(trialAmount))

                /**
                 * Alias for [Builder.trialAmount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun trialAmount(trialAmount: Int) = trialAmount(trialAmount as Int?)

                /**
                 * Sets [Builder.trialAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.trialAmount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun trialAmount(trialAmount: JsonField<Int>) = apply {
                    this.trialAmount = trialAmount
                }

                /**
                 * When the unbilled usage reaches this amount, Dodo Payments charges the unbilled
                 * usage at once. Represented in the lowest denomination of the subscription
                 * currency. `null` when the subscription has no usage threshold.
                 */
                fun usageThresholdAmount(usageThresholdAmount: Long?) =
                    usageThresholdAmount(JsonField.ofNullable(usageThresholdAmount))

                /**
                 * Alias for [Builder.usageThresholdAmount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun usageThresholdAmount(usageThresholdAmount: Long) =
                    usageThresholdAmount(usageThresholdAmount as Long?)

                /**
                 * Sets [Builder.usageThresholdAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.usageThresholdAmount] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun usageThresholdAmount(usageThresholdAmount: JsonField<Long>) = apply {
                    this.usageThresholdAmount = usageThresholdAmount
                }

                /**
                 * The subscription status after a failed threshold payment. `null` when the
                 * subscription has no usage threshold.
                 */
                fun usageThresholdFailureAction(
                    usageThresholdFailureAction: UsageThresholdFailureAction?
                ) = usageThresholdFailureAction(JsonField.ofNullable(usageThresholdFailureAction))

                /**
                 * Sets [Builder.usageThresholdFailureAction] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.usageThresholdFailureAction] with a well-typed
                 * [UsageThresholdFailureAction] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun usageThresholdFailureAction(
                    usageThresholdFailureAction: JsonField<UsageThresholdFailureAction>
                ) = apply { this.usageThresholdFailureAction = usageThresholdFailureAction }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Subscription")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                /**
                 * Time when the grace period ends. The subscription moves to `on_hold` or to
                 * `cancelled` at this time.
                 *
                 * Read in the same query as the rest of the payload, so it always comes from the
                 * row snapshot that produced `status`. It is set whenever the subscription sits in
                 * a window at that moment. A delayed event of another type therefore carries the
                 * deadline too, next to a `past_due` status.
                 */
                fun pastDueEndsAt(pastDueEndsAt: OffsetDateTime?) =
                    pastDueEndsAt(JsonField.ofNullable(pastDueEndsAt))

                /**
                 * Sets [Builder.pastDueEndsAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pastDueEndsAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun pastDueEndsAt(pastDueEndsAt: JsonField<OffsetDateTime>) = apply {
                    this.pastDueEndsAt = pastDueEndsAt
                }

                /**
                 * Identifier of the payment that caused this event. It is set only for
                 * `subscription.renewed`. It is null for all other subscription events.
                 */
                fun paymentId(paymentId: String?) = paymentId(JsonField.ofNullable(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Subscription].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .addons()
                 * .billing()
                 * .billingMode()
                 * .brandId()
                 * .cancelAtNextBillingDate()
                 * .createdAt()
                 * .creditEntitlementCart()
                 * .currency()
                 * .customer()
                 * .hasPaymentMethod()
                 * .metadata()
                 * .meterCreditEntitlementCart()
                 * .meters()
                 * .nextBillingDate()
                 * .onDemand()
                 * .paymentFrequencyCount()
                 * .paymentFrequencyInterval()
                 * .previousBillingDate()
                 * .productId()
                 * .quantity()
                 * .recurringPreTaxAmount()
                 * .status()
                 * .subscriptionId()
                 * .subscriptionPeriodCount()
                 * .subscriptionPeriodInterval()
                 * .taxInclusive()
                 * .trialPeriodDays()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Subscription =
                    Subscription(
                        checkRequired("addons", addons).map { it.toImmutable() },
                        checkRequired("billing", billing),
                        checkRequired("billingMode", billingMode),
                        checkRequired("brandId", brandId),
                        checkRequired("cancelAtNextBillingDate", cancelAtNextBillingDate),
                        checkRequired("createdAt", createdAt),
                        checkRequired("creditEntitlementCart", creditEntitlementCart).map {
                            it.toImmutable()
                        },
                        checkRequired("currency", currency),
                        checkRequired("customer", customer),
                        checkRequired("hasPaymentMethod", hasPaymentMethod),
                        checkRequired("metadata", metadata),
                        checkRequired("meterCreditEntitlementCart", meterCreditEntitlementCart)
                            .map { it.toImmutable() },
                        checkRequired("meters", meters).map { it.toImmutable() },
                        checkRequired("nextBillingDate", nextBillingDate),
                        checkRequired("onDemand", onDemand),
                        checkRequired("paymentFrequencyCount", paymentFrequencyCount),
                        checkRequired("paymentFrequencyInterval", paymentFrequencyInterval),
                        checkRequired("previousBillingDate", previousBillingDate),
                        checkRequired("productId", productId),
                        checkRequired("quantity", quantity),
                        checkRequired("recurringPreTaxAmount", recurringPreTaxAmount),
                        checkRequired("status", status),
                        checkRequired("subscriptionId", subscriptionId),
                        checkRequired("subscriptionPeriodCount", subscriptionPeriodCount),
                        checkRequired("subscriptionPeriodInterval", subscriptionPeriodInterval),
                        checkRequired("taxInclusive", taxInclusive),
                        checkRequired("trialPeriodDays", trialPeriodDays),
                        cancellationComment,
                        cancellationFeedback,
                        cancelledAt,
                        cancelledBy,
                        collectionMethod,
                        (customFieldResponses ?: JsonMissing.of()).map { it.toImmutable() },
                        customerBusinessName,
                        discountCyclesRemaining,
                        discountId,
                        (discounts ?: JsonMissing.of()).map { it.toImmutable() },
                        expiresAt,
                        pausedAt,
                        paymentMethodId,
                        paymentTermsDays,
                        scheduledChange,
                        taxId,
                        trialAmount,
                        usageThresholdAmount,
                        usageThresholdFailureAction,
                        payloadType,
                        pastDueEndsAt,
                        paymentId,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Subscription = apply {
                if (validated) {
                    return@apply
                }

                addons().forEach { it.validate() }
                billing().validate()
                billingMode().validate()
                brandId()
                cancelAtNextBillingDate()
                createdAt()
                creditEntitlementCart().forEach { it.validate() }
                currency().validate()
                customer().validate()
                hasPaymentMethod()
                metadata().validate()
                meterCreditEntitlementCart().forEach { it.validate() }
                meters().forEach { it.validate() }
                nextBillingDate()
                onDemand()
                paymentFrequencyCount()
                paymentFrequencyInterval().validate()
                previousBillingDate()
                productId()
                quantity()
                recurringPreTaxAmount()
                status().validate()
                subscriptionId()
                subscriptionPeriodCount()
                subscriptionPeriodInterval().validate()
                taxInclusive()
                trialPeriodDays()
                cancellationComment()
                cancellationFeedback()?.validate()
                cancelledAt()
                cancelledBy()?.validate()
                collectionMethod()?.validate()
                customFieldResponses()?.forEach { it.validate() }
                customerBusinessName()
                discountCyclesRemaining()
                discountId()
                discounts()?.forEach { it.validate() }
                expiresAt()
                pausedAt()
                paymentMethodId()
                paymentTermsDays()
                scheduledChange()?.validate()
                taxId()
                trialAmount()
                usageThresholdAmount()
                usageThresholdFailureAction()?.validate()
                _payloadType().let {
                    if (it != JsonValue.from("Subscription")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                pastDueEndsAt()
                paymentId()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (addons.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (billing.asKnown()?.validity() ?: 0) +
                    (billingMode.asKnown()?.validity() ?: 0) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (cancelAtNextBillingDate.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (creditEntitlementCart.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (customer.asKnown()?.validity() ?: 0) +
                    (if (hasPaymentMethod.asKnown() == null) 0 else 1) +
                    (metadata.asKnown()?.validity() ?: 0) +
                    (meterCreditEntitlementCart.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (meters.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (nextBillingDate.asKnown() == null) 0 else 1) +
                    (if (onDemand.asKnown() == null) 0 else 1) +
                    (if (paymentFrequencyCount.asKnown() == null) 0 else 1) +
                    (paymentFrequencyInterval.asKnown()?.validity() ?: 0) +
                    (if (previousBillingDate.asKnown() == null) 0 else 1) +
                    (if (productId.asKnown() == null) 0 else 1) +
                    (if (quantity.asKnown() == null) 0 else 1) +
                    (if (recurringPreTaxAmount.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    (if (subscriptionPeriodCount.asKnown() == null) 0 else 1) +
                    (subscriptionPeriodInterval.asKnown()?.validity() ?: 0) +
                    (if (taxInclusive.asKnown() == null) 0 else 1) +
                    (if (trialPeriodDays.asKnown() == null) 0 else 1) +
                    (if (cancellationComment.asKnown() == null) 0 else 1) +
                    (cancellationFeedback.asKnown()?.validity() ?: 0) +
                    (if (cancelledAt.asKnown() == null) 0 else 1) +
                    (cancelledBy.asKnown()?.validity() ?: 0) +
                    (collectionMethod.asKnown()?.validity() ?: 0) +
                    (customFieldResponses.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (customerBusinessName.asKnown() == null) 0 else 1) +
                    (if (discountCyclesRemaining.asKnown() == null) 0 else 1) +
                    (if (discountId.asKnown() == null) 0 else 1) +
                    (discounts.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (expiresAt.asKnown() == null) 0 else 1) +
                    (if (pausedAt.asKnown() == null) 0 else 1) +
                    (if (paymentMethodId.asKnown() == null) 0 else 1) +
                    (if (paymentTermsDays.asKnown() == null) 0 else 1) +
                    (scheduledChange.asKnown()?.validity() ?: 0) +
                    (if (taxId.asKnown() == null) 0 else 1) +
                    (if (trialAmount.asKnown() == null) 0 else 1) +
                    (if (usageThresholdAmount.asKnown() == null) 0 else 1) +
                    (usageThresholdFailureAction.asKnown()?.validity() ?: 0) +
                    payloadType.let { if (it == JsonValue.from("Subscription")) 1 else 0 } +
                    (if (pastDueEndsAt.asKnown() == null) 0 else 1) +
                    (if (paymentId.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Subscription &&
                    addons == other.addons &&
                    billing == other.billing &&
                    billingMode == other.billingMode &&
                    brandId == other.brandId &&
                    cancelAtNextBillingDate == other.cancelAtNextBillingDate &&
                    createdAt == other.createdAt &&
                    creditEntitlementCart == other.creditEntitlementCart &&
                    currency == other.currency &&
                    customer == other.customer &&
                    hasPaymentMethod == other.hasPaymentMethod &&
                    metadata == other.metadata &&
                    meterCreditEntitlementCart == other.meterCreditEntitlementCart &&
                    meters == other.meters &&
                    nextBillingDate == other.nextBillingDate &&
                    onDemand == other.onDemand &&
                    paymentFrequencyCount == other.paymentFrequencyCount &&
                    paymentFrequencyInterval == other.paymentFrequencyInterval &&
                    previousBillingDate == other.previousBillingDate &&
                    productId == other.productId &&
                    quantity == other.quantity &&
                    recurringPreTaxAmount == other.recurringPreTaxAmount &&
                    status == other.status &&
                    subscriptionId == other.subscriptionId &&
                    subscriptionPeriodCount == other.subscriptionPeriodCount &&
                    subscriptionPeriodInterval == other.subscriptionPeriodInterval &&
                    taxInclusive == other.taxInclusive &&
                    trialPeriodDays == other.trialPeriodDays &&
                    cancellationComment == other.cancellationComment &&
                    cancellationFeedback == other.cancellationFeedback &&
                    cancelledAt == other.cancelledAt &&
                    cancelledBy == other.cancelledBy &&
                    collectionMethod == other.collectionMethod &&
                    customFieldResponses == other.customFieldResponses &&
                    customerBusinessName == other.customerBusinessName &&
                    discountCyclesRemaining == other.discountCyclesRemaining &&
                    discountId == other.discountId &&
                    discounts == other.discounts &&
                    expiresAt == other.expiresAt &&
                    pausedAt == other.pausedAt &&
                    paymentMethodId == other.paymentMethodId &&
                    paymentTermsDays == other.paymentTermsDays &&
                    scheduledChange == other.scheduledChange &&
                    taxId == other.taxId &&
                    trialAmount == other.trialAmount &&
                    usageThresholdAmount == other.usageThresholdAmount &&
                    usageThresholdFailureAction == other.usageThresholdFailureAction &&
                    payloadType == other.payloadType &&
                    pastDueEndsAt == other.pastDueEndsAt &&
                    paymentId == other.paymentId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    addons,
                    billing,
                    billingMode,
                    brandId,
                    cancelAtNextBillingDate,
                    createdAt,
                    creditEntitlementCart,
                    currency,
                    customer,
                    hasPaymentMethod,
                    metadata,
                    meterCreditEntitlementCart,
                    meters,
                    nextBillingDate,
                    onDemand,
                    paymentFrequencyCount,
                    paymentFrequencyInterval,
                    previousBillingDate,
                    productId,
                    quantity,
                    recurringPreTaxAmount,
                    status,
                    subscriptionId,
                    subscriptionPeriodCount,
                    subscriptionPeriodInterval,
                    taxInclusive,
                    trialPeriodDays,
                    cancellationComment,
                    cancellationFeedback,
                    cancelledAt,
                    cancelledBy,
                    collectionMethod,
                    customFieldResponses,
                    customerBusinessName,
                    discountCyclesRemaining,
                    discountId,
                    discounts,
                    expiresAt,
                    pausedAt,
                    paymentMethodId,
                    paymentTermsDays,
                    scheduledChange,
                    taxId,
                    trialAmount,
                    usageThresholdAmount,
                    usageThresholdFailureAction,
                    payloadType,
                    pastDueEndsAt,
                    paymentId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Subscription{addons=$addons, billing=$billing, billingMode=$billingMode, brandId=$brandId, cancelAtNextBillingDate=$cancelAtNextBillingDate, createdAt=$createdAt, creditEntitlementCart=$creditEntitlementCart, currency=$currency, customer=$customer, hasPaymentMethod=$hasPaymentMethod, metadata=$metadata, meterCreditEntitlementCart=$meterCreditEntitlementCart, meters=$meters, nextBillingDate=$nextBillingDate, onDemand=$onDemand, paymentFrequencyCount=$paymentFrequencyCount, paymentFrequencyInterval=$paymentFrequencyInterval, previousBillingDate=$previousBillingDate, productId=$productId, quantity=$quantity, recurringPreTaxAmount=$recurringPreTaxAmount, status=$status, subscriptionId=$subscriptionId, subscriptionPeriodCount=$subscriptionPeriodCount, subscriptionPeriodInterval=$subscriptionPeriodInterval, taxInclusive=$taxInclusive, trialPeriodDays=$trialPeriodDays, cancellationComment=$cancellationComment, cancellationFeedback=$cancellationFeedback, cancelledAt=$cancelledAt, cancelledBy=$cancelledBy, collectionMethod=$collectionMethod, customFieldResponses=$customFieldResponses, customerBusinessName=$customerBusinessName, discountCyclesRemaining=$discountCyclesRemaining, discountId=$discountId, discounts=$discounts, expiresAt=$expiresAt, pausedAt=$pausedAt, paymentMethodId=$paymentMethodId, paymentTermsDays=$paymentTermsDays, scheduledChange=$scheduledChange, taxId=$taxId, trialAmount=$trialAmount, usageThresholdAmount=$usageThresholdAmount, usageThresholdFailureAction=$usageThresholdFailureAction, payloadType=$payloadType, pastDueEndsAt=$pastDueEndsAt, paymentId=$paymentId, additionalProperties=$additionalProperties}"
        }

        class Refund
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val customer: JsonField<CustomerLimitedDetails>,
            private val isPartial: JsonField<Boolean>,
            private val isRefundedByEthoca: JsonField<Boolean>,
            private val metadata: JsonField<Metadata>,
            private val paymentId: JsonField<String>,
            private val refundId: JsonField<String>,
            private val status: JsonField<RefundStatus>,
            private val amount: JsonField<Int>,
            private val currency: JsonField<Currency>,
            private val fee: JsonField<FeeAmount>,
            private val networkReference: JsonField<String>,
            private val networkReferenceType: JsonField<RefundNetworkReferenceType>,
            private val networkReferenceUpdatedAt: JsonField<OffsetDateTime>,
            private val reason: JsonField<String>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("customer")
                @ExcludeMissing
                customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
                @JsonProperty("is_partial")
                @ExcludeMissing
                isPartial: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("is_refunded_by_ethoca")
                @ExcludeMissing
                isRefundedByEthoca: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("refund_id")
                @ExcludeMissing
                refundId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<RefundStatus> = JsonMissing.of(),
                @JsonProperty("amount") @ExcludeMissing amount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("fee") @ExcludeMissing fee: JsonField<FeeAmount> = JsonMissing.of(),
                @JsonProperty("network_reference")
                @ExcludeMissing
                networkReference: JsonField<String> = JsonMissing.of(),
                @JsonProperty("network_reference_type")
                @ExcludeMissing
                networkReferenceType: JsonField<RefundNetworkReferenceType> = JsonMissing.of(),
                @JsonProperty("network_reference_updated_at")
                @ExcludeMissing
                networkReferenceUpdatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                brandId,
                businessId,
                createdAt,
                customer,
                isPartial,
                isRefundedByEthoca,
                metadata,
                paymentId,
                refundId,
                status,
                amount,
                currency,
                fee,
                networkReference,
                networkReferenceType,
                networkReferenceUpdatedAt,
                reason,
                payloadType,
                mutableMapOf(),
            )

            fun toRefund(): Refund =
                Refund.builder()
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .customer(customer)
                    .isPartial(isPartial)
                    .isRefundedByEthoca(isRefundedByEthoca)
                    .metadata(metadata)
                    .paymentId(paymentId)
                    .refundId(refundId)
                    .status(status)
                    .amount(amount)
                    .currency(currency)
                    .fee(fee)
                    .networkReference(networkReference)
                    .networkReferenceType(networkReferenceType)
                    .networkReferenceUpdatedAt(networkReferenceUpdatedAt)
                    .reason(reason)
                    .build()

            /**
             * Brand id this refund belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * The unique identifier of the business issuing the refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * The timestamp of when the refund was created in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * Details about the customer for this refund (from the associated payment)
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

            /**
             * If true the refund is a partial refund
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isPartial(): Boolean = isPartial.getRequired("is_partial")

            /**
             * True when Dodo Payments made this refund automatically because of an Ethoca alert on
             * the payment. An Ethoca alert refund is always a full refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isRefundedByEthoca(): Boolean =
                isRefundedByEthoca.getRequired("is_refunded_by_ethoca")

            /**
             * Additional metadata stored with the refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun metadata(): Metadata = metadata.getRequired("metadata")

            /**
             * The unique identifier of the payment associated with the refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentId(): String = paymentId.getRequired("payment_id")

            /**
             * The unique identifier of the refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun refundId(): String = refundId.getRequired("refund_id")

            /**
             * The current status of the refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): RefundStatus = status.getRequired("status")

            /**
             * The refunded amount.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun amount(): Int? = amount.getNullable("amount")

            /**
             * The currency of the refund, represented as an ISO 4217 currency code.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun currency(): Currency? = currency.getNullable("currency")

            /**
             * Dodo's fee for this refund, net of reversals. It changes when the refund fails. Null
             * when no fee applies.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fee(): FeeAmount? = fee.getNullable("fee")

            /**
             * The reference number that the card network or the bank gives to the refund. The
             * customer can give this number to their bank to trace the refund. It is null until the
             * reference is available.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun networkReference(): String? = networkReference.getNullable("network_reference")

            /**
             * The kind of `network_reference`: ARN, STAN or RRN.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun networkReferenceType(): RefundNetworkReferenceType? =
                networkReferenceType.getNullable("network_reference_type")

            /**
             * The time in UTC when `network_reference` became available. It is null when the
             * reference is not available, or when it became available before this field existed.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun networkReferenceUpdatedAt(): OffsetDateTime? =
                networkReferenceUpdatedAt.getNullable("network_reference_updated_at")

            /**
             * The reason provided for the refund, if any. Optional.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun reason(): String? = reason.getNullable("reason")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Refund")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [customer].
             *
             * Unlike [customer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer")
            @ExcludeMissing
            fun _customer(): JsonField<CustomerLimitedDetails> = customer

            /**
             * Returns the raw JSON value of [isPartial].
             *
             * Unlike [isPartial], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("is_partial")
            @ExcludeMissing
            fun _isPartial(): JsonField<Boolean> = isPartial

            /**
             * Returns the raw JSON value of [isRefundedByEthoca].
             *
             * Unlike [isRefundedByEthoca], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("is_refunded_by_ethoca")
            @ExcludeMissing
            fun _isRefundedByEthoca(): JsonField<Boolean> = isRefundedByEthoca

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [refundId].
             *
             * Unlike [refundId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("refund_id") @ExcludeMissing fun _refundId(): JsonField<String> = refundId

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<RefundStatus> = status

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Int> = amount

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [fee].
             *
             * Unlike [fee], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fee") @ExcludeMissing fun _fee(): JsonField<FeeAmount> = fee

            /**
             * Returns the raw JSON value of [networkReference].
             *
             * Unlike [networkReference], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("network_reference")
            @ExcludeMissing
            fun _networkReference(): JsonField<String> = networkReference

            /**
             * Returns the raw JSON value of [networkReferenceType].
             *
             * Unlike [networkReferenceType], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("network_reference_type")
            @ExcludeMissing
            fun _networkReferenceType(): JsonField<RefundNetworkReferenceType> =
                networkReferenceType

            /**
             * Returns the raw JSON value of [networkReferenceUpdatedAt].
             *
             * Unlike [networkReferenceUpdatedAt], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("network_reference_updated_at")
            @ExcludeMissing
            fun _networkReferenceUpdatedAt(): JsonField<OffsetDateTime> = networkReferenceUpdatedAt

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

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
                 * Returns a mutable builder for constructing an instance of [Refund].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customer()
                 * .isPartial()
                 * .isRefundedByEthoca()
                 * .metadata()
                 * .paymentId()
                 * .refundId()
                 * .status()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Refund]. */
            class Builder internal constructor() {

                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var customer: JsonField<CustomerLimitedDetails>? = null
                private var isPartial: JsonField<Boolean>? = null
                private var isRefundedByEthoca: JsonField<Boolean>? = null
                private var metadata: JsonField<Metadata>? = null
                private var paymentId: JsonField<String>? = null
                private var refundId: JsonField<String>? = null
                private var status: JsonField<RefundStatus>? = null
                private var amount: JsonField<Int> = JsonMissing.of()
                private var currency: JsonField<Currency> = JsonMissing.of()
                private var fee: JsonField<FeeAmount> = JsonMissing.of()
                private var networkReference: JsonField<String> = JsonMissing.of()
                private var networkReferenceType: JsonField<RefundNetworkReferenceType> =
                    JsonMissing.of()
                private var networkReferenceUpdatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var reason: JsonField<String> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("Refund")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(refund: Refund) = apply {
                    brandId = refund.brandId
                    businessId = refund.businessId
                    createdAt = refund.createdAt
                    customer = refund.customer
                    isPartial = refund.isPartial
                    isRefundedByEthoca = refund.isRefundedByEthoca
                    metadata = refund.metadata
                    paymentId = refund.paymentId
                    refundId = refund.refundId
                    status = refund.status
                    amount = refund.amount
                    currency = refund.currency
                    fee = refund.fee
                    networkReference = refund.networkReference
                    networkReferenceType = refund.networkReferenceType
                    networkReferenceUpdatedAt = refund.networkReferenceUpdatedAt
                    reason = refund.reason
                    payloadType = refund.payloadType
                    additionalProperties = refund.additionalProperties.toMutableMap()
                }

                /** Brand id this refund belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** The unique identifier of the business issuing the refund. */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** The timestamp of when the refund was created in UTC. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** Details about the customer for this refund (from the associated payment) */
                fun customer(customer: CustomerLimitedDetails) = customer(JsonField.of(customer))

                /**
                 * Sets [Builder.customer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customer] with a well-typed
                 * [CustomerLimitedDetails] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun customer(customer: JsonField<CustomerLimitedDetails>) = apply {
                    this.customer = customer
                }

                /** If true the refund is a partial refund */
                fun isPartial(isPartial: Boolean) = isPartial(JsonField.of(isPartial))

                /**
                 * Sets [Builder.isPartial] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isPartial] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isPartial(isPartial: JsonField<Boolean>) = apply { this.isPartial = isPartial }

                /**
                 * True when Dodo Payments made this refund automatically because of an Ethoca alert
                 * on the payment. An Ethoca alert refund is always a full refund.
                 */
                fun isRefundedByEthoca(isRefundedByEthoca: Boolean) =
                    isRefundedByEthoca(JsonField.of(isRefundedByEthoca))

                /**
                 * Sets [Builder.isRefundedByEthoca] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isRefundedByEthoca] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun isRefundedByEthoca(isRefundedByEthoca: JsonField<Boolean>) = apply {
                    this.isRefundedByEthoca = isRefundedByEthoca
                }

                /** Additional metadata stored with the refund. */
                fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /** The unique identifier of the payment associated with the refund. */
                fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                /** The unique identifier of the refund. */
                fun refundId(refundId: String) = refundId(JsonField.of(refundId))

                /**
                 * Sets [Builder.refundId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.refundId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun refundId(refundId: JsonField<String>) = apply { this.refundId = refundId }

                /** The current status of the refund. */
                fun status(status: RefundStatus) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [RefundStatus] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<RefundStatus>) = apply { this.status = status }

                /** The refunded amount. */
                fun amount(amount: Int?) = amount(JsonField.ofNullable(amount))

                /**
                 * Alias for [Builder.amount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun amount(amount: Int) = amount(amount as Int?)

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun amount(amount: JsonField<Int>) = apply { this.amount = amount }

                /** The currency of the refund, represented as an ISO 4217 currency code. */
                fun currency(currency: Currency?) = currency(JsonField.ofNullable(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                /**
                 * Dodo's fee for this refund, net of reversals. It changes when the refund fails.
                 * Null when no fee applies.
                 */
                fun fee(fee: FeeAmount?) = fee(JsonField.ofNullable(fee))

                /**
                 * Sets [Builder.fee] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fee] with a well-typed [FeeAmount] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fee(fee: JsonField<FeeAmount>) = apply { this.fee = fee }

                /**
                 * The reference number that the card network or the bank gives to the refund. The
                 * customer can give this number to their bank to trace the refund. It is null until
                 * the reference is available.
                 */
                fun networkReference(networkReference: String?) =
                    networkReference(JsonField.ofNullable(networkReference))

                /**
                 * Sets [Builder.networkReference] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.networkReference] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun networkReference(networkReference: JsonField<String>) = apply {
                    this.networkReference = networkReference
                }

                /** The kind of `network_reference`: ARN, STAN or RRN. */
                fun networkReferenceType(networkReferenceType: RefundNetworkReferenceType?) =
                    networkReferenceType(JsonField.ofNullable(networkReferenceType))

                /**
                 * Sets [Builder.networkReferenceType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.networkReferenceType] with a well-typed
                 * [RefundNetworkReferenceType] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun networkReferenceType(
                    networkReferenceType: JsonField<RefundNetworkReferenceType>
                ) = apply { this.networkReferenceType = networkReferenceType }

                /**
                 * The time in UTC when `network_reference` became available. It is null when the
                 * reference is not available, or when it became available before this field
                 * existed.
                 */
                fun networkReferenceUpdatedAt(networkReferenceUpdatedAt: OffsetDateTime?) =
                    networkReferenceUpdatedAt(JsonField.ofNullable(networkReferenceUpdatedAt))

                /**
                 * Sets [Builder.networkReferenceUpdatedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.networkReferenceUpdatedAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun networkReferenceUpdatedAt(
                    networkReferenceUpdatedAt: JsonField<OffsetDateTime>
                ) = apply { this.networkReferenceUpdatedAt = networkReferenceUpdatedAt }

                /** The reason provided for the refund, if any. Optional. */
                fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

                /**
                 * Sets [Builder.reason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reason] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Refund")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Refund].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customer()
                 * .isPartial()
                 * .isRefundedByEthoca()
                 * .metadata()
                 * .paymentId()
                 * .refundId()
                 * .status()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Refund =
                    Refund(
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("customer", customer),
                        checkRequired("isPartial", isPartial),
                        checkRequired("isRefundedByEthoca", isRefundedByEthoca),
                        checkRequired("metadata", metadata),
                        checkRequired("paymentId", paymentId),
                        checkRequired("refundId", refundId),
                        checkRequired("status", status),
                        amount,
                        currency,
                        fee,
                        networkReference,
                        networkReferenceType,
                        networkReferenceUpdatedAt,
                        reason,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Refund = apply {
                if (validated) {
                    return@apply
                }

                brandId()
                businessId()
                createdAt()
                customer().validate()
                isPartial()
                isRefundedByEthoca()
                metadata().validate()
                paymentId()
                refundId()
                status().validate()
                amount()
                currency()?.validate()
                fee()?.validate()
                networkReference()
                networkReferenceType()?.validate()
                networkReferenceUpdatedAt()
                reason()
                _payloadType().let {
                    if (it != JsonValue.from("Refund")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (customer.asKnown()?.validity() ?: 0) +
                    (if (isPartial.asKnown() == null) 0 else 1) +
                    (if (isRefundedByEthoca.asKnown() == null) 0 else 1) +
                    (metadata.asKnown()?.validity() ?: 0) +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (if (refundId.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (amount.asKnown() == null) 0 else 1) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (fee.asKnown()?.validity() ?: 0) +
                    (if (networkReference.asKnown() == null) 0 else 1) +
                    (networkReferenceType.asKnown()?.validity() ?: 0) +
                    (if (networkReferenceUpdatedAt.asKnown() == null) 0 else 1) +
                    (if (reason.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("Refund")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Refund &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    customer == other.customer &&
                    isPartial == other.isPartial &&
                    isRefundedByEthoca == other.isRefundedByEthoca &&
                    metadata == other.metadata &&
                    paymentId == other.paymentId &&
                    refundId == other.refundId &&
                    status == other.status &&
                    amount == other.amount &&
                    currency == other.currency &&
                    fee == other.fee &&
                    networkReference == other.networkReference &&
                    networkReferenceType == other.networkReferenceType &&
                    networkReferenceUpdatedAt == other.networkReferenceUpdatedAt &&
                    reason == other.reason &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    brandId,
                    businessId,
                    createdAt,
                    customer,
                    isPartial,
                    isRefundedByEthoca,
                    metadata,
                    paymentId,
                    refundId,
                    status,
                    amount,
                    currency,
                    fee,
                    networkReference,
                    networkReferenceType,
                    networkReferenceUpdatedAt,
                    reason,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Refund{brandId=$brandId, businessId=$businessId, createdAt=$createdAt, customer=$customer, isPartial=$isPartial, isRefundedByEthoca=$isRefundedByEthoca, metadata=$metadata, paymentId=$paymentId, refundId=$refundId, status=$status, amount=$amount, currency=$currency, fee=$fee, networkReference=$networkReference, networkReferenceType=$networkReferenceType, networkReferenceUpdatedAt=$networkReferenceUpdatedAt, reason=$reason, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        class Dispute
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val acceptedPolicies: JsonField<List<AcceptedPolicy>>,
            private val amount: JsonField<String>,
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val currency: JsonField<String>,
            private val customer: JsonField<CustomerLimitedDetails>,
            private val disputeId: JsonField<String>,
            private val disputeStage: JsonField<DisputeStage>,
            private val disputeStatus: JsonField<DisputeStatus>,
            private val paymentId: JsonField<String>,
            private val paymentProvider: JsonField<GetDispute.PaymentProvider>,
            private val respondBy: JsonField<OffsetDateTime>,
            private val fee: JsonField<FeeAmount>,
            private val isResolvedByRdr: JsonField<Boolean>,
            private val reason: JsonField<String>,
            private val remarks: JsonField<String>,
            private val termsAcceptedAt: JsonField<OffsetDateTime>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("accepted_policies")
                @ExcludeMissing
                acceptedPolicies: JsonField<List<AcceptedPolicy>> = JsonMissing.of(),
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customer")
                @ExcludeMissing
                customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
                @JsonProperty("dispute_id")
                @ExcludeMissing
                disputeId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("dispute_stage")
                @ExcludeMissing
                disputeStage: JsonField<DisputeStage> = JsonMissing.of(),
                @JsonProperty("dispute_status")
                @ExcludeMissing
                disputeStatus: JsonField<DisputeStatus> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_provider")
                @ExcludeMissing
                paymentProvider: JsonField<GetDispute.PaymentProvider> = JsonMissing.of(),
                @JsonProperty("respond_by")
                @ExcludeMissing
                respondBy: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("fee") @ExcludeMissing fee: JsonField<FeeAmount> = JsonMissing.of(),
                @JsonProperty("is_resolved_by_rdr")
                @ExcludeMissing
                isResolvedByRdr: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("remarks")
                @ExcludeMissing
                remarks: JsonField<String> = JsonMissing.of(),
                @JsonProperty("terms_accepted_at")
                @ExcludeMissing
                termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                acceptedPolicies,
                amount,
                brandId,
                businessId,
                createdAt,
                currency,
                customer,
                disputeId,
                disputeStage,
                disputeStatus,
                paymentId,
                paymentProvider,
                respondBy,
                fee,
                isResolvedByRdr,
                reason,
                remarks,
                termsAcceptedAt,
                payloadType,
                mutableMapOf(),
            )

            fun toGetDispute(): GetDispute =
                GetDispute.builder()
                    .acceptedPolicies(acceptedPolicies)
                    .amount(amount)
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .currency(currency)
                    .customer(customer)
                    .disputeId(disputeId)
                    .disputeStage(disputeStage)
                    .disputeStatus(disputeStatus)
                    .paymentId(paymentId)
                    .paymentProvider(paymentProvider)
                    .respondBy(respondBy)
                    .fee(fee)
                    .isResolvedByRdr(isResolvedByRdr)
                    .reason(reason)
                    .remarks(remarks)
                    .termsAcceptedAt(termsAcceptedAt)
                    .build()

            /**
             * The policy links that the customer accepted, one item for each brand.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun acceptedPolicies(): List<AcceptedPolicy> =
                acceptedPolicies.getRequired("accepted_policies")

            /**
             * The amount involved in the dispute, represented as a string to accommodate precision.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): String = amount.getRequired("amount")

            /**
             * Brand id this dispute belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * The unique identifier of the business involved in the dispute.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * The timestamp of when the dispute was created, in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * The currency of the disputed amount, represented as an ISO 4217 currency code.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): String = currency.getRequired("currency")

            /**
             * The customer who filed the dispute
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

            /**
             * The unique identifier of the dispute.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun disputeId(): String = disputeId.getRequired("dispute_id")

            /**
             * The current stage of the dispute process.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun disputeStage(): DisputeStage = disputeStage.getRequired("dispute_stage")

            /**
             * The current status of the dispute.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun disputeStatus(): DisputeStatus = disputeStatus.getRequired("dispute_status")

            /**
             * The unique identifier of the payment associated with the dispute.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentId(): String = paymentId.getRequired("payment_id")

            /**
             * Which processor handled the underlying payment. `stripe` / `adyen` for BYOP routes
             * (the merchant's own payment connector); `dodo` for everything Dodo processed itself.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentProvider(): GetDispute.PaymentProvider =
                paymentProvider.getRequired("payment_provider")

            /**
             * The time by which the merchant must respond to the dispute, in UTC. An open dispute
             * that has no response by this time is accepted.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun respondBy(): OffsetDateTime = respondBy.getRequired("respond_by")

            /**
             * Dodo's fee for this dispute, net of reversals. It changes when the dispute is
             * resolved through Visa RDR. Null when no fee applies.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fee(): FeeAmount? = fee.getNullable("fee")

            /**
             * Whether the dispute was resolved by Rapid Dispute Resolution
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isResolvedByRdr(): Boolean? = isResolvedByRdr.getNullable("is_resolved_by_rdr")

            /**
             * Reason for the dispute
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun reason(): String? = reason.getNullable("reason")

            /**
             * Remarks
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun remarks(): String? = remarks.getNullable("remarks")

            /**
             * The time when the customer accepted the policy links of the merchant at checkout. For
             * a payment of a subscription, this is the acceptance of the first payment. Null when
             * the customer accepted no policy links.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun termsAcceptedAt(): OffsetDateTime? =
                termsAcceptedAt.getNullable("terms_accepted_at")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Dispute")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [acceptedPolicies].
             *
             * Unlike [acceptedPolicies], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("accepted_policies")
            @ExcludeMissing
            fun _acceptedPolicies(): JsonField<List<AcceptedPolicy>> = acceptedPolicies

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [customer].
             *
             * Unlike [customer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer")
            @ExcludeMissing
            fun _customer(): JsonField<CustomerLimitedDetails> = customer

            /**
             * Returns the raw JSON value of [disputeId].
             *
             * Unlike [disputeId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("dispute_id")
            @ExcludeMissing
            fun _disputeId(): JsonField<String> = disputeId

            /**
             * Returns the raw JSON value of [disputeStage].
             *
             * Unlike [disputeStage], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("dispute_stage")
            @ExcludeMissing
            fun _disputeStage(): JsonField<DisputeStage> = disputeStage

            /**
             * Returns the raw JSON value of [disputeStatus].
             *
             * Unlike [disputeStatus], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("dispute_status")
            @ExcludeMissing
            fun _disputeStatus(): JsonField<DisputeStatus> = disputeStatus

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [paymentProvider].
             *
             * Unlike [paymentProvider], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_provider")
            @ExcludeMissing
            fun _paymentProvider(): JsonField<GetDispute.PaymentProvider> = paymentProvider

            /**
             * Returns the raw JSON value of [respondBy].
             *
             * Unlike [respondBy], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("respond_by")
            @ExcludeMissing
            fun _respondBy(): JsonField<OffsetDateTime> = respondBy

            /**
             * Returns the raw JSON value of [fee].
             *
             * Unlike [fee], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fee") @ExcludeMissing fun _fee(): JsonField<FeeAmount> = fee

            /**
             * Returns the raw JSON value of [isResolvedByRdr].
             *
             * Unlike [isResolvedByRdr], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("is_resolved_by_rdr")
            @ExcludeMissing
            fun _isResolvedByRdr(): JsonField<Boolean> = isResolvedByRdr

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

            /**
             * Returns the raw JSON value of [remarks].
             *
             * Unlike [remarks], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("remarks") @ExcludeMissing fun _remarks(): JsonField<String> = remarks

            /**
             * Returns the raw JSON value of [termsAcceptedAt].
             *
             * Unlike [termsAcceptedAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("terms_accepted_at")
            @ExcludeMissing
            fun _termsAcceptedAt(): JsonField<OffsetDateTime> = termsAcceptedAt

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
                 * Returns a mutable builder for constructing an instance of [Dispute].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .acceptedPolicies()
                 * .amount()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .currency()
                 * .customer()
                 * .disputeId()
                 * .disputeStage()
                 * .disputeStatus()
                 * .paymentId()
                 * .paymentProvider()
                 * .respondBy()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Dispute]. */
            class Builder internal constructor() {

                private var acceptedPolicies: JsonField<MutableList<AcceptedPolicy>>? = null
                private var amount: JsonField<String>? = null
                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var currency: JsonField<String>? = null
                private var customer: JsonField<CustomerLimitedDetails>? = null
                private var disputeId: JsonField<String>? = null
                private var disputeStage: JsonField<DisputeStage>? = null
                private var disputeStatus: JsonField<DisputeStatus>? = null
                private var paymentId: JsonField<String>? = null
                private var paymentProvider: JsonField<GetDispute.PaymentProvider>? = null
                private var respondBy: JsonField<OffsetDateTime>? = null
                private var fee: JsonField<FeeAmount> = JsonMissing.of()
                private var isResolvedByRdr: JsonField<Boolean> = JsonMissing.of()
                private var reason: JsonField<String> = JsonMissing.of()
                private var remarks: JsonField<String> = JsonMissing.of()
                private var termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("Dispute")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(dispute: Dispute) = apply {
                    acceptedPolicies = dispute.acceptedPolicies.map { it.toMutableList() }
                    amount = dispute.amount
                    brandId = dispute.brandId
                    businessId = dispute.businessId
                    createdAt = dispute.createdAt
                    currency = dispute.currency
                    customer = dispute.customer
                    disputeId = dispute.disputeId
                    disputeStage = dispute.disputeStage
                    disputeStatus = dispute.disputeStatus
                    paymentId = dispute.paymentId
                    paymentProvider = dispute.paymentProvider
                    respondBy = dispute.respondBy
                    fee = dispute.fee
                    isResolvedByRdr = dispute.isResolvedByRdr
                    reason = dispute.reason
                    remarks = dispute.remarks
                    termsAcceptedAt = dispute.termsAcceptedAt
                    payloadType = dispute.payloadType
                    additionalProperties = dispute.additionalProperties.toMutableMap()
                }

                /** The policy links that the customer accepted, one item for each brand. */
                fun acceptedPolicies(acceptedPolicies: List<AcceptedPolicy>) =
                    acceptedPolicies(JsonField.of(acceptedPolicies))

                /**
                 * Sets [Builder.acceptedPolicies] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.acceptedPolicies] with a well-typed
                 * `List<AcceptedPolicy>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun acceptedPolicies(acceptedPolicies: JsonField<List<AcceptedPolicy>>) = apply {
                    this.acceptedPolicies = acceptedPolicies.map { it.toMutableList() }
                }

                /**
                 * Adds a single [AcceptedPolicy] to [acceptedPolicies].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAcceptedPolicy(acceptedPolicy: AcceptedPolicy) = apply {
                    acceptedPolicies =
                        (acceptedPolicies ?: JsonField.of(mutableListOf())).also {
                            checkKnown("acceptedPolicies", it).add(acceptedPolicy)
                        }
                }

                /**
                 * The amount involved in the dispute, represented as a string to accommodate
                 * precision.
                 */
                fun amount(amount: String) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                /** Brand id this dispute belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** The unique identifier of the business involved in the dispute. */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** The timestamp of when the dispute was created, in UTC. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /**
                 * The currency of the disputed amount, represented as an ISO 4217 currency code.
                 */
                fun currency(currency: String) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /** The customer who filed the dispute */
                fun customer(customer: CustomerLimitedDetails) = customer(JsonField.of(customer))

                /**
                 * Sets [Builder.customer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customer] with a well-typed
                 * [CustomerLimitedDetails] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun customer(customer: JsonField<CustomerLimitedDetails>) = apply {
                    this.customer = customer
                }

                /** The unique identifier of the dispute. */
                fun disputeId(disputeId: String) = disputeId(JsonField.of(disputeId))

                /**
                 * Sets [Builder.disputeId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.disputeId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun disputeId(disputeId: JsonField<String>) = apply { this.disputeId = disputeId }

                /** The current stage of the dispute process. */
                fun disputeStage(disputeStage: DisputeStage) =
                    disputeStage(JsonField.of(disputeStage))

                /**
                 * Sets [Builder.disputeStage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.disputeStage] with a well-typed [DisputeStage]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun disputeStage(disputeStage: JsonField<DisputeStage>) = apply {
                    this.disputeStage = disputeStage
                }

                /** The current status of the dispute. */
                fun disputeStatus(disputeStatus: DisputeStatus) =
                    disputeStatus(JsonField.of(disputeStatus))

                /**
                 * Sets [Builder.disputeStatus] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.disputeStatus] with a well-typed [DisputeStatus]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun disputeStatus(disputeStatus: JsonField<DisputeStatus>) = apply {
                    this.disputeStatus = disputeStatus
                }

                /** The unique identifier of the payment associated with the dispute. */
                fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                /**
                 * Which processor handled the underlying payment. `stripe` / `adyen` for BYOP
                 * routes (the merchant's own payment connector); `dodo` for everything Dodo
                 * processed itself.
                 */
                fun paymentProvider(paymentProvider: GetDispute.PaymentProvider) =
                    paymentProvider(JsonField.of(paymentProvider))

                /**
                 * Sets [Builder.paymentProvider] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentProvider] with a well-typed
                 * [GetDispute.PaymentProvider] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun paymentProvider(paymentProvider: JsonField<GetDispute.PaymentProvider>) =
                    apply {
                        this.paymentProvider = paymentProvider
                    }

                /**
                 * The time by which the merchant must respond to the dispute, in UTC. An open
                 * dispute that has no response by this time is accepted.
                 */
                fun respondBy(respondBy: OffsetDateTime) = respondBy(JsonField.of(respondBy))

                /**
                 * Sets [Builder.respondBy] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.respondBy] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun respondBy(respondBy: JsonField<OffsetDateTime>) = apply {
                    this.respondBy = respondBy
                }

                /**
                 * Dodo's fee for this dispute, net of reversals. It changes when the dispute is
                 * resolved through Visa RDR. Null when no fee applies.
                 */
                fun fee(fee: FeeAmount?) = fee(JsonField.ofNullable(fee))

                /**
                 * Sets [Builder.fee] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fee] with a well-typed [FeeAmount] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fee(fee: JsonField<FeeAmount>) = apply { this.fee = fee }

                /** Whether the dispute was resolved by Rapid Dispute Resolution */
                fun isResolvedByRdr(isResolvedByRdr: Boolean?) =
                    isResolvedByRdr(JsonField.ofNullable(isResolvedByRdr))

                /**
                 * Alias for [Builder.isResolvedByRdr].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun isResolvedByRdr(isResolvedByRdr: Boolean) =
                    isResolvedByRdr(isResolvedByRdr as Boolean?)

                /**
                 * Sets [Builder.isResolvedByRdr] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isResolvedByRdr] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun isResolvedByRdr(isResolvedByRdr: JsonField<Boolean>) = apply {
                    this.isResolvedByRdr = isResolvedByRdr
                }

                /** Reason for the dispute */
                fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

                /**
                 * Sets [Builder.reason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reason] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun reason(reason: JsonField<String>) = apply { this.reason = reason }

                /** Remarks */
                fun remarks(remarks: String?) = remarks(JsonField.ofNullable(remarks))

                /**
                 * Sets [Builder.remarks] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.remarks] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun remarks(remarks: JsonField<String>) = apply { this.remarks = remarks }

                /**
                 * The time when the customer accepted the policy links of the merchant at checkout.
                 * For a payment of a subscription, this is the acceptance of the first payment.
                 * Null when the customer accepted no policy links.
                 */
                fun termsAcceptedAt(termsAcceptedAt: OffsetDateTime?) =
                    termsAcceptedAt(JsonField.ofNullable(termsAcceptedAt))

                /**
                 * Sets [Builder.termsAcceptedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.termsAcceptedAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun termsAcceptedAt(termsAcceptedAt: JsonField<OffsetDateTime>) = apply {
                    this.termsAcceptedAt = termsAcceptedAt
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Dispute")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Dispute].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .acceptedPolicies()
                 * .amount()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .currency()
                 * .customer()
                 * .disputeId()
                 * .disputeStage()
                 * .disputeStatus()
                 * .paymentId()
                 * .paymentProvider()
                 * .respondBy()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Dispute =
                    Dispute(
                        checkRequired("acceptedPolicies", acceptedPolicies).map {
                            it.toImmutable()
                        },
                        checkRequired("amount", amount),
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("currency", currency),
                        checkRequired("customer", customer),
                        checkRequired("disputeId", disputeId),
                        checkRequired("disputeStage", disputeStage),
                        checkRequired("disputeStatus", disputeStatus),
                        checkRequired("paymentId", paymentId),
                        checkRequired("paymentProvider", paymentProvider),
                        checkRequired("respondBy", respondBy),
                        fee,
                        isResolvedByRdr,
                        reason,
                        remarks,
                        termsAcceptedAt,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Dispute = apply {
                if (validated) {
                    return@apply
                }

                acceptedPolicies().forEach { it.validate() }
                amount()
                brandId()
                businessId()
                createdAt()
                currency()
                customer().validate()
                disputeId()
                disputeStage().validate()
                disputeStatus().validate()
                paymentId()
                paymentProvider().validate()
                respondBy()
                fee()?.validate()
                isResolvedByRdr()
                reason()
                remarks()
                termsAcceptedAt()
                _payloadType().let {
                    if (it != JsonValue.from("Dispute")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (acceptedPolicies.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (amount.asKnown() == null) 0 else 1) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (currency.asKnown() == null) 0 else 1) +
                    (customer.asKnown()?.validity() ?: 0) +
                    (if (disputeId.asKnown() == null) 0 else 1) +
                    (disputeStage.asKnown()?.validity() ?: 0) +
                    (disputeStatus.asKnown()?.validity() ?: 0) +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (paymentProvider.asKnown()?.validity() ?: 0) +
                    (if (respondBy.asKnown() == null) 0 else 1) +
                    (fee.asKnown()?.validity() ?: 0) +
                    (if (isResolvedByRdr.asKnown() == null) 0 else 1) +
                    (if (reason.asKnown() == null) 0 else 1) +
                    (if (remarks.asKnown() == null) 0 else 1) +
                    (if (termsAcceptedAt.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("Dispute")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Dispute &&
                    acceptedPolicies == other.acceptedPolicies &&
                    amount == other.amount &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    currency == other.currency &&
                    customer == other.customer &&
                    disputeId == other.disputeId &&
                    disputeStage == other.disputeStage &&
                    disputeStatus == other.disputeStatus &&
                    paymentId == other.paymentId &&
                    paymentProvider == other.paymentProvider &&
                    respondBy == other.respondBy &&
                    fee == other.fee &&
                    isResolvedByRdr == other.isResolvedByRdr &&
                    reason == other.reason &&
                    remarks == other.remarks &&
                    termsAcceptedAt == other.termsAcceptedAt &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    acceptedPolicies,
                    amount,
                    brandId,
                    businessId,
                    createdAt,
                    currency,
                    customer,
                    disputeId,
                    disputeStage,
                    disputeStatus,
                    paymentId,
                    paymentProvider,
                    respondBy,
                    fee,
                    isResolvedByRdr,
                    reason,
                    remarks,
                    termsAcceptedAt,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Dispute{acceptedPolicies=$acceptedPolicies, amount=$amount, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, currency=$currency, customer=$customer, disputeId=$disputeId, disputeStage=$disputeStage, disputeStatus=$disputeStatus, paymentId=$paymentId, paymentProvider=$paymentProvider, respondBy=$respondBy, fee=$fee, isResolvedByRdr=$isResolvedByRdr, reason=$reason, remarks=$remarks, termsAcceptedAt=$termsAcceptedAt, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        class LicenseKey
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val customerId: JsonField<String>,
            private val instancesCount: JsonField<Int>,
            private val key: JsonField<String>,
            private val productId: JsonField<String>,
            private val source:
                JsonField<com.dodopayments.api.models.licensekeys.LicenseKey.Source>,
            private val status: JsonField<LicenseKeyStatus>,
            private val activationsLimit: JsonField<Int>,
            private val expiresAt: JsonField<OffsetDateTime>,
            private val externalLicenseId: JsonField<String>,
            private val paymentId: JsonField<String>,
            private val subscriptionId: JsonField<String>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("instances_count")
                @ExcludeMissing
                instancesCount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
                @JsonProperty("product_id")
                @ExcludeMissing
                productId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("source")
                @ExcludeMissing
                source: JsonField<com.dodopayments.api.models.licensekeys.LicenseKey.Source> =
                    JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<LicenseKeyStatus> = JsonMissing.of(),
                @JsonProperty("activations_limit")
                @ExcludeMissing
                activationsLimit: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("expires_at")
                @ExcludeMissing
                expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("external_license_id")
                @ExcludeMissing
                externalLicenseId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                id,
                brandId,
                businessId,
                createdAt,
                customerId,
                instancesCount,
                key,
                productId,
                source,
                status,
                activationsLimit,
                expiresAt,
                externalLicenseId,
                paymentId,
                subscriptionId,
                payloadType,
                mutableMapOf(),
            )

            fun toLicenseKey(): LicenseKey =
                LicenseKey.builder()
                    .id(id)
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .customerId(customerId)
                    .instancesCount(instancesCount)
                    .key(key)
                    .productId(productId)
                    .source(source)
                    .status(status)
                    .activationsLimit(activationsLimit)
                    .expiresAt(expiresAt)
                    .externalLicenseId(externalLicenseId)
                    .paymentId(paymentId)
                    .subscriptionId(subscriptionId)
                    .build()

            /**
             * The unique identifier of the license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * Brand id this license key belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * The unique identifier of the business associated with the license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * The timestamp indicating when the license key was created, in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * The unique identifier of the customer associated with the license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * The current number of instances activated for this license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun instancesCount(): Int = instancesCount.getRequired("instances_count")

            /**
             * The license key string.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun key(): String = key.getRequired("key")

            /**
             * The unique identifier of the product associated with the license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun productId(): String = productId.getRequired("product_id")

            /**
             * The source of the license key - 'auto' for keys generated by payment/subscription
             * flows, 'import' for merchant-imported keys.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun source(): com.dodopayments.api.models.licensekeys.LicenseKey.Source =
                source.getRequired("source")

            /**
             * The current status of the license key (e.g., active, inactive, expired).
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): LicenseKeyStatus = status.getRequired("status")

            /**
             * The maximum number of activations allowed for this license key.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun activationsLimit(): Int? = activationsLimit.getNullable("activations_limit")

            /**
             * The timestamp indicating when the license key expires, in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun expiresAt(): OffsetDateTime? = expiresAt.getNullable("expires_at")

            /**
             * The ID of the license key on the platform that you used before Dodo, if you gave one.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun externalLicenseId(): String? = externalLicenseId.getNullable("external_license_id")

            /**
             * The unique identifier of the payment associated with the license key, if any.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentId(): String? = paymentId.getNullable("payment_id")

            /**
             * The unique identifier of the subscription associated with the license key, if any.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun subscriptionId(): String? = subscriptionId.getNullable("subscription_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("LicenseKey")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [instancesCount].
             *
             * Unlike [instancesCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("instances_count")
            @ExcludeMissing
            fun _instancesCount(): JsonField<Int> = instancesCount

            /**
             * Returns the raw JSON value of [key].
             *
             * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

            /**
             * Returns the raw JSON value of [productId].
             *
             * Unlike [productId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("product_id")
            @ExcludeMissing
            fun _productId(): JsonField<String> = productId

            /**
             * Returns the raw JSON value of [source].
             *
             * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("source")
            @ExcludeMissing
            fun _source(): JsonField<com.dodopayments.api.models.licensekeys.LicenseKey.Source> =
                source

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status")
            @ExcludeMissing
            fun _status(): JsonField<LicenseKeyStatus> = status

            /**
             * Returns the raw JSON value of [activationsLimit].
             *
             * Unlike [activationsLimit], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("activations_limit")
            @ExcludeMissing
            fun _activationsLimit(): JsonField<Int> = activationsLimit

            /**
             * Returns the raw JSON value of [expiresAt].
             *
             * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("expires_at")
            @ExcludeMissing
            fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

            /**
             * Returns the raw JSON value of [externalLicenseId].
             *
             * Unlike [externalLicenseId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("external_license_id")
            @ExcludeMissing
            fun _externalLicenseId(): JsonField<String> = externalLicenseId

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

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
                 * Returns a mutable builder for constructing an instance of [LicenseKey].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customerId()
                 * .instancesCount()
                 * .key()
                 * .productId()
                 * .source()
                 * .status()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [LicenseKey]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var customerId: JsonField<String>? = null
                private var instancesCount: JsonField<Int>? = null
                private var key: JsonField<String>? = null
                private var productId: JsonField<String>? = null
                private var source:
                    JsonField<com.dodopayments.api.models.licensekeys.LicenseKey.Source>? =
                    null
                private var status: JsonField<LicenseKeyStatus>? = null
                private var activationsLimit: JsonField<Int> = JsonMissing.of()
                private var expiresAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var externalLicenseId: JsonField<String> = JsonMissing.of()
                private var paymentId: JsonField<String> = JsonMissing.of()
                private var subscriptionId: JsonField<String> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("LicenseKey")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(licenseKey: LicenseKey) = apply {
                    id = licenseKey.id
                    brandId = licenseKey.brandId
                    businessId = licenseKey.businessId
                    createdAt = licenseKey.createdAt
                    customerId = licenseKey.customerId
                    instancesCount = licenseKey.instancesCount
                    key = licenseKey.key
                    productId = licenseKey.productId
                    source = licenseKey.source
                    status = licenseKey.status
                    activationsLimit = licenseKey.activationsLimit
                    expiresAt = licenseKey.expiresAt
                    externalLicenseId = licenseKey.externalLicenseId
                    paymentId = licenseKey.paymentId
                    subscriptionId = licenseKey.subscriptionId
                    payloadType = licenseKey.payloadType
                    additionalProperties = licenseKey.additionalProperties.toMutableMap()
                }

                /** The unique identifier of the license key. */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** Brand id this license key belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** The unique identifier of the business associated with the license key. */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** The timestamp indicating when the license key was created, in UTC. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** The unique identifier of the customer associated with the license key. */
                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /** The current number of instances activated for this license key. */
                fun instancesCount(instancesCount: Int) =
                    instancesCount(JsonField.of(instancesCount))

                /**
                 * Sets [Builder.instancesCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.instancesCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun instancesCount(instancesCount: JsonField<Int>) = apply {
                    this.instancesCount = instancesCount
                }

                /** The license key string. */
                fun key(key: String) = key(JsonField.of(key))

                /**
                 * Sets [Builder.key] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.key] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun key(key: JsonField<String>) = apply { this.key = key }

                /** The unique identifier of the product associated with the license key. */
                fun productId(productId: String) = productId(JsonField.of(productId))

                /**
                 * Sets [Builder.productId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.productId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun productId(productId: JsonField<String>) = apply { this.productId = productId }

                /**
                 * The source of the license key - 'auto' for keys generated by payment/subscription
                 * flows, 'import' for merchant-imported keys.
                 */
                fun source(source: com.dodopayments.api.models.licensekeys.LicenseKey.Source) =
                    source(JsonField.of(source))

                /**
                 * Sets [Builder.source] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.source] with a well-typed [LicenseKey.Source]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun source(
                    source: JsonField<com.dodopayments.api.models.licensekeys.LicenseKey.Source>
                ) = apply { this.source = source }

                /** The current status of the license key (e.g., active, inactive, expired). */
                fun status(status: LicenseKeyStatus) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [LicenseKeyStatus]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun status(status: JsonField<LicenseKeyStatus>) = apply { this.status = status }

                /** The maximum number of activations allowed for this license key. */
                fun activationsLimit(activationsLimit: Int?) =
                    activationsLimit(JsonField.ofNullable(activationsLimit))

                /**
                 * Alias for [Builder.activationsLimit].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun activationsLimit(activationsLimit: Int) =
                    activationsLimit(activationsLimit as Int?)

                /**
                 * Sets [Builder.activationsLimit] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.activationsLimit] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun activationsLimit(activationsLimit: JsonField<Int>) = apply {
                    this.activationsLimit = activationsLimit
                }

                /** The timestamp indicating when the license key expires, in UTC. */
                fun expiresAt(expiresAt: OffsetDateTime?) =
                    expiresAt(JsonField.ofNullable(expiresAt))

                /**
                 * Sets [Builder.expiresAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply {
                    this.expiresAt = expiresAt
                }

                /**
                 * The ID of the license key on the platform that you used before Dodo, if you gave
                 * one.
                 */
                fun externalLicenseId(externalLicenseId: String?) =
                    externalLicenseId(JsonField.ofNullable(externalLicenseId))

                /**
                 * Sets [Builder.externalLicenseId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.externalLicenseId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun externalLicenseId(externalLicenseId: JsonField<String>) = apply {
                    this.externalLicenseId = externalLicenseId
                }

                /** The unique identifier of the payment associated with the license key, if any. */
                fun paymentId(paymentId: String?) = paymentId(JsonField.ofNullable(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                /**
                 * The unique identifier of the subscription associated with the license key, if
                 * any.
                 */
                fun subscriptionId(subscriptionId: String?) =
                    subscriptionId(JsonField.ofNullable(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("LicenseKey")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [LicenseKey].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customerId()
                 * .instancesCount()
                 * .key()
                 * .productId()
                 * .source()
                 * .status()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): LicenseKey =
                    LicenseKey(
                        checkRequired("id", id),
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("customerId", customerId),
                        checkRequired("instancesCount", instancesCount),
                        checkRequired("key", key),
                        checkRequired("productId", productId),
                        checkRequired("source", source),
                        checkRequired("status", status),
                        activationsLimit,
                        expiresAt,
                        externalLicenseId,
                        paymentId,
                        subscriptionId,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): LicenseKey = apply {
                if (validated) {
                    return@apply
                }

                id()
                brandId()
                businessId()
                createdAt()
                customerId()
                instancesCount()
                key()
                productId()
                source().validate()
                status().validate()
                activationsLimit()
                expiresAt()
                externalLicenseId()
                paymentId()
                subscriptionId()
                _payloadType().let {
                    if (it != JsonValue.from("LicenseKey")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (id.asKnown() == null) 0 else 1) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    (if (instancesCount.asKnown() == null) 0 else 1) +
                    (if (key.asKnown() == null) 0 else 1) +
                    (if (productId.asKnown() == null) 0 else 1) +
                    (source.asKnown()?.validity() ?: 0) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (activationsLimit.asKnown() == null) 0 else 1) +
                    (if (expiresAt.asKnown() == null) 0 else 1) +
                    (if (externalLicenseId.asKnown() == null) 0 else 1) +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("LicenseKey")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is LicenseKey &&
                    id == other.id &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    customerId == other.customerId &&
                    instancesCount == other.instancesCount &&
                    key == other.key &&
                    productId == other.productId &&
                    source == other.source &&
                    status == other.status &&
                    activationsLimit == other.activationsLimit &&
                    expiresAt == other.expiresAt &&
                    externalLicenseId == other.externalLicenseId &&
                    paymentId == other.paymentId &&
                    subscriptionId == other.subscriptionId &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    brandId,
                    businessId,
                    createdAt,
                    customerId,
                    instancesCount,
                    key,
                    productId,
                    source,
                    status,
                    activationsLimit,
                    expiresAt,
                    externalLicenseId,
                    paymentId,
                    subscriptionId,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "LicenseKey{id=$id, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, customerId=$customerId, instancesCount=$instancesCount, key=$key, productId=$productId, source=$source, status=$status, activationsLimit=$activationsLimit, expiresAt=$expiresAt, externalLicenseId=$externalLicenseId, paymentId=$paymentId, subscriptionId=$subscriptionId, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        class Payout
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<Long>,
            private val businessId: JsonField<String>,
            private val chargebacks: JsonField<Long>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val currency: JsonField<Currency>,
            private val fee: JsonField<Long>,
            private val payloadType: JsonValue,
            private val paymentMethod: JsonField<String>,
            private val payoutId: JsonField<String>,
            private val refunds: JsonField<Long>,
            private val status: JsonField<Status>,
            private val tax: JsonField<Long>,
            private val updatedAt: JsonField<OffsetDateTime>,
            private val name: JsonField<String>,
            private val payoutDocumentUrl: JsonField<String>,
            private val remarks: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount") @ExcludeMissing amount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("chargebacks")
                @ExcludeMissing
                chargebacks: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("fee") @ExcludeMissing fee: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("payment_method")
                @ExcludeMissing
                paymentMethod: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payout_id")
                @ExcludeMissing
                payoutId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("refunds")
                @ExcludeMissing
                refunds: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<Status> = JsonMissing.of(),
                @JsonProperty("tax") @ExcludeMissing tax: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("updated_at")
                @ExcludeMissing
                updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payout_document_url")
                @ExcludeMissing
                payoutDocumentUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("remarks")
                @ExcludeMissing
                remarks: JsonField<String> = JsonMissing.of(),
            ) : this(
                amount,
                businessId,
                chargebacks,
                createdAt,
                currency,
                fee,
                payloadType,
                paymentMethod,
                payoutId,
                refunds,
                status,
                tax,
                updatedAt,
                name,
                payoutDocumentUrl,
                remarks,
                mutableMapOf(),
            )

            /**
             * The total amount of the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): Long = amount.getRequired("amount")

            /**
             * The unique identifier of the business associated with the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * The total value of chargebacks associated with the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            fun chargebacks(): Long = chargebacks.getRequired("chargebacks")

            /**
             * The timestamp when the payout was created, in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * The currency of the payout, represented as an ISO 4217 currency code.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): Currency = currency.getRequired("currency")

            /**
             * The fee charged for processing the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun fee(): Long = fee.getRequired("fee")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Payout")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * The payment method used for the payout (e.g., bank transfer, card, etc.).
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentMethod(): String = paymentMethod.getRequired("payment_method")

            /**
             * The unique identifier of the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun payoutId(): String = payoutId.getRequired("payout_id")

            /**
             * The total value of refunds associated with the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            fun refunds(): Long = refunds.getRequired("refunds")

            /**
             * The current status of the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): Status = status.getRequired("status")

            /**
             * The tax applied to the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            fun tax(): Long = tax.getRequired("tax")

            /**
             * The timestamp when the payout was last updated, in UTC.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

            /**
             * The name of the payout recipient or purpose.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun name(): String? = name.getNullable("name")

            /**
             * The URL of the document associated with the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun payoutDocumentUrl(): String? = payoutDocumentUrl.getNullable("payout_document_url")

            /**
             * Any additional remarks or notes associated with the payout.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun remarks(): String? = remarks.getNullable("remarks")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Long> = amount

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [chargebacks].
             *
             * Unlike [chargebacks], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            @JsonProperty("chargebacks")
            @ExcludeMissing
            fun _chargebacks(): JsonField<Long> = chargebacks

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [fee].
             *
             * Unlike [fee], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fee") @ExcludeMissing fun _fee(): JsonField<Long> = fee

            /**
             * Returns the raw JSON value of [paymentMethod].
             *
             * Unlike [paymentMethod], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_method")
            @ExcludeMissing
            fun _paymentMethod(): JsonField<String> = paymentMethod

            /**
             * Returns the raw JSON value of [payoutId].
             *
             * Unlike [payoutId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payout_id") @ExcludeMissing fun _payoutId(): JsonField<String> = payoutId

            /**
             * Returns the raw JSON value of [refunds].
             *
             * Unlike [refunds], this method doesn't throw if the JSON field has an unexpected type.
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            @JsonProperty("refunds")
            @ExcludeMissing
            fun _refunds(): JsonField<Long> = refunds

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

            /**
             * Returns the raw JSON value of [tax].
             *
             * Unlike [tax], this method doesn't throw if the JSON field has an unexpected type.
             */
            @Deprecated(
                "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
            )
            @JsonProperty("tax")
            @ExcludeMissing
            fun _tax(): JsonField<Long> = tax

            /**
             * Returns the raw JSON value of [updatedAt].
             *
             * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("updated_at")
            @ExcludeMissing
            fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [payoutDocumentUrl].
             *
             * Unlike [payoutDocumentUrl], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payout_document_url")
            @ExcludeMissing
            fun _payoutDocumentUrl(): JsonField<String> = payoutDocumentUrl

            /**
             * Returns the raw JSON value of [remarks].
             *
             * Unlike [remarks], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("remarks") @ExcludeMissing fun _remarks(): JsonField<String> = remarks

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
                 * Returns a mutable builder for constructing an instance of [Payout].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .amount()
                 * .businessId()
                 * .chargebacks()
                 * .createdAt()
                 * .currency()
                 * .fee()
                 * .paymentMethod()
                 * .payoutId()
                 * .refunds()
                 * .status()
                 * .tax()
                 * .updatedAt()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Payout]. */
            class Builder internal constructor() {

                private var amount: JsonField<Long>? = null
                private var businessId: JsonField<String>? = null
                private var chargebacks: JsonField<Long>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var currency: JsonField<Currency>? = null
                private var fee: JsonField<Long>? = null
                private var payloadType: JsonValue = JsonValue.from("Payout")
                private var paymentMethod: JsonField<String>? = null
                private var payoutId: JsonField<String>? = null
                private var refunds: JsonField<Long>? = null
                private var status: JsonField<Status>? = null
                private var tax: JsonField<Long>? = null
                private var updatedAt: JsonField<OffsetDateTime>? = null
                private var name: JsonField<String> = JsonMissing.of()
                private var payoutDocumentUrl: JsonField<String> = JsonMissing.of()
                private var remarks: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(payout: Payout) = apply {
                    amount = payout.amount
                    businessId = payout.businessId
                    chargebacks = payout.chargebacks
                    createdAt = payout.createdAt
                    currency = payout.currency
                    fee = payout.fee
                    payloadType = payout.payloadType
                    paymentMethod = payout.paymentMethod
                    payoutId = payout.payoutId
                    refunds = payout.refunds
                    status = payout.status
                    tax = payout.tax
                    updatedAt = payout.updatedAt
                    name = payout.name
                    payoutDocumentUrl = payout.payoutDocumentUrl
                    remarks = payout.remarks
                    additionalProperties = payout.additionalProperties.toMutableMap()
                }

                /** The total amount of the payout. */
                fun amount(amount: Long) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun amount(amount: JsonField<Long>) = apply { this.amount = amount }

                /** The unique identifier of the business associated with the payout. */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** The total value of chargebacks associated with the payout. */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun chargebacks(chargebacks: Long) = chargebacks(JsonField.of(chargebacks))

                /**
                 * Sets [Builder.chargebacks] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.chargebacks] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun chargebacks(chargebacks: JsonField<Long>) = apply {
                    this.chargebacks = chargebacks
                }

                /** The timestamp when the payout was created, in UTC. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** The currency of the payout, represented as an ISO 4217 currency code. */
                fun currency(currency: Currency) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                /** The fee charged for processing the payout. */
                fun fee(fee: Long) = fee(JsonField.of(fee))

                /**
                 * Sets [Builder.fee] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fee] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fee(fee: JsonField<Long>) = apply { this.fee = fee }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Payout")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                /** The payment method used for the payout (e.g., bank transfer, card, etc.). */
                fun paymentMethod(paymentMethod: String) =
                    paymentMethod(JsonField.of(paymentMethod))

                /**
                 * Sets [Builder.paymentMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethod] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentMethod(paymentMethod: JsonField<String>) = apply {
                    this.paymentMethod = paymentMethod
                }

                /** The unique identifier of the payout. */
                fun payoutId(payoutId: String) = payoutId(JsonField.of(payoutId))

                /**
                 * Sets [Builder.payoutId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.payoutId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun payoutId(payoutId: JsonField<String>) = apply { this.payoutId = payoutId }

                /** The total value of refunds associated with the payout. */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun refunds(refunds: Long) = refunds(JsonField.of(refunds))

                /**
                 * Sets [Builder.refunds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.refunds] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun refunds(refunds: JsonField<Long>) = apply { this.refunds = refunds }

                /** The current status of the payout. */
                fun status(status: Status) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

                /** The tax applied to the payout. */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun tax(tax: Long) = tax(JsonField.of(tax))

                /**
                 * Sets [Builder.tax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tax] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                @Deprecated(
                    "Use the v3 payout breakup endpoints instead. Will be removed in a future release."
                )
                fun tax(tax: JsonField<Long>) = apply { this.tax = tax }

                /** The timestamp when the payout was last updated, in UTC. */
                fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

                /**
                 * Sets [Builder.updatedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply {
                    this.updatedAt = updatedAt
                }

                /** The name of the payout recipient or purpose. */
                fun name(name: String?) = name(JsonField.ofNullable(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /** The URL of the document associated with the payout. */
                fun payoutDocumentUrl(payoutDocumentUrl: String?) =
                    payoutDocumentUrl(JsonField.ofNullable(payoutDocumentUrl))

                /**
                 * Sets [Builder.payoutDocumentUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.payoutDocumentUrl] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun payoutDocumentUrl(payoutDocumentUrl: JsonField<String>) = apply {
                    this.payoutDocumentUrl = payoutDocumentUrl
                }

                /** Any additional remarks or notes associated with the payout. */
                fun remarks(remarks: String?) = remarks(JsonField.ofNullable(remarks))

                /**
                 * Sets [Builder.remarks] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.remarks] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun remarks(remarks: JsonField<String>) = apply { this.remarks = remarks }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Payout].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .amount()
                 * .businessId()
                 * .chargebacks()
                 * .createdAt()
                 * .currency()
                 * .fee()
                 * .paymentMethod()
                 * .payoutId()
                 * .refunds()
                 * .status()
                 * .tax()
                 * .updatedAt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Payout =
                    Payout(
                        checkRequired("amount", amount),
                        checkRequired("businessId", businessId),
                        checkRequired("chargebacks", chargebacks),
                        checkRequired("createdAt", createdAt),
                        checkRequired("currency", currency),
                        checkRequired("fee", fee),
                        payloadType,
                        checkRequired("paymentMethod", paymentMethod),
                        checkRequired("payoutId", payoutId),
                        checkRequired("refunds", refunds),
                        checkRequired("status", status),
                        checkRequired("tax", tax),
                        checkRequired("updatedAt", updatedAt),
                        name,
                        payoutDocumentUrl,
                        remarks,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Payout = apply {
                if (validated) {
                    return@apply
                }

                amount()
                businessId()
                chargebacks()
                createdAt()
                currency().validate()
                fee()
                _payloadType().let {
                    if (it != JsonValue.from("Payout")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                paymentMethod()
                payoutId()
                refunds()
                status().validate()
                tax()
                updatedAt()
                name()
                payoutDocumentUrl()
                remarks()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (amount.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (chargebacks.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (if (fee.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("Payout")) 1 else 0 } +
                    (if (paymentMethod.asKnown() == null) 0 else 1) +
                    (if (payoutId.asKnown() == null) 0 else 1) +
                    (if (refunds.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (tax.asKnown() == null) 0 else 1) +
                    (if (updatedAt.asKnown() == null) 0 else 1) +
                    (if (name.asKnown() == null) 0 else 1) +
                    (if (payoutDocumentUrl.asKnown() == null) 0 else 1) +
                    (if (remarks.asKnown() == null) 0 else 1)

            /** The current status of the payout. */
            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val NOT_INITIATED = of("not_initiated")

                    val IN_PROGRESS = of("in_progress")

                    val ON_HOLD = of("on_hold")

                    val FAILED = of("failed")

                    val SUCCESS = of("success")

                    fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    NOT_INITIATED,
                    IN_PROGRESS,
                    ON_HOLD,
                    FAILED,
                    SUCCESS,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    NOT_INITIATED,
                    IN_PROGRESS,
                    ON_HOLD,
                    FAILED,
                    SUCCESS,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        NOT_INITIATED -> Value.NOT_INITIATED
                        IN_PROGRESS -> Value.IN_PROGRESS
                        ON_HOLD -> Value.ON_HOLD
                        FAILED -> Value.FAILED
                        SUCCESS -> Value.SUCCESS
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        NOT_INITIATED -> Known.NOT_INITIATED
                        IN_PROGRESS -> Known.IN_PROGRESS
                        ON_HOLD -> Known.ON_HOLD
                        FAILED -> Known.FAILED
                        SUCCESS -> Known.SUCCESS
                        else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Status = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Payout &&
                    amount == other.amount &&
                    businessId == other.businessId &&
                    chargebacks == other.chargebacks &&
                    createdAt == other.createdAt &&
                    currency == other.currency &&
                    fee == other.fee &&
                    payloadType == other.payloadType &&
                    paymentMethod == other.paymentMethod &&
                    payoutId == other.payoutId &&
                    refunds == other.refunds &&
                    status == other.status &&
                    tax == other.tax &&
                    updatedAt == other.updatedAt &&
                    name == other.name &&
                    payoutDocumentUrl == other.payoutDocumentUrl &&
                    remarks == other.remarks &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    amount,
                    businessId,
                    chargebacks,
                    createdAt,
                    currency,
                    fee,
                    payloadType,
                    paymentMethod,
                    payoutId,
                    refunds,
                    status,
                    tax,
                    updatedAt,
                    name,
                    payoutDocumentUrl,
                    remarks,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Payout{amount=$amount, businessId=$businessId, chargebacks=$chargebacks, createdAt=$createdAt, currency=$currency, fee=$fee, payloadType=$payloadType, paymentMethod=$paymentMethod, payoutId=$payoutId, refunds=$refunds, status=$status, tax=$tax, updatedAt=$updatedAt, name=$name, payoutDocumentUrl=$payoutDocumentUrl, remarks=$remarks, additionalProperties=$additionalProperties}"
        }

        /** Response for a ledger entry */
        class CreditLedgerEntry
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val amount: JsonField<String>,
            private val balanceAfter: JsonField<String>,
            private val balanceBefore: JsonField<String>,
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val creditEntitlementId: JsonField<String>,
            private val customerId: JsonField<String>,
            private val isCredit: JsonField<Boolean>,
            private val metadata: JsonField<Metadata>,
            private val overageAfter: JsonField<String>,
            private val overageBefore: JsonField<String>,
            private val transactionType:
                JsonField<
                    com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                >,
            private val description: JsonField<String>,
            private val grantId: JsonField<String>,
            private val referenceId: JsonField<String>,
            private val referenceType: JsonField<String>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("balance_after")
                @ExcludeMissing
                balanceAfter: JsonField<String> = JsonMissing.of(),
                @JsonProperty("balance_before")
                @ExcludeMissing
                balanceBefore: JsonField<String> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_id")
                @ExcludeMissing
                creditEntitlementId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("is_credit")
                @ExcludeMissing
                isCredit: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("overage_after")
                @ExcludeMissing
                overageAfter: JsonField<String> = JsonMissing.of(),
                @JsonProperty("overage_before")
                @ExcludeMissing
                overageBefore: JsonField<String> = JsonMissing.of(),
                @JsonProperty("transaction_type")
                @ExcludeMissing
                transactionType:
                    JsonField<
                        com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                    > =
                    JsonMissing.of(),
                @JsonProperty("description")
                @ExcludeMissing
                description: JsonField<String> = JsonMissing.of(),
                @JsonProperty("grant_id")
                @ExcludeMissing
                grantId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("reference_id")
                @ExcludeMissing
                referenceId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("reference_type")
                @ExcludeMissing
                referenceType: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                id,
                amount,
                balanceAfter,
                balanceBefore,
                brandId,
                businessId,
                createdAt,
                creditEntitlementId,
                customerId,
                isCredit,
                metadata,
                overageAfter,
                overageBefore,
                transactionType,
                description,
                grantId,
                referenceId,
                referenceType,
                payloadType,
                mutableMapOf(),
            )

            fun toCreditLedgerEntry(): CreditLedgerEntry =
                CreditLedgerEntry.builder()
                    .id(id)
                    .amount(amount)
                    .balanceAfter(balanceAfter)
                    .balanceBefore(balanceBefore)
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .creditEntitlementId(creditEntitlementId)
                    .customerId(customerId)
                    .isCredit(isCredit)
                    .metadata(metadata)
                    .overageAfter(overageAfter)
                    .overageBefore(overageBefore)
                    .transactionType(transactionType)
                    .description(description)
                    .grantId(grantId)
                    .referenceId(referenceId)
                    .referenceType(referenceType)
                    .build()

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): String = amount.getRequired("amount")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun balanceAfter(): String = balanceAfter.getRequired("balance_after")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun balanceBefore(): String = balanceBefore.getRequired("balance_before")

            /**
             * Brand id this credit ledger entry belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementId(): String =
                creditEntitlementId.getRequired("credit_entitlement_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isCredit(): Boolean = isCredit.getRequired("is_credit")

            /**
             * Metadata associated with this entry.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun metadata(): Metadata = metadata.getRequired("metadata")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun overageAfter(): String = overageAfter.getRequired("overage_after")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun overageBefore(): String = overageBefore.getRequired("overage_before")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun transactionType():
                com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType =
                transactionType.getRequired("transaction_type")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun description(): String? = description.getNullable("description")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun grantId(): String? = grantId.getNullable("grant_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referenceId(): String? = referenceId.getNullable("reference_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referenceType(): String? = referenceType.getNullable("reference_type")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("CreditLedgerEntry")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

            /**
             * Returns the raw JSON value of [balanceAfter].
             *
             * Unlike [balanceAfter], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("balance_after")
            @ExcludeMissing
            fun _balanceAfter(): JsonField<String> = balanceAfter

            /**
             * Returns the raw JSON value of [balanceBefore].
             *
             * Unlike [balanceBefore], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("balance_before")
            @ExcludeMissing
            fun _balanceBefore(): JsonField<String> = balanceBefore

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [creditEntitlementId].
             *
             * Unlike [creditEntitlementId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_id")
            @ExcludeMissing
            fun _creditEntitlementId(): JsonField<String> = creditEntitlementId

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [isCredit].
             *
             * Unlike [isCredit], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("is_credit")
            @ExcludeMissing
            fun _isCredit(): JsonField<Boolean> = isCredit

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [overageAfter].
             *
             * Unlike [overageAfter], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("overage_after")
            @ExcludeMissing
            fun _overageAfter(): JsonField<String> = overageAfter

            /**
             * Returns the raw JSON value of [overageBefore].
             *
             * Unlike [overageBefore], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("overage_before")
            @ExcludeMissing
            fun _overageBefore(): JsonField<String> = overageBefore

            /**
             * Returns the raw JSON value of [transactionType].
             *
             * Unlike [transactionType], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("transaction_type")
            @ExcludeMissing
            fun _transactionType():
                JsonField<
                    com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                > = transactionType

            /**
             * Returns the raw JSON value of [description].
             *
             * Unlike [description], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("description")
            @ExcludeMissing
            fun _description(): JsonField<String> = description

            /**
             * Returns the raw JSON value of [grantId].
             *
             * Unlike [grantId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("grant_id") @ExcludeMissing fun _grantId(): JsonField<String> = grantId

            /**
             * Returns the raw JSON value of [referenceId].
             *
             * Unlike [referenceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("reference_id")
            @ExcludeMissing
            fun _referenceId(): JsonField<String> = referenceId

            /**
             * Returns the raw JSON value of [referenceType].
             *
             * Unlike [referenceType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("reference_type")
            @ExcludeMissing
            fun _referenceType(): JsonField<String> = referenceType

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
                 * Returns a mutable builder for constructing an instance of [CreditLedgerEntry].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .amount()
                 * .balanceAfter()
                 * .balanceBefore()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .creditEntitlementId()
                 * .customerId()
                 * .isCredit()
                 * .metadata()
                 * .overageAfter()
                 * .overageBefore()
                 * .transactionType()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [CreditLedgerEntry]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var amount: JsonField<String>? = null
                private var balanceAfter: JsonField<String>? = null
                private var balanceBefore: JsonField<String>? = null
                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var creditEntitlementId: JsonField<String>? = null
                private var customerId: JsonField<String>? = null
                private var isCredit: JsonField<Boolean>? = null
                private var metadata: JsonField<Metadata>? = null
                private var overageAfter: JsonField<String>? = null
                private var overageBefore: JsonField<String>? = null
                private var transactionType:
                    JsonField<
                        com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                    >? =
                    null
                private var description: JsonField<String> = JsonMissing.of()
                private var grantId: JsonField<String> = JsonMissing.of()
                private var referenceId: JsonField<String> = JsonMissing.of()
                private var referenceType: JsonField<String> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("CreditLedgerEntry")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(creditLedgerEntry: CreditLedgerEntry) = apply {
                    id = creditLedgerEntry.id
                    amount = creditLedgerEntry.amount
                    balanceAfter = creditLedgerEntry.balanceAfter
                    balanceBefore = creditLedgerEntry.balanceBefore
                    brandId = creditLedgerEntry.brandId
                    businessId = creditLedgerEntry.businessId
                    createdAt = creditLedgerEntry.createdAt
                    creditEntitlementId = creditLedgerEntry.creditEntitlementId
                    customerId = creditLedgerEntry.customerId
                    isCredit = creditLedgerEntry.isCredit
                    metadata = creditLedgerEntry.metadata
                    overageAfter = creditLedgerEntry.overageAfter
                    overageBefore = creditLedgerEntry.overageBefore
                    transactionType = creditLedgerEntry.transactionType
                    description = creditLedgerEntry.description
                    grantId = creditLedgerEntry.grantId
                    referenceId = creditLedgerEntry.referenceId
                    referenceType = creditLedgerEntry.referenceType
                    payloadType = creditLedgerEntry.payloadType
                    additionalProperties = creditLedgerEntry.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun amount(amount: String) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                fun balanceAfter(balanceAfter: String) = balanceAfter(JsonField.of(balanceAfter))

                /**
                 * Sets [Builder.balanceAfter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.balanceAfter] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun balanceAfter(balanceAfter: JsonField<String>) = apply {
                    this.balanceAfter = balanceAfter
                }

                fun balanceBefore(balanceBefore: String) =
                    balanceBefore(JsonField.of(balanceBefore))

                /**
                 * Sets [Builder.balanceBefore] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.balanceBefore] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun balanceBefore(balanceBefore: JsonField<String>) = apply {
                    this.balanceBefore = balanceBefore
                }

                /** Brand id this credit ledger entry belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                fun creditEntitlementId(creditEntitlementId: String) =
                    creditEntitlementId(JsonField.of(creditEntitlementId))

                /**
                 * Sets [Builder.creditEntitlementId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun creditEntitlementId(creditEntitlementId: JsonField<String>) = apply {
                    this.creditEntitlementId = creditEntitlementId
                }

                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                fun isCredit(isCredit: Boolean) = isCredit(JsonField.of(isCredit))

                /**
                 * Sets [Builder.isCredit] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isCredit] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isCredit(isCredit: JsonField<Boolean>) = apply { this.isCredit = isCredit }

                /** Metadata associated with this entry. */
                fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                fun overageAfter(overageAfter: String) = overageAfter(JsonField.of(overageAfter))

                /**
                 * Sets [Builder.overageAfter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.overageAfter] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun overageAfter(overageAfter: JsonField<String>) = apply {
                    this.overageAfter = overageAfter
                }

                fun overageBefore(overageBefore: String) =
                    overageBefore(JsonField.of(overageBefore))

                /**
                 * Sets [Builder.overageBefore] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.overageBefore] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun overageBefore(overageBefore: JsonField<String>) = apply {
                    this.overageBefore = overageBefore
                }

                fun transactionType(
                    transactionType:
                        com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                ) = transactionType(JsonField.of(transactionType))

                /**
                 * Sets [Builder.transactionType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.transactionType] with a well-typed
                 * [CreditLedgerEntry.TransactionType] value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun transactionType(
                    transactionType:
                        JsonField<
                            com.dodopayments.api.models.creditentitlements.balances.CreditLedgerEntry.TransactionType
                        >
                ) = apply { this.transactionType = transactionType }

                fun description(description: String?) =
                    description(JsonField.ofNullable(description))

                /**
                 * Sets [Builder.description] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.description] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun description(description: JsonField<String>) = apply {
                    this.description = description
                }

                fun grantId(grantId: String?) = grantId(JsonField.ofNullable(grantId))

                /**
                 * Sets [Builder.grantId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.grantId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun grantId(grantId: JsonField<String>) = apply { this.grantId = grantId }

                fun referenceId(referenceId: String?) =
                    referenceId(JsonField.ofNullable(referenceId))

                /**
                 * Sets [Builder.referenceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referenceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun referenceId(referenceId: JsonField<String>) = apply {
                    this.referenceId = referenceId
                }

                fun referenceType(referenceType: String?) =
                    referenceType(JsonField.ofNullable(referenceType))

                /**
                 * Sets [Builder.referenceType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referenceType] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun referenceType(referenceType: JsonField<String>) = apply {
                    this.referenceType = referenceType
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("CreditLedgerEntry")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CreditLedgerEntry].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .amount()
                 * .balanceAfter()
                 * .balanceBefore()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .creditEntitlementId()
                 * .customerId()
                 * .isCredit()
                 * .metadata()
                 * .overageAfter()
                 * .overageBefore()
                 * .transactionType()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CreditLedgerEntry =
                    CreditLedgerEntry(
                        checkRequired("id", id),
                        checkRequired("amount", amount),
                        checkRequired("balanceAfter", balanceAfter),
                        checkRequired("balanceBefore", balanceBefore),
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("creditEntitlementId", creditEntitlementId),
                        checkRequired("customerId", customerId),
                        checkRequired("isCredit", isCredit),
                        checkRequired("metadata", metadata),
                        checkRequired("overageAfter", overageAfter),
                        checkRequired("overageBefore", overageBefore),
                        checkRequired("transactionType", transactionType),
                        description,
                        grantId,
                        referenceId,
                        referenceType,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): CreditLedgerEntry = apply {
                if (validated) {
                    return@apply
                }

                id()
                amount()
                balanceAfter()
                balanceBefore()
                brandId()
                businessId()
                createdAt()
                creditEntitlementId()
                customerId()
                isCredit()
                metadata().validate()
                overageAfter()
                overageBefore()
                transactionType().validate()
                description()
                grantId()
                referenceId()
                referenceType()
                _payloadType().let {
                    if (it != JsonValue.from("CreditLedgerEntry")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (id.asKnown() == null) 0 else 1) +
                    (if (amount.asKnown() == null) 0 else 1) +
                    (if (balanceAfter.asKnown() == null) 0 else 1) +
                    (if (balanceBefore.asKnown() == null) 0 else 1) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (creditEntitlementId.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    (if (isCredit.asKnown() == null) 0 else 1) +
                    (metadata.asKnown()?.validity() ?: 0) +
                    (if (overageAfter.asKnown() == null) 0 else 1) +
                    (if (overageBefore.asKnown() == null) 0 else 1) +
                    (transactionType.asKnown()?.validity() ?: 0) +
                    (if (description.asKnown() == null) 0 else 1) +
                    (if (grantId.asKnown() == null) 0 else 1) +
                    (if (referenceId.asKnown() == null) 0 else 1) +
                    (if (referenceType.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("CreditLedgerEntry")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CreditLedgerEntry &&
                    id == other.id &&
                    amount == other.amount &&
                    balanceAfter == other.balanceAfter &&
                    balanceBefore == other.balanceBefore &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    creditEntitlementId == other.creditEntitlementId &&
                    customerId == other.customerId &&
                    isCredit == other.isCredit &&
                    metadata == other.metadata &&
                    overageAfter == other.overageAfter &&
                    overageBefore == other.overageBefore &&
                    transactionType == other.transactionType &&
                    description == other.description &&
                    grantId == other.grantId &&
                    referenceId == other.referenceId &&
                    referenceType == other.referenceType &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    amount,
                    balanceAfter,
                    balanceBefore,
                    brandId,
                    businessId,
                    createdAt,
                    creditEntitlementId,
                    customerId,
                    isCredit,
                    metadata,
                    overageAfter,
                    overageBefore,
                    transactionType,
                    description,
                    grantId,
                    referenceId,
                    referenceType,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CreditLedgerEntry{id=$id, amount=$amount, balanceAfter=$balanceAfter, balanceBefore=$balanceBefore, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, creditEntitlementId=$creditEntitlementId, customerId=$customerId, isCredit=$isCredit, metadata=$metadata, overageAfter=$overageAfter, overageBefore=$overageBefore, transactionType=$transactionType, description=$description, grantId=$grantId, referenceId=$referenceId, referenceType=$referenceType, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        class CreditBalanceLow
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val availableBalance: JsonField<String>,
            private val brandId: JsonField<String>,
            private val creditEntitlementId: JsonField<String>,
            private val creditEntitlementName: JsonField<String>,
            private val customerId: JsonField<String>,
            private val payloadType: JsonValue,
            private val subscriptionCreditsAmount: JsonField<String>,
            private val subscriptionId: JsonField<String>,
            private val thresholdAmount: JsonField<String>,
            private val thresholdPercent: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("available_balance")
                @ExcludeMissing
                availableBalance: JsonField<String> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_id")
                @ExcludeMissing
                creditEntitlementId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_name")
                @ExcludeMissing
                creditEntitlementName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("subscription_credits_amount")
                @ExcludeMissing
                subscriptionCreditsAmount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("threshold_amount")
                @ExcludeMissing
                thresholdAmount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("threshold_percent")
                @ExcludeMissing
                thresholdPercent: JsonField<Int> = JsonMissing.of(),
            ) : this(
                availableBalance,
                brandId,
                creditEntitlementId,
                creditEntitlementName,
                customerId,
                payloadType,
                subscriptionCreditsAmount,
                subscriptionId,
                thresholdAmount,
                thresholdPercent,
                mutableMapOf(),
            )

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun availableBalance(): String = availableBalance.getRequired("available_balance")

            /**
             * Brand id this credit entitlement belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementId(): String =
                creditEntitlementId.getRequired("credit_entitlement_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementName(): String =
                creditEntitlementName.getRequired("credit_entitlement_name")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("CreditBalanceLow")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionCreditsAmount(): String =
                subscriptionCreditsAmount.getRequired("subscription_credits_amount")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionId(): String = subscriptionId.getRequired("subscription_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun thresholdAmount(): String = thresholdAmount.getRequired("threshold_amount")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun thresholdPercent(): Int = thresholdPercent.getRequired("threshold_percent")

            /**
             * Returns the raw JSON value of [availableBalance].
             *
             * Unlike [availableBalance], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("available_balance")
            @ExcludeMissing
            fun _availableBalance(): JsonField<String> = availableBalance

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [creditEntitlementId].
             *
             * Unlike [creditEntitlementId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_id")
            @ExcludeMissing
            fun _creditEntitlementId(): JsonField<String> = creditEntitlementId

            /**
             * Returns the raw JSON value of [creditEntitlementName].
             *
             * Unlike [creditEntitlementName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_name")
            @ExcludeMissing
            fun _creditEntitlementName(): JsonField<String> = creditEntitlementName

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [subscriptionCreditsAmount].
             *
             * Unlike [subscriptionCreditsAmount], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("subscription_credits_amount")
            @ExcludeMissing
            fun _subscriptionCreditsAmount(): JsonField<String> = subscriptionCreditsAmount

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

            /**
             * Returns the raw JSON value of [thresholdAmount].
             *
             * Unlike [thresholdAmount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("threshold_amount")
            @ExcludeMissing
            fun _thresholdAmount(): JsonField<String> = thresholdAmount

            /**
             * Returns the raw JSON value of [thresholdPercent].
             *
             * Unlike [thresholdPercent], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("threshold_percent")
            @ExcludeMissing
            fun _thresholdPercent(): JsonField<Int> = thresholdPercent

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
                 * Returns a mutable builder for constructing an instance of [CreditBalanceLow].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .availableBalance()
                 * .brandId()
                 * .creditEntitlementId()
                 * .creditEntitlementName()
                 * .customerId()
                 * .subscriptionCreditsAmount()
                 * .subscriptionId()
                 * .thresholdAmount()
                 * .thresholdPercent()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [CreditBalanceLow]. */
            class Builder internal constructor() {

                private var availableBalance: JsonField<String>? = null
                private var brandId: JsonField<String>? = null
                private var creditEntitlementId: JsonField<String>? = null
                private var creditEntitlementName: JsonField<String>? = null
                private var customerId: JsonField<String>? = null
                private var payloadType: JsonValue = JsonValue.from("CreditBalanceLow")
                private var subscriptionCreditsAmount: JsonField<String>? = null
                private var subscriptionId: JsonField<String>? = null
                private var thresholdAmount: JsonField<String>? = null
                private var thresholdPercent: JsonField<Int>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(creditBalanceLow: CreditBalanceLow) = apply {
                    availableBalance = creditBalanceLow.availableBalance
                    brandId = creditBalanceLow.brandId
                    creditEntitlementId = creditBalanceLow.creditEntitlementId
                    creditEntitlementName = creditBalanceLow.creditEntitlementName
                    customerId = creditBalanceLow.customerId
                    payloadType = creditBalanceLow.payloadType
                    subscriptionCreditsAmount = creditBalanceLow.subscriptionCreditsAmount
                    subscriptionId = creditBalanceLow.subscriptionId
                    thresholdAmount = creditBalanceLow.thresholdAmount
                    thresholdPercent = creditBalanceLow.thresholdPercent
                    additionalProperties = creditBalanceLow.additionalProperties.toMutableMap()
                }

                fun availableBalance(availableBalance: String) =
                    availableBalance(JsonField.of(availableBalance))

                /**
                 * Sets [Builder.availableBalance] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.availableBalance] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun availableBalance(availableBalance: JsonField<String>) = apply {
                    this.availableBalance = availableBalance
                }

                /** Brand id this credit entitlement belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                fun creditEntitlementId(creditEntitlementId: String) =
                    creditEntitlementId(JsonField.of(creditEntitlementId))

                /**
                 * Sets [Builder.creditEntitlementId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun creditEntitlementId(creditEntitlementId: JsonField<String>) = apply {
                    this.creditEntitlementId = creditEntitlementId
                }

                fun creditEntitlementName(creditEntitlementName: String) =
                    creditEntitlementName(JsonField.of(creditEntitlementName))

                /**
                 * Sets [Builder.creditEntitlementName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementName] with a well-typed
                 * [String] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun creditEntitlementName(creditEntitlementName: JsonField<String>) = apply {
                    this.creditEntitlementName = creditEntitlementName
                }

                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("CreditBalanceLow")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun subscriptionCreditsAmount(subscriptionCreditsAmount: String) =
                    subscriptionCreditsAmount(JsonField.of(subscriptionCreditsAmount))

                /**
                 * Sets [Builder.subscriptionCreditsAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionCreditsAmount] with a well-typed
                 * [String] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun subscriptionCreditsAmount(subscriptionCreditsAmount: JsonField<String>) =
                    apply {
                        this.subscriptionCreditsAmount = subscriptionCreditsAmount
                    }

                fun subscriptionId(subscriptionId: String) =
                    subscriptionId(JsonField.of(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                fun thresholdAmount(thresholdAmount: String) =
                    thresholdAmount(JsonField.of(thresholdAmount))

                /**
                 * Sets [Builder.thresholdAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.thresholdAmount] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun thresholdAmount(thresholdAmount: JsonField<String>) = apply {
                    this.thresholdAmount = thresholdAmount
                }

                fun thresholdPercent(thresholdPercent: Int) =
                    thresholdPercent(JsonField.of(thresholdPercent))

                /**
                 * Sets [Builder.thresholdPercent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.thresholdPercent] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun thresholdPercent(thresholdPercent: JsonField<Int>) = apply {
                    this.thresholdPercent = thresholdPercent
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CreditBalanceLow].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .availableBalance()
                 * .brandId()
                 * .creditEntitlementId()
                 * .creditEntitlementName()
                 * .customerId()
                 * .subscriptionCreditsAmount()
                 * .subscriptionId()
                 * .thresholdAmount()
                 * .thresholdPercent()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CreditBalanceLow =
                    CreditBalanceLow(
                        checkRequired("availableBalance", availableBalance),
                        checkRequired("brandId", brandId),
                        checkRequired("creditEntitlementId", creditEntitlementId),
                        checkRequired("creditEntitlementName", creditEntitlementName),
                        checkRequired("customerId", customerId),
                        payloadType,
                        checkRequired("subscriptionCreditsAmount", subscriptionCreditsAmount),
                        checkRequired("subscriptionId", subscriptionId),
                        checkRequired("thresholdAmount", thresholdAmount),
                        checkRequired("thresholdPercent", thresholdPercent),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): CreditBalanceLow = apply {
                if (validated) {
                    return@apply
                }

                availableBalance()
                brandId()
                creditEntitlementId()
                creditEntitlementName()
                customerId()
                _payloadType().let {
                    if (it != JsonValue.from("CreditBalanceLow")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                subscriptionCreditsAmount()
                subscriptionId()
                thresholdAmount()
                thresholdPercent()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (availableBalance.asKnown() == null) 0 else 1) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (creditEntitlementId.asKnown() == null) 0 else 1) +
                    (if (creditEntitlementName.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("CreditBalanceLow")) 1 else 0 } +
                    (if (subscriptionCreditsAmount.asKnown() == null) 0 else 1) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    (if (thresholdAmount.asKnown() == null) 0 else 1) +
                    (if (thresholdPercent.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CreditBalanceLow &&
                    availableBalance == other.availableBalance &&
                    brandId == other.brandId &&
                    creditEntitlementId == other.creditEntitlementId &&
                    creditEntitlementName == other.creditEntitlementName &&
                    customerId == other.customerId &&
                    payloadType == other.payloadType &&
                    subscriptionCreditsAmount == other.subscriptionCreditsAmount &&
                    subscriptionId == other.subscriptionId &&
                    thresholdAmount == other.thresholdAmount &&
                    thresholdPercent == other.thresholdPercent &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    availableBalance,
                    brandId,
                    creditEntitlementId,
                    creditEntitlementName,
                    customerId,
                    payloadType,
                    subscriptionCreditsAmount,
                    subscriptionId,
                    thresholdAmount,
                    thresholdPercent,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CreditBalanceLow{availableBalance=$availableBalance, brandId=$brandId, creditEntitlementId=$creditEntitlementId, creditEntitlementName=$creditEntitlementName, customerId=$customerId, payloadType=$payloadType, subscriptionCreditsAmount=$subscriptionCreditsAmount, subscriptionId=$subscriptionId, thresholdAmount=$thresholdAmount, thresholdPercent=$thresholdPercent, additionalProperties=$additionalProperties}"
        }

        class CreditAutoTopUp
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val brandId: JsonField<String>,
            private val creditEntitlementId: JsonField<String>,
            private val creditEntitlementName: JsonField<String>,
            private val customerId: JsonField<String>,
            private val payloadType: JsonValue,
            private val subscriptionId: JsonField<String>,
            private val amount: JsonField<Int>,
            private val credits: JsonField<String>,
            private val currency: JsonField<Currency>,
            private val failureReason: JsonField<String>,
            private val invoiceId: JsonField<String>,
            private val paymentId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_id")
                @ExcludeMissing
                creditEntitlementId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("credit_entitlement_name")
                @ExcludeMissing
                creditEntitlementName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("amount") @ExcludeMissing amount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("credits")
                @ExcludeMissing
                credits: JsonField<String> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("failure_reason")
                @ExcludeMissing
                failureReason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("invoice_id")
                @ExcludeMissing
                invoiceId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
            ) : this(
                brandId,
                creditEntitlementId,
                creditEntitlementName,
                customerId,
                payloadType,
                subscriptionId,
                amount,
                credits,
                currency,
                failureReason,
                invoiceId,
                paymentId,
                mutableMapOf(),
            )

            /**
             * Brand id of the subscription
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementId(): String =
                creditEntitlementId.getRequired("credit_entitlement_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun creditEntitlementName(): String =
                creditEntitlementName.getRequired("credit_entitlement_name")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("CreditAutoTopUp")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionId(): String = subscriptionId.getRequired("subscription_id")

            /**
             * The charged amount in minor units of `currency`.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun amount(): Int? = amount.getNullable("amount")

            /**
             * The credits of the refill. Null when no charge was written.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun credits(): String? = credits.getNullable("credits")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun currency(): Currency? = currency.getNullable("currency")

            /**
             * The reason of the processor for a failed charge.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun failureReason(): String? = failureReason.getNullable("failure_reason")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun invoiceId(): String? = invoiceId.getNullable("invoice_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentId(): String? = paymentId.getNullable("payment_id")

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [creditEntitlementId].
             *
             * Unlike [creditEntitlementId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_id")
            @ExcludeMissing
            fun _creditEntitlementId(): JsonField<String> = creditEntitlementId

            /**
             * Returns the raw JSON value of [creditEntitlementName].
             *
             * Unlike [creditEntitlementName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("credit_entitlement_name")
            @ExcludeMissing
            fun _creditEntitlementName(): JsonField<String> = creditEntitlementName

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Int> = amount

            /**
             * Returns the raw JSON value of [credits].
             *
             * Unlike [credits], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("credits") @ExcludeMissing fun _credits(): JsonField<String> = credits

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [failureReason].
             *
             * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("failure_reason")
            @ExcludeMissing
            fun _failureReason(): JsonField<String> = failureReason

            /**
             * Returns the raw JSON value of [invoiceId].
             *
             * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("invoice_id")
            @ExcludeMissing
            fun _invoiceId(): JsonField<String> = invoiceId

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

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
                 * Returns a mutable builder for constructing an instance of [CreditAutoTopUp].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .creditEntitlementId()
                 * .creditEntitlementName()
                 * .customerId()
                 * .subscriptionId()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [CreditAutoTopUp]. */
            class Builder internal constructor() {

                private var brandId: JsonField<String>? = null
                private var creditEntitlementId: JsonField<String>? = null
                private var creditEntitlementName: JsonField<String>? = null
                private var customerId: JsonField<String>? = null
                private var payloadType: JsonValue = JsonValue.from("CreditAutoTopUp")
                private var subscriptionId: JsonField<String>? = null
                private var amount: JsonField<Int> = JsonMissing.of()
                private var credits: JsonField<String> = JsonMissing.of()
                private var currency: JsonField<Currency> = JsonMissing.of()
                private var failureReason: JsonField<String> = JsonMissing.of()
                private var invoiceId: JsonField<String> = JsonMissing.of()
                private var paymentId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(creditAutoTopUp: CreditAutoTopUp) = apply {
                    brandId = creditAutoTopUp.brandId
                    creditEntitlementId = creditAutoTopUp.creditEntitlementId
                    creditEntitlementName = creditAutoTopUp.creditEntitlementName
                    customerId = creditAutoTopUp.customerId
                    payloadType = creditAutoTopUp.payloadType
                    subscriptionId = creditAutoTopUp.subscriptionId
                    amount = creditAutoTopUp.amount
                    credits = creditAutoTopUp.credits
                    currency = creditAutoTopUp.currency
                    failureReason = creditAutoTopUp.failureReason
                    invoiceId = creditAutoTopUp.invoiceId
                    paymentId = creditAutoTopUp.paymentId
                    additionalProperties = creditAutoTopUp.additionalProperties.toMutableMap()
                }

                /** Brand id of the subscription */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                fun creditEntitlementId(creditEntitlementId: String) =
                    creditEntitlementId(JsonField.of(creditEntitlementId))

                /**
                 * Sets [Builder.creditEntitlementId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun creditEntitlementId(creditEntitlementId: JsonField<String>) = apply {
                    this.creditEntitlementId = creditEntitlementId
                }

                fun creditEntitlementName(creditEntitlementName: String) =
                    creditEntitlementName(JsonField.of(creditEntitlementName))

                /**
                 * Sets [Builder.creditEntitlementName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.creditEntitlementName] with a well-typed
                 * [String] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun creditEntitlementName(creditEntitlementName: JsonField<String>) = apply {
                    this.creditEntitlementName = creditEntitlementName
                }

                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("CreditAutoTopUp")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun subscriptionId(subscriptionId: String) =
                    subscriptionId(JsonField.of(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                /** The charged amount in minor units of `currency`. */
                fun amount(amount: Int?) = amount(JsonField.ofNullable(amount))

                /**
                 * Alias for [Builder.amount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun amount(amount: Int) = amount(amount as Int?)

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun amount(amount: JsonField<Int>) = apply { this.amount = amount }

                /** The credits of the refill. Null when no charge was written. */
                fun credits(credits: String?) = credits(JsonField.ofNullable(credits))

                /**
                 * Sets [Builder.credits] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.credits] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun credits(credits: JsonField<String>) = apply { this.credits = credits }

                fun currency(currency: Currency?) = currency(JsonField.ofNullable(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                /** The reason of the processor for a failed charge. */
                fun failureReason(failureReason: String?) =
                    failureReason(JsonField.ofNullable(failureReason))

                /**
                 * Sets [Builder.failureReason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.failureReason] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun failureReason(failureReason: JsonField<String>) = apply {
                    this.failureReason = failureReason
                }

                fun invoiceId(invoiceId: String?) = invoiceId(JsonField.ofNullable(invoiceId))

                /**
                 * Sets [Builder.invoiceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun invoiceId(invoiceId: JsonField<String>) = apply { this.invoiceId = invoiceId }

                fun paymentId(paymentId: String?) = paymentId(JsonField.ofNullable(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CreditAutoTopUp].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .creditEntitlementId()
                 * .creditEntitlementName()
                 * .customerId()
                 * .subscriptionId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CreditAutoTopUp =
                    CreditAutoTopUp(
                        checkRequired("brandId", brandId),
                        checkRequired("creditEntitlementId", creditEntitlementId),
                        checkRequired("creditEntitlementName", creditEntitlementName),
                        checkRequired("customerId", customerId),
                        payloadType,
                        checkRequired("subscriptionId", subscriptionId),
                        amount,
                        credits,
                        currency,
                        failureReason,
                        invoiceId,
                        paymentId,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): CreditAutoTopUp = apply {
                if (validated) {
                    return@apply
                }

                brandId()
                creditEntitlementId()
                creditEntitlementName()
                customerId()
                _payloadType().let {
                    if (it != JsonValue.from("CreditAutoTopUp")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                subscriptionId()
                amount()
                credits()
                currency()?.validate()
                failureReason()
                invoiceId()
                paymentId()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (brandId.asKnown() == null) 0 else 1) +
                    (if (creditEntitlementId.asKnown() == null) 0 else 1) +
                    (if (creditEntitlementName.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("CreditAutoTopUp")) 1 else 0 } +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    (if (amount.asKnown() == null) 0 else 1) +
                    (if (credits.asKnown() == null) 0 else 1) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (if (failureReason.asKnown() == null) 0 else 1) +
                    (if (invoiceId.asKnown() == null) 0 else 1) +
                    (if (paymentId.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CreditAutoTopUp &&
                    brandId == other.brandId &&
                    creditEntitlementId == other.creditEntitlementId &&
                    creditEntitlementName == other.creditEntitlementName &&
                    customerId == other.customerId &&
                    payloadType == other.payloadType &&
                    subscriptionId == other.subscriptionId &&
                    amount == other.amount &&
                    credits == other.credits &&
                    currency == other.currency &&
                    failureReason == other.failureReason &&
                    invoiceId == other.invoiceId &&
                    paymentId == other.paymentId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    brandId,
                    creditEntitlementId,
                    creditEntitlementName,
                    customerId,
                    payloadType,
                    subscriptionId,
                    amount,
                    credits,
                    currency,
                    failureReason,
                    invoiceId,
                    paymentId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CreditAutoTopUp{brandId=$brandId, creditEntitlementId=$creditEntitlementId, creditEntitlementName=$creditEntitlementName, customerId=$customerId, payloadType=$payloadType, subscriptionId=$subscriptionId, amount=$amount, credits=$credits, currency=$currency, failureReason=$failureReason, invoiceId=$invoiceId, paymentId=$paymentId, additionalProperties=$additionalProperties}"
        }

        class AbandonedCheckout
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val abandonedAt: JsonField<OffsetDateTime>,
            private val abandonmentReason: JsonField<AbandonmentReason>,
            private val brandId: JsonField<String>,
            private val customerId: JsonField<String>,
            private val payloadType: JsonValue,
            private val paymentId: JsonField<String>,
            private val status: JsonField<Status>,
            private val recoveredPaymentId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("abandoned_at")
                @ExcludeMissing
                abandonedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("abandonment_reason")
                @ExcludeMissing
                abandonmentReason: JsonField<AbandonmentReason> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<Status> = JsonMissing.of(),
                @JsonProperty("recovered_payment_id")
                @ExcludeMissing
                recoveredPaymentId: JsonField<String> = JsonMissing.of(),
            ) : this(
                abandonedAt,
                abandonmentReason,
                brandId,
                customerId,
                payloadType,
                paymentId,
                status,
                recoveredPaymentId,
                mutableMapOf(),
            )

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun abandonedAt(): OffsetDateTime = abandonedAt.getRequired("abandoned_at")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun abandonmentReason(): AbandonmentReason =
                abandonmentReason.getRequired("abandonment_reason")

            /**
             * Brand id this abandoned checkout belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("AbandonedCheckout")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun paymentId(): String = paymentId.getRequired("payment_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): Status = status.getRequired("status")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun recoveredPaymentId(): String? =
                recoveredPaymentId.getNullable("recovered_payment_id")

            /**
             * Returns the raw JSON value of [abandonedAt].
             *
             * Unlike [abandonedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("abandoned_at")
            @ExcludeMissing
            fun _abandonedAt(): JsonField<OffsetDateTime> = abandonedAt

            /**
             * Returns the raw JSON value of [abandonmentReason].
             *
             * Unlike [abandonmentReason], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("abandonment_reason")
            @ExcludeMissing
            fun _abandonmentReason(): JsonField<AbandonmentReason> = abandonmentReason

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

            /**
             * Returns the raw JSON value of [recoveredPaymentId].
             *
             * Unlike [recoveredPaymentId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("recovered_payment_id")
            @ExcludeMissing
            fun _recoveredPaymentId(): JsonField<String> = recoveredPaymentId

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
                 * Returns a mutable builder for constructing an instance of [AbandonedCheckout].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .abandonedAt()
                 * .abandonmentReason()
                 * .brandId()
                 * .customerId()
                 * .paymentId()
                 * .status()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [AbandonedCheckout]. */
            class Builder internal constructor() {

                private var abandonedAt: JsonField<OffsetDateTime>? = null
                private var abandonmentReason: JsonField<AbandonmentReason>? = null
                private var brandId: JsonField<String>? = null
                private var customerId: JsonField<String>? = null
                private var payloadType: JsonValue = JsonValue.from("AbandonedCheckout")
                private var paymentId: JsonField<String>? = null
                private var status: JsonField<Status>? = null
                private var recoveredPaymentId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(abandonedCheckout: AbandonedCheckout) = apply {
                    abandonedAt = abandonedCheckout.abandonedAt
                    abandonmentReason = abandonedCheckout.abandonmentReason
                    brandId = abandonedCheckout.brandId
                    customerId = abandonedCheckout.customerId
                    payloadType = abandonedCheckout.payloadType
                    paymentId = abandonedCheckout.paymentId
                    status = abandonedCheckout.status
                    recoveredPaymentId = abandonedCheckout.recoveredPaymentId
                    additionalProperties = abandonedCheckout.additionalProperties.toMutableMap()
                }

                fun abandonedAt(abandonedAt: OffsetDateTime) =
                    abandonedAt(JsonField.of(abandonedAt))

                /**
                 * Sets [Builder.abandonedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.abandonedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun abandonedAt(abandonedAt: JsonField<OffsetDateTime>) = apply {
                    this.abandonedAt = abandonedAt
                }

                fun abandonmentReason(abandonmentReason: AbandonmentReason) =
                    abandonmentReason(JsonField.of(abandonmentReason))

                /**
                 * Sets [Builder.abandonmentReason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.abandonmentReason] with a well-typed
                 * [AbandonmentReason] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun abandonmentReason(abandonmentReason: JsonField<AbandonmentReason>) = apply {
                    this.abandonmentReason = abandonmentReason
                }

                /** Brand id this abandoned checkout belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("AbandonedCheckout")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                fun status(status: Status) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

                fun recoveredPaymentId(recoveredPaymentId: String?) =
                    recoveredPaymentId(JsonField.ofNullable(recoveredPaymentId))

                /**
                 * Sets [Builder.recoveredPaymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.recoveredPaymentId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun recoveredPaymentId(recoveredPaymentId: JsonField<String>) = apply {
                    this.recoveredPaymentId = recoveredPaymentId
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [AbandonedCheckout].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .abandonedAt()
                 * .abandonmentReason()
                 * .brandId()
                 * .customerId()
                 * .paymentId()
                 * .status()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): AbandonedCheckout =
                    AbandonedCheckout(
                        checkRequired("abandonedAt", abandonedAt),
                        checkRequired("abandonmentReason", abandonmentReason),
                        checkRequired("brandId", brandId),
                        checkRequired("customerId", customerId),
                        payloadType,
                        checkRequired("paymentId", paymentId),
                        checkRequired("status", status),
                        recoveredPaymentId,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): AbandonedCheckout = apply {
                if (validated) {
                    return@apply
                }

                abandonedAt()
                abandonmentReason().validate()
                brandId()
                customerId()
                _payloadType().let {
                    if (it != JsonValue.from("AbandonedCheckout")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                paymentId()
                status().validate()
                recoveredPaymentId()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (abandonedAt.asKnown() == null) 0 else 1) +
                    (abandonmentReason.asKnown()?.validity() ?: 0) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("AbandonedCheckout")) 1 else 0 } +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (recoveredPaymentId.asKnown() == null) 0 else 1)

            class AbandonmentReason
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val PAYMENT_FAILED = of("payment_failed")

                    val CHECKOUT_INCOMPLETE = of("checkout_incomplete")

                    fun of(value: String) = AbandonmentReason(JsonField.of(value))
                }

                /** An enum containing [AbandonmentReason]'s known values. */
                enum class Known {
                    PAYMENT_FAILED,
                    CHECKOUT_INCOMPLETE,
                }

                /**
                 * An enum containing [AbandonmentReason]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [AbandonmentReason] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PAYMENT_FAILED,
                    CHECKOUT_INCOMPLETE,
                    /**
                     * An enum member indicating that [AbandonmentReason] was instantiated with an
                     * unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        PAYMENT_FAILED -> Value.PAYMENT_FAILED
                        CHECKOUT_INCOMPLETE -> Value.CHECKOUT_INCOMPLETE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        PAYMENT_FAILED -> Known.PAYMENT_FAILED
                        CHECKOUT_INCOMPLETE -> Known.CHECKOUT_INCOMPLETE
                        else ->
                            throw DodoPaymentsInvalidDataException(
                                "Unknown AbandonmentReason: $value"
                            )
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): AbandonmentReason = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is AbandonmentReason && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val ABANDONED = of("abandoned")

                    val RECOVERING = of("recovering")

                    val RECOVERED = of("recovered")

                    val EXHAUSTED = of("exhausted")

                    val OPTED_OUT = of("opted_out")

                    fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    ABANDONED,
                    RECOVERING,
                    RECOVERED,
                    EXHAUSTED,
                    OPTED_OUT,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    ABANDONED,
                    RECOVERING,
                    RECOVERED,
                    EXHAUSTED,
                    OPTED_OUT,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        ABANDONED -> Value.ABANDONED
                        RECOVERING -> Value.RECOVERING
                        RECOVERED -> Value.RECOVERED
                        EXHAUSTED -> Value.EXHAUSTED
                        OPTED_OUT -> Value.OPTED_OUT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        ABANDONED -> Known.ABANDONED
                        RECOVERING -> Known.RECOVERING
                        RECOVERED -> Known.RECOVERED
                        EXHAUSTED -> Known.EXHAUSTED
                        OPTED_OUT -> Known.OPTED_OUT
                        else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Status = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is AbandonedCheckout &&
                    abandonedAt == other.abandonedAt &&
                    abandonmentReason == other.abandonmentReason &&
                    brandId == other.brandId &&
                    customerId == other.customerId &&
                    payloadType == other.payloadType &&
                    paymentId == other.paymentId &&
                    status == other.status &&
                    recoveredPaymentId == other.recoveredPaymentId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    abandonedAt,
                    abandonmentReason,
                    brandId,
                    customerId,
                    payloadType,
                    paymentId,
                    status,
                    recoveredPaymentId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "AbandonedCheckout{abandonedAt=$abandonedAt, abandonmentReason=$abandonmentReason, brandId=$brandId, customerId=$customerId, payloadType=$payloadType, paymentId=$paymentId, status=$status, recoveredPaymentId=$recoveredPaymentId, additionalProperties=$additionalProperties}"
        }

        class DunningAttempt
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val brandId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val customerId: JsonField<String>,
            private val payloadType: JsonValue,
            private val status: JsonField<Status>,
            private val subscriptionId: JsonField<String>,
            private val triggerState: JsonField<TriggerState>,
            private val paymentId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<Status> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("trigger_state")
                @ExcludeMissing
                triggerState: JsonField<TriggerState> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
            ) : this(
                brandId,
                createdAt,
                customerId,
                payloadType,
                status,
                subscriptionId,
                triggerState,
                paymentId,
                mutableMapOf(),
            )

            /**
             * Brand id this dunning attempt belongs to
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("DunningAttempt")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): Status = status.getRequired("status")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionId(): String = subscriptionId.getRequired("subscription_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun triggerState(): TriggerState = triggerState.getRequired("trigger_state")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentId(): String? = paymentId.getNullable("payment_id")

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

            /**
             * Returns the raw JSON value of [triggerState].
             *
             * Unlike [triggerState], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("trigger_state")
            @ExcludeMissing
            fun _triggerState(): JsonField<TriggerState> = triggerState

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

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
                 * Returns a mutable builder for constructing an instance of [DunningAttempt].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .createdAt()
                 * .customerId()
                 * .status()
                 * .subscriptionId()
                 * .triggerState()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [DunningAttempt]. */
            class Builder internal constructor() {

                private var brandId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var customerId: JsonField<String>? = null
                private var payloadType: JsonValue = JsonValue.from("DunningAttempt")
                private var status: JsonField<Status>? = null
                private var subscriptionId: JsonField<String>? = null
                private var triggerState: JsonField<TriggerState>? = null
                private var paymentId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(dunningAttempt: DunningAttempt) = apply {
                    brandId = dunningAttempt.brandId
                    createdAt = dunningAttempt.createdAt
                    customerId = dunningAttempt.customerId
                    payloadType = dunningAttempt.payloadType
                    status = dunningAttempt.status
                    subscriptionId = dunningAttempt.subscriptionId
                    triggerState = dunningAttempt.triggerState
                    paymentId = dunningAttempt.paymentId
                    additionalProperties = dunningAttempt.additionalProperties.toMutableMap()
                }

                /** Brand id this dunning attempt belongs to */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("DunningAttempt")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun status(status: Status) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

                fun subscriptionId(subscriptionId: String) =
                    subscriptionId(JsonField.of(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                fun triggerState(triggerState: TriggerState) =
                    triggerState(JsonField.of(triggerState))

                /**
                 * Sets [Builder.triggerState] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.triggerState] with a well-typed [TriggerState]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun triggerState(triggerState: JsonField<TriggerState>) = apply {
                    this.triggerState = triggerState
                }

                fun paymentId(paymentId: String?) = paymentId(JsonField.ofNullable(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [DunningAttempt].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .brandId()
                 * .createdAt()
                 * .customerId()
                 * .status()
                 * .subscriptionId()
                 * .triggerState()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): DunningAttempt =
                    DunningAttempt(
                        checkRequired("brandId", brandId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("customerId", customerId),
                        payloadType,
                        checkRequired("status", status),
                        checkRequired("subscriptionId", subscriptionId),
                        checkRequired("triggerState", triggerState),
                        paymentId,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): DunningAttempt = apply {
                if (validated) {
                    return@apply
                }

                brandId()
                createdAt()
                customerId()
                _payloadType().let {
                    if (it != JsonValue.from("DunningAttempt")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                status().validate()
                subscriptionId()
                triggerState().validate()
                paymentId()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (brandId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("DunningAttempt")) 1 else 0 } +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    (triggerState.asKnown()?.validity() ?: 0) +
                    (if (paymentId.asKnown() == null) 0 else 1)

            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val RECOVERING = of("recovering")

                    val RECOVERED = of("recovered")

                    val EXHAUSTED = of("exhausted")

                    fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    RECOVERING,
                    RECOVERED,
                    EXHAUSTED,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    RECOVERING,
                    RECOVERED,
                    EXHAUSTED,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        RECOVERING -> Value.RECOVERING
                        RECOVERED -> Value.RECOVERED
                        EXHAUSTED -> Value.EXHAUSTED
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        RECOVERING -> Known.RECOVERING
                        RECOVERED -> Known.RECOVERED
                        EXHAUSTED -> Known.EXHAUSTED
                        else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Status = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            class TriggerState
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val ON_HOLD = of("on_hold")

                    val CANCELLED = of("cancelled")

                    val PAST_DUE = of("past_due")

                    fun of(value: String) = TriggerState(JsonField.of(value))
                }

                /** An enum containing [TriggerState]'s known values. */
                enum class Known {
                    ON_HOLD,
                    CANCELLED,
                    PAST_DUE,
                }

                /**
                 * An enum containing [TriggerState]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [TriggerState] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    ON_HOLD,
                    CANCELLED,
                    PAST_DUE,
                    /**
                     * An enum member indicating that [TriggerState] was instantiated with an
                     * unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        ON_HOLD -> Value.ON_HOLD
                        CANCELLED -> Value.CANCELLED
                        PAST_DUE -> Value.PAST_DUE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        ON_HOLD -> Known.ON_HOLD
                        CANCELLED -> Known.CANCELLED
                        PAST_DUE -> Known.PAST_DUE
                        else ->
                            throw DodoPaymentsInvalidDataException("Unknown TriggerState: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): TriggerState = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is TriggerState && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DunningAttempt &&
                    brandId == other.brandId &&
                    createdAt == other.createdAt &&
                    customerId == other.customerId &&
                    payloadType == other.payloadType &&
                    status == other.status &&
                    subscriptionId == other.subscriptionId &&
                    triggerState == other.triggerState &&
                    paymentId == other.paymentId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    brandId,
                    createdAt,
                    customerId,
                    payloadType,
                    status,
                    subscriptionId,
                    triggerState,
                    paymentId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DunningAttempt{brandId=$brandId, createdAt=$createdAt, customerId=$customerId, payloadType=$payloadType, status=$status, subscriptionId=$subscriptionId, triggerState=$triggerState, paymentId=$paymentId, additionalProperties=$additionalProperties}"
        }

        /**
         * Detailed view of a single entitlement grant: who it's for, its lifecycle state, and any
         * integration-specific delivery payload.
         */
        class EntitlementGrant
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val brandId: JsonField<String>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val customerId: JsonField<String>,
            private val entitlementId: JsonField<String>,
            private val integrationType: JsonField<EntitlementIntegrationType>,
            private val metadata: JsonField<Metadata>,
            private val status:
                JsonField<com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status>,
            private val updatedAt: JsonField<OffsetDateTime>,
            private val deliveredAt: JsonField<OffsetDateTime>,
            private val digitalProductDelivery: JsonField<DigitalProductDelivery>,
            private val errorCode: JsonField<String>,
            private val errorMessage: JsonField<String>,
            private val feature: JsonField<Feature>,
            private val licenseKey: JsonField<LicenseKeyGrant>,
            private val oauthExpiresAt: JsonField<OffsetDateTime>,
            private val oauthUrl: JsonField<String>,
            private val paymentId: JsonField<String>,
            private val revocationReason: JsonField<String>,
            private val revokedAt: JsonField<OffsetDateTime>,
            private val subscriptionId: JsonField<String>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("brand_id")
                @ExcludeMissing
                brandId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("customer_id")
                @ExcludeMissing
                customerId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("entitlement_id")
                @ExcludeMissing
                entitlementId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("integration_type")
                @ExcludeMissing
                integrationType: JsonField<EntitlementIntegrationType> = JsonMissing.of(),
                @JsonProperty("metadata")
                @ExcludeMissing
                metadata: JsonField<Metadata> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status:
                    JsonField<
                        com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status
                    > =
                    JsonMissing.of(),
                @JsonProperty("updated_at")
                @ExcludeMissing
                updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("delivered_at")
                @ExcludeMissing
                deliveredAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("digital_product_delivery")
                @ExcludeMissing
                digitalProductDelivery: JsonField<DigitalProductDelivery> = JsonMissing.of(),
                @JsonProperty("error_code")
                @ExcludeMissing
                errorCode: JsonField<String> = JsonMissing.of(),
                @JsonProperty("error_message")
                @ExcludeMissing
                errorMessage: JsonField<String> = JsonMissing.of(),
                @JsonProperty("feature")
                @ExcludeMissing
                feature: JsonField<Feature> = JsonMissing.of(),
                @JsonProperty("license_key")
                @ExcludeMissing
                licenseKey: JsonField<LicenseKeyGrant> = JsonMissing.of(),
                @JsonProperty("oauth_expires_at")
                @ExcludeMissing
                oauthExpiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("oauth_url")
                @ExcludeMissing
                oauthUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_id")
                @ExcludeMissing
                paymentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("revocation_reason")
                @ExcludeMissing
                revocationReason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("revoked_at")
                @ExcludeMissing
                revokedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("subscription_id")
                @ExcludeMissing
                subscriptionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                id,
                brandId,
                businessId,
                createdAt,
                customerId,
                entitlementId,
                integrationType,
                metadata,
                status,
                updatedAt,
                deliveredAt,
                digitalProductDelivery,
                errorCode,
                errorMessage,
                feature,
                licenseKey,
                oauthExpiresAt,
                oauthUrl,
                paymentId,
                revocationReason,
                revokedAt,
                subscriptionId,
                payloadType,
                mutableMapOf(),
            )

            fun toEntitlementGrant(): EntitlementGrant =
                EntitlementGrant.builder()
                    .id(id)
                    .brandId(brandId)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .customerId(customerId)
                    .entitlementId(entitlementId)
                    .integrationType(integrationType)
                    .metadata(metadata)
                    .status(status)
                    .updatedAt(updatedAt)
                    .deliveredAt(deliveredAt)
                    .digitalProductDelivery(digitalProductDelivery)
                    .errorCode(errorCode)
                    .errorMessage(errorMessage)
                    .feature(feature)
                    .licenseKey(licenseKey)
                    .oauthExpiresAt(oauthExpiresAt)
                    .oauthUrl(oauthUrl)
                    .paymentId(paymentId)
                    .revocationReason(revocationReason)
                    .revokedAt(revokedAt)
                    .subscriptionId(subscriptionId)
                    .build()

            /**
             * Unique identifier of the grant.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * Brand id this grant belongs to.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun brandId(): String = brandId.getRequired("brand_id")

            /**
             * Identifier of the business that owns the grant.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * Timestamp when the grant was created.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * Identifier of the customer the grant was issued to.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customerId(): String = customerId.getRequired("customer_id")

            /**
             * Identifier of the entitlement this grant was issued from.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun entitlementId(): String = entitlementId.getRequired("entitlement_id")

            /**
             * The integration type of the grant's entitlement (e.g. `license_key`).
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun integrationType(): EntitlementIntegrationType =
                integrationType.getRequired("integration_type")

            /**
             * Arbitrary key-value metadata recorded on the grant.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun metadata(): Metadata = metadata.getRequired("metadata")

            /**
             * Lifecycle status of the grant.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status =
                status.getRequired("status")

            /**
             * Timestamp when the grant was last modified.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

            /**
             * Timestamp when the grant transitioned to `delivered`, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun deliveredAt(): OffsetDateTime? = deliveredAt.getNullable("delivered_at")

            /**
             * Digital-product-delivery payload, present when the entitlement integration is
             * `digital_files`.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun digitalProductDelivery(): DigitalProductDelivery? =
                digitalProductDelivery.getNullable("digital_product_delivery")

            /**
             * Machine-readable code reported when delivery failed, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun errorCode(): String? = errorCode.getNullable("error_code")

            /**
             * Human-readable message reported when delivery failed, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun errorMessage(): String? = errorMessage.getNullable("error_message")

            /**
             * Typed feature payload, present only when the entitlement integration is
             * `feature_flag`; `null` for every other integration type.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun feature(): Feature? = feature.getNullable("feature")

            /**
             * License-key delivery payload, present when the entitlement integration is
             * `license_key`.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun licenseKey(): LicenseKeyGrant? = licenseKey.getNullable("license_key")

            /**
             * Timestamp when `oauth_url` stops being valid, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun oauthExpiresAt(): OffsetDateTime? = oauthExpiresAt.getNullable("oauth_expires_at")

            /**
             * Customer-facing OAuth URL for OAuth-style integrations. Populated during the
             * customer-portal accept flow; `null` until the customer completes that step, and on
             * grants for non-OAuth integrations.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun oauthUrl(): String? = oauthUrl.getNullable("oauth_url")

            /**
             * Identifier of the payment that triggered this grant, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentId(): String? = paymentId.getNullable("payment_id")

            /**
             * Reason recorded when the grant was revoked, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun revocationReason(): String? = revocationReason.getNullable("revocation_reason")

            /**
             * Timestamp when the grant transitioned to `revoked`, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun revokedAt(): OffsetDateTime? = revokedAt.getNullable("revoked_at")

            /**
             * Identifier of the subscription that triggered this grant, when applicable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun subscriptionId(): String? = subscriptionId.getNullable("subscription_id")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("EntitlementGrant")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [brandId].
             *
             * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [customerId].
             *
             * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer_id")
            @ExcludeMissing
            fun _customerId(): JsonField<String> = customerId

            /**
             * Returns the raw JSON value of [entitlementId].
             *
             * Unlike [entitlementId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("entitlement_id")
            @ExcludeMissing
            fun _entitlementId(): JsonField<String> = entitlementId

            /**
             * Returns the raw JSON value of [integrationType].
             *
             * Unlike [integrationType], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("integration_type")
            @ExcludeMissing
            fun _integrationType(): JsonField<EntitlementIntegrationType> = integrationType

            /**
             * Returns the raw JSON value of [metadata].
             *
             * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("metadata")
            @ExcludeMissing
            fun _metadata(): JsonField<Metadata> = metadata

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status")
            @ExcludeMissing
            fun _status():
                JsonField<com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status> =
                status

            /**
             * Returns the raw JSON value of [updatedAt].
             *
             * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("updated_at")
            @ExcludeMissing
            fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

            /**
             * Returns the raw JSON value of [deliveredAt].
             *
             * Unlike [deliveredAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("delivered_at")
            @ExcludeMissing
            fun _deliveredAt(): JsonField<OffsetDateTime> = deliveredAt

            /**
             * Returns the raw JSON value of [digitalProductDelivery].
             *
             * Unlike [digitalProductDelivery], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("digital_product_delivery")
            @ExcludeMissing
            fun _digitalProductDelivery(): JsonField<DigitalProductDelivery> =
                digitalProductDelivery

            /**
             * Returns the raw JSON value of [errorCode].
             *
             * Unlike [errorCode], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("error_code")
            @ExcludeMissing
            fun _errorCode(): JsonField<String> = errorCode

            /**
             * Returns the raw JSON value of [errorMessage].
             *
             * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("error_message")
            @ExcludeMissing
            fun _errorMessage(): JsonField<String> = errorMessage

            /**
             * Returns the raw JSON value of [feature].
             *
             * Unlike [feature], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("feature") @ExcludeMissing fun _feature(): JsonField<Feature> = feature

            /**
             * Returns the raw JSON value of [licenseKey].
             *
             * Unlike [licenseKey], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("license_key")
            @ExcludeMissing
            fun _licenseKey(): JsonField<LicenseKeyGrant> = licenseKey

            /**
             * Returns the raw JSON value of [oauthExpiresAt].
             *
             * Unlike [oauthExpiresAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("oauth_expires_at")
            @ExcludeMissing
            fun _oauthExpiresAt(): JsonField<OffsetDateTime> = oauthExpiresAt

            /**
             * Returns the raw JSON value of [oauthUrl].
             *
             * Unlike [oauthUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("oauth_url") @ExcludeMissing fun _oauthUrl(): JsonField<String> = oauthUrl

            /**
             * Returns the raw JSON value of [paymentId].
             *
             * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payment_id")
            @ExcludeMissing
            fun _paymentId(): JsonField<String> = paymentId

            /**
             * Returns the raw JSON value of [revocationReason].
             *
             * Unlike [revocationReason], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("revocation_reason")
            @ExcludeMissing
            fun _revocationReason(): JsonField<String> = revocationReason

            /**
             * Returns the raw JSON value of [revokedAt].
             *
             * Unlike [revokedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("revoked_at")
            @ExcludeMissing
            fun _revokedAt(): JsonField<OffsetDateTime> = revokedAt

            /**
             * Returns the raw JSON value of [subscriptionId].
             *
             * Unlike [subscriptionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_id")
            @ExcludeMissing
            fun _subscriptionId(): JsonField<String> = subscriptionId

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
                 * Returns a mutable builder for constructing an instance of [EntitlementGrant].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customerId()
                 * .entitlementId()
                 * .integrationType()
                 * .metadata()
                 * .status()
                 * .updatedAt()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [EntitlementGrant]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var brandId: JsonField<String>? = null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var customerId: JsonField<String>? = null
                private var entitlementId: JsonField<String>? = null
                private var integrationType: JsonField<EntitlementIntegrationType>? = null
                private var metadata: JsonField<Metadata>? = null
                private var status:
                    JsonField<
                        com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status
                    >? =
                    null
                private var updatedAt: JsonField<OffsetDateTime>? = null
                private var deliveredAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var digitalProductDelivery: JsonField<DigitalProductDelivery> =
                    JsonMissing.of()
                private var errorCode: JsonField<String> = JsonMissing.of()
                private var errorMessage: JsonField<String> = JsonMissing.of()
                private var feature: JsonField<Feature> = JsonMissing.of()
                private var licenseKey: JsonField<LicenseKeyGrant> = JsonMissing.of()
                private var oauthExpiresAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var oauthUrl: JsonField<String> = JsonMissing.of()
                private var paymentId: JsonField<String> = JsonMissing.of()
                private var revocationReason: JsonField<String> = JsonMissing.of()
                private var revokedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var subscriptionId: JsonField<String> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("EntitlementGrant")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(entitlementGrant: EntitlementGrant) = apply {
                    id = entitlementGrant.id
                    brandId = entitlementGrant.brandId
                    businessId = entitlementGrant.businessId
                    createdAt = entitlementGrant.createdAt
                    customerId = entitlementGrant.customerId
                    entitlementId = entitlementGrant.entitlementId
                    integrationType = entitlementGrant.integrationType
                    metadata = entitlementGrant.metadata
                    status = entitlementGrant.status
                    updatedAt = entitlementGrant.updatedAt
                    deliveredAt = entitlementGrant.deliveredAt
                    digitalProductDelivery = entitlementGrant.digitalProductDelivery
                    errorCode = entitlementGrant.errorCode
                    errorMessage = entitlementGrant.errorMessage
                    feature = entitlementGrant.feature
                    licenseKey = entitlementGrant.licenseKey
                    oauthExpiresAt = entitlementGrant.oauthExpiresAt
                    oauthUrl = entitlementGrant.oauthUrl
                    paymentId = entitlementGrant.paymentId
                    revocationReason = entitlementGrant.revocationReason
                    revokedAt = entitlementGrant.revokedAt
                    subscriptionId = entitlementGrant.subscriptionId
                    payloadType = entitlementGrant.payloadType
                    additionalProperties = entitlementGrant.additionalProperties.toMutableMap()
                }

                /** Unique identifier of the grant. */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /** Brand id this grant belongs to. */
                fun brandId(brandId: String) = brandId(JsonField.of(brandId))

                /**
                 * Sets [Builder.brandId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.brandId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

                /** Identifier of the business that owns the grant. */
                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                /** Timestamp when the grant was created. */
                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /** Identifier of the customer the grant was issued to. */
                fun customerId(customerId: String) = customerId(JsonField.of(customerId))

                /**
                 * Sets [Builder.customerId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customerId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun customerId(customerId: JsonField<String>) = apply {
                    this.customerId = customerId
                }

                /** Identifier of the entitlement this grant was issued from. */
                fun entitlementId(entitlementId: String) =
                    entitlementId(JsonField.of(entitlementId))

                /**
                 * Sets [Builder.entitlementId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.entitlementId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun entitlementId(entitlementId: JsonField<String>) = apply {
                    this.entitlementId = entitlementId
                }

                /** The integration type of the grant's entitlement (e.g. `license_key`). */
                fun integrationType(integrationType: EntitlementIntegrationType) =
                    integrationType(JsonField.of(integrationType))

                /**
                 * Sets [Builder.integrationType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.integrationType] with a well-typed
                 * [EntitlementIntegrationType] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun integrationType(integrationType: JsonField<EntitlementIntegrationType>) =
                    apply {
                        this.integrationType = integrationType
                    }

                /** Arbitrary key-value metadata recorded on the grant. */
                fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

                /**
                 * Sets [Builder.metadata] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metadata] with a well-typed [Metadata] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

                /** Lifecycle status of the grant. */
                fun status(
                    status: com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status
                ) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed
                 * [EntitlementGrant.Status] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun status(
                    status:
                        JsonField<
                            com.dodopayments.api.models.entitlements.grants.EntitlementGrant.Status
                        >
                ) = apply { this.status = status }

                /** Timestamp when the grant was last modified. */
                fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

                /**
                 * Sets [Builder.updatedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply {
                    this.updatedAt = updatedAt
                }

                /** Timestamp when the grant transitioned to `delivered`, when applicable. */
                fun deliveredAt(deliveredAt: OffsetDateTime?) =
                    deliveredAt(JsonField.ofNullable(deliveredAt))

                /**
                 * Sets [Builder.deliveredAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deliveredAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun deliveredAt(deliveredAt: JsonField<OffsetDateTime>) = apply {
                    this.deliveredAt = deliveredAt
                }

                /**
                 * Digital-product-delivery payload, present when the entitlement integration is
                 * `digital_files`.
                 */
                fun digitalProductDelivery(digitalProductDelivery: DigitalProductDelivery?) =
                    digitalProductDelivery(JsonField.ofNullable(digitalProductDelivery))

                /**
                 * Sets [Builder.digitalProductDelivery] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.digitalProductDelivery] with a well-typed
                 * [DigitalProductDelivery] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun digitalProductDelivery(
                    digitalProductDelivery: JsonField<DigitalProductDelivery>
                ) = apply { this.digitalProductDelivery = digitalProductDelivery }

                /** Machine-readable code reported when delivery failed, when applicable. */
                fun errorCode(errorCode: String?) = errorCode(JsonField.ofNullable(errorCode))

                /**
                 * Sets [Builder.errorCode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.errorCode] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun errorCode(errorCode: JsonField<String>) = apply { this.errorCode = errorCode }

                /** Human-readable message reported when delivery failed, when applicable. */
                fun errorMessage(errorMessage: String?) =
                    errorMessage(JsonField.ofNullable(errorMessage))

                /**
                 * Sets [Builder.errorMessage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.errorMessage] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun errorMessage(errorMessage: JsonField<String>) = apply {
                    this.errorMessage = errorMessage
                }

                /**
                 * Typed feature payload, present only when the entitlement integration is
                 * `feature_flag`; `null` for every other integration type.
                 */
                fun feature(feature: Feature?) = feature(JsonField.ofNullable(feature))

                /**
                 * Sets [Builder.feature] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.feature] with a well-typed [Feature] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun feature(feature: JsonField<Feature>) = apply { this.feature = feature }

                /**
                 * License-key delivery payload, present when the entitlement integration is
                 * `license_key`.
                 */
                fun licenseKey(licenseKey: LicenseKeyGrant?) =
                    licenseKey(JsonField.ofNullable(licenseKey))

                /**
                 * Sets [Builder.licenseKey] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.licenseKey] with a well-typed [LicenseKeyGrant]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun licenseKey(licenseKey: JsonField<LicenseKeyGrant>) = apply {
                    this.licenseKey = licenseKey
                }

                /** Timestamp when `oauth_url` stops being valid, when applicable. */
                fun oauthExpiresAt(oauthExpiresAt: OffsetDateTime?) =
                    oauthExpiresAt(JsonField.ofNullable(oauthExpiresAt))

                /**
                 * Sets [Builder.oauthExpiresAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.oauthExpiresAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun oauthExpiresAt(oauthExpiresAt: JsonField<OffsetDateTime>) = apply {
                    this.oauthExpiresAt = oauthExpiresAt
                }

                /**
                 * Customer-facing OAuth URL for OAuth-style integrations. Populated during the
                 * customer-portal accept flow; `null` until the customer completes that step, and
                 * on grants for non-OAuth integrations.
                 */
                fun oauthUrl(oauthUrl: String?) = oauthUrl(JsonField.ofNullable(oauthUrl))

                /**
                 * Sets [Builder.oauthUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.oauthUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun oauthUrl(oauthUrl: JsonField<String>) = apply { this.oauthUrl = oauthUrl }

                /** Identifier of the payment that triggered this grant, when applicable. */
                fun paymentId(paymentId: String?) = paymentId(JsonField.ofNullable(paymentId))

                /**
                 * Sets [Builder.paymentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

                /** Reason recorded when the grant was revoked, when applicable. */
                fun revocationReason(revocationReason: String?) =
                    revocationReason(JsonField.ofNullable(revocationReason))

                /**
                 * Sets [Builder.revocationReason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.revocationReason] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun revocationReason(revocationReason: JsonField<String>) = apply {
                    this.revocationReason = revocationReason
                }

                /** Timestamp when the grant transitioned to `revoked`, when applicable. */
                fun revokedAt(revokedAt: OffsetDateTime?) =
                    revokedAt(JsonField.ofNullable(revokedAt))

                /**
                 * Sets [Builder.revokedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.revokedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun revokedAt(revokedAt: JsonField<OffsetDateTime>) = apply {
                    this.revokedAt = revokedAt
                }

                /** Identifier of the subscription that triggered this grant, when applicable. */
                fun subscriptionId(subscriptionId: String?) =
                    subscriptionId(JsonField.ofNullable(subscriptionId))

                /**
                 * Sets [Builder.subscriptionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subscriptionId(subscriptionId: JsonField<String>) = apply {
                    this.subscriptionId = subscriptionId
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("EntitlementGrant")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [EntitlementGrant].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .id()
                 * .brandId()
                 * .businessId()
                 * .createdAt()
                 * .customerId()
                 * .entitlementId()
                 * .integrationType()
                 * .metadata()
                 * .status()
                 * .updatedAt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): EntitlementGrant =
                    EntitlementGrant(
                        checkRequired("id", id),
                        checkRequired("brandId", brandId),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("customerId", customerId),
                        checkRequired("entitlementId", entitlementId),
                        checkRequired("integrationType", integrationType),
                        checkRequired("metadata", metadata),
                        checkRequired("status", status),
                        checkRequired("updatedAt", updatedAt),
                        deliveredAt,
                        digitalProductDelivery,
                        errorCode,
                        errorMessage,
                        feature,
                        licenseKey,
                        oauthExpiresAt,
                        oauthUrl,
                        paymentId,
                        revocationReason,
                        revokedAt,
                        subscriptionId,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): EntitlementGrant = apply {
                if (validated) {
                    return@apply
                }

                id()
                brandId()
                businessId()
                createdAt()
                customerId()
                entitlementId()
                integrationType().validate()
                metadata().validate()
                status().validate()
                updatedAt()
                deliveredAt()
                digitalProductDelivery()?.validate()
                errorCode()
                errorMessage()
                feature()?.validate()
                licenseKey()?.validate()
                oauthExpiresAt()
                oauthUrl()
                paymentId()
                revocationReason()
                revokedAt()
                subscriptionId()
                _payloadType().let {
                    if (it != JsonValue.from("EntitlementGrant")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (id.asKnown() == null) 0 else 1) +
                    (if (brandId.asKnown() == null) 0 else 1) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (customerId.asKnown() == null) 0 else 1) +
                    (if (entitlementId.asKnown() == null) 0 else 1) +
                    (integrationType.asKnown()?.validity() ?: 0) +
                    (metadata.asKnown()?.validity() ?: 0) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (updatedAt.asKnown() == null) 0 else 1) +
                    (if (deliveredAt.asKnown() == null) 0 else 1) +
                    (digitalProductDelivery.asKnown()?.validity() ?: 0) +
                    (if (errorCode.asKnown() == null) 0 else 1) +
                    (if (errorMessage.asKnown() == null) 0 else 1) +
                    (feature.asKnown()?.validity() ?: 0) +
                    (licenseKey.asKnown()?.validity() ?: 0) +
                    (if (oauthExpiresAt.asKnown() == null) 0 else 1) +
                    (if (oauthUrl.asKnown() == null) 0 else 1) +
                    (if (paymentId.asKnown() == null) 0 else 1) +
                    (if (revocationReason.asKnown() == null) 0 else 1) +
                    (if (revokedAt.asKnown() == null) 0 else 1) +
                    (if (subscriptionId.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("EntitlementGrant")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EntitlementGrant &&
                    id == other.id &&
                    brandId == other.brandId &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    customerId == other.customerId &&
                    entitlementId == other.entitlementId &&
                    integrationType == other.integrationType &&
                    metadata == other.metadata &&
                    status == other.status &&
                    updatedAt == other.updatedAt &&
                    deliveredAt == other.deliveredAt &&
                    digitalProductDelivery == other.digitalProductDelivery &&
                    errorCode == other.errorCode &&
                    errorMessage == other.errorMessage &&
                    feature == other.feature &&
                    licenseKey == other.licenseKey &&
                    oauthExpiresAt == other.oauthExpiresAt &&
                    oauthUrl == other.oauthUrl &&
                    paymentId == other.paymentId &&
                    revocationReason == other.revocationReason &&
                    revokedAt == other.revokedAt &&
                    subscriptionId == other.subscriptionId &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    brandId,
                    businessId,
                    createdAt,
                    customerId,
                    entitlementId,
                    integrationType,
                    metadata,
                    status,
                    updatedAt,
                    deliveredAt,
                    digitalProductDelivery,
                    errorCode,
                    errorMessage,
                    feature,
                    licenseKey,
                    oauthExpiresAt,
                    oauthUrl,
                    paymentId,
                    revocationReason,
                    revokedAt,
                    subscriptionId,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "EntitlementGrant{id=$id, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, customerId=$customerId, entitlementId=$entitlementId, integrationType=$integrationType, metadata=$metadata, status=$status, updatedAt=$updatedAt, deliveredAt=$deliveredAt, digitalProductDelivery=$digitalProductDelivery, errorCode=$errorCode, errorMessage=$errorMessage, feature=$feature, licenseKey=$licenseKey, oauthExpiresAt=$oauthExpiresAt, oauthUrl=$oauthUrl, paymentId=$paymentId, revocationReason=$revocationReason, revokedAt=$revokedAt, subscriptionId=$subscriptionId, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        /** An invoice-led invoice. Every read and every `invoice.*` webhook uses this schema. */
        class Invoice
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowedActions:
                JsonField<List<com.dodopayments.api.models.invoices.Invoice.AllowedAction>>,
            private val amountDue: JsonField<Long>,
            private val amountPaid: JsonField<Long>,
            private val amountRefunded: JsonField<Long>,
            private val billingMode:
                JsonField<com.dodopayments.api.models.invoices.Invoice.BillingMode>,
            private val businessId: JsonField<String>,
            private val createdAt: JsonField<OffsetDateTime>,
            private val credits: JsonField<Long>,
            private val currency: JsonField<Currency>,
            private val customer: JsonField<com.dodopayments.api.models.invoices.Invoice.Customer>,
            private val discountIds: JsonField<List<String>>,
            private val editableFields:
                JsonField<List<com.dodopayments.api.models.invoices.Invoice.EditableField>>,
            private val frequency:
                JsonField<com.dodopayments.api.models.invoices.Invoice.Frequency>,
            private val invoiceId: JsonField<String>,
            private val metadata: JsonValue,
            private val refundIds: JsonField<List<String>>,
            private val retryCount: JsonField<Int>,
            private val reviewRequired: JsonField<Boolean>,
            private val rowVersion: JsonField<Long>,
            private val status: JsonField<InvoiceStatus>,
            private val subscriptionIds: JsonField<List<String>>,
            private val tags: JsonField<List<com.dodopayments.api.models.invoices.Invoice.Tag>>,
            private val tax: JsonField<Int>,
            private val totalAmount: JsonField<Int>,
            private val collectionMethod: JsonField<CollectionMethod>,
            private val dueAt: JsonField<OffsetDateTime>,
            private val dunningState: JsonField<DunningState>,
            private val finalizedAt: JsonField<OffsetDateTime>,
            private val hostedUrl: JsonField<String>,
            private val lines: JsonField<List<InvoiceLine>>,
            private val memo: JsonField<String>,
            private val nextReminderAt: JsonField<OffsetDateTime>,
            private val nextRetryAt: JsonField<OffsetDateTime>,
            private val paymentMethodId: JsonField<String>,
            private val paymentTermsDays: JsonField<Int>,
            private val payments:
                JsonField<List<com.dodopayments.api.models.invoices.Invoice.Payment>>,
            private val pdfUrl: JsonField<String>,
            private val reminderSettings:
                JsonField<com.dodopayments.api.models.invoices.Invoice.ReminderSettings>,
            private val reviewDeadline: JsonField<OffsetDateTime>,
            private val sentAt: JsonField<OffsetDateTime>,
            private val payloadType: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed_actions")
                @ExcludeMissing
                allowedActions:
                    JsonField<List<com.dodopayments.api.models.invoices.Invoice.AllowedAction>> =
                    JsonMissing.of(),
                @JsonProperty("amount_due")
                @ExcludeMissing
                amountDue: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("amount_paid")
                @ExcludeMissing
                amountPaid: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("amount_refunded")
                @ExcludeMissing
                amountRefunded: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("billing_mode")
                @ExcludeMissing
                billingMode: JsonField<com.dodopayments.api.models.invoices.Invoice.BillingMode> =
                    JsonMissing.of(),
                @JsonProperty("business_id")
                @ExcludeMissing
                businessId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("created_at")
                @ExcludeMissing
                createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("credits")
                @ExcludeMissing
                credits: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<Currency> = JsonMissing.of(),
                @JsonProperty("customer")
                @ExcludeMissing
                customer: JsonField<com.dodopayments.api.models.invoices.Invoice.Customer> =
                    JsonMissing.of(),
                @JsonProperty("discount_ids")
                @ExcludeMissing
                discountIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("editable_fields")
                @ExcludeMissing
                editableFields:
                    JsonField<List<com.dodopayments.api.models.invoices.Invoice.EditableField>> =
                    JsonMissing.of(),
                @JsonProperty("frequency")
                @ExcludeMissing
                frequency: JsonField<com.dodopayments.api.models.invoices.Invoice.Frequency> =
                    JsonMissing.of(),
                @JsonProperty("invoice_id")
                @ExcludeMissing
                invoiceId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("metadata") @ExcludeMissing metadata: JsonValue = JsonMissing.of(),
                @JsonProperty("refund_ids")
                @ExcludeMissing
                refundIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("retry_count")
                @ExcludeMissing
                retryCount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("review_required")
                @ExcludeMissing
                reviewRequired: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("row_version")
                @ExcludeMissing
                rowVersion: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<InvoiceStatus> = JsonMissing.of(),
                @JsonProperty("subscription_ids")
                @ExcludeMissing
                subscriptionIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("tags")
                @ExcludeMissing
                tags: JsonField<List<com.dodopayments.api.models.invoices.Invoice.Tag>> =
                    JsonMissing.of(),
                @JsonProperty("tax") @ExcludeMissing tax: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("total_amount")
                @ExcludeMissing
                totalAmount: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("collection_method")
                @ExcludeMissing
                collectionMethod: JsonField<CollectionMethod> = JsonMissing.of(),
                @JsonProperty("due_at")
                @ExcludeMissing
                dueAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("dunning_state")
                @ExcludeMissing
                dunningState: JsonField<DunningState> = JsonMissing.of(),
                @JsonProperty("finalized_at")
                @ExcludeMissing
                finalizedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("hosted_url")
                @ExcludeMissing
                hostedUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("lines")
                @ExcludeMissing
                lines: JsonField<List<InvoiceLine>> = JsonMissing.of(),
                @JsonProperty("memo") @ExcludeMissing memo: JsonField<String> = JsonMissing.of(),
                @JsonProperty("next_reminder_at")
                @ExcludeMissing
                nextReminderAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("next_retry_at")
                @ExcludeMissing
                nextRetryAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payment_method_id")
                @ExcludeMissing
                paymentMethodId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payment_terms_days")
                @ExcludeMissing
                paymentTermsDays: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("payments")
                @ExcludeMissing
                payments: JsonField<List<com.dodopayments.api.models.invoices.Invoice.Payment>> =
                    JsonMissing.of(),
                @JsonProperty("pdf_url")
                @ExcludeMissing
                pdfUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("reminder_settings")
                @ExcludeMissing
                reminderSettings:
                    JsonField<com.dodopayments.api.models.invoices.Invoice.ReminderSettings> =
                    JsonMissing.of(),
                @JsonProperty("review_deadline")
                @ExcludeMissing
                reviewDeadline: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("sent_at")
                @ExcludeMissing
                sentAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
            ) : this(
                allowedActions,
                amountDue,
                amountPaid,
                amountRefunded,
                billingMode,
                businessId,
                createdAt,
                credits,
                currency,
                customer,
                discountIds,
                editableFields,
                frequency,
                invoiceId,
                metadata,
                refundIds,
                retryCount,
                reviewRequired,
                rowVersion,
                status,
                subscriptionIds,
                tags,
                tax,
                totalAmount,
                collectionMethod,
                dueAt,
                dunningState,
                finalizedAt,
                hostedUrl,
                lines,
                memo,
                nextReminderAt,
                nextRetryAt,
                paymentMethodId,
                paymentTermsDays,
                payments,
                pdfUrl,
                reminderSettings,
                reviewDeadline,
                sentAt,
                payloadType,
                mutableMapOf(),
            )

            fun toInvoice(): Invoice =
                Invoice.builder()
                    .allowedActions(allowedActions)
                    .amountDue(amountDue)
                    .amountPaid(amountPaid)
                    .amountRefunded(amountRefunded)
                    .billingMode(billingMode)
                    .businessId(businessId)
                    .createdAt(createdAt)
                    .credits(credits)
                    .currency(currency)
                    .customer(customer)
                    .discountIds(discountIds)
                    .editableFields(editableFields)
                    .frequency(frequency)
                    .invoiceId(invoiceId)
                    .metadata(metadata)
                    .refundIds(refundIds)
                    .retryCount(retryCount)
                    .reviewRequired(reviewRequired)
                    .rowVersion(rowVersion)
                    .status(status)
                    .subscriptionIds(subscriptionIds)
                    .tags(tags)
                    .tax(tax)
                    .totalAmount(totalAmount)
                    .collectionMethod(collectionMethod)
                    .dueAt(dueAt)
                    .dunningState(dunningState)
                    .finalizedAt(finalizedAt)
                    .hostedUrl(hostedUrl)
                    .lines(lines)
                    .memo(memo)
                    .nextReminderAt(nextReminderAt)
                    .nextRetryAt(nextRetryAt)
                    .paymentMethodId(paymentMethodId)
                    .paymentTermsDays(paymentTermsDays)
                    .payments(payments)
                    .pdfUrl(pdfUrl)
                    .reminderSettings(reminderSettings)
                    .reviewDeadline(reviewDeadline)
                    .sentAt(sentAt)
                    .build()

            /**
             * The actions that the current status accepts.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun allowedActions(): List<com.dodopayments.api.models.invoices.Invoice.AllowedAction> =
                allowedActions.getRequired("allowed_actions")

            /**
             * The amount that the customer must pay. Zero unless the invoice is open or past due.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amountDue(): Long = amountDue.getRequired("amount_due")

            /**
             * The sum of the succeeded payments, in the smallest currency unit. A late payment is
             * not included after its late refund.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amountPaid(): Long = amountPaid.getRequired("amount_paid")

            /**
             * The sum of the succeeded refunds, in the currency of each payment. The late refund of
             * a late payment is not included.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amountRefunded(): Long = amountRefunded.getRequired("amount_refunded")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun billingMode(): com.dodopayments.api.models.invoices.Invoice.BillingMode =
                billingMode.getRequired("billing_mode")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun businessId(): String = businessId.getRequired("business_id")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

            /**
             * Customer credits applied at finalise, in the smallest currency unit. Zero or less.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun credits(): Long = credits.getRequired("credits")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): Currency = currency.getRequired("currency")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun customer(): com.dodopayments.api.models.invoices.Invoice.Customer =
                customer.getRequired("customer")

            /**
             * The discount codes of the invoice.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun discountIds(): List<String> = discountIds.getRequired("discount_ids")

            /**
             * The fields that `PATCH` can change in the current status.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun editableFields(): List<com.dodopayments.api.models.invoices.Invoice.EditableField> =
                editableFields.getRequired("editable_fields")

            /**
             * How often the invoice lines bill. `mixed` covers several intervals, or one-time lines
             * next to a plan.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun frequency(): com.dodopayments.api.models.invoices.Invoice.Frequency =
                frequency.getRequired("frequency")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun invoiceId(): String = invoiceId.getRequired("invoice_id")

            /**
             * This arbitrary value can be deserialized into a custom type using the `convert`
             * method:
             * ```kotlin
             * val myObject: MyClass = invoice.metadata().convert(MyClass::class.java)
             * ```
             */
            @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonValue = metadata

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun refundIds(): List<String> = refundIds.getRequired("refund_ids")

            /**
             * The number of failed automatic charges.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun retryCount(): Int = retryCount.getRequired("retry_count")

            /**
             * `true` when a subscription of the invoice has renewal review on now. The value
             * follows the subscription, so it can change after finalise. `review_deadline` shows
             * that this draft waits.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun reviewRequired(): Boolean = reviewRequired.getRequired("review_required")

            /**
             * Goes up by one on each change. Use it to ignore an older webhook delivery.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun rowVersion(): Long = rowVersion.getRequired("row_version")

            /**
             * The `message` of each variant is the label of the invoice document.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): InvoiceStatus = status.getRequired("status")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun subscriptionIds(): List<String> = subscriptionIds.getRequired("subscription_ids")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun tags(): List<com.dodopayments.api.models.invoices.Invoice.Tag> =
                tags.getRequired("tags")

            /**
             * Tax in the smallest currency unit.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun tax(): Int = tax.getRequired("tax")

            /**
             * Total with tax, before credits, in the smallest currency unit.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun totalAmount(): Int = totalAmount.getRequired("total_amount")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun collectionMethod(): CollectionMethod? =
                collectionMethod.getNullable("collection_method")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun dueAt(): OffsetDateTime? = dueAt.getNullable("due_at")

            /**
             * `null` for an invoice that has no collection: draft, paid, void or uncollectable.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun dunningState(): DunningState? = dunningState.getNullable("dunning_state")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun finalizedAt(): OffsetDateTime? = finalizedAt.getNullable("finalized_at")

            /**
             * The page where the customer pays. `null` until the invoice is sent.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun hostedUrl(): String? = hostedUrl.getNullable("hosted_url")

            /**
             * Only on a single invoice. A list leaves it out.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun lines(): List<InvoiceLine>? = lines.getNullable("lines")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun memo(): String? = memo.getNullable("memo")

            /**
             * The time of the next reminder email to the customer, before or after the due date.
             * `null` when no reminder email will go out.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun nextReminderAt(): OffsetDateTime? = nextReminderAt.getNullable("next_reminder_at")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun nextRetryAt(): OffsetDateTime? = nextRetryAt.getNullable("next_retry_at")

            /**
             * The saved card that an automatic charge of the invoice uses.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentMethodId(): String? = paymentMethodId.getNullable("payment_method_id")

            /**
             * Days from finalise to the due date. `null` when the invoice has a custom due date.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun paymentTermsDays(): Int? = paymentTermsDays.getNullable("payment_terms_days")

            /**
             * Only on a single invoice. A list leaves it out.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun payments(): List<com.dodopayments.api.models.invoices.Invoice.Payment>? =
                payments.getNullable("payments")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pdfUrl(): String? = pdfUrl.getNullable("pdf_url")

            /**
             * `null` on a draft that keeps all reminder settings of the business.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun reminderSettings(): com.dodopayments.api.models.invoices.Invoice.ReminderSettings? =
                reminderSettings.getNullable("reminder_settings")

            /**
             * The time at which a draft that waits for review finalises.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun reviewDeadline(): OffsetDateTime? = reviewDeadline.getNullable("review_deadline")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sentAt(): OffsetDateTime? = sentAt.getNullable("sent_at")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("Invoice")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * Returns the raw JSON value of [allowedActions].
             *
             * Unlike [allowedActions], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("allowed_actions")
            @ExcludeMissing
            fun _allowedActions():
                JsonField<List<com.dodopayments.api.models.invoices.Invoice.AllowedAction>> =
                allowedActions

            /**
             * Returns the raw JSON value of [amountDue].
             *
             * Unlike [amountDue], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("amount_due")
            @ExcludeMissing
            fun _amountDue(): JsonField<Long> = amountDue

            /**
             * Returns the raw JSON value of [amountPaid].
             *
             * Unlike [amountPaid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("amount_paid")
            @ExcludeMissing
            fun _amountPaid(): JsonField<Long> = amountPaid

            /**
             * Returns the raw JSON value of [amountRefunded].
             *
             * Unlike [amountRefunded], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("amount_refunded")
            @ExcludeMissing
            fun _amountRefunded(): JsonField<Long> = amountRefunded

            /**
             * Returns the raw JSON value of [billingMode].
             *
             * Unlike [billingMode], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("billing_mode")
            @ExcludeMissing
            fun _billingMode():
                JsonField<com.dodopayments.api.models.invoices.Invoice.BillingMode> = billingMode

            /**
             * Returns the raw JSON value of [businessId].
             *
             * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("business_id")
            @ExcludeMissing
            fun _businessId(): JsonField<String> = businessId

            /**
             * Returns the raw JSON value of [createdAt].
             *
             * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("created_at")
            @ExcludeMissing
            fun _createdAt(): JsonField<OffsetDateTime> = createdAt

            /**
             * Returns the raw JSON value of [credits].
             *
             * Unlike [credits], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("credits") @ExcludeMissing fun _credits(): JsonField<Long> = credits

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency")
            @ExcludeMissing
            fun _currency(): JsonField<Currency> = currency

            /**
             * Returns the raw JSON value of [customer].
             *
             * Unlike [customer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("customer")
            @ExcludeMissing
            fun _customer(): JsonField<com.dodopayments.api.models.invoices.Invoice.Customer> =
                customer

            /**
             * Returns the raw JSON value of [discountIds].
             *
             * Unlike [discountIds], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("discount_ids")
            @ExcludeMissing
            fun _discountIds(): JsonField<List<String>> = discountIds

            /**
             * Returns the raw JSON value of [editableFields].
             *
             * Unlike [editableFields], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("editable_fields")
            @ExcludeMissing
            fun _editableFields():
                JsonField<List<com.dodopayments.api.models.invoices.Invoice.EditableField>> =
                editableFields

            /**
             * Returns the raw JSON value of [frequency].
             *
             * Unlike [frequency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("frequency")
            @ExcludeMissing
            fun _frequency(): JsonField<com.dodopayments.api.models.invoices.Invoice.Frequency> =
                frequency

            /**
             * Returns the raw JSON value of [invoiceId].
             *
             * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("invoice_id")
            @ExcludeMissing
            fun _invoiceId(): JsonField<String> = invoiceId

            /**
             * Returns the raw JSON value of [refundIds].
             *
             * Unlike [refundIds], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("refund_ids")
            @ExcludeMissing
            fun _refundIds(): JsonField<List<String>> = refundIds

            /**
             * Returns the raw JSON value of [retryCount].
             *
             * Unlike [retryCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("retry_count")
            @ExcludeMissing
            fun _retryCount(): JsonField<Int> = retryCount

            /**
             * Returns the raw JSON value of [reviewRequired].
             *
             * Unlike [reviewRequired], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("review_required")
            @ExcludeMissing
            fun _reviewRequired(): JsonField<Boolean> = reviewRequired

            /**
             * Returns the raw JSON value of [rowVersion].
             *
             * Unlike [rowVersion], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("row_version")
            @ExcludeMissing
            fun _rowVersion(): JsonField<Long> = rowVersion

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<InvoiceStatus> = status

            /**
             * Returns the raw JSON value of [subscriptionIds].
             *
             * Unlike [subscriptionIds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("subscription_ids")
            @ExcludeMissing
            fun _subscriptionIds(): JsonField<List<String>> = subscriptionIds

            /**
             * Returns the raw JSON value of [tags].
             *
             * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tags")
            @ExcludeMissing
            fun _tags(): JsonField<List<com.dodopayments.api.models.invoices.Invoice.Tag>> = tags

            /**
             * Returns the raw JSON value of [tax].
             *
             * Unlike [tax], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tax") @ExcludeMissing fun _tax(): JsonField<Int> = tax

            /**
             * Returns the raw JSON value of [totalAmount].
             *
             * Unlike [totalAmount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("total_amount")
            @ExcludeMissing
            fun _totalAmount(): JsonField<Int> = totalAmount

            /**
             * Returns the raw JSON value of [collectionMethod].
             *
             * Unlike [collectionMethod], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("collection_method")
            @ExcludeMissing
            fun _collectionMethod(): JsonField<CollectionMethod> = collectionMethod

            /**
             * Returns the raw JSON value of [dueAt].
             *
             * Unlike [dueAt], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("due_at") @ExcludeMissing fun _dueAt(): JsonField<OffsetDateTime> = dueAt

            /**
             * Returns the raw JSON value of [dunningState].
             *
             * Unlike [dunningState], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("dunning_state")
            @ExcludeMissing
            fun _dunningState(): JsonField<DunningState> = dunningState

            /**
             * Returns the raw JSON value of [finalizedAt].
             *
             * Unlike [finalizedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("finalized_at")
            @ExcludeMissing
            fun _finalizedAt(): JsonField<OffsetDateTime> = finalizedAt

            /**
             * Returns the raw JSON value of [hostedUrl].
             *
             * Unlike [hostedUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("hosted_url")
            @ExcludeMissing
            fun _hostedUrl(): JsonField<String> = hostedUrl

            /**
             * Returns the raw JSON value of [lines].
             *
             * Unlike [lines], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("lines")
            @ExcludeMissing
            fun _lines(): JsonField<List<InvoiceLine>> = lines

            /**
             * Returns the raw JSON value of [memo].
             *
             * Unlike [memo], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("memo") @ExcludeMissing fun _memo(): JsonField<String> = memo

            /**
             * Returns the raw JSON value of [nextReminderAt].
             *
             * Unlike [nextReminderAt], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("next_reminder_at")
            @ExcludeMissing
            fun _nextReminderAt(): JsonField<OffsetDateTime> = nextReminderAt

            /**
             * Returns the raw JSON value of [nextRetryAt].
             *
             * Unlike [nextRetryAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("next_retry_at")
            @ExcludeMissing
            fun _nextRetryAt(): JsonField<OffsetDateTime> = nextRetryAt

            /**
             * Returns the raw JSON value of [paymentMethodId].
             *
             * Unlike [paymentMethodId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_method_id")
            @ExcludeMissing
            fun _paymentMethodId(): JsonField<String> = paymentMethodId

            /**
             * Returns the raw JSON value of [paymentTermsDays].
             *
             * Unlike [paymentTermsDays], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("payment_terms_days")
            @ExcludeMissing
            fun _paymentTermsDays(): JsonField<Int> = paymentTermsDays

            /**
             * Returns the raw JSON value of [payments].
             *
             * Unlike [payments], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("payments")
            @ExcludeMissing
            fun _payments(): JsonField<List<com.dodopayments.api.models.invoices.Invoice.Payment>> =
                payments

            /**
             * Returns the raw JSON value of [pdfUrl].
             *
             * Unlike [pdfUrl], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("pdf_url") @ExcludeMissing fun _pdfUrl(): JsonField<String> = pdfUrl

            /**
             * Returns the raw JSON value of [reminderSettings].
             *
             * Unlike [reminderSettings], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("reminder_settings")
            @ExcludeMissing
            fun _reminderSettings():
                JsonField<com.dodopayments.api.models.invoices.Invoice.ReminderSettings> =
                reminderSettings

            /**
             * Returns the raw JSON value of [reviewDeadline].
             *
             * Unlike [reviewDeadline], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("review_deadline")
            @ExcludeMissing
            fun _reviewDeadline(): JsonField<OffsetDateTime> = reviewDeadline

            /**
             * Returns the raw JSON value of [sentAt].
             *
             * Unlike [sentAt], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sent_at")
            @ExcludeMissing
            fun _sentAt(): JsonField<OffsetDateTime> = sentAt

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
                 * Returns a mutable builder for constructing an instance of [Invoice].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowedActions()
                 * .amountDue()
                 * .amountPaid()
                 * .amountRefunded()
                 * .billingMode()
                 * .businessId()
                 * .createdAt()
                 * .credits()
                 * .currency()
                 * .customer()
                 * .discountIds()
                 * .editableFields()
                 * .frequency()
                 * .invoiceId()
                 * .metadata()
                 * .refundIds()
                 * .retryCount()
                 * .reviewRequired()
                 * .rowVersion()
                 * .status()
                 * .subscriptionIds()
                 * .tags()
                 * .tax()
                 * .totalAmount()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Invoice]. */
            class Builder internal constructor() {

                private var allowedActions:
                    JsonField<
                        MutableList<com.dodopayments.api.models.invoices.Invoice.AllowedAction>
                    >? =
                    null
                private var amountDue: JsonField<Long>? = null
                private var amountPaid: JsonField<Long>? = null
                private var amountRefunded: JsonField<Long>? = null
                private var billingMode:
                    JsonField<com.dodopayments.api.models.invoices.Invoice.BillingMode>? =
                    null
                private var businessId: JsonField<String>? = null
                private var createdAt: JsonField<OffsetDateTime>? = null
                private var credits: JsonField<Long>? = null
                private var currency: JsonField<Currency>? = null
                private var customer:
                    JsonField<com.dodopayments.api.models.invoices.Invoice.Customer>? =
                    null
                private var discountIds: JsonField<MutableList<String>>? = null
                private var editableFields:
                    JsonField<
                        MutableList<com.dodopayments.api.models.invoices.Invoice.EditableField>
                    >? =
                    null
                private var frequency:
                    JsonField<com.dodopayments.api.models.invoices.Invoice.Frequency>? =
                    null
                private var invoiceId: JsonField<String>? = null
                private var metadata: JsonValue? = null
                private var refundIds: JsonField<MutableList<String>>? = null
                private var retryCount: JsonField<Int>? = null
                private var reviewRequired: JsonField<Boolean>? = null
                private var rowVersion: JsonField<Long>? = null
                private var status: JsonField<InvoiceStatus>? = null
                private var subscriptionIds: JsonField<MutableList<String>>? = null
                private var tags:
                    JsonField<MutableList<com.dodopayments.api.models.invoices.Invoice.Tag>>? =
                    null
                private var tax: JsonField<Int>? = null
                private var totalAmount: JsonField<Int>? = null
                private var collectionMethod: JsonField<CollectionMethod> = JsonMissing.of()
                private var dueAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var dunningState: JsonField<DunningState> = JsonMissing.of()
                private var finalizedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var hostedUrl: JsonField<String> = JsonMissing.of()
                private var lines: JsonField<MutableList<InvoiceLine>>? = null
                private var memo: JsonField<String> = JsonMissing.of()
                private var nextReminderAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var nextRetryAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var paymentMethodId: JsonField<String> = JsonMissing.of()
                private var paymentTermsDays: JsonField<Int> = JsonMissing.of()
                private var payments:
                    JsonField<MutableList<com.dodopayments.api.models.invoices.Invoice.Payment>>? =
                    null
                private var pdfUrl: JsonField<String> = JsonMissing.of()
                private var reminderSettings:
                    JsonField<com.dodopayments.api.models.invoices.Invoice.ReminderSettings> =
                    JsonMissing.of()
                private var reviewDeadline: JsonField<OffsetDateTime> = JsonMissing.of()
                private var sentAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var payloadType: JsonValue = JsonValue.from("Invoice")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(invoice: Invoice) = apply {
                    allowedActions = invoice.allowedActions.map { it.toMutableList() }
                    amountDue = invoice.amountDue
                    amountPaid = invoice.amountPaid
                    amountRefunded = invoice.amountRefunded
                    billingMode = invoice.billingMode
                    businessId = invoice.businessId
                    createdAt = invoice.createdAt
                    credits = invoice.credits
                    currency = invoice.currency
                    customer = invoice.customer
                    discountIds = invoice.discountIds.map { it.toMutableList() }
                    editableFields = invoice.editableFields.map { it.toMutableList() }
                    frequency = invoice.frequency
                    invoiceId = invoice.invoiceId
                    metadata = invoice.metadata
                    refundIds = invoice.refundIds.map { it.toMutableList() }
                    retryCount = invoice.retryCount
                    reviewRequired = invoice.reviewRequired
                    rowVersion = invoice.rowVersion
                    status = invoice.status
                    subscriptionIds = invoice.subscriptionIds.map { it.toMutableList() }
                    tags = invoice.tags.map { it.toMutableList() }
                    tax = invoice.tax
                    totalAmount = invoice.totalAmount
                    collectionMethod = invoice.collectionMethod
                    dueAt = invoice.dueAt
                    dunningState = invoice.dunningState
                    finalizedAt = invoice.finalizedAt
                    hostedUrl = invoice.hostedUrl
                    lines = invoice.lines.map { it.toMutableList() }
                    memo = invoice.memo
                    nextReminderAt = invoice.nextReminderAt
                    nextRetryAt = invoice.nextRetryAt
                    paymentMethodId = invoice.paymentMethodId
                    paymentTermsDays = invoice.paymentTermsDays
                    payments = invoice.payments.map { it.toMutableList() }
                    pdfUrl = invoice.pdfUrl
                    reminderSettings = invoice.reminderSettings
                    reviewDeadline = invoice.reviewDeadline
                    sentAt = invoice.sentAt
                    payloadType = invoice.payloadType
                    additionalProperties = invoice.additionalProperties.toMutableMap()
                }

                /** The actions that the current status accepts. */
                fun allowedActions(
                    allowedActions: List<com.dodopayments.api.models.invoices.Invoice.AllowedAction>
                ) = allowedActions(JsonField.of(allowedActions))

                /**
                 * Sets [Builder.allowedActions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowedActions] with a well-typed
                 * `List<Invoice.AllowedAction>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun allowedActions(
                    allowedActions:
                        JsonField<List<com.dodopayments.api.models.invoices.Invoice.AllowedAction>>
                ) = apply { this.allowedActions = allowedActions.map { it.toMutableList() } }

                /**
                 * Adds a single [Invoice.AllowedAction] to [allowedActions].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAllowedAction(
                    allowedAction: com.dodopayments.api.models.invoices.Invoice.AllowedAction
                ) = apply {
                    allowedActions =
                        (allowedActions ?: JsonField.of(mutableListOf())).also {
                            checkKnown("allowedActions", it).add(allowedAction)
                        }
                }

                /**
                 * The amount that the customer must pay. Zero unless the invoice is open or past
                 * due.
                 */
                fun amountDue(amountDue: Long) = amountDue(JsonField.of(amountDue))

                /**
                 * Sets [Builder.amountDue] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amountDue] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amountDue(amountDue: JsonField<Long>) = apply { this.amountDue = amountDue }

                /**
                 * The sum of the succeeded payments, in the smallest currency unit. A late payment
                 * is not included after its late refund.
                 */
                fun amountPaid(amountPaid: Long) = amountPaid(JsonField.of(amountPaid))

                /**
                 * Sets [Builder.amountPaid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amountPaid] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amountPaid(amountPaid: JsonField<Long>) = apply { this.amountPaid = amountPaid }

                /**
                 * The sum of the succeeded refunds, in the currency of each payment. The late
                 * refund of a late payment is not included.
                 */
                fun amountRefunded(amountRefunded: Long) =
                    amountRefunded(JsonField.of(amountRefunded))

                /**
                 * Sets [Builder.amountRefunded] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amountRefunded] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amountRefunded(amountRefunded: JsonField<Long>) = apply {
                    this.amountRefunded = amountRefunded
                }

                fun billingMode(
                    billingMode: com.dodopayments.api.models.invoices.Invoice.BillingMode
                ) = billingMode(JsonField.of(billingMode))

                /**
                 * Sets [Builder.billingMode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.billingMode] with a well-typed
                 * [Invoice.BillingMode] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun billingMode(
                    billingMode: JsonField<com.dodopayments.api.models.invoices.Invoice.BillingMode>
                ) = apply { this.billingMode = billingMode }

                fun businessId(businessId: String) = businessId(JsonField.of(businessId))

                /**
                 * Sets [Builder.businessId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.businessId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun businessId(businessId: JsonField<String>) = apply {
                    this.businessId = businessId
                }

                fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

                /**
                 * Sets [Builder.createdAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                    this.createdAt = createdAt
                }

                /**
                 * Customer credits applied at finalise, in the smallest currency unit. Zero or
                 * less.
                 */
                fun credits(credits: Long) = credits(JsonField.of(credits))

                /**
                 * Sets [Builder.credits] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.credits] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun credits(credits: JsonField<Long>) = apply { this.credits = credits }

                fun currency(currency: Currency) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [Currency] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

                fun customer(customer: com.dodopayments.api.models.invoices.Invoice.Customer) =
                    customer(JsonField.of(customer))

                /**
                 * Sets [Builder.customer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customer] with a well-typed [Invoice.Customer]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun customer(
                    customer: JsonField<com.dodopayments.api.models.invoices.Invoice.Customer>
                ) = apply { this.customer = customer }

                /** The discount codes of the invoice. */
                fun discountIds(discountIds: List<String>) = discountIds(JsonField.of(discountIds))

                /**
                 * Sets [Builder.discountIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.discountIds] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun discountIds(discountIds: JsonField<List<String>>) = apply {
                    this.discountIds = discountIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [discountIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addDiscountId(discountId: String) = apply {
                    discountIds =
                        (discountIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("discountIds", it).add(discountId)
                        }
                }

                /** The fields that `PATCH` can change in the current status. */
                fun editableFields(
                    editableFields: List<com.dodopayments.api.models.invoices.Invoice.EditableField>
                ) = editableFields(JsonField.of(editableFields))

                /**
                 * Sets [Builder.editableFields] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.editableFields] with a well-typed
                 * `List<Invoice.EditableField>` value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun editableFields(
                    editableFields:
                        JsonField<List<com.dodopayments.api.models.invoices.Invoice.EditableField>>
                ) = apply { this.editableFields = editableFields.map { it.toMutableList() } }

                /**
                 * Adds a single [Invoice.EditableField] to [editableFields].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addEditableField(
                    editableField: com.dodopayments.api.models.invoices.Invoice.EditableField
                ) = apply {
                    editableFields =
                        (editableFields ?: JsonField.of(mutableListOf())).also {
                            checkKnown("editableFields", it).add(editableField)
                        }
                }

                /**
                 * How often the invoice lines bill. `mixed` covers several intervals, or one-time
                 * lines next to a plan.
                 */
                fun frequency(frequency: com.dodopayments.api.models.invoices.Invoice.Frequency) =
                    frequency(JsonField.of(frequency))

                /**
                 * Sets [Builder.frequency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.frequency] with a well-typed [Invoice.Frequency]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun frequency(
                    frequency: JsonField<com.dodopayments.api.models.invoices.Invoice.Frequency>
                ) = apply { this.frequency = frequency }

                /** Alias for calling [frequency] with `Invoice.Frequency.ofOneTime()`. */
                fun frequencyOneTime() =
                    frequency(com.dodopayments.api.models.invoices.Invoice.Frequency.ofOneTime())

                /**
                 * Alias for calling [frequency] with `Invoice.Frequency.ofRecurring(recurring)`.
                 */
                fun frequency(
                    recurring: com.dodopayments.api.models.invoices.Invoice.Frequency.Recurring
                ) =
                    frequency(
                        com.dodopayments.api.models.invoices.Invoice.Frequency.ofRecurring(
                            recurring
                        )
                    )

                /** Alias for calling [frequency] with `Invoice.Frequency.ofMixed()`. */
                fun frequencyMixed() =
                    frequency(com.dodopayments.api.models.invoices.Invoice.Frequency.ofMixed())

                fun invoiceId(invoiceId: String) = invoiceId(JsonField.of(invoiceId))

                /**
                 * Sets [Builder.invoiceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.invoiceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun invoiceId(invoiceId: JsonField<String>) = apply { this.invoiceId = invoiceId }

                fun metadata(metadata: JsonValue) = apply { this.metadata = metadata }

                fun refundIds(refundIds: List<String>) = refundIds(JsonField.of(refundIds))

                /**
                 * Sets [Builder.refundIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.refundIds] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun refundIds(refundIds: JsonField<List<String>>) = apply {
                    this.refundIds = refundIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [refundIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addRefundId(refundId: String) = apply {
                    refundIds =
                        (refundIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("refundIds", it).add(refundId)
                        }
                }

                /** The number of failed automatic charges. */
                fun retryCount(retryCount: Int) = retryCount(JsonField.of(retryCount))

                /**
                 * Sets [Builder.retryCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.retryCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun retryCount(retryCount: JsonField<Int>) = apply { this.retryCount = retryCount }

                /**
                 * `true` when a subscription of the invoice has renewal review on now. The value
                 * follows the subscription, so it can change after finalise. `review_deadline`
                 * shows that this draft waits.
                 */
                fun reviewRequired(reviewRequired: Boolean) =
                    reviewRequired(JsonField.of(reviewRequired))

                /**
                 * Sets [Builder.reviewRequired] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reviewRequired] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun reviewRequired(reviewRequired: JsonField<Boolean>) = apply {
                    this.reviewRequired = reviewRequired
                }

                /** Goes up by one on each change. Use it to ignore an older webhook delivery. */
                fun rowVersion(rowVersion: Long) = rowVersion(JsonField.of(rowVersion))

                /**
                 * Sets [Builder.rowVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.rowVersion] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun rowVersion(rowVersion: JsonField<Long>) = apply { this.rowVersion = rowVersion }

                /** The `message` of each variant is the label of the invoice document. */
                fun status(status: InvoiceStatus) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [InvoiceStatus] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<InvoiceStatus>) = apply { this.status = status }

                fun subscriptionIds(subscriptionIds: List<String>) =
                    subscriptionIds(JsonField.of(subscriptionIds))

                /**
                 * Sets [Builder.subscriptionIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subscriptionIds] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun subscriptionIds(subscriptionIds: JsonField<List<String>>) = apply {
                    this.subscriptionIds = subscriptionIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [subscriptionIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSubscriptionId(subscriptionId: String) = apply {
                    subscriptionIds =
                        (subscriptionIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("subscriptionIds", it).add(subscriptionId)
                        }
                }

                fun tags(tags: List<com.dodopayments.api.models.invoices.Invoice.Tag>) =
                    tags(JsonField.of(tags))

                /**
                 * Sets [Builder.tags] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tags] with a well-typed `List<Invoice.Tag>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun tags(tags: JsonField<List<com.dodopayments.api.models.invoices.Invoice.Tag>>) =
                    apply {
                        this.tags = tags.map { it.toMutableList() }
                    }

                /**
                 * Adds a single [Invoice.Tag] to [tags].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addTag(tag: com.dodopayments.api.models.invoices.Invoice.Tag) = apply {
                    tags =
                        (tags ?: JsonField.of(mutableListOf())).also {
                            checkKnown("tags", it).add(tag)
                        }
                }

                /** Tax in the smallest currency unit. */
                fun tax(tax: Int) = tax(JsonField.of(tax))

                /**
                 * Sets [Builder.tax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tax] with a well-typed [Int] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun tax(tax: JsonField<Int>) = apply { this.tax = tax }

                /** Total with tax, before credits, in the smallest currency unit. */
                fun totalAmount(totalAmount: Int) = totalAmount(JsonField.of(totalAmount))

                /**
                 * Sets [Builder.totalAmount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.totalAmount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun totalAmount(totalAmount: JsonField<Int>) = apply {
                    this.totalAmount = totalAmount
                }

                fun collectionMethod(collectionMethod: CollectionMethod?) =
                    collectionMethod(JsonField.ofNullable(collectionMethod))

                /**
                 * Sets [Builder.collectionMethod] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.collectionMethod] with a well-typed
                 * [CollectionMethod] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun collectionMethod(collectionMethod: JsonField<CollectionMethod>) = apply {
                    this.collectionMethod = collectionMethod
                }

                fun dueAt(dueAt: OffsetDateTime?) = dueAt(JsonField.ofNullable(dueAt))

                /**
                 * Sets [Builder.dueAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dueAt] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun dueAt(dueAt: JsonField<OffsetDateTime>) = apply { this.dueAt = dueAt }

                /**
                 * `null` for an invoice that has no collection: draft, paid, void or uncollectable.
                 */
                fun dunningState(dunningState: DunningState?) =
                    dunningState(JsonField.ofNullable(dunningState))

                /**
                 * Sets [Builder.dunningState] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dunningState] with a well-typed [DunningState]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun dunningState(dunningState: JsonField<DunningState>) = apply {
                    this.dunningState = dunningState
                }

                fun finalizedAt(finalizedAt: OffsetDateTime?) =
                    finalizedAt(JsonField.ofNullable(finalizedAt))

                /**
                 * Sets [Builder.finalizedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.finalizedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun finalizedAt(finalizedAt: JsonField<OffsetDateTime>) = apply {
                    this.finalizedAt = finalizedAt
                }

                /** The page where the customer pays. `null` until the invoice is sent. */
                fun hostedUrl(hostedUrl: String?) = hostedUrl(JsonField.ofNullable(hostedUrl))

                /**
                 * Sets [Builder.hostedUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.hostedUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun hostedUrl(hostedUrl: JsonField<String>) = apply { this.hostedUrl = hostedUrl }

                /** Only on a single invoice. A list leaves it out. */
                fun lines(lines: List<InvoiceLine>?) = lines(JsonField.ofNullable(lines))

                /**
                 * Sets [Builder.lines] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lines] with a well-typed `List<InvoiceLine>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun lines(lines: JsonField<List<InvoiceLine>>) = apply {
                    this.lines = lines.map { it.toMutableList() }
                }

                /**
                 * Adds a single [InvoiceLine] to [lines].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addLine(line: InvoiceLine) = apply {
                    lines =
                        (lines ?: JsonField.of(mutableListOf())).also {
                            checkKnown("lines", it).add(line)
                        }
                }

                fun memo(memo: String?) = memo(JsonField.ofNullable(memo))

                /**
                 * Sets [Builder.memo] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.memo] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun memo(memo: JsonField<String>) = apply { this.memo = memo }

                /**
                 * The time of the next reminder email to the customer, before or after the due
                 * date. `null` when no reminder email will go out.
                 */
                fun nextReminderAt(nextReminderAt: OffsetDateTime?) =
                    nextReminderAt(JsonField.ofNullable(nextReminderAt))

                /**
                 * Sets [Builder.nextReminderAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.nextReminderAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun nextReminderAt(nextReminderAt: JsonField<OffsetDateTime>) = apply {
                    this.nextReminderAt = nextReminderAt
                }

                fun nextRetryAt(nextRetryAt: OffsetDateTime?) =
                    nextRetryAt(JsonField.ofNullable(nextRetryAt))

                /**
                 * Sets [Builder.nextRetryAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.nextRetryAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun nextRetryAt(nextRetryAt: JsonField<OffsetDateTime>) = apply {
                    this.nextRetryAt = nextRetryAt
                }

                /** The saved card that an automatic charge of the invoice uses. */
                fun paymentMethodId(paymentMethodId: String?) =
                    paymentMethodId(JsonField.ofNullable(paymentMethodId))

                /**
                 * Sets [Builder.paymentMethodId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentMethodId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun paymentMethodId(paymentMethodId: JsonField<String>) = apply {
                    this.paymentMethodId = paymentMethodId
                }

                /**
                 * Days from finalise to the due date. `null` when the invoice has a custom due
                 * date.
                 */
                fun paymentTermsDays(paymentTermsDays: Int?) =
                    paymentTermsDays(JsonField.ofNullable(paymentTermsDays))

                /**
                 * Alias for [Builder.paymentTermsDays].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun paymentTermsDays(paymentTermsDays: Int) =
                    paymentTermsDays(paymentTermsDays as Int?)

                /**
                 * Sets [Builder.paymentTermsDays] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.paymentTermsDays] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun paymentTermsDays(paymentTermsDays: JsonField<Int>) = apply {
                    this.paymentTermsDays = paymentTermsDays
                }

                /** Only on a single invoice. A list leaves it out. */
                fun payments(
                    payments: List<com.dodopayments.api.models.invoices.Invoice.Payment>?
                ) = payments(JsonField.ofNullable(payments))

                /**
                 * Sets [Builder.payments] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.payments] with a well-typed
                 * `List<Invoice.Payment>` value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun payments(
                    payments: JsonField<List<com.dodopayments.api.models.invoices.Invoice.Payment>>
                ) = apply { this.payments = payments.map { it.toMutableList() } }

                /**
                 * Adds a single [Invoice.Payment] to [payments].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPayment(payment: com.dodopayments.api.models.invoices.Invoice.Payment) =
                    apply {
                        payments =
                            (payments ?: JsonField.of(mutableListOf())).also {
                                checkKnown("payments", it).add(payment)
                            }
                    }

                fun pdfUrl(pdfUrl: String?) = pdfUrl(JsonField.ofNullable(pdfUrl))

                /**
                 * Sets [Builder.pdfUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pdfUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pdfUrl(pdfUrl: JsonField<String>) = apply { this.pdfUrl = pdfUrl }

                /** `null` on a draft that keeps all reminder settings of the business. */
                fun reminderSettings(
                    reminderSettings: com.dodopayments.api.models.invoices.Invoice.ReminderSettings?
                ) = reminderSettings(JsonField.ofNullable(reminderSettings))

                /**
                 * Sets [Builder.reminderSettings] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reminderSettings] with a well-typed
                 * [Invoice.ReminderSettings] value instead. This method is primarily for setting
                 * the field to an undocumented or not yet supported value.
                 */
                fun reminderSettings(
                    reminderSettings:
                        JsonField<com.dodopayments.api.models.invoices.Invoice.ReminderSettings>
                ) = apply { this.reminderSettings = reminderSettings }

                /**
                 * Alias for calling [reminderSettings] with
                 * `Invoice.ReminderSettings.ofSnapshot(snapshot)`.
                 */
                fun reminderSettings(
                    snapshot: com.dodopayments.api.models.invoices.Invoice.ReminderSettings.Snapshot
                ) =
                    reminderSettings(
                        com.dodopayments.api.models.invoices.Invoice.ReminderSettings.ofSnapshot(
                            snapshot
                        )
                    )

                /**
                 * Alias for calling [reminderSettings] with
                 * `Invoice.ReminderSettings.ofOverride(override)`.
                 */
                fun reminderSettings(
                    override: com.dodopayments.api.models.invoices.Invoice.ReminderSettings.Override
                ) =
                    reminderSettings(
                        com.dodopayments.api.models.invoices.Invoice.ReminderSettings.ofOverride(
                            override
                        )
                    )

                /** The time at which a draft that waits for review finalises. */
                fun reviewDeadline(reviewDeadline: OffsetDateTime?) =
                    reviewDeadline(JsonField.ofNullable(reviewDeadline))

                /**
                 * Sets [Builder.reviewDeadline] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reviewDeadline] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun reviewDeadline(reviewDeadline: JsonField<OffsetDateTime>) = apply {
                    this.reviewDeadline = reviewDeadline
                }

                fun sentAt(sentAt: OffsetDateTime?) = sentAt(JsonField.ofNullable(sentAt))

                /**
                 * Sets [Builder.sentAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sentAt] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sentAt(sentAt: JsonField<OffsetDateTime>) = apply { this.sentAt = sentAt }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("Invoice")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Invoice].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowedActions()
                 * .amountDue()
                 * .amountPaid()
                 * .amountRefunded()
                 * .billingMode()
                 * .businessId()
                 * .createdAt()
                 * .credits()
                 * .currency()
                 * .customer()
                 * .discountIds()
                 * .editableFields()
                 * .frequency()
                 * .invoiceId()
                 * .metadata()
                 * .refundIds()
                 * .retryCount()
                 * .reviewRequired()
                 * .rowVersion()
                 * .status()
                 * .subscriptionIds()
                 * .tags()
                 * .tax()
                 * .totalAmount()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Invoice =
                    Invoice(
                        checkRequired("allowedActions", allowedActions).map { it.toImmutable() },
                        checkRequired("amountDue", amountDue),
                        checkRequired("amountPaid", amountPaid),
                        checkRequired("amountRefunded", amountRefunded),
                        checkRequired("billingMode", billingMode),
                        checkRequired("businessId", businessId),
                        checkRequired("createdAt", createdAt),
                        checkRequired("credits", credits),
                        checkRequired("currency", currency),
                        checkRequired("customer", customer),
                        checkRequired("discountIds", discountIds).map { it.toImmutable() },
                        checkRequired("editableFields", editableFields).map { it.toImmutable() },
                        checkRequired("frequency", frequency),
                        checkRequired("invoiceId", invoiceId),
                        checkRequired("metadata", metadata),
                        checkRequired("refundIds", refundIds).map { it.toImmutable() },
                        checkRequired("retryCount", retryCount),
                        checkRequired("reviewRequired", reviewRequired),
                        checkRequired("rowVersion", rowVersion),
                        checkRequired("status", status),
                        checkRequired("subscriptionIds", subscriptionIds).map { it.toImmutable() },
                        checkRequired("tags", tags).map { it.toImmutable() },
                        checkRequired("tax", tax),
                        checkRequired("totalAmount", totalAmount),
                        collectionMethod,
                        dueAt,
                        dunningState,
                        finalizedAt,
                        hostedUrl,
                        (lines ?: JsonMissing.of()).map { it.toImmutable() },
                        memo,
                        nextReminderAt,
                        nextRetryAt,
                        paymentMethodId,
                        paymentTermsDays,
                        (payments ?: JsonMissing.of()).map { it.toImmutable() },
                        pdfUrl,
                        reminderSettings,
                        reviewDeadline,
                        sentAt,
                        payloadType,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Invoice = apply {
                if (validated) {
                    return@apply
                }

                allowedActions().forEach { it.validate() }
                amountDue()
                amountPaid()
                amountRefunded()
                billingMode().validate()
                businessId()
                createdAt()
                credits()
                currency().validate()
                customer().validate()
                discountIds()
                editableFields().forEach { it.validate() }
                frequency().validate()
                invoiceId()
                refundIds()
                retryCount()
                reviewRequired()
                rowVersion()
                status().validate()
                subscriptionIds()
                tags().forEach { it.validate() }
                tax()
                totalAmount()
                collectionMethod()?.validate()
                dueAt()
                dunningState()?.validate()
                finalizedAt()
                hostedUrl()
                lines()?.forEach { it.validate() }
                memo()
                nextReminderAt()
                nextRetryAt()
                paymentMethodId()
                paymentTermsDays()
                payments()?.forEach { it.validate() }
                pdfUrl()
                reminderSettings()?.validate()
                reviewDeadline()
                sentAt()
                _payloadType().let {
                    if (it != JsonValue.from("Invoice")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (allowedActions.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (amountDue.asKnown() == null) 0 else 1) +
                    (if (amountPaid.asKnown() == null) 0 else 1) +
                    (if (amountRefunded.asKnown() == null) 0 else 1) +
                    (billingMode.asKnown()?.validity() ?: 0) +
                    (if (businessId.asKnown() == null) 0 else 1) +
                    (if (createdAt.asKnown() == null) 0 else 1) +
                    (if (credits.asKnown() == null) 0 else 1) +
                    (currency.asKnown()?.validity() ?: 0) +
                    (customer.asKnown()?.validity() ?: 0) +
                    (discountIds.asKnown()?.size ?: 0) +
                    (editableFields.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (frequency.asKnown()?.validity() ?: 0) +
                    (if (invoiceId.asKnown() == null) 0 else 1) +
                    (refundIds.asKnown()?.size ?: 0) +
                    (if (retryCount.asKnown() == null) 0 else 1) +
                    (if (reviewRequired.asKnown() == null) 0 else 1) +
                    (if (rowVersion.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (subscriptionIds.asKnown()?.size ?: 0) +
                    (tags.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (tax.asKnown() == null) 0 else 1) +
                    (if (totalAmount.asKnown() == null) 0 else 1) +
                    (collectionMethod.asKnown()?.validity() ?: 0) +
                    (if (dueAt.asKnown() == null) 0 else 1) +
                    (dunningState.asKnown()?.validity() ?: 0) +
                    (if (finalizedAt.asKnown() == null) 0 else 1) +
                    (if (hostedUrl.asKnown() == null) 0 else 1) +
                    (lines.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (memo.asKnown() == null) 0 else 1) +
                    (if (nextReminderAt.asKnown() == null) 0 else 1) +
                    (if (nextRetryAt.asKnown() == null) 0 else 1) +
                    (if (paymentMethodId.asKnown() == null) 0 else 1) +
                    (if (paymentTermsDays.asKnown() == null) 0 else 1) +
                    (payments.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (pdfUrl.asKnown() == null) 0 else 1) +
                    (reminderSettings.asKnown()?.validity() ?: 0) +
                    (if (reviewDeadline.asKnown() == null) 0 else 1) +
                    (if (sentAt.asKnown() == null) 0 else 1) +
                    payloadType.let { if (it == JsonValue.from("Invoice")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Invoice &&
                    allowedActions == other.allowedActions &&
                    amountDue == other.amountDue &&
                    amountPaid == other.amountPaid &&
                    amountRefunded == other.amountRefunded &&
                    billingMode == other.billingMode &&
                    businessId == other.businessId &&
                    createdAt == other.createdAt &&
                    credits == other.credits &&
                    currency == other.currency &&
                    customer == other.customer &&
                    discountIds == other.discountIds &&
                    editableFields == other.editableFields &&
                    frequency == other.frequency &&
                    invoiceId == other.invoiceId &&
                    metadata == other.metadata &&
                    refundIds == other.refundIds &&
                    retryCount == other.retryCount &&
                    reviewRequired == other.reviewRequired &&
                    rowVersion == other.rowVersion &&
                    status == other.status &&
                    subscriptionIds == other.subscriptionIds &&
                    tags == other.tags &&
                    tax == other.tax &&
                    totalAmount == other.totalAmount &&
                    collectionMethod == other.collectionMethod &&
                    dueAt == other.dueAt &&
                    dunningState == other.dunningState &&
                    finalizedAt == other.finalizedAt &&
                    hostedUrl == other.hostedUrl &&
                    lines == other.lines &&
                    memo == other.memo &&
                    nextReminderAt == other.nextReminderAt &&
                    nextRetryAt == other.nextRetryAt &&
                    paymentMethodId == other.paymentMethodId &&
                    paymentTermsDays == other.paymentTermsDays &&
                    payments == other.payments &&
                    pdfUrl == other.pdfUrl &&
                    reminderSettings == other.reminderSettings &&
                    reviewDeadline == other.reviewDeadline &&
                    sentAt == other.sentAt &&
                    payloadType == other.payloadType &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    allowedActions,
                    amountDue,
                    amountPaid,
                    amountRefunded,
                    billingMode,
                    businessId,
                    createdAt,
                    credits,
                    currency,
                    customer,
                    discountIds,
                    editableFields,
                    frequency,
                    invoiceId,
                    metadata,
                    refundIds,
                    retryCount,
                    reviewRequired,
                    rowVersion,
                    status,
                    subscriptionIds,
                    tags,
                    tax,
                    totalAmount,
                    collectionMethod,
                    dueAt,
                    dunningState,
                    finalizedAt,
                    hostedUrl,
                    lines,
                    memo,
                    nextReminderAt,
                    nextRetryAt,
                    paymentMethodId,
                    paymentTermsDays,
                    payments,
                    pdfUrl,
                    reminderSettings,
                    reviewDeadline,
                    sentAt,
                    payloadType,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Invoice{allowedActions=$allowedActions, amountDue=$amountDue, amountPaid=$amountPaid, amountRefunded=$amountRefunded, billingMode=$billingMode, businessId=$businessId, createdAt=$createdAt, credits=$credits, currency=$currency, customer=$customer, discountIds=$discountIds, editableFields=$editableFields, frequency=$frequency, invoiceId=$invoiceId, metadata=$metadata, refundIds=$refundIds, retryCount=$retryCount, reviewRequired=$reviewRequired, rowVersion=$rowVersion, status=$status, subscriptionIds=$subscriptionIds, tags=$tags, tax=$tax, totalAmount=$totalAmount, collectionMethod=$collectionMethod, dueAt=$dueAt, dunningState=$dunningState, finalizedAt=$finalizedAt, hostedUrl=$hostedUrl, lines=$lines, memo=$memo, nextReminderAt=$nextReminderAt, nextRetryAt=$nextRetryAt, paymentMethodId=$paymentMethodId, paymentTermsDays=$paymentTermsDays, payments=$payments, pdfUrl=$pdfUrl, reminderSettings=$reminderSettings, reviewDeadline=$reviewDeadline, sentAt=$sentAt, payloadType=$payloadType, additionalProperties=$additionalProperties}"
        }

        class CheckoutSessionBlocked
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val checkoutSessionId: JsonField<String>,
            private val message: JsonField<String>,
            private val payloadType: JsonValue,
            private val domain: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("checkout_session_id")
                @ExcludeMissing
                checkoutSessionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("message")
                @ExcludeMissing
                message: JsonField<String> = JsonMissing.of(),
                @JsonProperty("payload_type")
                @ExcludeMissing
                payloadType: JsonValue = JsonMissing.of(),
                @JsonProperty("domain") @ExcludeMissing domain: JsonField<String> = JsonMissing.of(),
            ) : this(checkoutSessionId, message, payloadType, domain, mutableMapOf())

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun checkoutSessionId(): String = checkoutSessionId.getRequired("checkout_session_id")

            /**
             * The reason that the checkout cannot start a live payment.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun message(): String = message.getRequired("message")

            /**
             * Expected to always return the following:
             * ```kotlin
             * JsonValue.from("CheckoutSessionBlocked")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("payload_type")
            @ExcludeMissing
            fun _payloadType(): JsonValue = payloadType

            /**
             * The origin host that the session has when Dodo Payments sends the webhook. When the
             * host of `return_url` is the reason, it is that host, and `message` tells this. Null
             * when the checkout has no host, or has a host of Dodo Payments, a host of a site for
             * links (for example `l.instagram.com`) or a private address. After the refusal, a page
             * load from a different site can set the host, if the session had no host or a host of
             * Dodo Payments.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun domain(): String? = domain.getNullable("domain")

            /**
             * Returns the raw JSON value of [checkoutSessionId].
             *
             * Unlike [checkoutSessionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("checkout_session_id")
            @ExcludeMissing
            fun _checkoutSessionId(): JsonField<String> = checkoutSessionId

            /**
             * Returns the raw JSON value of [message].
             *
             * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

            /**
             * Returns the raw JSON value of [domain].
             *
             * Unlike [domain], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("domain") @ExcludeMissing fun _domain(): JsonField<String> = domain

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
                 * Returns a mutable builder for constructing an instance of
                 * [CheckoutSessionBlocked].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .checkoutSessionId()
                 * .message()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [CheckoutSessionBlocked]. */
            class Builder internal constructor() {

                private var checkoutSessionId: JsonField<String>? = null
                private var message: JsonField<String>? = null
                private var payloadType: JsonValue = JsonValue.from("CheckoutSessionBlocked")
                private var domain: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(checkoutSessionBlocked: CheckoutSessionBlocked) = apply {
                    checkoutSessionId = checkoutSessionBlocked.checkoutSessionId
                    message = checkoutSessionBlocked.message
                    payloadType = checkoutSessionBlocked.payloadType
                    domain = checkoutSessionBlocked.domain
                    additionalProperties =
                        checkoutSessionBlocked.additionalProperties.toMutableMap()
                }

                fun checkoutSessionId(checkoutSessionId: String) =
                    checkoutSessionId(JsonField.of(checkoutSessionId))

                /**
                 * Sets [Builder.checkoutSessionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.checkoutSessionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun checkoutSessionId(checkoutSessionId: JsonField<String>) = apply {
                    this.checkoutSessionId = checkoutSessionId
                }

                /** The reason that the checkout cannot start a live payment. */
                fun message(message: String) = message(JsonField.of(message))

                /**
                 * Sets [Builder.message] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.message] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun message(message: JsonField<String>) = apply { this.message = message }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```kotlin
                 * JsonValue.from("CheckoutSessionBlocked")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun payloadType(payloadType: JsonValue) = apply { this.payloadType = payloadType }

                /**
                 * The origin host that the session has when Dodo Payments sends the webhook. When
                 * the host of `return_url` is the reason, it is that host, and `message` tells
                 * this. Null when the checkout has no host, or has a host of Dodo Payments, a host
                 * of a site for links (for example `l.instagram.com`) or a private address. After
                 * the refusal, a page load from a different site can set the host, if the session
                 * had no host or a host of Dodo Payments.
                 */
                fun domain(domain: String?) = domain(JsonField.ofNullable(domain))

                /**
                 * Sets [Builder.domain] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.domain] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun domain(domain: JsonField<String>) = apply { this.domain = domain }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CheckoutSessionBlocked].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .checkoutSessionId()
                 * .message()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CheckoutSessionBlocked =
                    CheckoutSessionBlocked(
                        checkRequired("checkoutSessionId", checkoutSessionId),
                        checkRequired("message", message),
                        payloadType,
                        domain,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): CheckoutSessionBlocked = apply {
                if (validated) {
                    return@apply
                }

                checkoutSessionId()
                message()
                _payloadType().let {
                    if (it != JsonValue.from("CheckoutSessionBlocked")) {
                        throw DodoPaymentsInvalidDataException(
                            "'payloadType' is invalid, received $it"
                        )
                    }
                }
                domain()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (checkoutSessionId.asKnown() == null) 0 else 1) +
                    (if (message.asKnown() == null) 0 else 1) +
                    payloadType.let {
                        if (it == JsonValue.from("CheckoutSessionBlocked")) 1 else 0
                    } +
                    (if (domain.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CheckoutSessionBlocked &&
                    checkoutSessionId == other.checkoutSessionId &&
                    message == other.message &&
                    payloadType == other.payloadType &&
                    domain == other.domain &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(checkoutSessionId, message, payloadType, domain, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CheckoutSessionBlocked{checkoutSessionId=$checkoutSessionId, message=$message, payloadType=$payloadType, domain=$domain, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WebhookPayload &&
            businessId == other.businessId &&
            data == other.data &&
            timestamp == other.timestamp &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(businessId, data, timestamp, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "WebhookPayload{businessId=$businessId, data=$data, timestamp=$timestamp, type=$type, additionalProperties=$additionalProperties}"
}
