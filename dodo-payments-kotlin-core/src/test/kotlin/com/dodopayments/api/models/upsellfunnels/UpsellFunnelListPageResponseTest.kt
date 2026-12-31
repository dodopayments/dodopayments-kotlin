// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpsellFunnelListPageResponseTest {

    @Test
    fun create() {
        val upsellFunnelListPageResponse =
            UpsellFunnelListPageResponse.builder()
                .addItem(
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
                )
                .build()

        assertThat(upsellFunnelListPageResponse.items())
            .containsExactly(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val upsellFunnelListPageResponse =
            UpsellFunnelListPageResponse.builder()
                .addItem(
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
                )
                .build()

        val roundtrippedUpsellFunnelListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(upsellFunnelListPageResponse),
                jacksonTypeRef<UpsellFunnelListPageResponse>(),
            )

        assertThat(roundtrippedUpsellFunnelListPageResponse).isEqualTo(upsellFunnelListPageResponse)
    }
}
