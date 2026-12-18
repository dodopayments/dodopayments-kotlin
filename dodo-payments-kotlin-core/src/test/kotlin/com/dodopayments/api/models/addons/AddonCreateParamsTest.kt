// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.addons

import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AddonCreateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.currency()).isEqualTo(Currency.AED)
        assertThat(body.name()).isEqualTo("name")
        assertThat(body.taxCategory()).isEqualTo(TaxCategory.DIGITAL_PRODUCTS)
        assertThat(body.description()).isEqualTo("description")
        assertThat(body.maxQuantity()).isEqualTo(0)
        assertThat(body.minQuantity()).isEqualTo(0)
        assertThat(body.price()).isEqualTo(0)
        assertThat(body.priceTiers())
            .containsExactly(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
        assertThat(body.pricingModel()).isEqualTo(AddonPricingModel.FLAT)
        assertThat(body.trialBilling()).isEqualTo(AddonTrialBilling.AT_TRIAL_END)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AddonCreateParams.builder()
                .currency(Currency.AED)
                .name("name")
                .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                .build()

        val body = params._body()

        assertThat(body.currency()).isEqualTo(Currency.AED)
        assertThat(body.name()).isEqualTo("name")
        assertThat(body.taxCategory()).isEqualTo(TaxCategory.DIGITAL_PRODUCTS)
    }
}
