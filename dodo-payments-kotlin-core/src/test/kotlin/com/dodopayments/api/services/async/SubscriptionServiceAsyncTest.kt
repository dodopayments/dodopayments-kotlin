// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.creditentitlements.AutoTopUpRequest
import com.dodopayments.api.models.invoices.CollectionMethod
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AttachExistingCustomer
import com.dodopayments.api.models.payments.BillingAddress
import com.dodopayments.api.models.payments.OneTimeProductCartItem
import com.dodopayments.api.models.payments.PaymentMethodTypes
import com.dodopayments.api.models.subscriptions.AttachAddon
import com.dodopayments.api.models.subscriptions.CancellationFeedback
import com.dodopayments.api.models.subscriptions.OnDemandSubscription
import com.dodopayments.api.models.subscriptions.SubscriptionChangePlanParams
import com.dodopayments.api.models.subscriptions.SubscriptionChargeParams
import com.dodopayments.api.models.subscriptions.SubscriptionCreateParams
import com.dodopayments.api.models.subscriptions.SubscriptionPreviewChangePlanParams
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveParams
import com.dodopayments.api.models.subscriptions.SubscriptionStartTrialParams
import com.dodopayments.api.models.subscriptions.SubscriptionStatus
import com.dodopayments.api.models.subscriptions.SubscriptionUpdateParams
import com.dodopayments.api.models.subscriptions.SubscriptionUpdatePaymentMethodParams
import com.dodopayments.api.models.subscriptions.TimeInterval
import com.dodopayments.api.models.subscriptions.UpdateSubscriptionPlanReq
import com.dodopayments.api.models.subscriptions.UsageThresholdFailureAction
import java.time.OffsetDateTime
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SubscriptionServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val subscription =
            subscriptionServiceAsync.create(
                SubscriptionCreateParams.builder()
                    .billing(
                        BillingAddress.builder()
                            .country(CountryCode.AF)
                            .city("city")
                            .state("state")
                            .street("street")
                            .zipcode("zipcode")
                            .build()
                    )
                    .customer(AttachExistingCustomer.builder().customerId("customer_id").build())
                    .productId("product_id")
                    .quantity(0)
                    .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                    .allowUpsell(true)
                    .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
                    .billingCurrency(Currency.AED)
                    .customerBusinessName("customer_business_name")
                    .discountCode("discount_code")
                    .addDiscountCode("string")
                    .force3ds(true)
                    .mandateMinAmountInrPaise(0)
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .onDemand(
                        OnDemandSubscription.builder()
                            .mandateOnly(true)
                            .adaptiveCurrencyFeesInclusive(true)
                            .productCurrency(Currency.AED)
                            .productDescription("product_description")
                            .productPrice(0)
                            .build()
                    )
                    .addOneTimeProductCart(
                        OneTimeProductCartItem.builder()
                            .productId("product_id")
                            .quantity(0)
                            .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                            .amount(0)
                            .build()
                    )
                    .paymentLink(true)
                    .paymentMethodId("payment_method_id")
                    .redirectImmediately(true)
                    .requirePhoneNumber(true)
                    .returnUrl("return_url")
                    .shortLink(true)
                    .showSavedPaymentMethods(true)
                    .taxId("tax_id")
                    .trialPeriodDays(0)
                    .build()
            )

        subscription.validate()
    }

    @Test
    suspend fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val subscription =
            subscriptionServiceAsync.retrieve(
                SubscriptionRetrieveParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .locale("locale")
                    .build()
            )

        subscription.validate()
    }

    @Test
    suspend fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val subscription =
            subscriptionServiceAsync.update(
                SubscriptionUpdateParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .billing(
                        BillingAddress.builder()
                            .country(CountryCode.AF)
                            .city("city")
                            .state("state")
                            .street("street")
                            .zipcode("zipcode")
                            .build()
                    )
                    .cancelAtNextBillingDate(true)
                    .cancelReason(SubscriptionUpdateParams.CancelReason.CANCELLED_BY_CUSTOMER)
                    .cancellationComment("cancellation_comment")
                    .cancellationFeedback(CancellationFeedback.TOO_EXPENSIVE)
                    .addCreditEntitlementCart(
                        SubscriptionUpdateParams.CreditEntitlementCart.builder()
                            .creditEntitlementId("credit_entitlement_id")
                            .autoTopUp(
                                AutoTopUpRequest.builder()
                                    .enabled(true)
                                    .credits("credits")
                                    .maxRefillsPerPeriod(0)
                                    .threshold("threshold")
                                    .build()
                            )
                            .creditsAmount("credits_amount")
                            .expiresAfterDays(0)
                            .lowBalanceThresholdPercent(0)
                            .maxRolloverCount(0)
                            .overageEnabled(true)
                            .overageLimit("overage_limit")
                            .rolloverEnabled(true)
                            .rolloverPercentage(0)
                            .rolloverTimeframeCount(0)
                            .rolloverTimeframeInterval(TimeInterval.DAY)
                            .build()
                    )
                    .customerBusinessName("customer_business_name")
                    .customerName("customer_name")
                    .disableOnDemand(
                        SubscriptionUpdateParams.DisableOnDemand.builder()
                            .nextBillingDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .nextBillingDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .pause(true)
                    .pauseAtNextBillingDate(true)
                    .resumesAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .status(SubscriptionStatus.PENDING)
                    .subscriptionPeriodCount(0)
                    .subscriptionPeriodInterval(TimeInterval.DAY)
                    .taxId("tax_id")
                    .usageThresholdAmount(0L)
                    .usageThresholdFailureAction(UsageThresholdFailureAction.HOLD)
                    .build()
            )

        subscription.validate()
    }

    @Test
    suspend fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val page = subscriptionServiceAsync.list()

        page.response().validate()
    }

    @Test
    suspend fun cancelChangePlan() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        subscriptionServiceAsync.cancelChangePlan("sub_Iuaq622bbmmfOGrVTqdXv")
    }

    @Test
    suspend fun changePlan() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response =
            subscriptionServiceAsync.changePlan(
                SubscriptionChangePlanParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .updateSubscriptionPlanReq(
                        UpdateSubscriptionPlanReq.builder()
                            .productId("product_id")
                            .prorationBillingMode(
                                UpdateSubscriptionPlanReq.ProrationBillingMode.PRORATED_IMMEDIATELY
                            )
                            .quantity(0)
                            .adaptiveCurrencyFeesInclusive(true)
                            .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                            .cancelOlderPaymentLink(true)
                            .cancelScheduledChangePlan(true)
                            .collectViaPaymentLink(true)
                            .credit(UpdateSubscriptionPlanReq.Credit.CUSTOMER_BALANCE)
                            .discountCode("discount_code")
                            .addDiscountCode("string")
                            .effectiveAt(UpdateSubscriptionPlanReq.EffectiveAt.IMMEDIATELY)
                            .invoice(
                                UpdateSubscriptionPlanReq.Invoice.builder()
                                    .collectionMethod(CollectionMethod.AUTO_CHARGE)
                                    .finalize(true)
                                    .paymentTermsDueOnReceipt()
                                    .build()
                            )
                            .metadata(
                                Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .onPaymentFailure(
                                UpdateSubscriptionPlanReq.OnPaymentFailure.PREVENT_CHANGE
                            )
                            .returnUrl("return_url")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Test
    suspend fun charge() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response =
            subscriptionServiceAsync.charge(
                SubscriptionChargeParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .productPrice(0)
                    .adaptiveCurrencyFeesInclusive(true)
                    .customerBalanceConfig(
                        SubscriptionChargeParams.CustomerBalanceConfig.builder()
                            .allowCustomerCreditsPurchase(true)
                            .allowCustomerCreditsUsage(true)
                            .build()
                    )
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .productCurrency(Currency.AED)
                    .productDescription("product_description")
                    .build()
            )

        response.validate()
    }

    @Test
    suspend fun previewChangePlan() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response =
            subscriptionServiceAsync.previewChangePlan(
                SubscriptionPreviewChangePlanParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .updateSubscriptionPlanReq(
                        UpdateSubscriptionPlanReq.builder()
                            .productId("product_id")
                            .prorationBillingMode(
                                UpdateSubscriptionPlanReq.ProrationBillingMode.PRORATED_IMMEDIATELY
                            )
                            .quantity(0)
                            .adaptiveCurrencyFeesInclusive(true)
                            .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                            .cancelOlderPaymentLink(true)
                            .cancelScheduledChangePlan(true)
                            .collectViaPaymentLink(true)
                            .credit(UpdateSubscriptionPlanReq.Credit.CUSTOMER_BALANCE)
                            .discountCode("discount_code")
                            .addDiscountCode("string")
                            .effectiveAt(UpdateSubscriptionPlanReq.EffectiveAt.IMMEDIATELY)
                            .invoice(
                                UpdateSubscriptionPlanReq.Invoice.builder()
                                    .collectionMethod(CollectionMethod.AUTO_CHARGE)
                                    .finalize(true)
                                    .paymentTermsDueOnReceipt()
                                    .build()
                            )
                            .metadata(
                                Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .onPaymentFailure(
                                UpdateSubscriptionPlanReq.OnPaymentFailure.PREVENT_CHANGE
                            )
                            .returnUrl("return_url")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Test
    suspend fun retrieveCreditUsage() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response = subscriptionServiceAsync.retrieveCreditUsage("sub_Iuaq622bbmmfOGrVTqdXv")

        response.validate()
    }

    @Test
    suspend fun retrieveUpcomingInvoice() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val invoice = subscriptionServiceAsync.retrieveUpcomingInvoice("subscription_id")

        invoice.validate()
    }

    @Test
    suspend fun retrieveUsageHistory() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val page = subscriptionServiceAsync.retrieveUsageHistory("sub_Iuaq622bbmmfOGrVTqdXv")

        page.response().validate()
    }

    @Test
    suspend fun startTrial() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response =
            subscriptionServiceAsync.startTrial(
                SubscriptionStartTrialParams.builder()
                    .idempotencyKey("Idempotency-Key")
                    .collectionMethod(CollectionMethod.AUTO_CHARGE)
                    .currency(Currency.AED)
                    .customerId("customer_id")
                    .productId("product_id")
                    .billingAddress(
                        SubscriptionStartTrialParams.BillingAddress.builder()
                            .country(CountryCode.AF)
                            .city("city")
                            .state("state")
                            .street("street")
                            .zipcode("zipcode")
                            .build()
                    )
                    .paymentMethodId("payment_method_id")
                    .paymentTermsDueOnReceipt()
                    .quantity(0)
                    .reviewRequired(true)
                    .taxId("tax_id")
                    .trialPeriodDays(0)
                    .build()
            )

        response.validate()
    }

    @Test
    suspend fun updatePaymentMethod() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val subscriptionServiceAsync = client.subscriptions()

        val response =
            subscriptionServiceAsync.updatePaymentMethod(
                SubscriptionUpdatePaymentMethodParams.builder()
                    .subscriptionId("sub_Iuaq622bbmmfOGrVTqdXv")
                    .paymentMethod(
                        SubscriptionUpdatePaymentMethodParams.PaymentMethod.New.builder()
                            .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
                            .returnUrl("return_url")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }
}
