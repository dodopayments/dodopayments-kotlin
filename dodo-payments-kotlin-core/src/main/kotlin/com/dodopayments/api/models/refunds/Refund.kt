// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.refunds

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.FeeAmount
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.CustomerLimitedDetails
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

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
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("brand_id") @ExcludeMissing brandId: JsonField<String> = JsonMissing.of(),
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
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("payment_id") @ExcludeMissing paymentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("refund_id") @ExcludeMissing refundId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<RefundStatus> = JsonMissing.of(),
        @JsonProperty("amount") @ExcludeMissing amount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<Currency> = JsonMissing.of(),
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
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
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
        mutableMapOf(),
    )

    /**
     * Brand id this refund belongs to
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun brandId(): String = brandId.getRequired("brand_id")

    /**
     * The unique identifier of the business issuing the refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun businessId(): String = businessId.getRequired("business_id")

    /**
     * The timestamp of when the refund was created in UTC.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Details about the customer for this refund (from the associated payment)
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

    /**
     * If true the refund is a partial refund
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isPartial(): Boolean = isPartial.getRequired("is_partial")

    /**
     * True when Dodo Payments made this refund automatically because of an Ethoca alert on the
     * payment. An Ethoca alert refund is always a full refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isRefundedByEthoca(): Boolean = isRefundedByEthoca.getRequired("is_refunded_by_ethoca")

    /**
     * Additional metadata stored with the refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * The unique identifier of the payment associated with the refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentId(): String = paymentId.getRequired("payment_id")

    /**
     * The unique identifier of the refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun refundId(): String = refundId.getRequired("refund_id")

    /**
     * The current status of the refund.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): RefundStatus = status.getRequired("status")

    /**
     * The refunded amount.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun amount(): Int? = amount.getNullable("amount")

    /**
     * The currency of the refund, represented as an ISO 4217 currency code.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun currency(): Currency? = currency.getNullable("currency")

    /**
     * Dodo's fee for this refund, net of reversals. It changes when the refund fails. Null when no
     * fee applies.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fee(): FeeAmount? = fee.getNullable("fee")

    /**
     * The reference number that the card network or the bank gives to the refund. The customer can
     * give this number to their bank to trace the refund. It is null until the reference is
     * available.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun networkReference(): String? = networkReference.getNullable("network_reference")

    /**
     * The kind of `network_reference`: ARN, STAN or RRN.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun networkReferenceType(): RefundNetworkReferenceType? =
        networkReferenceType.getNullable("network_reference_type")

    /**
     * The time in UTC when `network_reference` became available. It is null when the reference is
     * not available, or when it became available before this field existed.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun networkReferenceUpdatedAt(): OffsetDateTime? =
        networkReferenceUpdatedAt.getNullable("network_reference_updated_at")

    /**
     * The reason provided for the refund, if any. Optional.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reason(): String? = reason.getNullable("reason")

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
     * Returns the raw JSON value of [customer].
     *
     * Unlike [customer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer")
    @ExcludeMissing
    fun _customer(): JsonField<CustomerLimitedDetails> = customer

    /**
     * Returns the raw JSON value of [isPartial].
     *
     * Unlike [isPartial], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_partial") @ExcludeMissing fun _isPartial(): JsonField<Boolean> = isPartial

    /**
     * Returns the raw JSON value of [isRefundedByEthoca].
     *
     * Unlike [isRefundedByEthoca], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("is_refunded_by_ethoca")
    @ExcludeMissing
    fun _isRefundedByEthoca(): JsonField<Boolean> = isRefundedByEthoca

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [paymentId].
     *
     * Unlike [paymentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_id") @ExcludeMissing fun _paymentId(): JsonField<String> = paymentId

    /**
     * Returns the raw JSON value of [refundId].
     *
     * Unlike [refundId], this method doesn't throw if the JSON field has an unexpected type.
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
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<Currency> = currency

    /**
     * Returns the raw JSON value of [fee].
     *
     * Unlike [fee], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fee") @ExcludeMissing fun _fee(): JsonField<FeeAmount> = fee

    /**
     * Returns the raw JSON value of [networkReference].
     *
     * Unlike [networkReference], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("network_reference")
    @ExcludeMissing
    fun _networkReference(): JsonField<String> = networkReference

    /**
     * Returns the raw JSON value of [networkReferenceType].
     *
     * Unlike [networkReferenceType], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("network_reference_type")
    @ExcludeMissing
    fun _networkReferenceType(): JsonField<RefundNetworkReferenceType> = networkReferenceType

    /**
     * Returns the raw JSON value of [networkReferenceUpdatedAt].
     *
     * Unlike [networkReferenceUpdatedAt], this method doesn't throw if the JSON field has an
     * unexpected type.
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
        private var networkReferenceType: JsonField<RefundNetworkReferenceType> = JsonMissing.of()
        private var networkReferenceUpdatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var reason: JsonField<String> = JsonMissing.of()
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
            additionalProperties = refund.additionalProperties.toMutableMap()
        }

        /** Brand id this refund belongs to */
        fun brandId(brandId: String) = brandId(JsonField.of(brandId))

        /**
         * Sets [Builder.brandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brandId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

        /** The unique identifier of the business issuing the refund. */
        fun businessId(businessId: String) = businessId(JsonField.of(businessId))

        /**
         * Sets [Builder.businessId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.businessId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun businessId(businessId: JsonField<String>) = apply { this.businessId = businessId }

        /** The timestamp of when the refund was created in UTC. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Details about the customer for this refund (from the associated payment) */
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

        /** If true the refund is a partial refund */
        fun isPartial(isPartial: Boolean) = isPartial(JsonField.of(isPartial))

        /**
         * Sets [Builder.isPartial] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPartial] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPartial(isPartial: JsonField<Boolean>) = apply { this.isPartial = isPartial }

        /**
         * True when Dodo Payments made this refund automatically because of an Ethoca alert on the
         * payment. An Ethoca alert refund is always a full refund.
         */
        fun isRefundedByEthoca(isRefundedByEthoca: Boolean) =
            isRefundedByEthoca(JsonField.of(isRefundedByEthoca))

        /**
         * Sets [Builder.isRefundedByEthoca] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isRefundedByEthoca] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isRefundedByEthoca(isRefundedByEthoca: JsonField<Boolean>) = apply {
            this.isRefundedByEthoca = isRefundedByEthoca
        }

        /** Additional metadata stored with the refund. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /** The unique identifier of the payment associated with the refund. */
        fun paymentId(paymentId: String) = paymentId(JsonField.of(paymentId))

        /**
         * Sets [Builder.paymentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun paymentId(paymentId: JsonField<String>) = apply { this.paymentId = paymentId }

        /** The unique identifier of the refund. */
        fun refundId(refundId: String) = refundId(JsonField.of(refundId))

        /**
         * Sets [Builder.refundId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.refundId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun refundId(refundId: JsonField<String>) = apply { this.refundId = refundId }

        /** The current status of the refund. */
        fun status(status: RefundStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [RefundStatus] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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
         * You should usually call [Builder.amount] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<Int>) = apply { this.amount = amount }

        /** The currency of the refund, represented as an ISO 4217 currency code. */
        fun currency(currency: Currency?) = currency(JsonField.ofNullable(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [Currency] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

        /**
         * Dodo's fee for this refund, net of reversals. It changes when the refund fails. Null when
         * no fee applies.
         */
        fun fee(fee: FeeAmount?) = fee(JsonField.ofNullable(fee))

        /**
         * Sets [Builder.fee] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fee] with a well-typed [FeeAmount] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fee(fee: JsonField<FeeAmount>) = apply { this.fee = fee }

        /**
         * The reference number that the card network or the bank gives to the refund. The customer
         * can give this number to their bank to trace the refund. It is null until the reference is
         * available.
         */
        fun networkReference(networkReference: String?) =
            networkReference(JsonField.ofNullable(networkReference))

        /**
         * Sets [Builder.networkReference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkReference] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * [RefundNetworkReferenceType] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun networkReferenceType(networkReferenceType: JsonField<RefundNetworkReferenceType>) =
            apply {
                this.networkReferenceType = networkReferenceType
            }

        /**
         * The time in UTC when `network_reference` became available. It is null when the reference
         * is not available, or when it became available before this field existed.
         */
        fun networkReferenceUpdatedAt(networkReferenceUpdatedAt: OffsetDateTime?) =
            networkReferenceUpdatedAt(JsonField.ofNullable(networkReferenceUpdatedAt))

        /**
         * Sets [Builder.networkReferenceUpdatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkReferenceUpdatedAt] with a well-typed
         * [OffsetDateTime] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun networkReferenceUpdatedAt(networkReferenceUpdatedAt: JsonField<OffsetDateTime>) =
            apply {
                this.networkReferenceUpdatedAt = networkReferenceUpdatedAt
            }

        /** The reason provided for the refund, if any. Optional. */
        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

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
            (if (reason.asKnown() == null) 0 else 1)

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
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Refund{brandId=$brandId, businessId=$businessId, createdAt=$createdAt, customer=$customer, isPartial=$isPartial, isRefundedByEthoca=$isRefundedByEthoca, metadata=$metadata, paymentId=$paymentId, refundId=$refundId, status=$status, amount=$amount, currency=$currency, fee=$fee, networkReference=$networkReference, networkReferenceType=$networkReferenceType, networkReferenceUpdatedAt=$networkReferenceUpdatedAt, reason=$reason, additionalProperties=$additionalProperties}"
}
