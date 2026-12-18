// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AddonUpdateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params = AddonUpdateParams.builder().id("adn_NX1zdqW4Hbivsqz8vI9dc").build()

        assertThat(params._pathParam(0)).isEqualTo("adn_NX1zdqW4Hbivsqz8vI9dc")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.currency()).isEqualTo(Currency.AED)
        assertThat(body.description()).isEqualTo("description")
        assertThat(body.imageId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.maxQuantity()).isEqualTo(0)
        assertThat(body.minQuantity()).isEqualTo(0)
        assertThat(body.name()).isEqualTo("name")
        assertThat(body.price()).isEqualTo(0)
        assertThat(body.priceTiers())
            .containsExactly(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
        assertThat(body.pricingModel()).isEqualTo(AddonPricingModel.FLAT)
        assertThat(body.taxCategory()).isEqualTo(TaxCategory.DIGITAL_PRODUCTS)
        assertThat(body.trialBilling()).isEqualTo(AddonTrialBilling.AT_TRIAL_END)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = AddonUpdateParams.builder().id("adn_NX1zdqW4Hbivsqz8vI9dc").build()

        val body = params._body()
    }
}
