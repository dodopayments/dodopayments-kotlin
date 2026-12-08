// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.products.translations

import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.misc.Locale
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProductTranslationsListResponseTest {

    @Test
    fun create() {
        val productTranslationsListResponse =
            ProductTranslationsListResponse.builder()
                .addItem(
                    ProductTranslation.builder()
                        .locale(Locale.AR)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .name("name")
                        .receiptNote("receipt_note")
                        .build()
                )
                .build()

        assertThat(productTranslationsListResponse.items())
            .containsExactly(
                ProductTranslation.builder()
                    .locale(Locale.AR)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .description("description")
                    .name("name")
                    .receiptNote("receipt_note")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val productTranslationsListResponse =
            ProductTranslationsListResponse.builder()
                .addItem(
                    ProductTranslation.builder()
                        .locale(Locale.AR)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .name("name")
                        .receiptNote("receipt_note")
                        .build()
                )
                .build()

        val roundtrippedProductTranslationsListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(productTranslationsListResponse),
                jacksonTypeRef<ProductTranslationsListResponse>(),
            )

        assertThat(roundtrippedProductTranslationsListResponse)
            .isEqualTo(productTranslationsListResponse)
    }
}
