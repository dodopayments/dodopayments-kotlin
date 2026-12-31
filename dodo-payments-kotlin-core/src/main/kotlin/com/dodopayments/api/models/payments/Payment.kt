// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.payments

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.discounts.DiscountDetail
import com.dodopayments.api.models.disputes.Dispute
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.subscriptions.AddonCartResponseItem
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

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
    private val disputes: JsonField<List<Dispute>>,
    private val includesUsage: JsonField<Boolean>,
    private val isMultiSubscription: JsonField<Boolean>,
    private val isUpdatePaymentMethod: JsonField<Boolean>,
    private val metadata: JsonField<Metadata>,
    private val paymentId: JsonField<String>,
    private val paymentProvider: JsonField<PaymentProvider>,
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
    private val productCart: JsonField<List<ProductCart>>,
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
    private val upsellJourneyId: JsonField<String>,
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
        @JsonProperty("brand_id") @ExcludeMissing brandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("business_id")
        @ExcludeMissing
        businessId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<Currency> = JsonMissing.of(),
        @JsonProperty("customer")
        @ExcludeMissing
        customer: JsonField<CustomerLimitedDetails> = JsonMissing.of(),
        @JsonProperty("digital_products_delivered")
        @ExcludeMissing
        digitalProductsDelivered: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("disputes")
        @ExcludeMissing
        disputes: JsonField<List<Dispute>> = JsonMissing.of(),
        @JsonProperty("includes_usage")
        @ExcludeMissing
        includesUsage: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_multi_subscription")
        @ExcludeMissing
        isMultiSubscription: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_update_payment_method")
        @ExcludeMissing
        isUpdatePaymentMethod: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("payment_id") @ExcludeMissing paymentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("payment_provider")
        @ExcludeMissing
        paymentProvider: JsonField<PaymentProvider> = JsonMissing.of(),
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
        @JsonProperty("card_type") @ExcludeMissing cardType: JsonField<String> = JsonMissing.of(),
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
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error_message")
        @ExcludeMissing
        errorMessage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("invoice_id") @ExcludeMissing invoiceId: JsonField<String> = JsonMissing.of(),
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
        productCart: JsonField<List<ProductCart>> = JsonMissing.of(),
        @JsonProperty("refund_status")
        @ExcludeMissing
        refundStatus: JsonField<PaymentRefundStatus> = JsonMissing.of(),
        @JsonProperty("settlement_fee")
        @ExcludeMissing
        settlementFee: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("settlement_tax")
        @ExcludeMissing
        settlementTax: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<IntentStatus> = JsonMissing.of(),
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
        @JsonProperty("upsell_journey_id")
        @ExcludeMissing
        upsellJourneyId: JsonField<String> = JsonMissing.of(),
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
        upsellJourneyId,
        mutableMapOf(),
    )

    /**
     * The policy links that the customer accepted, one item for each brand. Empty when
     * `terms_accepted` is false.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun acceptedPolicies(): List<AcceptedPolicy> = acceptedPolicies.getRequired("accepted_policies")

    /**
     * Billing address details for payments
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun billing(): BillingAddress = billing.getRequired("billing")

    /**
     * brand id this payment belongs to
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun brandId(): String = brandId.getRequired("brand_id")

    /**
     * Identifier of the business associated with the payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun businessId(): String = businessId.getRequired("business_id")

    /**
     * Timestamp when the payment was created
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Currency used for the payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currency(): Currency = currency.getRequired("currency")

    /**
     * Details about the customer who made the payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customer(): CustomerLimitedDetails = customer.getRequired("customer")

    /**
     * Whether the digital products purchased in this payment have been delivered.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun digitalProductsDelivered(): Boolean =
        digitalProductsDelivered.getRequired("digital_products_delivered")

    /**
     * List of disputes associated with this payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun disputes(): List<Dispute> = disputes.getRequired("disputes")

    /**
     * True when this payment also bills metered usage or credit overage. The usage is for the
     * billing cycle before the service period, not for the service period. The value is set for
     * each payment status. It is false when `charge_type` is null.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun includesUsage(): Boolean = includesUsage.getRequired("includes_usage")

    /**
     * True when one payment starts more than one subscription. Read this field to find the payment
     * type. Do not read the length of `subscription_ids`. Do not read `subscription_id` for null.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isMultiSubscription(): Boolean = isMultiSubscription.getRequired("is_multi_subscription")

    /**
     * Whether this payment was created solely to update a subscription's payment method (a
     * zero-/setup-amount charge). `false` for normal charges.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isUpdatePaymentMethod(): Boolean =
        isUpdatePaymentMethod.getRequired("is_update_payment_method")

    /**
     * Additional custom data associated with the payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * Unique identifier for the payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentId(): String = paymentId.getRequired("payment_id")

    /**
     * Which processor handled this payment. `stripe` / `adyen` for BYOP routes (the merchant's own
     * payment connector); `dodo` for everything Dodo processed itself.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paymentProvider(): PaymentProvider = paymentProvider.getRequired("payment_provider")

    /**
     * List of refunds issued for this payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun refunds(): List<RefundListItem> = refunds.getRequired("refunds")

    /**
     * Retry attempt number for subscription renewal payments. `0` for the original payment, `1`+
     * for each scheduled off-session retry after a failed renewal. Always `0` for non-subscription
     * payments.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun retryAttempt(): Int = retryAttempt.getRequired("retry_attempt")

    /**
     * The service period of each subscription that this payment pays for. The order is the same as
     * `subscription_ids`. For a plan change charge, the period starts at the plan change and ends
     * at the next billing date. The list is empty unless the payment status is `succeeded`. The
     * list is also empty for a one-time payment, an on-demand charge, or a payment method update.
     * The list is set for `new`, `renewal` and `plan_change` charges that succeeded. It can be
     * empty for some zero-amount payments. A `renewal` with no entry for its subscription bills
     * usage only. That payment does not extend the service period.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun servicePeriods(): List<SubscriptionServicePeriod> =
        servicePeriods.getRequired("service_periods")

    /**
     * The amount that will be credited to your Dodo balance after currency conversion and
     * processing. Especially relevant for adaptive pricing where the customer's payment currency
     * differs from your settlement currency.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun settlementAmount(): Int = settlementAmount.getRequired("settlement_amount")

    /**
     * The currency in which the settlement_amount will be credited to your Dodo balance. This may
     * differ from the customer's payment currency in adaptive pricing scenarios.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun settlementCurrency(): Currency = settlementCurrency.getRequired("settlement_currency")

    /**
     * Every subscription that this payment starts or charges, in a stable order. It is empty for a
     * one-time payment. It holds the value of `subscription_id` when the payment names one
     * subscription.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun subscriptionIds(): List<String> = subscriptionIds.getRequired("subscription_ids")

    /**
     * True when the customer accepted the policy links of the merchant at checkout. A later payment
     * of the same subscription (a renewal, a retry or a plan change) shows the acceptance of the
     * first payment of the subscription.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun termsAccepted(): Boolean = termsAccepted.getRequired("terms_accepted")

    /**
     * Total amount charged to the customer including tax, in the currency's smallest unit (e.g.
     * cents for USD, yen for JPY, fils for KWD — see the currency's decimal places)
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun totalAmount(): Int = totalAmount.getRequired("total_amount")

    /**
     * Expiry month of the card, as two digits from `01` to `12`. For Apple Pay and Google Pay, this
     * is the expiry of the wallet token, which can differ from the expiry of the physical card.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardExpMonth(): String? = cardExpMonth.getNullable("card_exp_month")

    /**
     * Expiry year of the card, as four digits, for example `2029`. For Apple Pay and Google Pay,
     * this is the expiry of the wallet token, which can differ from the expiry of the physical
     * card.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardExpYear(): String? = cardExpYear.getNullable("card_exp_year")

    /**
     * Cardholder name
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardHolderName(): String? = cardHolderName.getNullable("card_holder_name")

    /**
     * ISO2 country code of the card
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardIssuingCountry(): CountryCode? = cardIssuingCountry.getNullable("card_issuing_country")

    /**
     * The last four digits of the card
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardLastFour(): String? = cardLastFour.getNullable("card_last_four")

    /**
     * Card network, in lowercase, for example `visa`, `mastercard` or `amex`. Older payments can
     * carry other casing.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardNetwork(): String? = cardNetwork.getNullable("card_network")

    /**
     * The type of card, in lowercase: `credit`, `debit` or `prepaid`. Older payments can carry
     * other casing.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cardType(): String? = cardType.getNullable("card_type")

    /**
     * The type of subscription charge that this payment is for. Refer to `ChargeType`. The value is
     * set for each payment status, not only for `succeeded`. The value is null when this payment
     * charges no subscription.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun chargeType(): ChargeType? = chargeType.getNullable("charge_type")

    /**
     * If payment is made using a checkout session, this field is set to the id of the session.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun checkoutSessionId(): String? = checkoutSessionId.getNullable("checkout_session_id")

    /**
     * Customer's responses to custom fields collected during checkout
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customFieldResponses(): List<CustomFieldResponse>? =
        customFieldResponses.getNullable("custom_field_responses")

    /**
     * DEPRECATED: Use discounts instead. Returns the first discount's ID if present.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    @Deprecated("Use `discounts` instead.")
    fun discountId(): String? = discountId.getNullable("discount_id")

    /**
     * All stacked discounts applied, ordered by position
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun discounts(): List<DiscountDetail>? = discounts.getNullable("discounts")

    /**
     * An error code if the payment failed
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun errorCode(): String? = errorCode.getNullable("error_code")

    /**
     * An error message if the payment failed. When `error_code` is a recognised unified code, this
     * is the merchant-facing headline + recommended action (Payment Details copy) rather than the
     * raw connector text.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun errorMessage(): String? = errorMessage.getNullable("error_message")

    /**
     * Invoice ID for this payment. Uses India-specific invoice ID if available.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun invoiceId(): String? = invoiceId.getNullable("invoice_id")

    /**
     * DEPRECATED: Use `GET /invoices/payments/{payment_id}` with an API key. URL to download the
     * invoice PDF for this payment. The URL has no signed token. If the business asks for a
     * credential on its invoice links, the URL needs an API key.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
    fun invoiceUrl(): String? = invoiceUrl.getNullable("invoice_url")

    /**
     * Checkout URL
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun paymentLink(): String? = paymentLink.getNullable("payment_link")

    /**
     * Payment method used by customer (e.g. "card", "bank_transfer")
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun paymentMethod(): String? = paymentMethod.getNullable("payment_method")

    /**
     * Identifier of the saved payment method used for this payment, if any.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun paymentMethodId(): String? = paymentMethodId.getNullable("payment_method_id")

    /**
     * Specific type of payment method (e.g. "visa", "mastercard")
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun paymentMethodType(): String? = paymentMethodType.getNullable("payment_method_type")

    /**
     * List of products purchased in a one-time payment
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productCart(): List<ProductCart>? = productCart.getNullable("product_cart")

    /**
     * Summary of the refund status for this payment. None if no succeeded refunds exist.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun refundStatus(): PaymentRefundStatus? = refundStatus.getNullable("refund_status")

    /**
     * Dodo's fees for this payment, less any fee credit, in `settlement_currency`. It is null until
     * the fees are posted. Normally they are posted when the payment succeeds. For IC++ pricing, it
     * is null until the processor settles the payment. It is also null when a fee row is in another
     * currency, for example the USD BYOP fee of a payment that settles in another currency.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun settlementFee(): Long? = settlementFee.getNullable("settlement_fee")

    /**
     * This represents the portion of settlement_amount that corresponds to taxes collected.
     * Especially relevant for adaptive pricing where the tax component must be tracked separately
     * in your Dodo balance.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun settlementTax(): Int? = settlementTax.getNullable("settlement_tax")

    /**
     * Current status of the payment intent
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun status(): IntentStatus? = status.getNullable("status")

    /**
     * Identifier of the subscription if payment is part of a subscription. A multi-subscription
     * payment leaves this null, because no single subscription owns the payment. Read
     * `subscription_ids` for those.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun subscriptionId(): String? = subscriptionId.getNullable("subscription_id")

    /**
     * Amount of tax collected in the currency's smallest unit (e.g. cents for USD, yen for JPY,
     * fils for KWD)
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun tax(): Int? = tax.getNullable("tax")

    /**
     * The time when the customer accepted the policy links. Null when `terms_accepted` is false.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun termsAcceptedAt(): OffsetDateTime? = termsAcceptedAt.getNullable("terms_accepted_at")

    /**
     * How the cardholder completed the 3DS authentication. The value is null when the processor
     * does not report it.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threeDSFlow(): ThreeDSFlow? = threeDSFlow.getNullable("three_ds_flow")

    /**
     * The result of the 3DS authentication, as the processor reports it. The value is null when the
     * processor reports no 3DS data, for example when the payment did not use 3DS.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threeDSStatus(): ThreeDSStatus? = threeDSStatus.getNullable("three_ds_status")

    /**
     * The 3DS protocol version, for example `2.2.0`. The value is null when the processor does not
     * report it.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threeDSVersion(): String? = threeDSVersion.getNullable("three_ds_version")

    /**
     * Timestamp when the payment was last updated
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime? = updatedAt.getNullable("updated_at")

    /**
     * The upsell journey, when the payment is for an upsell offer. The value is null for each other
     * payment, also for the first payment of the journey. Refer to `GET /upsell-journeys/{id}`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun upsellJourneyId(): String? = upsellJourneyId.getNullable("upsell_journey_id")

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
     * Returns the raw JSON value of [billing].
     *
     * Unlike [billing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing") @ExcludeMissing fun _billing(): JsonField<BillingAddress> = billing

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
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<Currency> = currency

    /**
     * Returns the raw JSON value of [customer].
     *
     * Unlike [customer], this method doesn't throw if the JSON field has an unexpected type.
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
     * Unlike [disputes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("disputes") @ExcludeMissing fun _disputes(): JsonField<List<Dispute>> = disputes

    /**
     * Returns the raw JSON value of [includesUsage].
     *
     * Unlike [includesUsage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("includes_usage")
    @ExcludeMissing
    fun _includesUsage(): JsonField<Boolean> = includesUsage

    /**
     * Returns the raw JSON value of [isMultiSubscription].
     *
     * Unlike [isMultiSubscription], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("is_multi_subscription")
    @ExcludeMissing
    fun _isMultiSubscription(): JsonField<Boolean> = isMultiSubscription

    /**
     * Returns the raw JSON value of [isUpdatePaymentMethod].
     *
     * Unlike [isUpdatePaymentMethod], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("is_update_payment_method")
    @ExcludeMissing
    fun _isUpdatePaymentMethod(): JsonField<Boolean> = isUpdatePaymentMethod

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
     * Returns the raw JSON value of [paymentProvider].
     *
     * Unlike [paymentProvider], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_provider")
    @ExcludeMissing
    fun _paymentProvider(): JsonField<PaymentProvider> = paymentProvider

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
     * Unlike [retryAttempt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("retry_attempt")
    @ExcludeMissing
    fun _retryAttempt(): JsonField<Int> = retryAttempt

    /**
     * Returns the raw JSON value of [servicePeriods].
     *
     * Unlike [servicePeriods], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service_periods")
    @ExcludeMissing
    fun _servicePeriods(): JsonField<List<SubscriptionServicePeriod>> = servicePeriods

    /**
     * Returns the raw JSON value of [settlementAmount].
     *
     * Unlike [settlementAmount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("settlement_amount")
    @ExcludeMissing
    fun _settlementAmount(): JsonField<Int> = settlementAmount

    /**
     * Returns the raw JSON value of [settlementCurrency].
     *
     * Unlike [settlementCurrency], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("settlement_currency")
    @ExcludeMissing
    fun _settlementCurrency(): JsonField<Currency> = settlementCurrency

    /**
     * Returns the raw JSON value of [subscriptionIds].
     *
     * Unlike [subscriptionIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("subscription_ids")
    @ExcludeMissing
    fun _subscriptionIds(): JsonField<List<String>> = subscriptionIds

    /**
     * Returns the raw JSON value of [termsAccepted].
     *
     * Unlike [termsAccepted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("terms_accepted")
    @ExcludeMissing
    fun _termsAccepted(): JsonField<Boolean> = termsAccepted

    /**
     * Returns the raw JSON value of [totalAmount].
     *
     * Unlike [totalAmount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("total_amount") @ExcludeMissing fun _totalAmount(): JsonField<Int> = totalAmount

    /**
     * Returns the raw JSON value of [cardExpMonth].
     *
     * Unlike [cardExpMonth], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_exp_month")
    @ExcludeMissing
    fun _cardExpMonth(): JsonField<String> = cardExpMonth

    /**
     * Returns the raw JSON value of [cardExpYear].
     *
     * Unlike [cardExpYear], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_exp_year")
    @ExcludeMissing
    fun _cardExpYear(): JsonField<String> = cardExpYear

    /**
     * Returns the raw JSON value of [cardHolderName].
     *
     * Unlike [cardHolderName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_holder_name")
    @ExcludeMissing
    fun _cardHolderName(): JsonField<String> = cardHolderName

    /**
     * Returns the raw JSON value of [cardIssuingCountry].
     *
     * Unlike [cardIssuingCountry], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("card_issuing_country")
    @ExcludeMissing
    fun _cardIssuingCountry(): JsonField<CountryCode> = cardIssuingCountry

    /**
     * Returns the raw JSON value of [cardLastFour].
     *
     * Unlike [cardLastFour], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_last_four")
    @ExcludeMissing
    fun _cardLastFour(): JsonField<String> = cardLastFour

    /**
     * Returns the raw JSON value of [cardNetwork].
     *
     * Unlike [cardNetwork], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_network")
    @ExcludeMissing
    fun _cardNetwork(): JsonField<String> = cardNetwork

    /**
     * Returns the raw JSON value of [cardType].
     *
     * Unlike [cardType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_type") @ExcludeMissing fun _cardType(): JsonField<String> = cardType

    /**
     * Returns the raw JSON value of [chargeType].
     *
     * Unlike [chargeType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("charge_type")
    @ExcludeMissing
    fun _chargeType(): JsonField<ChargeType> = chargeType

    /**
     * Returns the raw JSON value of [checkoutSessionId].
     *
     * Unlike [checkoutSessionId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("checkout_session_id")
    @ExcludeMissing
    fun _checkoutSessionId(): JsonField<String> = checkoutSessionId

    /**
     * Returns the raw JSON value of [customFieldResponses].
     *
     * Unlike [customFieldResponses], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("custom_field_responses")
    @ExcludeMissing
    fun _customFieldResponses(): JsonField<List<CustomFieldResponse>> = customFieldResponses

    /**
     * Returns the raw JSON value of [discountId].
     *
     * Unlike [discountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("Use `discounts` instead.")
    @JsonProperty("discount_id")
    @ExcludeMissing
    fun _discountId(): JsonField<String> = discountId

    /**
     * Returns the raw JSON value of [discounts].
     *
     * Unlike [discounts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("discounts")
    @ExcludeMissing
    fun _discounts(): JsonField<List<DiscountDetail>> = discounts

    /**
     * Returns the raw JSON value of [errorCode].
     *
     * Unlike [errorCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonField<String> = errorCode

    /**
     * Returns the raw JSON value of [errorMessage].
     *
     * Unlike [errorMessage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error_message")
    @ExcludeMissing
    fun _errorMessage(): JsonField<String> = errorMessage

    /**
     * Returns the raw JSON value of [invoiceId].
     *
     * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("invoice_id") @ExcludeMissing fun _invoiceId(): JsonField<String> = invoiceId

    /**
     * Returns the raw JSON value of [invoiceUrl].
     *
     * Unlike [invoiceUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
    @JsonProperty("invoice_url")
    @ExcludeMissing
    fun _invoiceUrl(): JsonField<String> = invoiceUrl

    /**
     * Returns the raw JSON value of [paymentLink].
     *
     * Unlike [paymentLink], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_link")
    @ExcludeMissing
    fun _paymentLink(): JsonField<String> = paymentLink

    /**
     * Returns the raw JSON value of [paymentMethod].
     *
     * Unlike [paymentMethod], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_method")
    @ExcludeMissing
    fun _paymentMethod(): JsonField<String> = paymentMethod

    /**
     * Returns the raw JSON value of [paymentMethodId].
     *
     * Unlike [paymentMethodId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_method_id")
    @ExcludeMissing
    fun _paymentMethodId(): JsonField<String> = paymentMethodId

    /**
     * Returns the raw JSON value of [paymentMethodType].
     *
     * Unlike [paymentMethodType], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("payment_method_type")
    @ExcludeMissing
    fun _paymentMethodType(): JsonField<String> = paymentMethodType

    /**
     * Returns the raw JSON value of [productCart].
     *
     * Unlike [productCart], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_cart")
    @ExcludeMissing
    fun _productCart(): JsonField<List<ProductCart>> = productCart

    /**
     * Returns the raw JSON value of [refundStatus].
     *
     * Unlike [refundStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("refund_status")
    @ExcludeMissing
    fun _refundStatus(): JsonField<PaymentRefundStatus> = refundStatus

    /**
     * Returns the raw JSON value of [settlementFee].
     *
     * Unlike [settlementFee], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("settlement_fee")
    @ExcludeMissing
    fun _settlementFee(): JsonField<Long> = settlementFee

    /**
     * Returns the raw JSON value of [settlementTax].
     *
     * Unlike [settlementTax], this method doesn't throw if the JSON field has an unexpected type.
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
     * Unlike [subscriptionId], this method doesn't throw if the JSON field has an unexpected type.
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
     * Unlike [termsAcceptedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("terms_accepted_at")
    @ExcludeMissing
    fun _termsAcceptedAt(): JsonField<OffsetDateTime> = termsAcceptedAt

    /**
     * Returns the raw JSON value of [threeDSFlow].
     *
     * Unlike [threeDSFlow], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("three_ds_flow")
    @ExcludeMissing
    fun _threeDSFlow(): JsonField<ThreeDSFlow> = threeDSFlow

    /**
     * Returns the raw JSON value of [threeDSStatus].
     *
     * Unlike [threeDSStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("three_ds_status")
    @ExcludeMissing
    fun _threeDSStatus(): JsonField<ThreeDSStatus> = threeDSStatus

    /**
     * Returns the raw JSON value of [threeDSVersion].
     *
     * Unlike [threeDSVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("three_ds_version")
    @ExcludeMissing
    fun _threeDSVersion(): JsonField<String> = threeDSVersion

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [upsellJourneyId].
     *
     * Unlike [upsellJourneyId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("upsell_journey_id")
    @ExcludeMissing
    fun _upsellJourneyId(): JsonField<String> = upsellJourneyId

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
        private var disputes: JsonField<MutableList<Dispute>>? = null
        private var includesUsage: JsonField<Boolean>? = null
        private var isMultiSubscription: JsonField<Boolean>? = null
        private var isUpdatePaymentMethod: JsonField<Boolean>? = null
        private var metadata: JsonField<Metadata>? = null
        private var paymentId: JsonField<String>? = null
        private var paymentProvider: JsonField<PaymentProvider>? = null
        private var refunds: JsonField<MutableList<RefundListItem>>? = null
        private var retryAttempt: JsonField<Int>? = null
        private var servicePeriods: JsonField<MutableList<SubscriptionServicePeriod>>? = null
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
        private var customFieldResponses: JsonField<MutableList<CustomFieldResponse>>? = null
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
        private var productCart: JsonField<MutableList<ProductCart>>? = null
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
        private var upsellJourneyId: JsonField<String> = JsonMissing.of()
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
            upsellJourneyId = payment.upsellJourneyId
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

        /** Billing address details for payments */
        fun billing(billing: BillingAddress) = billing(JsonField.of(billing))

        /**
         * Sets [Builder.billing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billing] with a well-typed [BillingAddress] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billing(billing: JsonField<BillingAddress>) = apply { this.billing = billing }

        /** brand id this payment belongs to */
        fun brandId(brandId: String) = brandId(JsonField.of(brandId))

        /**
         * Sets [Builder.brandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brandId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

        /** Identifier of the business associated with the payment */
        fun businessId(businessId: String) = businessId(JsonField.of(businessId))

        /**
         * Sets [Builder.businessId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.businessId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun businessId(businessId: JsonField<String>) = apply { this.businessId = businessId }

        /** Timestamp when the payment was created */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Currency used for the payment */
        fun currency(currency: Currency) = currency(JsonField.of(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [Currency] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currency(currency: JsonField<Currency>) = apply { this.currency = currency }

        /** Details about the customer who made the payment */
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

        /** Whether the digital products purchased in this payment have been delivered. */
        fun digitalProductsDelivered(digitalProductsDelivered: Boolean) =
            digitalProductsDelivered(JsonField.of(digitalProductsDelivered))

        /**
         * Sets [Builder.digitalProductsDelivered] to an arbitrary JSON value.
         *
         * You should usually call [Builder.digitalProductsDelivered] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun digitalProductsDelivered(digitalProductsDelivered: JsonField<Boolean>) = apply {
            this.digitalProductsDelivered = digitalProductsDelivered
        }

        /** List of disputes associated with this payment */
        fun disputes(disputes: List<Dispute>) = disputes(JsonField.of(disputes))

        /**
         * Sets [Builder.disputes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disputes] with a well-typed `List<Dispute>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disputes(disputes: JsonField<List<Dispute>>) = apply {
            this.disputes = disputes.map { it.toMutableList() }
        }

        /**
         * Adds a single [Dispute] to [disputes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDispute(dispute: Dispute) = apply {
            disputes =
                (disputes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("disputes", it).add(dispute)
                }
        }

        /**
         * True when this payment also bills metered usage or credit overage. The usage is for the
         * billing cycle before the service period, not for the service period. The value is set for
         * each payment status. It is false when `charge_type` is null.
         */
        fun includesUsage(includesUsage: Boolean) = includesUsage(JsonField.of(includesUsage))

        /**
         * Sets [Builder.includesUsage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includesUsage] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includesUsage(includesUsage: JsonField<Boolean>) = apply {
            this.includesUsage = includesUsage
        }

        /**
         * True when one payment starts more than one subscription. Read this field to find the
         * payment type. Do not read the length of `subscription_ids`. Do not read `subscription_id`
         * for null.
         */
        fun isMultiSubscription(isMultiSubscription: Boolean) =
            isMultiSubscription(JsonField.of(isMultiSubscription))

        /**
         * Sets [Builder.isMultiSubscription] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isMultiSubscription] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isMultiSubscription(isMultiSubscription: JsonField<Boolean>) = apply {
            this.isMultiSubscription = isMultiSubscription
        }

        /**
         * Whether this payment was created solely to update a subscription's payment method (a
         * zero-/setup-amount charge). `false` for normal charges.
         */
        fun isUpdatePaymentMethod(isUpdatePaymentMethod: Boolean) =
            isUpdatePaymentMethod(JsonField.of(isUpdatePaymentMethod))

        /**
         * Sets [Builder.isUpdatePaymentMethod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isUpdatePaymentMethod] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isUpdatePaymentMethod(isUpdatePaymentMethod: JsonField<Boolean>) = apply {
            this.isUpdatePaymentMethod = isUpdatePaymentMethod
        }

        /** Additional custom data associated with the payment */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /** Unique identifier for the payment */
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
         * Which processor handled this payment. `stripe` / `adyen` for BYOP routes (the merchant's
         * own payment connector); `dodo` for everything Dodo processed itself.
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

        /** List of refunds issued for this payment */
        fun refunds(refunds: List<RefundListItem>) = refunds(JsonField.of(refunds))

        /**
         * Sets [Builder.refunds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.refunds] with a well-typed `List<RefundListItem>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * Retry attempt number for subscription renewal payments. `0` for the original payment,
         * `1`+ for each scheduled off-session retry after a failed renewal. Always `0` for
         * non-subscription payments.
         */
        fun retryAttempt(retryAttempt: Int) = retryAttempt(JsonField.of(retryAttempt))

        /**
         * Sets [Builder.retryAttempt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.retryAttempt] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun retryAttempt(retryAttempt: JsonField<Int>) = apply { this.retryAttempt = retryAttempt }

        /**
         * The service period of each subscription that this payment pays for. The order is the same
         * as `subscription_ids`. For a plan change charge, the period starts at the plan change and
         * ends at the next billing date. The list is empty unless the payment status is
         * `succeeded`. The list is also empty for a one-time payment, an on-demand charge, or a
         * payment method update. The list is set for `new`, `renewal` and `plan_change` charges
         * that succeeded. It can be empty for some zero-amount payments. A `renewal` with no entry
         * for its subscription bills usage only. That payment does not extend the service period.
         */
        fun servicePeriods(servicePeriods: List<SubscriptionServicePeriod>) =
            servicePeriods(JsonField.of(servicePeriods))

        /**
         * Sets [Builder.servicePeriods] to an arbitrary JSON value.
         *
         * You should usually call [Builder.servicePeriods] with a well-typed
         * `List<SubscriptionServicePeriod>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun servicePeriods(servicePeriods: JsonField<List<SubscriptionServicePeriod>>) = apply {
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
         * The amount that will be credited to your Dodo balance after currency conversion and
         * processing. Especially relevant for adaptive pricing where the customer's payment
         * currency differs from your settlement currency.
         */
        fun settlementAmount(settlementAmount: Int) =
            settlementAmount(JsonField.of(settlementAmount))

        /**
         * Sets [Builder.settlementAmount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.settlementAmount] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun settlementAmount(settlementAmount: JsonField<Int>) = apply {
            this.settlementAmount = settlementAmount
        }

        /**
         * The currency in which the settlement_amount will be credited to your Dodo balance. This
         * may differ from the customer's payment currency in adaptive pricing scenarios.
         */
        fun settlementCurrency(settlementCurrency: Currency) =
            settlementCurrency(JsonField.of(settlementCurrency))

        /**
         * Sets [Builder.settlementCurrency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.settlementCurrency] with a well-typed [Currency] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun settlementCurrency(settlementCurrency: JsonField<Currency>) = apply {
            this.settlementCurrency = settlementCurrency
        }

        /**
         * Every subscription that this payment starts or charges, in a stable order. It is empty
         * for a one-time payment. It holds the value of `subscription_id` when the payment names
         * one subscription.
         */
        fun subscriptionIds(subscriptionIds: List<String>) =
            subscriptionIds(JsonField.of(subscriptionIds))

        /**
         * Sets [Builder.subscriptionIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subscriptionIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * True when the customer accepted the policy links of the merchant at checkout. A later
         * payment of the same subscription (a renewal, a retry or a plan change) shows the
         * acceptance of the first payment of the subscription.
         */
        fun termsAccepted(termsAccepted: Boolean) = termsAccepted(JsonField.of(termsAccepted))

        /**
         * Sets [Builder.termsAccepted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.termsAccepted] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun termsAccepted(termsAccepted: JsonField<Boolean>) = apply {
            this.termsAccepted = termsAccepted
        }

        /**
         * Total amount charged to the customer including tax, in the currency's smallest unit (e.g.
         * cents for USD, yen for JPY, fils for KWD — see the currency's decimal places)
         */
        fun totalAmount(totalAmount: Int) = totalAmount(JsonField.of(totalAmount))

        /**
         * Sets [Builder.totalAmount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.totalAmount] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun totalAmount(totalAmount: JsonField<Int>) = apply { this.totalAmount = totalAmount }

        /**
         * Expiry month of the card, as two digits from `01` to `12`. For Apple Pay and Google Pay,
         * this is the expiry of the wallet token, which can differ from the expiry of the physical
         * card.
         */
        fun cardExpMonth(cardExpMonth: String?) = cardExpMonth(JsonField.ofNullable(cardExpMonth))

        /**
         * Sets [Builder.cardExpMonth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardExpMonth] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cardExpMonth(cardExpMonth: JsonField<String>) = apply {
            this.cardExpMonth = cardExpMonth
        }

        /**
         * Expiry year of the card, as four digits, for example `2029`. For Apple Pay and Google
         * Pay, this is the expiry of the wallet token, which can differ from the expiry of the
         * physical card.
         */
        fun cardExpYear(cardExpYear: String?) = cardExpYear(JsonField.ofNullable(cardExpYear))

        /**
         * Sets [Builder.cardExpYear] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardExpYear] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cardExpYear(cardExpYear: JsonField<String>) = apply { this.cardExpYear = cardExpYear }

        /** Cardholder name */
        fun cardHolderName(cardHolderName: String?) =
            cardHolderName(JsonField.ofNullable(cardHolderName))

        /**
         * Sets [Builder.cardHolderName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardHolderName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * You should usually call [Builder.cardIssuingCountry] with a well-typed [CountryCode]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun cardIssuingCountry(cardIssuingCountry: JsonField<CountryCode>) = apply {
            this.cardIssuingCountry = cardIssuingCountry
        }

        /** The last four digits of the card */
        fun cardLastFour(cardLastFour: String?) = cardLastFour(JsonField.ofNullable(cardLastFour))

        /**
         * Sets [Builder.cardLastFour] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardLastFour] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cardLastFour(cardLastFour: JsonField<String>) = apply {
            this.cardLastFour = cardLastFour
        }

        /**
         * Card network, in lowercase, for example `visa`, `mastercard` or `amex`. Older payments
         * can carry other casing.
         */
        fun cardNetwork(cardNetwork: String?) = cardNetwork(JsonField.ofNullable(cardNetwork))

        /**
         * Sets [Builder.cardNetwork] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardNetwork] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cardNetwork(cardNetwork: JsonField<String>) = apply { this.cardNetwork = cardNetwork }

        /**
         * The type of card, in lowercase: `credit`, `debit` or `prepaid`. Older payments can carry
         * other casing.
         */
        fun cardType(cardType: String?) = cardType(JsonField.ofNullable(cardType))

        /**
         * Sets [Builder.cardType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardType] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cardType(cardType: JsonField<String>) = apply { this.cardType = cardType }

        /**
         * The type of subscription charge that this payment is for. Refer to `ChargeType`. The
         * value is set for each payment status, not only for `succeeded`. The value is null when
         * this payment charges no subscription.
         */
        fun chargeType(chargeType: ChargeType?) = chargeType(JsonField.ofNullable(chargeType))

        /**
         * Sets [Builder.chargeType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chargeType] with a well-typed [ChargeType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun chargeType(chargeType: JsonField<ChargeType>) = apply { this.chargeType = chargeType }

        /**
         * If payment is made using a checkout session, this field is set to the id of the session.
         */
        fun checkoutSessionId(checkoutSessionId: String?) =
            checkoutSessionId(JsonField.ofNullable(checkoutSessionId))

        /**
         * Sets [Builder.checkoutSessionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.checkoutSessionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * `List<CustomFieldResponse>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun customFieldResponses(customFieldResponses: JsonField<List<CustomFieldResponse>>) =
            apply {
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

        /** DEPRECATED: Use discounts instead. Returns the first discount's ID if present. */
        @Deprecated("Use `discounts` instead.")
        fun discountId(discountId: String?) = discountId(JsonField.ofNullable(discountId))

        /**
         * Sets [Builder.discountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discountId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        @Deprecated("Use `discounts` instead.")
        fun discountId(discountId: JsonField<String>) = apply { this.discountId = discountId }

        /** All stacked discounts applied, ordered by position */
        fun discounts(discounts: List<DiscountDetail>?) = discounts(JsonField.ofNullable(discounts))

        /**
         * Sets [Builder.discounts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discounts] with a well-typed `List<DiscountDetail>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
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
         * You should usually call [Builder.errorCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonField<String>) = apply { this.errorCode = errorCode }

        /**
         * An error message if the payment failed. When `error_code` is a recognised unified code,
         * this is the merchant-facing headline + recommended action (Payment Details copy) rather
         * than the raw connector text.
         */
        fun errorMessage(errorMessage: String?) = errorMessage(JsonField.ofNullable(errorMessage))

        /**
         * Sets [Builder.errorMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.errorMessage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorMessage(errorMessage: JsonField<String>) = apply {
            this.errorMessage = errorMessage
        }

        /** Invoice ID for this payment. Uses India-specific invoice ID if available. */
        fun invoiceId(invoiceId: String?) = invoiceId(JsonField.ofNullable(invoiceId))

        /**
         * Sets [Builder.invoiceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.invoiceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun invoiceId(invoiceId: JsonField<String>) = apply { this.invoiceId = invoiceId }

        /**
         * DEPRECATED: Use `GET /invoices/payments/{payment_id}` with an API key. URL to download
         * the invoice PDF for this payment. The URL has no signed token. If the business asks for a
         * credential on its invoice links, the URL needs an API key.
         */
        @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
        fun invoiceUrl(invoiceUrl: String?) = invoiceUrl(JsonField.ofNullable(invoiceUrl))

        /**
         * Sets [Builder.invoiceUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.invoiceUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        @Deprecated("Use `GET /invoices/payments/{payment_id}` with an API key.")
        fun invoiceUrl(invoiceUrl: JsonField<String>) = apply { this.invoiceUrl = invoiceUrl }

        /** Checkout URL */
        fun paymentLink(paymentLink: String?) = paymentLink(JsonField.ofNullable(paymentLink))

        /**
         * Sets [Builder.paymentLink] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentLink] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun paymentLink(paymentLink: JsonField<String>) = apply { this.paymentLink = paymentLink }

        /** Payment method used by customer (e.g. "card", "bank_transfer") */
        fun paymentMethod(paymentMethod: String?) =
            paymentMethod(JsonField.ofNullable(paymentMethod))

        /**
         * Sets [Builder.paymentMethod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentMethod] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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
         * You should usually call [Builder.paymentMethodId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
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
         * You should usually call [Builder.paymentMethodType] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun paymentMethodType(paymentMethodType: JsonField<String>) = apply {
            this.paymentMethodType = paymentMethodType
        }

        /** List of products purchased in a one-time payment */
        fun productCart(productCart: List<ProductCart>?) =
            productCart(JsonField.ofNullable(productCart))

        /**
         * Sets [Builder.productCart] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productCart] with a well-typed `List<ProductCart>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun productCart(productCart: JsonField<List<ProductCart>>) = apply {
            this.productCart = productCart.map { it.toMutableList() }
        }

        /**
         * Adds a single [ProductCart] to [Builder.productCart].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProductCart(productCart: ProductCart) = apply {
            this.productCart =
                (this.productCart ?: JsonField.of(mutableListOf())).also {
                    checkKnown("productCart", it).add(productCart)
                }
        }

        /** Summary of the refund status for this payment. None if no succeeded refunds exist. */
        fun refundStatus(refundStatus: PaymentRefundStatus?) =
            refundStatus(JsonField.ofNullable(refundStatus))

        /**
         * Sets [Builder.refundStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.refundStatus] with a well-typed [PaymentRefundStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun refundStatus(refundStatus: JsonField<PaymentRefundStatus>) = apply {
            this.refundStatus = refundStatus
        }

        /**
         * Dodo's fees for this payment, less any fee credit, in `settlement_currency`. It is null
         * until the fees are posted. Normally they are posted when the payment succeeds. For IC++
         * pricing, it is null until the processor settles the payment. It is also null when a fee
         * row is in another currency, for example the USD BYOP fee of a payment that settles in
         * another currency.
         */
        fun settlementFee(settlementFee: Long?) = settlementFee(JsonField.ofNullable(settlementFee))

        /**
         * Alias for [Builder.settlementFee].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun settlementFee(settlementFee: Long) = settlementFee(settlementFee as Long?)

        /**
         * Sets [Builder.settlementFee] to an arbitrary JSON value.
         *
         * You should usually call [Builder.settlementFee] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun settlementFee(settlementFee: JsonField<Long>) = apply {
            this.settlementFee = settlementFee
        }

        /**
         * This represents the portion of settlement_amount that corresponds to taxes collected.
         * Especially relevant for adaptive pricing where the tax component must be tracked
         * separately in your Dodo balance.
         */
        fun settlementTax(settlementTax: Int?) = settlementTax(JsonField.ofNullable(settlementTax))

        /**
         * Alias for [Builder.settlementTax].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun settlementTax(settlementTax: Int) = settlementTax(settlementTax as Int?)

        /**
         * Sets [Builder.settlementTax] to an arbitrary JSON value.
         *
         * You should usually call [Builder.settlementTax] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun settlementTax(settlementTax: JsonField<Int>) = apply {
            this.settlementTax = settlementTax
        }

        /** Current status of the payment intent */
        fun status(status: IntentStatus?) = status(JsonField.ofNullable(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [IntentStatus] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun status(status: JsonField<IntentStatus>) = apply { this.status = status }

        /**
         * Identifier of the subscription if payment is part of a subscription. A multi-subscription
         * payment leaves this null, because no single subscription owns the payment. Read
         * `subscription_ids` for those.
         */
        fun subscriptionId(subscriptionId: String?) =
            subscriptionId(JsonField.ofNullable(subscriptionId))

        /**
         * Sets [Builder.subscriptionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subscriptionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun subscriptionId(subscriptionId: JsonField<String>) = apply {
            this.subscriptionId = subscriptionId
        }

        /**
         * Amount of tax collected in the currency's smallest unit (e.g. cents for USD, yen for JPY,
         * fils for KWD)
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
         * You should usually call [Builder.tax] with a well-typed [Int] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tax(tax: JsonField<Int>) = apply { this.tax = tax }

        /**
         * The time when the customer accepted the policy links. Null when `terms_accepted` is
         * false.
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

        /**
         * How the cardholder completed the 3DS authentication. The value is null when the processor
         * does not report it.
         */
        fun threeDSFlow(threeDSFlow: ThreeDSFlow?) = threeDSFlow(JsonField.ofNullable(threeDSFlow))

        /**
         * Sets [Builder.threeDSFlow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threeDSFlow] with a well-typed [ThreeDSFlow] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun threeDSFlow(threeDSFlow: JsonField<ThreeDSFlow>) = apply {
            this.threeDSFlow = threeDSFlow
        }

        /**
         * The result of the 3DS authentication, as the processor reports it. The value is null when
         * the processor reports no 3DS data, for example when the payment did not use 3DS.
         */
        fun threeDSStatus(threeDSStatus: ThreeDSStatus?) =
            threeDSStatus(JsonField.ofNullable(threeDSStatus))

        /**
         * Sets [Builder.threeDSStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threeDSStatus] with a well-typed [ThreeDSStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun threeDSStatus(threeDSStatus: JsonField<ThreeDSStatus>) = apply {
            this.threeDSStatus = threeDSStatus
        }

        /**
         * The 3DS protocol version, for example `2.2.0`. The value is null when the processor does
         * not report it.
         */
        fun threeDSVersion(threeDSVersion: String?) =
            threeDSVersion(JsonField.ofNullable(threeDSVersion))

        /**
         * Sets [Builder.threeDSVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threeDSVersion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun threeDSVersion(threeDSVersion: JsonField<String>) = apply {
            this.threeDSVersion = threeDSVersion
        }

        /** Timestamp when the payment was last updated */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * The upsell journey, when the payment is for an upsell offer. The value is null for each
         * other payment, also for the first payment of the journey. Refer to `GET
         * /upsell-journeys/{id}`.
         */
        fun upsellJourneyId(upsellJourneyId: String?) =
            upsellJourneyId(JsonField.ofNullable(upsellJourneyId))

        /**
         * Sets [Builder.upsellJourneyId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.upsellJourneyId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun upsellJourneyId(upsellJourneyId: JsonField<String>) = apply {
            this.upsellJourneyId = upsellJourneyId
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
                checkRequired("acceptedPolicies", acceptedPolicies).map { it.toImmutable() },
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
                upsellJourneyId,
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
        upsellJourneyId()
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
            (if (upsellJourneyId.asKnown() == null) 0 else 1)

    /**
     * Which processor handled this payment. `stripe` / `adyen` for BYOP routes (the merchant's own
     * payment connector); `dodo` for everything Dodo processed itself.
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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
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

    class ProductCart
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val productId: JsonField<String>,
        private val quantity: JsonField<Int>,
        private val addons: JsonField<List<AddonCartResponseItem>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("product_id")
            @ExcludeMissing
            productId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("quantity") @ExcludeMissing quantity: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("addons")
            @ExcludeMissing
            addons: JsonField<List<AddonCartResponseItem>> = JsonMissing.of(),
        ) : this(productId, quantity, addons, mutableMapOf())

        /**
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun productId(): String = productId.getRequired("product_id")

        /**
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun quantity(): Int = quantity.getRequired("quantity")

        /**
         * The add-ons of this product line. Empty when the line has no add-ons.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun addons(): List<AddonCartResponseItem>? = addons.getNullable("addons")

        /**
         * Returns the raw JSON value of [productId].
         *
         * Unlike [productId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("product_id") @ExcludeMissing fun _productId(): JsonField<String> = productId

        /**
         * Returns the raw JSON value of [quantity].
         *
         * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("quantity") @ExcludeMissing fun _quantity(): JsonField<Int> = quantity

        /**
         * Returns the raw JSON value of [addons].
         *
         * Unlike [addons], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("addons")
        @ExcludeMissing
        fun _addons(): JsonField<List<AddonCartResponseItem>> = addons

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
             * Returns a mutable builder for constructing an instance of [ProductCart].
             *
             * The following fields are required:
             * ```kotlin
             * .productId()
             * .quantity()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [ProductCart]. */
        class Builder internal constructor() {

            private var productId: JsonField<String>? = null
            private var quantity: JsonField<Int>? = null
            private var addons: JsonField<MutableList<AddonCartResponseItem>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(productCart: ProductCart) = apply {
                productId = productCart.productId
                quantity = productCart.quantity
                addons = productCart.addons.map { it.toMutableList() }
                additionalProperties = productCart.additionalProperties.toMutableMap()
            }

            fun productId(productId: String) = productId(JsonField.of(productId))

            /**
             * Sets [Builder.productId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.productId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun productId(productId: JsonField<String>) = apply { this.productId = productId }

            fun quantity(quantity: Int) = quantity(JsonField.of(quantity))

            /**
             * Sets [Builder.quantity] to an arbitrary JSON value.
             *
             * You should usually call [Builder.quantity] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun quantity(quantity: JsonField<Int>) = apply { this.quantity = quantity }

            /** The add-ons of this product line. Empty when the line has no add-ons. */
            fun addons(addons: List<AddonCartResponseItem>) = addons(JsonField.of(addons))

            /**
             * Sets [Builder.addons] to an arbitrary JSON value.
             *
             * You should usually call [Builder.addons] with a well-typed
             * `List<AddonCartResponseItem>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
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
             * Returns an immutable instance of [ProductCart].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .productId()
             * .quantity()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ProductCart =
                ProductCart(
                    checkRequired("productId", productId),
                    checkRequired("quantity", quantity),
                    (addons ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): ProductCart = apply {
            if (validated) {
                return@apply
            }

            productId()
            quantity()
            addons()?.forEach { it.validate() }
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
            (if (productId.asKnown() == null) 0 else 1) +
                (if (quantity.asKnown() == null) 0 else 1) +
                (addons.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ProductCart &&
                productId == other.productId &&
                quantity == other.quantity &&
                addons == other.addons &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(productId, quantity, addons, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ProductCart{productId=$productId, quantity=$quantity, addons=$addons, additionalProperties=$additionalProperties}"
    }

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
            upsellJourneyId == other.upsellJourneyId &&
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
            upsellJourneyId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Payment{acceptedPolicies=$acceptedPolicies, billing=$billing, brandId=$brandId, businessId=$businessId, createdAt=$createdAt, currency=$currency, customer=$customer, digitalProductsDelivered=$digitalProductsDelivered, disputes=$disputes, includesUsage=$includesUsage, isMultiSubscription=$isMultiSubscription, isUpdatePaymentMethod=$isUpdatePaymentMethod, metadata=$metadata, paymentId=$paymentId, paymentProvider=$paymentProvider, refunds=$refunds, retryAttempt=$retryAttempt, servicePeriods=$servicePeriods, settlementAmount=$settlementAmount, settlementCurrency=$settlementCurrency, subscriptionIds=$subscriptionIds, termsAccepted=$termsAccepted, totalAmount=$totalAmount, cardExpMonth=$cardExpMonth, cardExpYear=$cardExpYear, cardHolderName=$cardHolderName, cardIssuingCountry=$cardIssuingCountry, cardLastFour=$cardLastFour, cardNetwork=$cardNetwork, cardType=$cardType, chargeType=$chargeType, checkoutSessionId=$checkoutSessionId, customFieldResponses=$customFieldResponses, discountId=$discountId, discounts=$discounts, errorCode=$errorCode, errorMessage=$errorMessage, invoiceId=$invoiceId, invoiceUrl=$invoiceUrl, paymentLink=$paymentLink, paymentMethod=$paymentMethod, paymentMethodId=$paymentMethodId, paymentMethodType=$paymentMethodType, productCart=$productCart, refundStatus=$refundStatus, settlementFee=$settlementFee, settlementTax=$settlementTax, status=$status, subscriptionId=$subscriptionId, tax=$tax, termsAcceptedAt=$termsAcceptedAt, threeDSFlow=$threeDSFlow, threeDSStatus=$threeDSStatus, threeDSVersion=$threeDSVersion, updatedAt=$updatedAt, upsellJourneyId=$upsellJourneyId, additionalProperties=$additionalProperties}"
}
