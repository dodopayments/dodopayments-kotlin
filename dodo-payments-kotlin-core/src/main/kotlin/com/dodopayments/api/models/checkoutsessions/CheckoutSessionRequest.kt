// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.checkoutsessions

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AttachExistingCustomer
import com.dodopayments.api.models.payments.CustomerRequest
import com.dodopayments.api.models.payments.NewCustomer
import com.dodopayments.api.models.payments.PaymentMethodTypes
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

class CheckoutSessionRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val productCart: JsonField<List<ProductItemReq>>,
    private val allowedPaymentMethodTypes: JsonField<List<PaymentMethodTypes>>,
    private val billingAddress: JsonField<CheckoutSessionBillingAddress>,
    private val billingCurrency: JsonField<Currency>,
    private val cancelUrl: JsonField<String>,
    private val confirm: JsonField<Boolean>,
    private val customFields: JsonField<List<CustomField>>,
    private val customer: JsonField<CustomerRequest>,
    private val customerBusinessName: JsonField<String>,
    private val customization: JsonField<CheckoutSessionCustomization>,
    private val discountCode: JsonField<String>,
    private val discountCodes: JsonField<List<String>>,
    private val featureFlags: JsonField<CheckoutSessionFlags>,
    private val force3ds: JsonField<Boolean>,
    private val mandateMinAmountInrPaise: JsonField<Int>,
    private val metadata: JsonField<Metadata>,
    private val minimalAddress: JsonField<Boolean>,
    private val paymentMethodId: JsonField<String>,
    private val productCollectionId: JsonField<String>,
    private val returnUrl: JsonField<String>,
    private val sessionExpiresInMinutes: JsonField<Int>,
    private val shortLink: JsonField<Boolean>,
    private val showSavedPaymentMethods: JsonField<Boolean>,
    private val subscriptionData: JsonField<SubscriptionData>,
    private val taxId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("product_cart")
        @ExcludeMissing
        productCart: JsonField<List<ProductItemReq>> = JsonMissing.of(),
        @JsonProperty("allowed_payment_method_types")
        @ExcludeMissing
        allowedPaymentMethodTypes: JsonField<List<PaymentMethodTypes>> = JsonMissing.of(),
        @JsonProperty("billing_address")
        @ExcludeMissing
        billingAddress: JsonField<CheckoutSessionBillingAddress> = JsonMissing.of(),
        @JsonProperty("billing_currency")
        @ExcludeMissing
        billingCurrency: JsonField<Currency> = JsonMissing.of(),
        @JsonProperty("cancel_url") @ExcludeMissing cancelUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("confirm") @ExcludeMissing confirm: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("custom_fields")
        @ExcludeMissing
        customFields: JsonField<List<CustomField>> = JsonMissing.of(),
        @JsonProperty("customer")
        @ExcludeMissing
        customer: JsonField<CustomerRequest> = JsonMissing.of(),
        @JsonProperty("customer_business_name")
        @ExcludeMissing
        customerBusinessName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("customization")
        @ExcludeMissing
        customization: JsonField<CheckoutSessionCustomization> = JsonMissing.of(),
        @JsonProperty("discount_code")
        @ExcludeMissing
        discountCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("discount_codes")
        @ExcludeMissing
        discountCodes: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("feature_flags")
        @ExcludeMissing
        featureFlags: JsonField<CheckoutSessionFlags> = JsonMissing.of(),
        @JsonProperty("force_3ds") @ExcludeMissing force3ds: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("mandate_min_amount_inr_paise")
        @ExcludeMissing
        mandateMinAmountInrPaise: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("minimal_address")
        @ExcludeMissing
        minimalAddress: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("payment_method_id")
        @ExcludeMissing
        paymentMethodId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("product_collection_id")
        @ExcludeMissing
        productCollectionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("return_url") @ExcludeMissing returnUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("session_expires_in_minutes")
        @ExcludeMissing
        sessionExpiresInMinutes: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("short_link")
        @ExcludeMissing
        shortLink: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("show_saved_payment_methods")
        @ExcludeMissing
        showSavedPaymentMethods: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("subscription_data")
        @ExcludeMissing
        subscriptionData: JsonField<SubscriptionData> = JsonMissing.of(),
        @JsonProperty("tax_id") @ExcludeMissing taxId: JsonField<String> = JsonMissing.of(),
    ) : this(
        productCart,
        allowedPaymentMethodTypes,
        billingAddress,
        billingCurrency,
        cancelUrl,
        confirm,
        customFields,
        customer,
        customerBusinessName,
        customization,
        discountCode,
        discountCodes,
        featureFlags,
        force3ds,
        mandateMinAmountInrPaise,
        metadata,
        minimalAddress,
        paymentMethodId,
        productCollectionId,
        returnUrl,
        sessionExpiresInMinutes,
        shortLink,
        showSavedPaymentMethods,
        subscriptionData,
        taxId,
        mutableMapOf(),
    )

    /**
     * The products of the checkout. A cart holds at most 20 of them, one-time and subscription
     * products together. An empty cart is valid for the product-collection flow, where the customer
     * chooses the product later.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun productCart(): List<ProductItemReq> = productCart.getRequired("product_cart")

    /**
     * Customers will never see payment methods that are not in this list. However, adding a method
     * here does not guarantee customers will see it. Availability still depends on other factors
     * (e.g., customer location, merchant settings).
     *
     * Disclaimar: Always provide 'credit' and 'debit' as a fallback. If all payment methods are
     * unavailable, checkout session will fail.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun allowedPaymentMethodTypes(): List<PaymentMethodTypes>? =
        allowedPaymentMethodTypes.getNullable("allowed_payment_method_types")

    /**
     * Billing address information for the session
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun billingAddress(): CheckoutSessionBillingAddress? =
        billingAddress.getNullable("billing_address")

    /**
     * The currency to charge the customer in.
     *
     * Adaptive pricing must be enabled for the business. The customer then pays in this currency.
     * If you do not set it, the currency comes from the billing country.
     *
     * If adaptive pricing is disabled, the API discards this field. The currency then comes from
     * the product price, or from the billing country.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun billingCurrency(): Currency? = billingCurrency.getNullable("billing_currency")

    /**
     * The URL to redirect the customer if they cancel or go back from the checkout. If not
     * provided, the back button will not be displayed.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cancelUrl(): String? = cancelUrl.getNullable("cancel_url")

    /**
     * If confirm is true, all the details will be finalized. If required data is missing, an API
     * error is thrown.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun confirm(): Boolean? = confirm.getNullable("confirm")

    /**
     * Custom fields to collect from customer during checkout (max 5 fields)
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customFields(): List<CustomField>? = customFields.getNullable("custom_fields")

    /**
     * Customer details for the session
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customer(): CustomerRequest? = customer.getNullable("customer")

    /**
     * Optional business / legal name associated with the tax id. When provided together with a
     * valid tax id for a B2B purchase, this name is rendered on the invoice instead of the
     * customer's personal name.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customerBusinessName(): String? = customerBusinessName.getNullable("customer_business_name")

    /**
     * Customization for the checkout session page
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun customization(): CheckoutSessionCustomization? = customization.getNullable("customization")

    /**
     * DEPRECATED: Use discount_codes instead. Cannot be used together with discount_codes.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    @Deprecated("Use `discount_id` instead.")
    fun discountCode(): String? = discountCode.getNullable("discount_code")

    /**
     * Stacked discount codes to apply, in order. Max 20. Cannot be used together with
     * discount_code.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun discountCodes(): List<String>? = discountCodes.getNullable("discount_codes")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun featureFlags(): CheckoutSessionFlags? = featureFlags.getNullable("feature_flags")

    /**
     * Override merchant default 3DS behaviour for this session
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun force3ds(): Boolean? = force3ds.getNullable("force_3ds")

    /**
     * Override the merchant-level mandate floor (in INR paise) for INR e-mandates on Indian-card
     * recurring payments. The mandate amount sent to the processor is `max(this_floor,
     * actual_billing_amount)`, so this is effectively the customer-facing authorization ceiling
     * whenever billing is lower. When unset, the merchant setting applies; when that's also unset,
     * the system default of ₹15,000 applies.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun mandateMinAmountInrPaise(): Int? =
        mandateMinAmountInrPaise.getNullable("mandate_min_amount_inr_paise")

    /**
     * Additional metadata associated with the payment. Defaults to empty if not provided.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun metadata(): Metadata? = metadata.getNullable("metadata")

    /**
     * If true, only zipcode is required when confirm is true; other address fields remain optional
     *
     * Default is true when the session uses the single-page flow. Otherwise, default is false.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun minimalAddress(): Boolean? = minimalAddress.getNullable("minimal_address")

    /**
     * Optional payment method ID to use for this checkout session. Only allowed when `confirm` is
     * true. If provided, existing customer id must also be provided.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun paymentMethodId(): String? = paymentMethodId.getNullable("payment_method_id")

    /**
     * Product collection ID for collection-based checkout flow
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productCollectionId(): String? = productCollectionId.getNullable("product_collection_id")

    /**
     * The url to redirect after payment failure or success.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun returnUrl(): String? = returnUrl.getNullable("return_url")

    /**
     * The time in minutes from creation until the checkout session expires. The minimum is 15 and
     * the maximum is 1440 (24 hours). The default is 1440. Omit this field when `confirm` is true.
     * It does not change the payment deadline. A payment can finish after
     * `checkout_session.expired`. Always treat `payment.succeeded` as proof of payment.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sessionExpiresInMinutes(): Int? =
        sessionExpiresInMinutes.getNullable("session_expires_in_minutes")

    /**
     * If true, returns a shortened checkout URL. Defaults to false if not specified.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun shortLink(): Boolean? = shortLink.getNullable("short_link")

    /**
     * Display saved payment methods of a returning customer False by default
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun showSavedPaymentMethods(): Boolean? =
        showSavedPaymentMethods.getNullable("show_saved_payment_methods")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun subscriptionData(): SubscriptionData? = subscriptionData.getNullable("subscription_data")

    /**
     * Tax ID for the customer (e.g. VAT number). Requires billing_address with country.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun taxId(): String? = taxId.getNullable("tax_id")

    /**
     * Returns the raw JSON value of [productCart].
     *
     * Unlike [productCart], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_cart")
    @ExcludeMissing
    fun _productCart(): JsonField<List<ProductItemReq>> = productCart

    /**
     * Returns the raw JSON value of [allowedPaymentMethodTypes].
     *
     * Unlike [allowedPaymentMethodTypes], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("allowed_payment_method_types")
    @ExcludeMissing
    fun _allowedPaymentMethodTypes(): JsonField<List<PaymentMethodTypes>> =
        allowedPaymentMethodTypes

    /**
     * Returns the raw JSON value of [billingAddress].
     *
     * Unlike [billingAddress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_address")
    @ExcludeMissing
    fun _billingAddress(): JsonField<CheckoutSessionBillingAddress> = billingAddress

    /**
     * Returns the raw JSON value of [billingCurrency].
     *
     * Unlike [billingCurrency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_currency")
    @ExcludeMissing
    fun _billingCurrency(): JsonField<Currency> = billingCurrency

    /**
     * Returns the raw JSON value of [cancelUrl].
     *
     * Unlike [cancelUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cancel_url") @ExcludeMissing fun _cancelUrl(): JsonField<String> = cancelUrl

    /**
     * Returns the raw JSON value of [confirm].
     *
     * Unlike [confirm], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("confirm") @ExcludeMissing fun _confirm(): JsonField<Boolean> = confirm

    /**
     * Returns the raw JSON value of [customFields].
     *
     * Unlike [customFields], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_fields")
    @ExcludeMissing
    fun _customFields(): JsonField<List<CustomField>> = customFields

    /**
     * Returns the raw JSON value of [customer].
     *
     * Unlike [customer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer") @ExcludeMissing fun _customer(): JsonField<CustomerRequest> = customer

    /**
     * Returns the raw JSON value of [customerBusinessName].
     *
     * Unlike [customerBusinessName], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("customer_business_name")
    @ExcludeMissing
    fun _customerBusinessName(): JsonField<String> = customerBusinessName

    /**
     * Returns the raw JSON value of [customization].
     *
     * Unlike [customization], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customization")
    @ExcludeMissing
    fun _customization(): JsonField<CheckoutSessionCustomization> = customization

    /**
     * Returns the raw JSON value of [discountCode].
     *
     * Unlike [discountCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("Use `discount_id` instead.")
    @JsonProperty("discount_code")
    @ExcludeMissing
    fun _discountCode(): JsonField<String> = discountCode

    /**
     * Returns the raw JSON value of [discountCodes].
     *
     * Unlike [discountCodes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("discount_codes")
    @ExcludeMissing
    fun _discountCodes(): JsonField<List<String>> = discountCodes

    /**
     * Returns the raw JSON value of [featureFlags].
     *
     * Unlike [featureFlags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("feature_flags")
    @ExcludeMissing
    fun _featureFlags(): JsonField<CheckoutSessionFlags> = featureFlags

    /**
     * Returns the raw JSON value of [force3ds].
     *
     * Unlike [force3ds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("force_3ds") @ExcludeMissing fun _force3ds(): JsonField<Boolean> = force3ds

    /**
     * Returns the raw JSON value of [mandateMinAmountInrPaise].
     *
     * Unlike [mandateMinAmountInrPaise], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("mandate_min_amount_inr_paise")
    @ExcludeMissing
    fun _mandateMinAmountInrPaise(): JsonField<Int> = mandateMinAmountInrPaise

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [minimalAddress].
     *
     * Unlike [minimalAddress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("minimal_address")
    @ExcludeMissing
    fun _minimalAddress(): JsonField<Boolean> = minimalAddress

    /**
     * Returns the raw JSON value of [paymentMethodId].
     *
     * Unlike [paymentMethodId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("payment_method_id")
    @ExcludeMissing
    fun _paymentMethodId(): JsonField<String> = paymentMethodId

    /**
     * Returns the raw JSON value of [productCollectionId].
     *
     * Unlike [productCollectionId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("product_collection_id")
    @ExcludeMissing
    fun _productCollectionId(): JsonField<String> = productCollectionId

    /**
     * Returns the raw JSON value of [returnUrl].
     *
     * Unlike [returnUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("return_url") @ExcludeMissing fun _returnUrl(): JsonField<String> = returnUrl

    /**
     * Returns the raw JSON value of [sessionExpiresInMinutes].
     *
     * Unlike [sessionExpiresInMinutes], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("session_expires_in_minutes")
    @ExcludeMissing
    fun _sessionExpiresInMinutes(): JsonField<Int> = sessionExpiresInMinutes

    /**
     * Returns the raw JSON value of [shortLink].
     *
     * Unlike [shortLink], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("short_link") @ExcludeMissing fun _shortLink(): JsonField<Boolean> = shortLink

    /**
     * Returns the raw JSON value of [showSavedPaymentMethods].
     *
     * Unlike [showSavedPaymentMethods], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("show_saved_payment_methods")
    @ExcludeMissing
    fun _showSavedPaymentMethods(): JsonField<Boolean> = showSavedPaymentMethods

    /**
     * Returns the raw JSON value of [subscriptionData].
     *
     * Unlike [subscriptionData], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("subscription_data")
    @ExcludeMissing
    fun _subscriptionData(): JsonField<SubscriptionData> = subscriptionData

    /**
     * Returns the raw JSON value of [taxId].
     *
     * Unlike [taxId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tax_id") @ExcludeMissing fun _taxId(): JsonField<String> = taxId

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
         * Returns a mutable builder for constructing an instance of [CheckoutSessionRequest].
         *
         * The following fields are required:
         * ```kotlin
         * .productCart()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [CheckoutSessionRequest]. */
    class Builder internal constructor() {

        private var productCart: JsonField<MutableList<ProductItemReq>>? = null
        private var allowedPaymentMethodTypes: JsonField<MutableList<PaymentMethodTypes>>? = null
        private var billingAddress: JsonField<CheckoutSessionBillingAddress> = JsonMissing.of()
        private var billingCurrency: JsonField<Currency> = JsonMissing.of()
        private var cancelUrl: JsonField<String> = JsonMissing.of()
        private var confirm: JsonField<Boolean> = JsonMissing.of()
        private var customFields: JsonField<MutableList<CustomField>>? = null
        private var customer: JsonField<CustomerRequest> = JsonMissing.of()
        private var customerBusinessName: JsonField<String> = JsonMissing.of()
        private var customization: JsonField<CheckoutSessionCustomization> = JsonMissing.of()
        private var discountCode: JsonField<String> = JsonMissing.of()
        private var discountCodes: JsonField<MutableList<String>>? = null
        private var featureFlags: JsonField<CheckoutSessionFlags> = JsonMissing.of()
        private var force3ds: JsonField<Boolean> = JsonMissing.of()
        private var mandateMinAmountInrPaise: JsonField<Int> = JsonMissing.of()
        private var metadata: JsonField<Metadata> = JsonMissing.of()
        private var minimalAddress: JsonField<Boolean> = JsonMissing.of()
        private var paymentMethodId: JsonField<String> = JsonMissing.of()
        private var productCollectionId: JsonField<String> = JsonMissing.of()
        private var returnUrl: JsonField<String> = JsonMissing.of()
        private var sessionExpiresInMinutes: JsonField<Int> = JsonMissing.of()
        private var shortLink: JsonField<Boolean> = JsonMissing.of()
        private var showSavedPaymentMethods: JsonField<Boolean> = JsonMissing.of()
        private var subscriptionData: JsonField<SubscriptionData> = JsonMissing.of()
        private var taxId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(checkoutSessionRequest: CheckoutSessionRequest) = apply {
            productCart = checkoutSessionRequest.productCart.map { it.toMutableList() }
            allowedPaymentMethodTypes =
                checkoutSessionRequest.allowedPaymentMethodTypes.map { it.toMutableList() }
            billingAddress = checkoutSessionRequest.billingAddress
            billingCurrency = checkoutSessionRequest.billingCurrency
            cancelUrl = checkoutSessionRequest.cancelUrl
            confirm = checkoutSessionRequest.confirm
            customFields = checkoutSessionRequest.customFields.map { it.toMutableList() }
            customer = checkoutSessionRequest.customer
            customerBusinessName = checkoutSessionRequest.customerBusinessName
            customization = checkoutSessionRequest.customization
            discountCode = checkoutSessionRequest.discountCode
            discountCodes = checkoutSessionRequest.discountCodes.map { it.toMutableList() }
            featureFlags = checkoutSessionRequest.featureFlags
            force3ds = checkoutSessionRequest.force3ds
            mandateMinAmountInrPaise = checkoutSessionRequest.mandateMinAmountInrPaise
            metadata = checkoutSessionRequest.metadata
            minimalAddress = checkoutSessionRequest.minimalAddress
            paymentMethodId = checkoutSessionRequest.paymentMethodId
            productCollectionId = checkoutSessionRequest.productCollectionId
            returnUrl = checkoutSessionRequest.returnUrl
            sessionExpiresInMinutes = checkoutSessionRequest.sessionExpiresInMinutes
            shortLink = checkoutSessionRequest.shortLink
            showSavedPaymentMethods = checkoutSessionRequest.showSavedPaymentMethods
            subscriptionData = checkoutSessionRequest.subscriptionData
            taxId = checkoutSessionRequest.taxId
            additionalProperties = checkoutSessionRequest.additionalProperties.toMutableMap()
        }

        /**
         * The products of the checkout. A cart holds at most 20 of them, one-time and subscription
         * products together. An empty cart is valid for the product-collection flow, where the
         * customer chooses the product later.
         */
        fun productCart(productCart: List<ProductItemReq>) = productCart(JsonField.of(productCart))

        /**
         * Sets [Builder.productCart] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productCart] with a well-typed `List<ProductItemReq>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun productCart(productCart: JsonField<List<ProductItemReq>>) = apply {
            this.productCart = productCart.map { it.toMutableList() }
        }

        /**
         * Adds a single [ProductItemReq] to [Builder.productCart].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProductCart(productCart: ProductItemReq) = apply {
            this.productCart =
                (this.productCart ?: JsonField.of(mutableListOf())).also {
                    checkKnown("productCart", it).add(productCart)
                }
        }

        /**
         * Customers will never see payment methods that are not in this list. However, adding a
         * method here does not guarantee customers will see it. Availability still depends on other
         * factors (e.g., customer location, merchant settings).
         *
         * Disclaimar: Always provide 'credit' and 'debit' as a fallback. If all payment methods are
         * unavailable, checkout session will fail.
         */
        fun allowedPaymentMethodTypes(allowedPaymentMethodTypes: List<PaymentMethodTypes>?) =
            allowedPaymentMethodTypes(JsonField.ofNullable(allowedPaymentMethodTypes))

        /**
         * Sets [Builder.allowedPaymentMethodTypes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowedPaymentMethodTypes] with a well-typed
         * `List<PaymentMethodTypes>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun allowedPaymentMethodTypes(
            allowedPaymentMethodTypes: JsonField<List<PaymentMethodTypes>>
        ) = apply {
            this.allowedPaymentMethodTypes = allowedPaymentMethodTypes.map { it.toMutableList() }
        }

        /**
         * Adds a single [PaymentMethodTypes] to [allowedPaymentMethodTypes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllowedPaymentMethodType(allowedPaymentMethodType: PaymentMethodTypes) = apply {
            allowedPaymentMethodTypes =
                (allowedPaymentMethodTypes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("allowedPaymentMethodTypes", it).add(allowedPaymentMethodType)
                }
        }

        /** Billing address information for the session */
        fun billingAddress(billingAddress: CheckoutSessionBillingAddress?) =
            billingAddress(JsonField.ofNullable(billingAddress))

        /**
         * Sets [Builder.billingAddress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingAddress] with a well-typed
         * [CheckoutSessionBillingAddress] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun billingAddress(billingAddress: JsonField<CheckoutSessionBillingAddress>) = apply {
            this.billingAddress = billingAddress
        }

        /**
         * The currency to charge the customer in.
         *
         * Adaptive pricing must be enabled for the business. The customer then pays in this
         * currency. If you do not set it, the currency comes from the billing country.
         *
         * If adaptive pricing is disabled, the API discards this field. The currency then comes
         * from the product price, or from the billing country.
         */
        fun billingCurrency(billingCurrency: Currency?) =
            billingCurrency(JsonField.ofNullable(billingCurrency))

        /**
         * Sets [Builder.billingCurrency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingCurrency] with a well-typed [Currency] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingCurrency(billingCurrency: JsonField<Currency>) = apply {
            this.billingCurrency = billingCurrency
        }

        /**
         * The URL to redirect the customer if they cancel or go back from the checkout. If not
         * provided, the back button will not be displayed.
         */
        fun cancelUrl(cancelUrl: String?) = cancelUrl(JsonField.ofNullable(cancelUrl))

        /**
         * Sets [Builder.cancelUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cancelUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun cancelUrl(cancelUrl: JsonField<String>) = apply { this.cancelUrl = cancelUrl }

        /**
         * If confirm is true, all the details will be finalized. If required data is missing, an
         * API error is thrown.
         */
        fun confirm(confirm: Boolean) = confirm(JsonField.of(confirm))

        /**
         * Sets [Builder.confirm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.confirm] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun confirm(confirm: JsonField<Boolean>) = apply { this.confirm = confirm }

        /** Custom fields to collect from customer during checkout (max 5 fields) */
        fun customFields(customFields: List<CustomField>?) =
            customFields(JsonField.ofNullable(customFields))

        /**
         * Sets [Builder.customFields] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customFields] with a well-typed `List<CustomField>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun customFields(customFields: JsonField<List<CustomField>>) = apply {
            this.customFields = customFields.map { it.toMutableList() }
        }

        /**
         * Adds a single [CustomField] to [customFields].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCustomField(customField: CustomField) = apply {
            customFields =
                (customFields ?: JsonField.of(mutableListOf())).also {
                    checkKnown("customFields", it).add(customField)
                }
        }

        /** Customer details for the session */
        fun customer(customer: CustomerRequest?) = customer(JsonField.ofNullable(customer))

        /**
         * Sets [Builder.customer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customer] with a well-typed [CustomerRequest] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customer(customer: JsonField<CustomerRequest>) = apply { this.customer = customer }

        /**
         * Alias for calling [customer] with
         * `CustomerRequest.ofAttachExistingCustomer(attachExistingCustomer)`.
         */
        fun customer(attachExistingCustomer: AttachExistingCustomer) =
            customer(CustomerRequest.ofAttachExistingCustomer(attachExistingCustomer))

        /** Alias for calling [customer] with `CustomerRequest.ofNewCustomer(newCustomer)`. */
        fun customer(newCustomer: NewCustomer) =
            customer(CustomerRequest.ofNewCustomer(newCustomer))

        /**
         * Optional business / legal name associated with the tax id. When provided together with a
         * valid tax id for a B2B purchase, this name is rendered on the invoice instead of the
         * customer's personal name.
         */
        fun customerBusinessName(customerBusinessName: String?) =
            customerBusinessName(JsonField.ofNullable(customerBusinessName))

        /**
         * Sets [Builder.customerBusinessName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerBusinessName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customerBusinessName(customerBusinessName: JsonField<String>) = apply {
            this.customerBusinessName = customerBusinessName
        }

        /** Customization for the checkout session page */
        fun customization(customization: CheckoutSessionCustomization) =
            customization(JsonField.of(customization))

        /**
         * Sets [Builder.customization] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customization] with a well-typed
         * [CheckoutSessionCustomization] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun customization(customization: JsonField<CheckoutSessionCustomization>) = apply {
            this.customization = customization
        }

        /** DEPRECATED: Use discount_codes instead. Cannot be used together with discount_codes. */
        @Deprecated("Use `discount_id` instead.")
        fun discountCode(discountCode: String?) = discountCode(JsonField.ofNullable(discountCode))

        /**
         * Sets [Builder.discountCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discountCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        @Deprecated("Use `discount_id` instead.")
        fun discountCode(discountCode: JsonField<String>) = apply {
            this.discountCode = discountCode
        }

        /**
         * Stacked discount codes to apply, in order. Max 20. Cannot be used together with
         * discount_code.
         */
        fun discountCodes(discountCodes: List<String>?) =
            discountCodes(JsonField.ofNullable(discountCodes))

        /**
         * Sets [Builder.discountCodes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.discountCodes] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun discountCodes(discountCodes: JsonField<List<String>>) = apply {
            this.discountCodes = discountCodes.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [discountCodes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDiscountCode(discountCode: String) = apply {
            discountCodes =
                (discountCodes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("discountCodes", it).add(discountCode)
                }
        }

        fun featureFlags(featureFlags: CheckoutSessionFlags) =
            featureFlags(JsonField.of(featureFlags))

        /**
         * Sets [Builder.featureFlags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.featureFlags] with a well-typed [CheckoutSessionFlags]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun featureFlags(featureFlags: JsonField<CheckoutSessionFlags>) = apply {
            this.featureFlags = featureFlags
        }

        /** Override merchant default 3DS behaviour for this session */
        fun force3ds(force3ds: Boolean?) = force3ds(JsonField.ofNullable(force3ds))

        /**
         * Alias for [Builder.force3ds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun force3ds(force3ds: Boolean) = force3ds(force3ds as Boolean?)

        /**
         * Sets [Builder.force3ds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.force3ds] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun force3ds(force3ds: JsonField<Boolean>) = apply { this.force3ds = force3ds }

        /**
         * Override the merchant-level mandate floor (in INR paise) for INR e-mandates on
         * Indian-card recurring payments. The mandate amount sent to the processor is
         * `max(this_floor, actual_billing_amount)`, so this is effectively the customer-facing
         * authorization ceiling whenever billing is lower. When unset, the merchant setting
         * applies; when that's also unset, the system default of ₹15,000 applies.
         */
        fun mandateMinAmountInrPaise(mandateMinAmountInrPaise: Int?) =
            mandateMinAmountInrPaise(JsonField.ofNullable(mandateMinAmountInrPaise))

        /**
         * Alias for [Builder.mandateMinAmountInrPaise].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun mandateMinAmountInrPaise(mandateMinAmountInrPaise: Int) =
            mandateMinAmountInrPaise(mandateMinAmountInrPaise as Int?)

        /**
         * Sets [Builder.mandateMinAmountInrPaise] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mandateMinAmountInrPaise] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mandateMinAmountInrPaise(mandateMinAmountInrPaise: JsonField<Int>) = apply {
            this.mandateMinAmountInrPaise = mandateMinAmountInrPaise
        }

        /** Additional metadata associated with the payment. Defaults to empty if not provided. */
        fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /**
         * If true, only zipcode is required when confirm is true; other address fields remain
         * optional
         *
         * Default is true when the session uses the single-page flow. Otherwise, default is false.
         */
        fun minimalAddress(minimalAddress: Boolean?) =
            minimalAddress(JsonField.ofNullable(minimalAddress))

        /**
         * Alias for [Builder.minimalAddress].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun minimalAddress(minimalAddress: Boolean) = minimalAddress(minimalAddress as Boolean?)

        /**
         * Sets [Builder.minimalAddress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minimalAddress] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun minimalAddress(minimalAddress: JsonField<Boolean>) = apply {
            this.minimalAddress = minimalAddress
        }

        /**
         * Optional payment method ID to use for this checkout session. Only allowed when `confirm`
         * is true. If provided, existing customer id must also be provided.
         */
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

        /** Product collection ID for collection-based checkout flow */
        fun productCollectionId(productCollectionId: String?) =
            productCollectionId(JsonField.ofNullable(productCollectionId))

        /**
         * Sets [Builder.productCollectionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productCollectionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun productCollectionId(productCollectionId: JsonField<String>) = apply {
            this.productCollectionId = productCollectionId
        }

        /** The url to redirect after payment failure or success. */
        fun returnUrl(returnUrl: String?) = returnUrl(JsonField.ofNullable(returnUrl))

        /**
         * Sets [Builder.returnUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.returnUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun returnUrl(returnUrl: JsonField<String>) = apply { this.returnUrl = returnUrl }

        /**
         * The time in minutes from creation until the checkout session expires. The minimum is 15
         * and the maximum is 1440 (24 hours). The default is 1440. Omit this field when `confirm`
         * is true. It does not change the payment deadline. A payment can finish after
         * `checkout_session.expired`. Always treat `payment.succeeded` as proof of payment.
         */
        fun sessionExpiresInMinutes(sessionExpiresInMinutes: Int?) =
            sessionExpiresInMinutes(JsonField.ofNullable(sessionExpiresInMinutes))

        /**
         * Alias for [Builder.sessionExpiresInMinutes].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun sessionExpiresInMinutes(sessionExpiresInMinutes: Int) =
            sessionExpiresInMinutes(sessionExpiresInMinutes as Int?)

        /**
         * Sets [Builder.sessionExpiresInMinutes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionExpiresInMinutes] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sessionExpiresInMinutes(sessionExpiresInMinutes: JsonField<Int>) = apply {
            this.sessionExpiresInMinutes = sessionExpiresInMinutes
        }

        /** If true, returns a shortened checkout URL. Defaults to false if not specified. */
        fun shortLink(shortLink: Boolean) = shortLink(JsonField.of(shortLink))

        /**
         * Sets [Builder.shortLink] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shortLink] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun shortLink(shortLink: JsonField<Boolean>) = apply { this.shortLink = shortLink }

        /** Display saved payment methods of a returning customer False by default */
        fun showSavedPaymentMethods(showSavedPaymentMethods: Boolean) =
            showSavedPaymentMethods(JsonField.of(showSavedPaymentMethods))

        /**
         * Sets [Builder.showSavedPaymentMethods] to an arbitrary JSON value.
         *
         * You should usually call [Builder.showSavedPaymentMethods] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun showSavedPaymentMethods(showSavedPaymentMethods: JsonField<Boolean>) = apply {
            this.showSavedPaymentMethods = showSavedPaymentMethods
        }

        fun subscriptionData(subscriptionData: SubscriptionData?) =
            subscriptionData(JsonField.ofNullable(subscriptionData))

        /**
         * Sets [Builder.subscriptionData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subscriptionData] with a well-typed [SubscriptionData]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun subscriptionData(subscriptionData: JsonField<SubscriptionData>) = apply {
            this.subscriptionData = subscriptionData
        }

        /** Tax ID for the customer (e.g. VAT number). Requires billing_address with country. */
        fun taxId(taxId: String?) = taxId(JsonField.ofNullable(taxId))

        /**
         * Sets [Builder.taxId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taxId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun taxId(taxId: JsonField<String>) = apply { this.taxId = taxId }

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
         * Returns an immutable instance of [CheckoutSessionRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .productCart()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CheckoutSessionRequest =
            CheckoutSessionRequest(
                checkRequired("productCart", productCart).map { it.toImmutable() },
                (allowedPaymentMethodTypes ?: JsonMissing.of()).map { it.toImmutable() },
                billingAddress,
                billingCurrency,
                cancelUrl,
                confirm,
                (customFields ?: JsonMissing.of()).map { it.toImmutable() },
                customer,
                customerBusinessName,
                customization,
                discountCode,
                (discountCodes ?: JsonMissing.of()).map { it.toImmutable() },
                featureFlags,
                force3ds,
                mandateMinAmountInrPaise,
                metadata,
                minimalAddress,
                paymentMethodId,
                productCollectionId,
                returnUrl,
                sessionExpiresInMinutes,
                shortLink,
                showSavedPaymentMethods,
                subscriptionData,
                taxId,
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
    fun validate(): CheckoutSessionRequest = apply {
        if (validated) {
            return@apply
        }

        productCart().forEach { it.validate() }
        allowedPaymentMethodTypes()?.forEach { it.validate() }
        billingAddress()?.validate()
        billingCurrency()?.validate()
        cancelUrl()
        confirm()
        customFields()?.forEach { it.validate() }
        customer()?.validate()
        customerBusinessName()
        customization()?.validate()
        discountCode()
        discountCodes()
        featureFlags()?.validate()
        force3ds()
        mandateMinAmountInrPaise()
        metadata()?.validate()
        minimalAddress()
        paymentMethodId()
        productCollectionId()
        returnUrl()
        sessionExpiresInMinutes()
        shortLink()
        showSavedPaymentMethods()
        subscriptionData()?.validate()
        taxId()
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
        (productCart.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (allowedPaymentMethodTypes.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (billingAddress.asKnown()?.validity() ?: 0) +
            (billingCurrency.asKnown()?.validity() ?: 0) +
            (if (cancelUrl.asKnown() == null) 0 else 1) +
            (if (confirm.asKnown() == null) 0 else 1) +
            (customFields.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (customer.asKnown()?.validity() ?: 0) +
            (if (customerBusinessName.asKnown() == null) 0 else 1) +
            (customization.asKnown()?.validity() ?: 0) +
            (if (discountCode.asKnown() == null) 0 else 1) +
            (discountCodes.asKnown()?.size ?: 0) +
            (featureFlags.asKnown()?.validity() ?: 0) +
            (if (force3ds.asKnown() == null) 0 else 1) +
            (if (mandateMinAmountInrPaise.asKnown() == null) 0 else 1) +
            (metadata.asKnown()?.validity() ?: 0) +
            (if (minimalAddress.asKnown() == null) 0 else 1) +
            (if (paymentMethodId.asKnown() == null) 0 else 1) +
            (if (productCollectionId.asKnown() == null) 0 else 1) +
            (if (returnUrl.asKnown() == null) 0 else 1) +
            (if (sessionExpiresInMinutes.asKnown() == null) 0 else 1) +
            (if (shortLink.asKnown() == null) 0 else 1) +
            (if (showSavedPaymentMethods.asKnown() == null) 0 else 1) +
            (subscriptionData.asKnown()?.validity() ?: 0) +
            (if (taxId.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CheckoutSessionRequest &&
            productCart == other.productCart &&
            allowedPaymentMethodTypes == other.allowedPaymentMethodTypes &&
            billingAddress == other.billingAddress &&
            billingCurrency == other.billingCurrency &&
            cancelUrl == other.cancelUrl &&
            confirm == other.confirm &&
            customFields == other.customFields &&
            customer == other.customer &&
            customerBusinessName == other.customerBusinessName &&
            customization == other.customization &&
            discountCode == other.discountCode &&
            discountCodes == other.discountCodes &&
            featureFlags == other.featureFlags &&
            force3ds == other.force3ds &&
            mandateMinAmountInrPaise == other.mandateMinAmountInrPaise &&
            metadata == other.metadata &&
            minimalAddress == other.minimalAddress &&
            paymentMethodId == other.paymentMethodId &&
            productCollectionId == other.productCollectionId &&
            returnUrl == other.returnUrl &&
            sessionExpiresInMinutes == other.sessionExpiresInMinutes &&
            shortLink == other.shortLink &&
            showSavedPaymentMethods == other.showSavedPaymentMethods &&
            subscriptionData == other.subscriptionData &&
            taxId == other.taxId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            productCart,
            allowedPaymentMethodTypes,
            billingAddress,
            billingCurrency,
            cancelUrl,
            confirm,
            customFields,
            customer,
            customerBusinessName,
            customization,
            discountCode,
            discountCodes,
            featureFlags,
            force3ds,
            mandateMinAmountInrPaise,
            metadata,
            minimalAddress,
            paymentMethodId,
            productCollectionId,
            returnUrl,
            sessionExpiresInMinutes,
            shortLink,
            showSavedPaymentMethods,
            subscriptionData,
            taxId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CheckoutSessionRequest{productCart=$productCart, allowedPaymentMethodTypes=$allowedPaymentMethodTypes, billingAddress=$billingAddress, billingCurrency=$billingCurrency, cancelUrl=$cancelUrl, confirm=$confirm, customFields=$customFields, customer=$customer, customerBusinessName=$customerBusinessName, customization=$customization, discountCode=$discountCode, discountCodes=$discountCodes, featureFlags=$featureFlags, force3ds=$force3ds, mandateMinAmountInrPaise=$mandateMinAmountInrPaise, metadata=$metadata, minimalAddress=$minimalAddress, paymentMethodId=$paymentMethodId, productCollectionId=$productCollectionId, returnUrl=$returnUrl, sessionExpiresInMinutes=$sessionExpiresInMinutes, shortLink=$shortLink, showSavedPaymentMethods=$showSavedPaymentMethods, subscriptionData=$subscriptionData, taxId=$taxId, additionalProperties=$additionalProperties}"
}
