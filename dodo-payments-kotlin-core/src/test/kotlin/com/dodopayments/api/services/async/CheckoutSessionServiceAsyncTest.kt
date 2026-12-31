// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.checkoutsessions.CheckoutAddon
import com.dodopayments.api.models.checkoutsessions.CheckoutSessionBillingAddress
import com.dodopayments.api.models.checkoutsessions.CheckoutSessionCustomization
import com.dodopayments.api.models.checkoutsessions.CheckoutSessionFlags
import com.dodopayments.api.models.checkoutsessions.CheckoutSessionPreviewParams
import com.dodopayments.api.models.checkoutsessions.CheckoutSessionRequest
import com.dodopayments.api.models.checkoutsessions.CustomField
import com.dodopayments.api.models.checkoutsessions.ProductItemReq
import com.dodopayments.api.models.checkoutsessions.SubscriptionData
import com.dodopayments.api.models.checkoutsessions.ThemeConfig
import com.dodopayments.api.models.checkoutsessions.ThemeModeConfig
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AttachExistingCustomer
import com.dodopayments.api.models.payments.PaymentMethodTypes
import com.dodopayments.api.models.subscriptions.OnDemandSubscription
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CheckoutSessionServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val checkoutSessionServiceAsync = client.checkoutSessions()

        val checkoutSessionResponse =
            checkoutSessionServiceAsync.create(
                CheckoutSessionRequest.builder()
                    .addProductCart(
                        ProductItemReq.builder()
                            .productId("product_id")
                            .quantity(0)
                            .addAddon(
                                CheckoutAddon.builder()
                                    .addonId("addon_id")
                                    .quantity(0)
                                    .maxQuantity(1)
                                    .minQuantity(0)
                                    .build()
                            )
                            .amount(0)
                            .addCreditEntitlement(
                                ProductItemReq.CreditEntitlement.builder()
                                    .creditEntitlementId("credit_entitlement_id")
                                    .creditsAmount("credits_amount")
                                    .build()
                            )
                            .build()
                    )
                    .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
                    .billingAddress(
                        CheckoutSessionBillingAddress.builder()
                            .country(CountryCode.AF)
                            .city("city")
                            .state("state")
                            .street("street")
                            .zipcode("zipcode")
                            .build()
                    )
                    .billingCurrency(Currency.AED)
                    .cancelUrl("cancel_url")
                    .confirm(true)
                    .addCustomField(
                        CustomField.builder()
                            .fieldType(CustomField.FieldType.TEXT)
                            .key("key")
                            .label("label")
                            .addOption("string")
                            .placeholder("placeholder")
                            .required(true)
                            .build()
                    )
                    .customer(AttachExistingCustomer.builder().customerId("customer_id").build())
                    .customerBusinessName("customer_business_name")
                    .customization(
                        CheckoutSessionCustomization.builder()
                            .checkoutVariant(CheckoutSessionCustomization.CheckoutVariant.STANDARD)
                            .forceLanguage("force_language")
                            .googlePayButtonStyle(
                                CheckoutSessionCustomization.GooglePayButtonStyle.STANDARD
                            )
                            .paymentMethodLayout(
                                CheckoutSessionCustomization.PaymentMethodLayout.ACCORDION
                            )
                            .showInlineDiscountInput(true)
                            .showNonExpressPaymentMethods(true)
                            .showOnDemandTag(true)
                            .showOrderDetails(true)
                            .theme(CheckoutSessionCustomization.Theme.DARK)
                            .themeConfig(
                                ThemeConfig.builder()
                                    .dark(
                                        ThemeModeConfig.builder()
                                            .bgPrimary("bg_primary")
                                            .bgSecondary("bg_secondary")
                                            .borderPrimary("border_primary")
                                            .borderSecondary("border_secondary")
                                            .buttonPrimary("button_primary")
                                            .buttonPrimaryHover("button_primary_hover")
                                            .buttonSecondary("button_secondary")
                                            .buttonSecondaryHover("button_secondary_hover")
                                            .buttonTextPrimary("button_text_primary")
                                            .buttonTextSecondary("button_text_secondary")
                                            .inputFocusBorder("input_focus_border")
                                            .textError("text_error")
                                            .textPlaceholder("text_placeholder")
                                            .textPrimary("text_primary")
                                            .textSecondary("text_secondary")
                                            .textSuccess("text_success")
                                            .build()
                                    )
                                    .fontPrimaryUrl("font_primary_url")
                                    .fontSecondaryUrl("font_secondary_url")
                                    .fontSize(ThemeConfig.FontSize.XS)
                                    .fontWeight(ThemeConfig.FontWeight.NORMAL)
                                    .light(
                                        ThemeModeConfig.builder()
                                            .bgPrimary("bg_primary")
                                            .bgSecondary("bg_secondary")
                                            .borderPrimary("border_primary")
                                            .borderSecondary("border_secondary")
                                            .buttonPrimary("button_primary")
                                            .buttonPrimaryHover("button_primary_hover")
                                            .buttonSecondary("button_secondary")
                                            .buttonSecondaryHover("button_secondary_hover")
                                            .buttonTextPrimary("button_text_primary")
                                            .buttonTextSecondary("button_text_secondary")
                                            .inputFocusBorder("input_focus_border")
                                            .textError("text_error")
                                            .textPlaceholder("text_placeholder")
                                            .textPrimary("text_primary")
                                            .textSecondary("text_secondary")
                                            .textSuccess("text_success")
                                            .build()
                                    )
                                    .payButtonText("pay_button_text")
                                    .radius("radius")
                                    .build()
                            )
                            .build()
                    )
                    .discountCode("discount_code")
                    .addDiscountCode("string")
                    .featureFlags(
                        CheckoutSessionFlags.builder()
                            .allowCurrencySelection(true)
                            .allowCustomerEditingBusinessName(true)
                            .allowCustomerEditingCity(true)
                            .allowCustomerEditingCountry(true)
                            .allowCustomerEditingEmail(true)
                            .allowCustomerEditingName(true)
                            .allowCustomerEditingState(true)
                            .allowCustomerEditingStreet(true)
                            .allowCustomerEditingTaxId(true)
                            .allowCustomerEditingZipcode(true)
                            .allowDiscountCode(true)
                            .allowEditingAddons(true)
                            .allowPhoneNumberCollection(true)
                            .allowTaxId(true)
                            .alwaysCreateNewCustomer(true)
                            .redirectImmediately(true)
                            .requireCardholderName(true)
                            .requirePhoneNumber(true)
                            .requireTaxId(true)
                            .requireTermsAcceptance(true)
                            .singlePage(true)
                            .build()
                    )
                    .force3ds(true)
                    .mandateMinAmountInrPaise(0)
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .minimalAddress(true)
                    .paymentMethodId("payment_method_id")
                    .productCollectionId("product_collection_id")
                    .returnUrl("return_url")
                    .sessionExpiresInMinutes(15)
                    .shortLink(true)
                    .showSavedPaymentMethods(true)
                    .subscriptionData(
                        SubscriptionData.builder()
                            .onDemand(
                                OnDemandSubscription.builder()
                                    .mandateOnly(true)
                                    .adaptiveCurrencyFeesInclusive(true)
                                    .productCurrency(Currency.AED)
                                    .productDescription("product_description")
                                    .productPrice(0)
                                    .build()
                            )
                            .trialPeriodDays(0)
                            .build()
                    )
                    .taxId("tax_id")
                    .build()
            )

        checkoutSessionResponse.validate()
    }

    @Test
    suspend fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val checkoutSessionServiceAsync = client.checkoutSessions()

        val checkoutSessionStatus =
            checkoutSessionServiceAsync.retrieve("cks_n010SZaY4NXc7F1ck3Tq1")

        checkoutSessionStatus.validate()
    }

    @Test
    suspend fun expire() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val checkoutSessionServiceAsync = client.checkoutSessions()

        val checkoutSessionStatus = checkoutSessionServiceAsync.expire("cks_n010SZaY4NXc7F1ck3Tq1")

        checkoutSessionStatus.validate()
    }

    @Test
    suspend fun preview() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val checkoutSessionServiceAsync = client.checkoutSessions()

        val response =
            checkoutSessionServiceAsync.preview(
                CheckoutSessionPreviewParams.builder()
                    .locale("locale")
                    .checkoutSessionRequest(
                        CheckoutSessionRequest.builder()
                            .addProductCart(
                                ProductItemReq.builder()
                                    .productId("product_id")
                                    .quantity(0)
                                    .addAddon(
                                        CheckoutAddon.builder()
                                            .addonId("addon_id")
                                            .quantity(0)
                                            .maxQuantity(1)
                                            .minQuantity(0)
                                            .build()
                                    )
                                    .amount(0)
                                    .addCreditEntitlement(
                                        ProductItemReq.CreditEntitlement.builder()
                                            .creditEntitlementId("credit_entitlement_id")
                                            .creditsAmount("credits_amount")
                                            .build()
                                    )
                                    .build()
                            )
                            .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
                            .billingAddress(
                                CheckoutSessionBillingAddress.builder()
                                    .country(CountryCode.AF)
                                    .city("city")
                                    .state("state")
                                    .street("street")
                                    .zipcode("zipcode")
                                    .build()
                            )
                            .billingCurrency(Currency.AED)
                            .cancelUrl("cancel_url")
                            .confirm(true)
                            .addCustomField(
                                CustomField.builder()
                                    .fieldType(CustomField.FieldType.TEXT)
                                    .key("key")
                                    .label("label")
                                    .addOption("string")
                                    .placeholder("placeholder")
                                    .required(true)
                                    .build()
                            )
                            .customer(
                                AttachExistingCustomer.builder().customerId("customer_id").build()
                            )
                            .customerBusinessName("customer_business_name")
                            .customization(
                                CheckoutSessionCustomization.builder()
                                    .checkoutVariant(
                                        CheckoutSessionCustomization.CheckoutVariant.STANDARD
                                    )
                                    .forceLanguage("force_language")
                                    .googlePayButtonStyle(
                                        CheckoutSessionCustomization.GooglePayButtonStyle.STANDARD
                                    )
                                    .paymentMethodLayout(
                                        CheckoutSessionCustomization.PaymentMethodLayout.ACCORDION
                                    )
                                    .showInlineDiscountInput(true)
                                    .showNonExpressPaymentMethods(true)
                                    .showOnDemandTag(true)
                                    .showOrderDetails(true)
                                    .theme(CheckoutSessionCustomization.Theme.DARK)
                                    .themeConfig(
                                        ThemeConfig.builder()
                                            .dark(
                                                ThemeModeConfig.builder()
                                                    .bgPrimary("bg_primary")
                                                    .bgSecondary("bg_secondary")
                                                    .borderPrimary("border_primary")
                                                    .borderSecondary("border_secondary")
                                                    .buttonPrimary("button_primary")
                                                    .buttonPrimaryHover("button_primary_hover")
                                                    .buttonSecondary("button_secondary")
                                                    .buttonSecondaryHover("button_secondary_hover")
                                                    .buttonTextPrimary("button_text_primary")
                                                    .buttonTextSecondary("button_text_secondary")
                                                    .inputFocusBorder("input_focus_border")
                                                    .textError("text_error")
                                                    .textPlaceholder("text_placeholder")
                                                    .textPrimary("text_primary")
                                                    .textSecondary("text_secondary")
                                                    .textSuccess("text_success")
                                                    .build()
                                            )
                                            .fontPrimaryUrl("font_primary_url")
                                            .fontSecondaryUrl("font_secondary_url")
                                            .fontSize(ThemeConfig.FontSize.XS)
                                            .fontWeight(ThemeConfig.FontWeight.NORMAL)
                                            .light(
                                                ThemeModeConfig.builder()
                                                    .bgPrimary("bg_primary")
                                                    .bgSecondary("bg_secondary")
                                                    .borderPrimary("border_primary")
                                                    .borderSecondary("border_secondary")
                                                    .buttonPrimary("button_primary")
                                                    .buttonPrimaryHover("button_primary_hover")
                                                    .buttonSecondary("button_secondary")
                                                    .buttonSecondaryHover("button_secondary_hover")
                                                    .buttonTextPrimary("button_text_primary")
                                                    .buttonTextSecondary("button_text_secondary")
                                                    .inputFocusBorder("input_focus_border")
                                                    .textError("text_error")
                                                    .textPlaceholder("text_placeholder")
                                                    .textPrimary("text_primary")
                                                    .textSecondary("text_secondary")
                                                    .textSuccess("text_success")
                                                    .build()
                                            )
                                            .payButtonText("pay_button_text")
                                            .radius("radius")
                                            .build()
                                    )
                                    .build()
                            )
                            .discountCode("discount_code")
                            .addDiscountCode("string")
                            .featureFlags(
                                CheckoutSessionFlags.builder()
                                    .allowCurrencySelection(true)
                                    .allowCustomerEditingBusinessName(true)
                                    .allowCustomerEditingCity(true)
                                    .allowCustomerEditingCountry(true)
                                    .allowCustomerEditingEmail(true)
                                    .allowCustomerEditingName(true)
                                    .allowCustomerEditingState(true)
                                    .allowCustomerEditingStreet(true)
                                    .allowCustomerEditingTaxId(true)
                                    .allowCustomerEditingZipcode(true)
                                    .allowDiscountCode(true)
                                    .allowEditingAddons(true)
                                    .allowPhoneNumberCollection(true)
                                    .allowTaxId(true)
                                    .alwaysCreateNewCustomer(true)
                                    .redirectImmediately(true)
                                    .requireCardholderName(true)
                                    .requirePhoneNumber(true)
                                    .requireTaxId(true)
                                    .requireTermsAcceptance(true)
                                    .singlePage(true)
                                    .build()
                            )
                            .force3ds(true)
                            .mandateMinAmountInrPaise(0)
                            .metadata(
                                Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .minimalAddress(true)
                            .paymentMethodId("payment_method_id")
                            .productCollectionId("product_collection_id")
                            .returnUrl("return_url")
                            .sessionExpiresInMinutes(15)
                            .shortLink(true)
                            .showSavedPaymentMethods(true)
                            .subscriptionData(
                                SubscriptionData.builder()
                                    .onDemand(
                                        OnDemandSubscription.builder()
                                            .mandateOnly(true)
                                            .adaptiveCurrencyFeesInclusive(true)
                                            .productCurrency(Currency.AED)
                                            .productDescription("product_description")
                                            .productPrice(0)
                                            .build()
                                    )
                                    .trialPeriodDays(0)
                                    .build()
                            )
                            .taxId("tax_id")
                            .build()
                    )
                    .build()
            )

        response.validate()
    }
}
