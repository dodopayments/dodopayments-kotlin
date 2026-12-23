// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.webhooks

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.customers.Customer
import com.dodopayments.api.models.misc.Locale
import com.dodopayments.api.models.misc.Metadata
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CustomerUpdatedWebhookEventTest {

    @Test
    fun create() {
        val customerUpdatedWebhookEvent =
            CustomerUpdatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    Customer.builder()
                        .businessId("business_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerId("customer_id")
                        .email("email")
                        .name("name")
                        .blockedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .blocklistEntryId("blocklist_entry_id")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .phoneNumber("phone_number")
                        .preferredLocale(Locale.AR)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(customerUpdatedWebhookEvent.businessId()).isEqualTo("business_id")
        assertThat(customerUpdatedWebhookEvent.data())
            .isEqualTo(
                Customer.builder()
                    .businessId("business_id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .customerId("customer_id")
                    .email("email")
                    .name("name")
                    .blockedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .blocklistEntryId("blocklist_entry_id")
                    .metadata(
                        Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .phoneNumber("phone_number")
                    .preferredLocale(Locale.AR)
                    .build()
            )
        assertThat(customerUpdatedWebhookEvent.timestamp())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val customerUpdatedWebhookEvent =
            CustomerUpdatedWebhookEvent.builder()
                .businessId("business_id")
                .data(
                    Customer.builder()
                        .businessId("business_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .customerId("customer_id")
                        .email("email")
                        .name("name")
                        .blockedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .blocklistEntryId("blocklist_entry_id")
                        .metadata(
                            Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .phoneNumber("phone_number")
                        .preferredLocale(Locale.AR)
                        .build()
                )
                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedCustomerUpdatedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(customerUpdatedWebhookEvent),
                jacksonTypeRef<CustomerUpdatedWebhookEvent>(),
            )

        assertThat(roundtrippedCustomerUpdatedWebhookEvent).isEqualTo(customerUpdatedWebhookEvent)
    }
}
