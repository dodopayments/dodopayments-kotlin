// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.creditentitlements.AutoTopUpResponse
import com.dodopayments.api.models.creditentitlements.CbbOverageBehavior
import com.dodopayments.api.models.entitlements.EntitlementIntegrationType
import com.dodopayments.api.models.entitlements.FeatureType
import com.dodopayments.api.models.entitlements.IntegrationConfigResponse
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.misc.TaxCategory
import com.dodopayments.api.models.products.CbbProrationBehavior
import com.dodopayments.api.models.products.CreditEntitlementMappingResponse
import com.dodopayments.api.models.products.DigitalProductDelivery
import com.dodopayments.api.models.products.DigitalProductDeliveryFile
import com.dodopayments.api.models.products.LicenseKeyDuration
import com.dodopayments.api.models.products.Price
import com.dodopayments.api.models.products.ProductEntitlementSummary
import com.dodopayments.api.models.products.localizedprices.PricingMode
import com.dodopayments.api.models.subscriptions.TimeInterval
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProductCreatedWebhookEventTest {

    @Test
    fun create() {
        val productCreatedWebhookEvent =
            ProductCreatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    ProductCreatedWebhookEvent.Data.builder()
                        .brandId("brand_id")
                        .businessId("business_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addCreditEntitlement(
                            CreditEntitlementMappingResponse.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .autoTopUp(
                                    AutoTopUpResponse.builder()
                                        .enabled(true)
                                        .credits("credits")
                                        .maxRefillsPerPeriod(0)
                                        .threshold("threshold")
                                        .build()
                                )
                                .creditEntitlementId("credit_entitlement_id")
                                .creditEntitlementName("credit_entitlement_name")
                                .creditEntitlementUnit("credit_entitlement_unit")
                                .creditsAmount("credits_amount")
                                .expiresAtRenewal(true)
                                .overageBehavior(CbbOverageBehavior.FORGIVE_AT_RESET)
                                .overageEnabled(true)
                                .prorationBehavior(CbbProrationBehavior.PRORATE)
                                .rolloverEnabled(true)
                                .trialCreditsExpireAfterTrial(true)
                                .currency(Currency.AED)
                                .expiresAfterDays(0)
                                .lowBalanceThresholdPercent(0)
                                .maxRolloverCount(0)
                                .overageLimit("overage_limit")
                                .pricePerUnit("price_per_unit")
                                .rolloverPercentage(0)
                                .rolloverTimeframeCount(0)
                                .rolloverTimeframeInterval(TimeInterval.DAY)
                                .trialCredits("trial_credits")
                                .build()
                        )
                        .addEntitlement(
                            ProductEntitlementSummary.builder()
                                .id("id")
                                .integrationConfig(
                                    IntegrationConfigResponse.FeatureFlagConfig.builder()
                                        .featureId("feature_id")
                                        .featureType(FeatureType.BOOLEAN)
                                        .build()
                                )
                                .integrationType(EntitlementIntegrationType.DISCORD)
                                .name("name")
                                .description("description")
                                .build()
                        )
                        .isRecurring(true)
                        .licenseKeyEnabled(true)
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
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
                        .productId("product_id")
                        .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addAddon("string")
                        .description("description")
                        .digitalProductDelivery(
                            DigitalProductDelivery.builder()
                                .addFile(
                                    DigitalProductDeliveryFile.builder()
                                        .downloadUrl("download_url")
                                        .expiresIn(0L)
                                        .fileId("file_id")
                                        .filename("filename")
                                        .contentType("content_type")
                                        .fileSize(0L)
                                        .build()
                                )
                                .externalUrl("external_url")
                                .instructions("instructions")
                                .build()
                        )
                        .image("image")
                        .licenseKeyActivationMessage("license_key_activation_message")
                        .licenseKeyActivationsLimit(0)
                        .licenseKeyDuration(
                            LicenseKeyDuration.builder().count(0).interval(TimeInterval.DAY).build()
                        )
                        .name("name")
                        .pricingMode(PricingMode.BY_CURRENCY)
                        .productCollectionId("product_collection_id")
                        .receiptNote("receipt_note")
                        .isArchived(true)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(productCreatedWebhookEvent.businessId()).isEqualTo("business_id")
        assertThat(productCreatedWebhookEvent.data())
            .isEqualTo(
                ProductCreatedWebhookEvent.Data.builder()
                    .brandId("brand_id")
                    .businessId("business_id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addCreditEntitlement(
                        CreditEntitlementMappingResponse.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .autoTopUp(
                                AutoTopUpResponse.builder()
                                    .enabled(true)
                                    .credits("credits")
                                    .maxRefillsPerPeriod(0)
                                    .threshold("threshold")
                                    .build()
                            )
                            .creditEntitlementId("credit_entitlement_id")
                            .creditEntitlementName("credit_entitlement_name")
                            .creditEntitlementUnit("credit_entitlement_unit")
                            .creditsAmount("credits_amount")
                            .expiresAtRenewal(true)
                            .overageBehavior(CbbOverageBehavior.FORGIVE_AT_RESET)
                            .overageEnabled(true)
                            .prorationBehavior(CbbProrationBehavior.PRORATE)
                            .rolloverEnabled(true)
                            .trialCreditsExpireAfterTrial(true)
                            .currency(Currency.AED)
                            .expiresAfterDays(0)
                            .lowBalanceThresholdPercent(0)
                            .maxRolloverCount(0)
                            .overageLimit("overage_limit")
                            .pricePerUnit("price_per_unit")
                            .rolloverPercentage(0)
                            .rolloverTimeframeCount(0)
                            .rolloverTimeframeInterval(TimeInterval.DAY)
                            .trialCredits("trial_credits")
                            .build()
                    )
                    .addEntitlement(
                        ProductEntitlementSummary.builder()
                            .id("id")
                            .integrationConfig(
                                IntegrationConfigResponse.FeatureFlagConfig.builder()
                                    .featureId("feature_id")
                                    .featureType(FeatureType.BOOLEAN)
                                    .build()
                            )
                            .integrationType(EntitlementIntegrationType.DISCORD)
                            .name("name")
                            .description("description")
                            .build()
                    )
                    .isRecurring(true)
                    .licenseKeyEnabled(true)
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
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
                    .productId("product_id")
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addAddon("string")
                    .description("description")
                    .digitalProductDelivery(
                        DigitalProductDelivery.builder()
                            .addFile(
                                DigitalProductDeliveryFile.builder()
                                    .downloadUrl("download_url")
                                    .expiresIn(0L)
                                    .fileId("file_id")
                                    .filename("filename")
                                    .contentType("content_type")
                                    .fileSize(0L)
                                    .build()
                            )
                            .externalUrl("external_url")
                            .instructions("instructions")
                            .build()
                    )
                    .image("image")
                    .licenseKeyActivationMessage("license_key_activation_message")
                    .licenseKeyActivationsLimit(0)
                    .licenseKeyDuration(
                        LicenseKeyDuration.builder().count(0).interval(TimeInterval.DAY).build()
                    )
                    .name("name")
                    .pricingMode(PricingMode.BY_CURRENCY)
                    .productCollectionId("product_collection_id")
                    .receiptNote("receipt_note")
                    .isArchived(true)
                    .build()
            )
        assertThat(productCreatedWebhookEvent.timestamp())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val productCreatedWebhookEvent =
            ProductCreatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    ProductCreatedWebhookEvent.Data.builder()
                        .brandId("brand_id")
                        .businessId("business_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addCreditEntitlement(
                            CreditEntitlementMappingResponse.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .autoTopUp(
                                    AutoTopUpResponse.builder()
                                        .enabled(true)
                                        .credits("credits")
                                        .maxRefillsPerPeriod(0)
                                        .threshold("threshold")
                                        .build()
                                )
                                .creditEntitlementId("credit_entitlement_id")
                                .creditEntitlementName("credit_entitlement_name")
                                .creditEntitlementUnit("credit_entitlement_unit")
                                .creditsAmount("credits_amount")
                                .expiresAtRenewal(true)
                                .overageBehavior(CbbOverageBehavior.FORGIVE_AT_RESET)
                                .overageEnabled(true)
                                .prorationBehavior(CbbProrationBehavior.PRORATE)
                                .rolloverEnabled(true)
                                .trialCreditsExpireAfterTrial(true)
                                .currency(Currency.AED)
                                .expiresAfterDays(0)
                                .lowBalanceThresholdPercent(0)
                                .maxRolloverCount(0)
                                .overageLimit("overage_limit")
                                .pricePerUnit("price_per_unit")
                                .rolloverPercentage(0)
                                .rolloverTimeframeCount(0)
                                .rolloverTimeframeInterval(TimeInterval.DAY)
                                .trialCredits("trial_credits")
                                .build()
                        )
                        .addEntitlement(
                            ProductEntitlementSummary.builder()
                                .id("id")
                                .integrationConfig(
                                    IntegrationConfigResponse.FeatureFlagConfig.builder()
                                        .featureId("feature_id")
                                        .featureType(FeatureType.BOOLEAN)
                                        .build()
                                )
                                .integrationType(EntitlementIntegrationType.DISCORD)
                                .name("name")
                                .description("description")
                                .build()
                        )
                        .isRecurring(true)
                        .licenseKeyEnabled(true)
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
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
                        .productId("product_id")
                        .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addAddon("string")
                        .description("description")
                        .digitalProductDelivery(
                            DigitalProductDelivery.builder()
                                .addFile(
                                    DigitalProductDeliveryFile.builder()
                                        .downloadUrl("download_url")
                                        .expiresIn(0L)
                                        .fileId("file_id")
                                        .filename("filename")
                                        .contentType("content_type")
                                        .fileSize(0L)
                                        .build()
                                )
                                .externalUrl("external_url")
                                .instructions("instructions")
                                .build()
                        )
                        .image("image")
                        .licenseKeyActivationMessage("license_key_activation_message")
                        .licenseKeyActivationsLimit(0)
                        .licenseKeyDuration(
                            LicenseKeyDuration.builder().count(0).interval(TimeInterval.DAY).build()
                        )
                        .name("name")
                        .pricingMode(PricingMode.BY_CURRENCY)
                        .productCollectionId("product_collection_id")
                        .receiptNote("receipt_note")
                        .isArchived(true)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedProductCreatedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(productCreatedWebhookEvent),
                jacksonTypeRef<ProductCreatedWebhookEvent>(),
            )

        assertThat(roundtrippedProductCreatedWebhookEvent).isEqualTo(productCreatedWebhookEvent)
    }
}
