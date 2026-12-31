// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelListItemTest {

    @Test
    fun create() {
        val upsellFunnelListItem =
            UpsellFunnelListItem.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .hasDraft(true)
                .name("name")
                .offerCount(0L)
                .status(UpsellFunnelStatus.DRAFT)
                .addTrigger(
                    UpsellTriggerSummary.builder()
                        .refId("ref_id")
                        .scope(UpsellTriggerScope.PRODUCT)
                        .name("name")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .liveVersionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(upsellFunnelListItem.id()).isEqualTo("id")
        assertThat(upsellFunnelListItem.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellFunnelListItem.hasDraft()).isEqualTo(true)
        assertThat(upsellFunnelListItem.name()).isEqualTo("name")
        assertThat(upsellFunnelListItem.offerCount()).isEqualTo(0L)
        assertThat(upsellFunnelListItem.status()).isEqualTo(UpsellFunnelStatus.DRAFT)
        assertThat(upsellFunnelListItem.triggers())
            .containsExactly(
                UpsellTriggerSummary.builder()
                    .refId("ref_id")
                    .scope(UpsellTriggerScope.PRODUCT)
                    .name("name")
                    .build()
            )
        assertThat(upsellFunnelListItem.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(upsellFunnelListItem.liveVersionId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnelListItem =
            UpsellFunnelListItem.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .hasDraft(true)
                .name("name")
                .offerCount(0L)
                .status(UpsellFunnelStatus.DRAFT)
                .addTrigger(
                    UpsellTriggerSummary.builder()
                        .refId("ref_id")
                        .scope(UpsellTriggerScope.PRODUCT)
                        .name("name")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .liveVersionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedUpsellFunnelListItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnelListItem),
                jacksonTypeRef<UpsellFunnelListItem>(),
            )

        assertThat(roundtrippedUpsellFunnelListItem).isEqualTo(upsellFunnelListItem)
    }
}
