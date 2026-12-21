// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.creditentitlements.AutoTopUpRequest
import com.dodopayments.api.models.creditentitlements.CbbOverageBehavior
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.misc.TaxCategory
import com.dodopayments.api.models.products.AttachCreditEntitlement
import com.dodopayments.api.models.products.AttachProductEntitlement
import com.dodopayments.api.models.products.CbbProrationBehavior
import com.dodopayments.api.models.products.LicenseKeyDuration
import com.dodopayments.api.models.products.Price
import com.dodopayments.api.models.products.ProductCreateParams
import com.dodopayments.api.models.products.ProductRetrieveParams
import com.dodopayments.api.models.products.ProductUpdateFilesParams
import com.dodopayments.api.models.products.ProductUpdateParams
import com.dodopayments.api.models.products.localizedprices.PricingMode
import com.dodopayments.api.models.subscriptions.TimeInterval
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ProductServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        val product =
            productServiceAsync.create(
                ProductCreateParams.builder()
                    .name("name")
                    .price(
                        Price.OneTimePrice.builder()
                            .currency(Currency.AED)
                            .price(0)
                            .discount(0L)
                            .discountBps(0)
                            .payWhatYouWant(true)
                            .purchasingPowerParity(true)
                            .suggestedPrice(0)
                            .taxInclusive(true)
                            .build()
                    )
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .addAddon("string")
                    .brandId("brand_id")
                    .addCreditEntitlement(
                        AttachCreditEntitlement.builder()
                            .creditEntitlementId("credit_entitlement_id")
                            .creditsAmount("credits_amount")
                            .autoTopUp(
                                AutoTopUpRequest.builder()
                                    .enabled(true)
                                    .credits("credits")
                                    .maxRefillsPerPeriod(0)
                                    .threshold("threshold")
                                    .build()
                            )
                            .currency(Currency.AED)
                            .expiresAfterDays(0)
                            .expiresAtRenewal(true)
                            .lowBalanceThresholdPercent(0)
                            .maxRolloverCount(0)
                            .overageBehavior(CbbOverageBehavior.FORGIVE_AT_RESET)
                            .overageEnabled(true)
                            .overageLimit("overage_limit")
                            .pricePerUnit("price_per_unit")
                            .prorationBehavior(CbbProrationBehavior.PRORATE)
                            .rolloverEnabled(true)
                            .rolloverPercentage(0)
                            .rolloverTimeframeCount(0)
                            .rolloverTimeframeInterval(TimeInterval.DAY)
                            .trialCredits("trial_credits")
                            .trialCreditsExpireAfterTrial(true)
                            .build()
                    )
                    .description("description")
                    .digitalProductDelivery(
                        ProductCreateParams.DigitalProductDelivery.builder()
                            .externalUrl("external_url")
                            .instructions("instructions")
                            .build()
                    )
                    .addEntitlement(
                        AttachProductEntitlement.builder().entitlementId("entitlement_id").build()
                    )
                    .licenseKeyActivationMessage("license_key_activation_message")
                    .licenseKeyActivationsLimit(0)
                    .licenseKeyDuration(
                        LicenseKeyDuration.builder().count(0).interval(TimeInterval.DAY).build()
                    )
                    .licenseKeyEnabled(true)
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .pricingMode(PricingMode.BY_CURRENCY)
                    .receiptNote("receipt_note")
                    .build()
            )

        product.validate()
    }

    @Test
    suspend fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        val product =
            productServiceAsync.retrieve(
                ProductRetrieveParams.builder()
                    .id("pdt_R8AWMPiV8RyJElcCKvAID")
                    .locale("locale")
                    .build()
            )

        product.validate()
    }

    @Test
    suspend fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        productServiceAsync.update(
            ProductUpdateParams.builder()
                .id("pdt_R8AWMPiV8RyJElcCKvAID")
                .addAddon("string")
                .brandId("brand_id")
                .addCreditEntitlement(
                    AttachCreditEntitlement.builder()
                        .creditEntitlementId("credit_entitlement_id")
                        .creditsAmount("credits_amount")
                        .autoTopUp(
                            AutoTopUpRequest.builder()
                                .enabled(true)
                                .credits("credits")
                                .maxRefillsPerPeriod(0)
                                .threshold("threshold")
                                .build()
                        )
                        .currency(Currency.AED)
                        .expiresAfterDays(0)
                        .expiresAtRenewal(true)
                        .lowBalanceThresholdPercent(0)
                        .maxRolloverCount(0)
                        .overageBehavior(CbbOverageBehavior.FORGIVE_AT_RESET)
                        .overageEnabled(true)
                        .overageLimit("overage_limit")
                        .pricePerUnit("price_per_unit")
                        .prorationBehavior(CbbProrationBehavior.PRORATE)
                        .rolloverEnabled(true)
                        .rolloverPercentage(0)
                        .rolloverTimeframeCount(0)
                        .rolloverTimeframeInterval(TimeInterval.DAY)
                        .trialCredits("trial_credits")
                        .trialCreditsExpireAfterTrial(true)
                        .build()
                )
                .description("description")
                .digitalProductDelivery(
                    ProductUpdateParams.DigitalProductDelivery.builder()
                        .externalUrl("external_url")
                        .addFile("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .instructions("instructions")
                        .build()
                )
                .addEntitlement(
                    AttachProductEntitlement.builder().entitlementId("entitlement_id").build()
                )
                .imageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .licenseKeyActivationMessage("license_key_activation_message")
                .licenseKeyActivationsLimit(0)
                .licenseKeyDuration(
                    LicenseKeyDuration.builder().count(0).interval(TimeInterval.DAY).build()
                )
                .licenseKeyEnabled(true)
                .metadata(
                    Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("name")
                .price(
                    Price.OneTimePrice.builder()
                        .currency(Currency.AED)
                        .price(0)
                        .discount(0L)
                        .discountBps(0)
                        .payWhatYouWant(true)
                        .purchasingPowerParity(true)
                        .suggestedPrice(0)
                        .taxInclusive(true)
                        .build()
                )
                .pricingMode(PricingMode.BY_CURRENCY)
                .receiptNote("receipt_note")
                .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                .build()
        )
    }

    @Test
    suspend fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        val page = productServiceAsync.list()

        page.response().validate()
    }

    @Test
    suspend fun archive() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        productServiceAsync.archive("pdt_R8AWMPiV8RyJElcCKvAID")
    }

    @Test
    suspend fun unarchive() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        productServiceAsync.unarchive("pdt_R8AWMPiV8RyJElcCKvAID")
    }

    @Test
    suspend fun updateFiles() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val productServiceAsync = client.products()

        val response =
            productServiceAsync.updateFiles(
                ProductUpdateFilesParams.builder()
                    .id("pdt_R8AWMPiV8RyJElcCKvAID")
                    .fileName("file_name")
                    .build()
            )

        response.validate()
    }
}
