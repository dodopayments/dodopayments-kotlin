// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.models.addons.AddonCreateParams
import com.dodopayments.api.models.addons.AddonPriceTier
import com.dodopayments.api.models.addons.AddonPricingModel
import com.dodopayments.api.models.addons.AddonRetrieveParams
import com.dodopayments.api.models.addons.AddonTrialBilling
import com.dodopayments.api.models.addons.AddonUpdateParams
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AddonServiceTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        val addonResponse =
            addonService.create(
                AddonCreateParams.builder()
                    .currency(Currency.AED)
                    .name("name")
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .description("description")
                    .maxQuantity(0)
                    .minQuantity(0)
                    .price(0)
                    .addPriceTier(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
                    .pricingModel(AddonPricingModel.FLAT)
                    .trialBilling(AddonTrialBilling.AT_TRIAL_END)
                    .build()
            )

        addonResponse.validate()
    }

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        val addonResponse =
            addonService.retrieve(
                AddonRetrieveParams.builder()
                    .id("adn_NX1zdqW4Hbivsqz8vI9dc")
                    .locale("locale")
                    .build()
            )

        addonResponse.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        val addonResponse =
            addonService.update(
                AddonUpdateParams.builder()
                    .id("adn_NX1zdqW4Hbivsqz8vI9dc")
                    .currency(Currency.AED)
                    .description("description")
                    .imageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .maxQuantity(0)
                    .minQuantity(0)
                    .name("name")
                    .price(0)
                    .addPriceTier(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
                    .pricingModel(AddonPricingModel.FLAT)
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .trialBilling(AddonTrialBilling.AT_TRIAL_END)
                    .build()
            )

        addonResponse.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        val page = addonService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        addonService.delete("adn_NX1zdqW4Hbivsqz8vI9dc")
    }

    @Test
    fun unarchive() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        addonService.unarchive("adn_NX1zdqW4Hbivsqz8vI9dc")
    }

    @Test
    fun updateImages() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonService = client.addons()

        val response = addonService.updateImages("adn_NX1zdqW4Hbivsqz8vI9dc")

        response.validate()
    }
}
