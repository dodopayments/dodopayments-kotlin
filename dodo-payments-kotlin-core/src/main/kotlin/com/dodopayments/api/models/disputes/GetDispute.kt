// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.FeeAmount
import com.dodopayments.api.models.payments.AcceptedPolicy
import com.dodopayments.api.models.payments.CustomerLimitedDetails
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class GetDispute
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
    private val paymentProvider: JsonField<PaymentProvider>,
    private val respondBy: JsonField<OffsetDateTime>,
    private val draftUpdatedAt: JsonField<OffsetDateTime>,
    private val fee: JsonField<FeeAmount>,
    private val isResolvedByRdr: JsonField<Boolean>,
    private val network: JsonField<String>,
    private val networkReasonCode: JsonField<String>,
    private val reason: JsonField<String>,
    private val reasonTitle: JsonField<String>,
    private val remarks: JsonField<String>,
    private val termsAcceptedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("accepted_policies")
        @ExcludeMissing
        acceptedPolicies: JsonField<List<AcceptedPolicy>> = JsonMissing.of(),
        @JsonProperty("amount") @ExcludeMissing amount: JsonField<String> = JsonMissing.of(),
        @JsonProperty("brand_id") @ExcludeMissing brandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("business_id")
        @ExcludeMissing
        businessId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<String> = JsonMissing.of(),
        @JsonProperty("customer")
        @ExcludeMissing
        customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
        @JsonProperty("dispute_id") @ExcludeMissing disputeId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("dispute_stage")
        @ExcludeMissing
        disputeStage: JsonField<DisputeStage> = JsonMissing.of(),
        @JsonProperty("dispute_status")
        @ExcludeMissing
        disputeStatus: JsonField<DisputeStatus> = JsonMissing.of(),
        @JsonProperty("payment_id") @ExcludeMissing paymentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("payment_provider")
        @ExcludeMissing
        paymentProvider: JsonField<PaymentProvider> = JsonMissing.of(),
        @JsonProperty("respond_by")
        @ExcludeMissing
        respondBy: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("draft_updated_at")
        @ExcludeMissing
        draftUpdatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("fee") @ExcludeMissing fee: JsonField<FeeAmount> = JsonMissing.of(),
        @JsonProperty("is_resolved_by_rdr")
        @ExcludeMissing
        isResolvedByRdr: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("network") @ExcludeMissing network: JsonField<String> = JsonMissing.of(),
        @JsonProperty("network_reason_code")
        @ExcludeMissing
        networkReasonCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason_title")
        @ExcludeMissing
        reasonTitle: JsonField<String> = JsonMissing.of(),
        @JsonProperty("remarks") @ExcludeMissing remarks: JsonField<String> = JsonMissing.of(),
        @JsonProperty("terms_accepted_at")
        @ExcludeMissing
        termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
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
        draftUpdatedAt,
        fee,
        isResolvedByRdr,
        network,
        networkReasonCode,
        reason,
        reasonTitle,
        remarks,
        termsAcceptedAt,
        mutableMapOf(),
    )

    /**
     * The policy links that the customer accepted, one item for each brand.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun acceptedPolicies(): List<AcceptedPolicy> = acceptedPolicies.getRequired("accepted_policies")

    /**
     * The amount involved in the dispute, represented as a string to accommodate precision.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amount(): String = amount.getRequired("amount")

    /**
     * Brand id this dispute belongs to
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun brandId(): String = brandId.getRequired("brand_id")

    /**
     * The unique identifier of the business involved in the dispute.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun businessId(): String = businessId.getRequired("business_id")

    /**
     * The timestamp of when the dispute was created, in UTC.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The currency of the disputed amount, represented as an ISO 4217 currency code.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currency(): String = currency.getRequired("currency")

    /**
     * The customer who filed the dispute
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

    /**
     * The unique identifier of the dispute.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun disputeId(): String = disputeId.getRequired("dispute_id")

    /**
     * The current stage of the dispute process.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun disputeStage(): DisputeStage = disputeStage.getRequired("dispute_stage")

    /**
     * The current status of the dispute.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun disputeStatus(): DisputeStatus = disputeStatus.getRequired("dispute_status")

    /**
     * The unique identifier of the payment associated with the dispute.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentId(): String = paymentId.getRequired("payment_id")

    /**
     * Which processor handled the underlying payment. `stripe` / `adyen` for BYOP routes (the
     * merchant's own payment connector); `dodo` for everything Dodo processed itself.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentProvider(): PaymentProvider = paymentProvider.getRequired("payment_provider")

    /**
     * The time by which the merchant must respond to the dispute, in UTC. An open dispute that has
     * no response by this time is accepted.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun respondBy(): OffsetDateTime = respondBy.getRequired("respond_by")

    /**
     * The last save of the draft evidence of the merchant. Null when the dispute has no draft.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun draftUpdatedAt(): OffsetDateTime? = draftUpdatedAt.getNullable("draft_updated_at")

    /**
     * Dodo's fee for this dispute, net of reversals. It changes when the dispute is resolved
     * through Visa RDR. Null when no fee applies.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fee(): FeeAmount? = fee.getNullable("fee")

    /**
     * Whether the dispute was resolved by Rapid Dispute Resolution
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isResolvedByRdr(): Boolean? = isResolvedByRdr.getNullable("is_resolved_by_rdr")

    /**
     * The card network that has the reason code in its code list, for example `visa` or `upi`. If
     * no list has the code, this is the network of the payment.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun network(): String? = network.getNullable("network")

    /**
     * The reason code that the card network gave to the dispute, for example `10.4`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun networkReasonCode(): String? = networkReasonCode.getNullable("network_reason_code")

    /**
     * Reason for the dispute
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reason(): String? = reason.getNullable("reason")

    /**
     * A short name for the dispute reason, for example "Fraud: card-absent transaction".
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reasonTitle(): String? = reasonTitle.getNullable("reason_title")

    /**
     * Remarks
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun remarks(): String? = remarks.getNullable("remarks")

    /**
     * The time when the customer accepted the policy links of the merchant at checkout. For a
     * payment of a subscription, this is the acceptance of the first payment. Null when the
     * customer accepted no policy links.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun termsAcceptedAt(): OffsetDateTime? = termsAcceptedAt.getNullable("terms_accepted_at")

    /**
     * Returns the raw JSON value of [acceptedPolicies].
     *
     * Unlike [acceptedPolicies], this method doesn't throw if the JSON field has an unexpected
     * type.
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
     * Unlike [businessId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("business_id") @ExcludeMissing fun _businessId(): JsonField<String> = businessId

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
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

    /**
     * Returns the raw JSON value of [customer].
     *
     * Unlike [customer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer")
    @ExcludeMissing
    fun _customer(): JsonField<CustomerLimitedDetails> = customer

    /**
     * Returns the raw JSON value of [disputeId].
     *
     * Unlike [disputeId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dispute_id") @ExcludeMissing fun _disputeId(): JsonField<String> = disputeId

    /**
     * Returns the raw JSON value of [disputeStage].
     *
     * Unlike [disputeStage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dispute_stage")
    @ExcludeMissing
    fun _disputeStage(): JsonField<DisputeStage> = disputeStage

    /**
     * Returns the raw JSON value of [disputeStatus].
     *
     * Unlike [disputeStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dispute_status")
    @ExcludeMissing
    fun _disputeStatus(): JsonField<DisputeStatus> = disputeStatus

    /**
     * Returns the raw JSON value of [paymentId].
     *
     * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_id") @ExcludeMissing fun _paymentId(): JsonField<String> = paymentId

    /**
     * Returns the raw JSON value of [paymentProvider].
     *
     * Unlike [paymentProvider], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_provider")
    @ExcludeMissing
    fun _paymentProvider(): JsonField<PaymentProvider> = paymentProvider

    /**
     * Returns the raw JSON value of [respondBy].
     *
     * Unlike [respondBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("respond_by")
    @ExcludeMissing
    fun _respondBy(): JsonField<OffsetDateTime> = respondBy

    /**
     * Returns the raw JSON value of [draftUpdatedAt].
     *
     * Unlike [draftUpdatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("draft_updated_at")
    @ExcludeMissing
    fun _draftUpdatedAt(): JsonField<OffsetDateTime> = draftUpdatedAt

    /**
     * Returns the raw JSON value of [fee].
     *
     * Unlike [fee], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fee") @ExcludeMissing fun _fee(): JsonField<FeeAmount> = fee

    /**
     * Returns the raw JSON value of [isResolvedByRdr].
     *
     * Unlike [isResolvedByRdr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_resolved_by_rdr")
    @ExcludeMissing
    fun _isResolvedByRdr(): JsonField<Boolean> = isResolvedByRdr

    /**
     * Returns the raw JSON value of [network].
     *
     * Unlike [network], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("network") @ExcludeMissing fun _network(): JsonField<String> = network

    /**
     * Returns the raw JSON value of [networkReasonCode].
     *
     * Unlike [networkReasonCode], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("network_reason_code")
    @ExcludeMissing
    fun _networkReasonCode(): JsonField<String> = networkReasonCode

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [reasonTitle].
     *
     * Unlike [reasonTitle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason_title")
    @ExcludeMissing
    fun _reasonTitle(): JsonField<String> = reasonTitle

    /**
     * Returns the raw JSON value of [remarks].
     *
     * Unlike [remarks], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("remarks") @ExcludeMissing fun _remarks(): JsonField<String> = remarks

    /**
     * Returns the raw JSON value of [termsAcceptedAt].
     *
     * Unlike [termsAcceptedAt], this method doesn't throw if the JSON field has an unexpected type.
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
         * Returns a mutable builder for constructing an instance of [GetDispute].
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

    /** A builder for [GetDispute]. */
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
        private var paymentProvider: JsonField<PaymentProvider>? = null
        private var respondBy: JsonField<OffsetDateTime>? = null
        private var draftUpdatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var fee: JsonField<FeeAmount> = JsonMissing.of()
        private var isResolvedByRdr: JsonField<Boolean> = JsonMissing.of()
        private var network: JsonField<String> = JsonMissing.of()
        private var networkReasonCode: JsonField<String> = JsonMissing.of()
        private var reason: JsonField<String> = JsonMissing.of()
        private var reasonTitle: JsonField<String> = JsonMissing.of()
        private var remarks: JsonField<String> = JsonMissing.of()
        private var termsAcceptedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(getDispute: GetDispute) = apply {
            acceptedPolicies = getDispute.acceptedPolicies.map { it.toMutableList() }
            amount = getDispute.amount
            brandId = getDispute.brandId
            businessId = getDispute.businessId
            createdAt = getDispute.createdAt
            currency = getDispute.currency
            customer = getDispute.customer
            disputeId = getDispute.disputeId
            disputeStage = getDispute.disputeStage
            disputeStatus = getDispute.disputeStatus
            paymentId = getDispute.paymentId
            paymentProvider = getDispute.paymentProvider
            respondBy = getDispute.respondBy
            draftUpdatedAt = getDispute.draftUpdatedAt
            fee = getDispute.fee
            isResolvedByRdr = getDispute.isResolvedByRdr
            network = getDispute.network
            networkReasonCode = getDispute.networkReasonCode
            reason = getDispute.reason
            reasonTitle = getDispute.reasonTitle
            remarks = getDispute.remarks
            termsAcceptedAt = getDispute.termsAcceptedAt
            additionalProperties = getDispute.additionalProperties.toMutableMap()
        }

        /** The policy links that the customer accepted, one item for each brand. */
        fun acceptedPolicies(acceptedPolicies: List<AcceptedPolicy>) =
            acceptedPolicies(JsonField.of(acceptedPolicies))

        /**
         * Sets [Builder.acceptedPolicies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.acceptedPolicies] with a well-typed
         * `List<AcceptedPolicy>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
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

        /** The amount involved in the dispute, represented as a string to accommodate precision. */
        fun amount(amount: String) = amount(JsonField.of(amount))

        /**
         * Sets [Builder.amount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amount] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<String>) = apply { this.amount = amount }

        /** Brand id this dispute belongs to */
        fun brandId(brandId: String) = brandId(JsonField.of(brandId))

        /**
         * Sets [Builder.brandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brandId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

        /** The unique identifier of the business involved in the dispute. */
        fun businessId(businessId: String) = businessId(JsonField.of(businessId))

        /**
         * Sets [Builder.businessId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.businessId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun businessId(businessId: JsonField<String>) = apply { this.businessId = businessId }

        /** The timestamp of when the dispute was created, in UTC. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The currency of the disputed amount, represented as an ISO 4217 currency code. */
        fun currency(currency: String) = currency(JsonField.of(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun currency(currency: JsonField<String>) = apply { this.currency = currency }

        /** The customer who filed the dispute */
        fun customer(customer: CustomerLimitedDetails) = customer(JsonField.of(customer))

        /**
         * Sets [Builder.customer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customer] with a well-typed [CustomerLimitedDetails]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun customer(customer: JsonField<CustomerLimitedDetails>) = apply {
            this.customer = customer
        }

        /** The unique identifier of the dispute. */
        fun disputeId(disputeId: String) = disputeId(JsonField.of(disputeId))

        /**
         * Sets [Builder.disputeId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disputeId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun disputeId(disputeId: JsonField<String>) = apply { this.disputeId = disputeId }

        /** The current stage of the dispute process. */
        fun disputeStage(disputeStage: DisputeStage) = disputeStage(JsonField.of(disputeStage))

        /**
         * Sets [Builder.disputeStage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disputeStage] with a well-typed [DisputeStage] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disputeStage(disputeStage: JsonField<DisputeStage>) = apply {
            this.disputeStage = disputeStage
        }

        /** The current status of the dispute. */
        fun disputeStatus(disputeStatus: DisputeStatus) = disputeStatus(JsonField.of(disputeStatus))

        /**
         * Sets [Builder.disputeStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disputeStatus] with a well-typed [DisputeStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disputeStatus(disputeStatus: JsonField<DisputeStatus>) = apply {
            this.disputeStatus = disputeStatus
        }

        /** The unique identifier of the payment associated with the dispute. */
        fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

        /**
         * Sets [Builder.paymentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

        /**
         * Which processor handled the underlying payment. `stripe` / `adyen` for BYOP routes (the
         * merchant's own payment connector); `dodo` for everything Dodo processed itself.
         */
        fun paymentProvider(paymentProvider: PaymentProvider) =
            paymentProvider(JsonField.of(paymentProvider))

        /**
         * Sets [Builder.paymentProvider] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentProvider] with a well-typed [PaymentProvider]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun paymentProvider(paymentProvider: JsonField<PaymentProvider>) = apply {
            this.paymentProvider = paymentProvider
        }

        /**
         * The time by which the merchant must respond to the dispute, in UTC. An open dispute that
         * has no response by this time is accepted.
         */
        fun respondBy(respondBy: OffsetDateTime) = respondBy(JsonField.of(respondBy))

        /**
         * Sets [Builder.respondBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.respondBy] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun respondBy(respondBy: JsonField<OffsetDateTime>) = apply { this.respondBy = respondBy }

        /**
         * The last save of the draft evidence of the merchant. Null when the dispute has no draft.
         */
        fun draftUpdatedAt(draftUpdatedAt: OffsetDateTime?) =
            draftUpdatedAt(JsonField.ofNullable(draftUpdatedAt))

        /**
         * Sets [Builder.draftUpdatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.draftUpdatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun draftUpdatedAt(draftUpdatedAt: JsonField<OffsetDateTime>) = apply {
            this.draftUpdatedAt = draftUpdatedAt
        }

        /**
         * Dodo's fee for this dispute, net of reversals. It changes when the dispute is resolved
         * through Visa RDR. Null when no fee applies.
         */
        fun fee(fee: FeeAmount?) = fee(JsonField.ofNullable(fee))

        /**
         * Sets [Builder.fee] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fee] with a well-typed [FeeAmount] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
        fun isResolvedByRdr(isResolvedByRdr: Boolean) = isResolvedByRdr(isResolvedByRdr as Boolean?)

        /**
         * Sets [Builder.isResolvedByRdr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isResolvedByRdr] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isResolvedByRdr(isResolvedByRdr: JsonField<Boolean>) = apply {
            this.isResolvedByRdr = isResolvedByRdr
        }

        /**
         * The card network that has the reason code in its code list, for example `visa` or `upi`.
         * If no list has the code, this is the network of the payment.
         */
        fun network(network: String?) = network(JsonField.ofNullable(network))

        /**
         * Sets [Builder.network] to an arbitrary JSON value.
         *
         * You should usually call [Builder.network] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun network(network: JsonField<String>) = apply { this.network = network }

        /** The reason code that the card network gave to the dispute, for example `10.4`. */
        fun networkReasonCode(networkReasonCode: String?) =
            networkReasonCode(JsonField.ofNullable(networkReasonCode))

        /**
         * Sets [Builder.networkReasonCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkReasonCode] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun networkReasonCode(networkReasonCode: JsonField<String>) = apply {
            this.networkReasonCode = networkReasonCode
        }

        /** Reason for the dispute */
        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

        /** A short name for the dispute reason, for example "Fraud: card-absent transaction". */
        fun reasonTitle(reasonTitle: String?) = reasonTitle(JsonField.ofNullable(reasonTitle))

        /**
         * Sets [Builder.reasonTitle] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasonTitle] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reasonTitle(reasonTitle: JsonField<String>) = apply { this.reasonTitle = reasonTitle }

        /** Remarks */
        fun remarks(remarks: String?) = remarks(JsonField.ofNullable(remarks))

        /**
         * Sets [Builder.remarks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.remarks] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun remarks(remarks: JsonField<String>) = apply { this.remarks = remarks }

        /**
         * The time when the customer accepted the policy links of the merchant at checkout. For a
         * payment of a subscription, this is the acceptance of the first payment. Null when the
         * customer accepted no policy links.
         */
        fun termsAcceptedAt(termsAcceptedAt: OffsetDateTime?) =
            termsAcceptedAt(JsonField.ofNullable(termsAcceptedAt))

        /**
         * Sets [Builder.termsAcceptedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.termsAcceptedAt] with a well-typed [OffsetDateTime]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun termsAcceptedAt(termsAcceptedAt: JsonField<OffsetDateTime>) = apply {
            this.termsAcceptedAt = termsAcceptedAt
        }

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
         * Returns an immutable instance of [GetDispute].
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
        fun build(): GetDispute =
            GetDispute(
                checkRequired("acceptedPolicies", acceptedPolicies).map { it.toImmutable() },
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
                draftUpdatedAt,
                fee,
                isResolvedByRdr,
                network,
                networkReasonCode,
                reason,
                reasonTitle,
                remarks,
                termsAcceptedAt,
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
    fun validate(): GetDispute = apply {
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
        draftUpdatedAt()
        fee()?.validate()
        isResolvedByRdr()
        network()
        networkReasonCode()
        reason()
        reasonTitle()
        remarks()
        termsAcceptedAt()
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
            (if (draftUpdatedAt.asKnown() == null) 0 else 1) +
            (fee.asKnown()?.validity() ?: 0) +
            (if (isResolvedByRdr.asKnown() == null) 0 else 1) +
            (if (network.asKnown() == null) 0 else 1) +
            (if (networkReasonCode.asKnown() == null) 0 else 1) +
            (if (reason.asKnown() == null) 0 else 1) +
            (if (reasonTitle.asKnown() == null) 0 else 1) +
            (if (remarks.asKnown() == null) 0 else 1) +
            (if (termsAcceptedAt.asKnown() == null) 0 else 1)

    /**
     * Which processor handled the underlying payment. `stripe` / `adyen` for BYOP routes (the
     * merchant's own payment connector); `dodo` for everything Dodo processed itself.
     */
    class PaymentProvider @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val STRIPE = of("stripe")

            val ADYEN = of("adyen")

            val DODO = of("dodo")

            fun of(value: String) = PaymentProvider(JsonField.of(value))
        }

        /** An enum containing [PaymentProvider]'s known values. */
        enum class Known {
            STRIPE,
            ADYEN,
            DODO,
        }

        /**
         * An enum containing [PaymentProvider]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [PaymentProvider] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            STRIPE,
            ADYEN,
            DODO,
            /**
             * An enum member indicating that [PaymentProvider] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                STRIPE -> Value.STRIPE
                ADYEN -> Value.ADYEN
                DODO -> Value.DODO
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                STRIPE -> Known.STRIPE
                ADYEN -> Known.ADYEN
                DODO -> Known.DODO
                else -> throw DodoPaymentsInvalidDataException("Unknown PaymentProvider: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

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
        fun validate(): PaymentProvider = apply {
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

            return other is PaymentProvider && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GetDispute &&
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
            draftUpdatedAt == other.draftUpdatedAt &&
            fee == other.fee &&
            isResolvedByRdr == other.isResolvedByRdr &&
            network == other.network &&
            networkReasonCode == other.networkReasonCode &&
            reason == other.reason &&
            reasonTitle == other.reasonTitle &&
            remarks == other.remarks &&
            termsAcceptedAt == other.termsAcceptedAt &&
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
            draftUpdatedAt,
            fee,
            isResolvedByRdr,
            network,
            networkReasonCode,
            reason,
            reasonTitle,
            remarks,
            termsAcceptedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "GetDispute{acceptedPolicies=$acceptedPolicies, amount=$amount, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, currency=$currency, customer=$customer, disputeId=$disputeId, disputeStage=$disputeStage, disputeStatus=$disputeStatus, paymentId=$paymentId, paymentProvider=$paymentProvider, respondBy=$respondBy, draftUpdatedAt=$draftUpdatedAt, fee=$fee, isResolvedByRdr=$isResolvedByRdr, network=$network, networkReasonCode=$networkReasonCode, reason=$reason, reasonTitle=$reasonTitle, remarks=$remarks, termsAcceptedAt=$termsAcceptedAt, additionalProperties=$additionalProperties}"
}
