// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.CountryCode
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class UpsellOfferConditionTest {

    @Test
    fun ofOneClickAvailable() {
        val oneClickAvailable =
            UpsellOfferCondition.OneClickAvailable.builder()
                .params(JsonValue.from(mapOf<String, Any>()))
                .build()

        val upsellOfferCondition = UpsellOfferCondition.ofOneClickAvailable(oneClickAvailable)

        assertThat(upsellOfferCondition.oneClickAvailable()).isEqualTo(oneClickAvailable)
        assertThat(upsellOfferCondition.countryIn()).isNull()
        assertThat(upsellOfferCondition.productBoughtIn()).isNull()
    }

    @Test
    fun ofOneClickAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val upsellOfferCondition =
            UpsellOfferCondition.ofOneClickAvailable(
                UpsellOfferCondition.OneClickAvailable.builder()
                    .params(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )

        val roundtrippedUpsellOfferCondition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellOfferCondition),
                jacksonTypeRef<UpsellOfferCondition>(),
            )

        assertThat(roundtrippedUpsellOfferCondition).isEqualTo(upsellOfferCondition)
    }

    @Test
    fun ofCountryIn() {
        val countryIn =
            UpsellOfferCondition.CountryIn.builder()
                .params(
                    UpsellOfferCondition.CountryIn.Params.builder()
                        .addCountry(CountryCode.AF)
                        .build()
                )
                .build()

        val upsellOfferCondition = UpsellOfferCondition.ofCountryIn(countryIn)

        assertThat(upsellOfferCondition.oneClickAvailable()).isNull()
        assertThat(upsellOfferCondition.countryIn()).isEqualTo(countryIn)
        assertThat(upsellOfferCondition.productBoughtIn()).isNull()
    }

    @Test
    fun ofCountryInRoundtrip() {
        val jsonMapper = jsonMapper()
        val upsellOfferCondition =
            UpsellOfferCondition.ofCountryIn(
                UpsellOfferCondition.CountryIn.builder()
                    .params(
                        UpsellOfferCondition.CountryIn.Params.builder()
                            .addCountry(CountryCode.AF)
                            .build()
                    )
                    .build()
            )

        val roundtrippedUpsellOfferCondition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellOfferCondition),
                jacksonTypeRef<UpsellOfferCondition>(),
            )

        assertThat(roundtrippedUpsellOfferCondition).isEqualTo(upsellOfferCondition)
    }

    @Test
    fun ofProductBoughtIn() {
        val productBoughtIn =
            UpsellOfferCondition.ProductBoughtIn.builder()
                .params(
                    UpsellOfferCondition.ProductBoughtIn.Params.builder()
                        .addProductId("string")
                        .build()
                )
                .build()

        val upsellOfferCondition = UpsellOfferCondition.ofProductBoughtIn(productBoughtIn)

        assertThat(upsellOfferCondition.oneClickAvailable()).isNull()
        assertThat(upsellOfferCondition.countryIn()).isNull()
        assertThat(upsellOfferCondition.productBoughtIn()).isEqualTo(productBoughtIn)
    }

    @Test
    fun ofProductBoughtInRoundtrip() {
        val jsonMapper = jsonMapper()
        val upsellOfferCondition =
            UpsellOfferCondition.ofProductBoughtIn(
                UpsellOfferCondition.ProductBoughtIn.builder()
                    .params(
                        UpsellOfferCondition.ProductBoughtIn.Params.builder()
                            .addProductId("string")
                            .build()
                    )
                    .build()
            )

        val roundtrippedUpsellOfferCondition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellOfferCondition),
                jacksonTypeRef<UpsellOfferCondition>(),
            )

        assertThat(roundtrippedUpsellOfferCondition).isEqualTo(upsellOfferCondition)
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
        val upsellOfferCondition =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<UpsellOfferCondition>())

        val e = assertThrows<DodoPaymentsInvalidDataException> { upsellOfferCondition.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
