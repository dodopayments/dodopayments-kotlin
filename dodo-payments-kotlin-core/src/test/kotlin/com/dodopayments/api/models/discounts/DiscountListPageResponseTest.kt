// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.discounts

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DiscountListPageResponseTest {

    @Test
    fun create() {
        val discountListPageResponse =
            DiscountListPageResponse.builder()
                .addItem(
                    Discount.builder()
                        .amount(0)
                        .businessId("business_id")
                        .code("code")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerEligibility(Discount.CustomerEligibility.ANY)
                        .discountId("discount_id")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .preserveOnPlanChange(true)
                        .addRestrictedTo("string")
                        .timesUsed(0)
                        .type(DiscountType.FLAT)
                        .addCurrencyOption(
                            Discount.CurrencyOption.builder()
                                .currency(Currency.AED)
                                .isDefault(true)
                                .minimumSubtotal(0)
                                .maxAmountPossible(0)
                                .build()
                        )
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .perCustomerUsageLimit(0)
                        .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subscriptionCycles(0)
                        .timesReserved(0)
                        .usageLimit(0)
                        .build()
                )
                .build()

        assertThat(discountListPageResponse.items())
            .containsExactly(
                Discount.builder()
                    .amount(0)
                    .businessId("business_id")
                    .code("code")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .customerEligibility(Discount.CustomerEligibility.ANY)
                    .discountId("discount_id")
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .preserveOnPlanChange(true)
                    .addRestrictedTo("string")
                    .timesUsed(0)
                    .type(DiscountType.FLAT)
                    .addCurrencyOption(
                        Discount.CurrencyOption.builder()
                            .currency(Currency.AED)
                            .isDefault(true)
                            .minimumSubtotal(0)
                            .maxAmountPossible(0)
                            .build()
                    )
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .name("name")
                    .perCustomerUsageLimit(0)
                    .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .subscriptionCycles(0)
                    .timesReserved(0)
                    .usageLimit(0)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val discountListPageResponse =
            DiscountListPageResponse.builder()
                .addItem(
                    Discount.builder()
                        .amount(0)
                        .businessId("business_id")
                        .code("code")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerEligibility(Discount.CustomerEligibility.ANY)
                        .discountId("discount_id")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .preserveOnPlanChange(true)
                        .addRestrictedTo("string")
                        .timesUsed(0)
                        .type(DiscountType.FLAT)
                        .addCurrencyOption(
                            Discount.CurrencyOption.builder()
                                .currency(Currency.AED)
                                .isDefault(true)
                                .minimumSubtotal(0)
                                .maxAmountPossible(0)
                                .build()
                        )
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .perCustomerUsageLimit(0)
                        .startsAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subscriptionCycles(0)
                        .timesReserved(0)
                        .usageLimit(0)
                        .build()
                )
                .build()

        val roundtrippedDiscountListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(discountListPageResponse),
                jacksonTypeRef<DiscountListPageResponse>(),
            )

        assertThat(roundtrippedDiscountListPageResponse).isEqualTo(discountListPageResponse)
    }
}
