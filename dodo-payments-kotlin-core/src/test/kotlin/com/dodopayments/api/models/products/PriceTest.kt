// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.products

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.subscriptions.TimeInterval
import com.dodopayments.api.models.subscriptions.UsageThresholdFailureAction
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class PriceTest {

    @Test
    fun ofOneTime() {
        val oneTime =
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

        val price = Price.ofOneTime(oneTime)

        assertThat(price.oneTime()).isEqualTo(oneTime)
        assertThat(price.recurring()).isNull()
        assertThat(price.usageBased()).isNull()
    }

    @Test
    fun ofOneTimeRoundtrip() {
        val jsonMapper = jsonMapper()
        val price =
            Price.ofOneTime(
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

        val roundtrippedPrice =
            jsonMapper.readValue(jsonMapper.writeValueAsString(price), jacksonTypeRef<Price>())

        assertThat(roundtrippedPrice).isEqualTo(price)
    }

    @Test
    fun ofRecurring() {
        val recurring =
            Price.RecurringPrice.builder()
                .currency(Currency.AED)
                .paymentFrequencyCount(0)
                .paymentFrequencyInterval(TimeInterval.DAY)
                .price(0)
                .subscriptionPeriodCount(0)
                .subscriptionPeriodInterval(TimeInterval.DAY)
                .discount(0L)
                .discountBps(0)
                .purchasingPowerParity(true)
                .taxInclusive(true)
                .trialAmount(0)
                .trialApplyDiscounts(true)
                .trialPaymentMethodOptional(true)
                .trialPeriodDays(0)
                .zeroAmountPaymentMethodOptional(true)
                .build()

        val price = Price.ofRecurring(recurring)

        assertThat(price.oneTime()).isNull()
        assertThat(price.recurring()).isEqualTo(recurring)
        assertThat(price.usageBased()).isNull()
    }

    @Test
    fun ofRecurringRoundtrip() {
        val jsonMapper = jsonMapper()
        val price =
            Price.ofRecurring(
                Price.RecurringPrice.builder()
                    .currency(Currency.AED)
                    .paymentFrequencyCount(0)
                    .paymentFrequencyInterval(TimeInterval.DAY)
                    .price(0)
                    .subscriptionPeriodCount(0)
                    .subscriptionPeriodInterval(TimeInterval.DAY)
                    .discount(0L)
                    .discountBps(0)
                    .purchasingPowerParity(true)
                    .taxInclusive(true)
                    .trialAmount(0)
                    .trialApplyDiscounts(true)
                    .trialPaymentMethodOptional(true)
                    .trialPeriodDays(0)
                    .zeroAmountPaymentMethodOptional(true)
                    .build()
            )

        val roundtrippedPrice =
            jsonMapper.readValue(jsonMapper.writeValueAsString(price), jacksonTypeRef<Price>())

        assertThat(roundtrippedPrice).isEqualTo(price)
    }

    @Test
    fun ofUsageBased() {
        val usageBased =
            Price.UsageBasedPrice.builder()
                .currency(Currency.AED)
                .fixedPrice(0)
                .paymentFrequencyCount(0)
                .paymentFrequencyInterval(TimeInterval.DAY)
                .subscriptionPeriodCount(0)
                .subscriptionPeriodInterval(TimeInterval.DAY)
                .discount(0L)
                .discountBps(0)
                .addMeter(
                    AddMeterToPrice.builder()
                        .meterId("meter_id")
                        .creditEntitlementId("credit_entitlement_id")
                        .description("description")
                        .freeThreshold(0L)
                        .measurementUnit("measurement_unit")
                        .meterUnitsPerCredit("meter_units_per_credit")
                        .name("name")
                        .pricePerUnit("10.50")
                        .build()
                )
                .purchasingPowerParity(true)
                .taxInclusive(true)
                .usageThresholdAmount(0L)
                .usageThresholdFailureAction(UsageThresholdFailureAction.HOLD)
                .build()

        val price = Price.ofUsageBased(usageBased)

        assertThat(price.oneTime()).isNull()
        assertThat(price.recurring()).isNull()
        assertThat(price.usageBased()).isEqualTo(usageBased)
    }

    @Test
    fun ofUsageBasedRoundtrip() {
        val jsonMapper = jsonMapper()
        val price =
            Price.ofUsageBased(
                Price.UsageBasedPrice.builder()
                    .currency(Currency.AED)
                    .fixedPrice(0)
                    .paymentFrequencyCount(0)
                    .paymentFrequencyInterval(TimeInterval.DAY)
                    .subscriptionPeriodCount(0)
                    .subscriptionPeriodInterval(TimeInterval.DAY)
                    .discount(0L)
                    .discountBps(0)
                    .addMeter(
                        AddMeterToPrice.builder()
                            .meterId("meter_id")
                            .creditEntitlementId("credit_entitlement_id")
                            .description("description")
                            .freeThreshold(0L)
                            .measurementUnit("measurement_unit")
                            .meterUnitsPerCredit("meter_units_per_credit")
                            .name("name")
                            .pricePerUnit("10.50")
                            .build()
                    )
                    .purchasingPowerParity(true)
                    .taxInclusive(true)
                    .usageThresholdAmount(0L)
                    .usageThresholdFailureAction(UsageThresholdFailureAction.HOLD)
                    .build()
            )

        val roundtrippedPrice =
            jsonMapper.readValue(jsonMapper.writeValueAsString(price), jacksonTypeRef<Price>())

        assertThat(roundtrippedPrice).isEqualTo(price)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val price = jsonMapper().convertValue(testCase.value, jacksonTypeRef<Price>())

        val e = assertThrows<DodoPaymentsInvalidDataException> { price.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
