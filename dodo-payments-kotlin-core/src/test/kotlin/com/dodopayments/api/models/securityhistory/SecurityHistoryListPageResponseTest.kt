// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.securityhistory

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.dodopayments.api.models.auditlogs.AuditEntry
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SecurityHistoryListPageResponseTest {

    @Test
    fun create() {
        val securityHistoryListPageResponse =
            SecurityHistoryListPageResponse.builder()
                .addItem(
                    AuditEntry.builder()
                        .id("id")
                        .action("action")
                        .actor(
                            AuditEntry.Actor.builder()
                                .type(AuditEntry.Actor.Type.MERCHANT_USER)
                                .credentialId("credential_id")
                                .credentialName("credential_name")
                                .customerId("customer_id")
                                .email("email")
                                .name("name")
                                .role("role")
                                .build()
                        )
                        .category("category")
                        .changes(JsonValue.from(mapOf<String, Any>()))
                        .context(
                            AuditEntry.Context.builder()
                                .businessId("business_id")
                                .brandId("brand_id")
                                .liveMode(true)
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .device(
                            AuditEntry.Device.builder().id("id").userAgent("user_agent").build()
                        )
                        .ip(
                            AuditEntry.Ip.builder()
                                .address("address")
                                .city("city")
                                .country("country")
                                .latitude(0.0)
                                .longitude(0.0)
                                .build()
                        )
                        .log(AuditEntry.Log.SECURITY)
                        .addObjectId("string")
                        .request(
                            AuditEntry.Request.builder()
                                .bodyBytes(0)
                                .id("id")
                                .body("body")
                                .endpoint("endpoint")
                                .headers(JsonValue.from(mapOf<String, Any>()))
                                .method("method")
                                .build()
                        )
                        .status(AuditEntry.Status.PENDING)
                        .summary("summary")
                        .surface(AuditEntry.Surface.DASHBOARD)
                        .error(AuditEntry.Error.builder().code("code").message("message").build())
                        .response(
                            AuditEntry.Response.builder()
                                .bodyBytes(0)
                                .httpStatus(0)
                                .body("body")
                                .headers(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(securityHistoryListPageResponse.items())
            .containsExactly(
                AuditEntry.builder()
                    .id("id")
                    .action("action")
                    .actor(
                        AuditEntry.Actor.builder()
                            .type(AuditEntry.Actor.Type.MERCHANT_USER)
                            .credentialId("credential_id")
                            .credentialName("credential_name")
                            .customerId("customer_id")
                            .email("email")
                            .name("name")
                            .role("role")
                            .build()
                    )
                    .category("category")
                    .changes(JsonValue.from(mapOf<String, Any>()))
                    .context(
                        AuditEntry.Context.builder()
                            .businessId("business_id")
                            .brandId("brand_id")
                            .liveMode(true)
                            .build()
                    )
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .device(AuditEntry.Device.builder().id("id").userAgent("user_agent").build())
                    .ip(
                        AuditEntry.Ip.builder()
                            .address("address")
                            .city("city")
                            .country("country")
                            .latitude(0.0)
                            .longitude(0.0)
                            .build()
                    )
                    .log(AuditEntry.Log.SECURITY)
                    .addObjectId("string")
                    .request(
                        AuditEntry.Request.builder()
                            .bodyBytes(0)
                            .id("id")
                            .body("body")
                            .endpoint("endpoint")
                            .headers(JsonValue.from(mapOf<String, Any>()))
                            .method("method")
                            .build()
                    )
                    .status(AuditEntry.Status.PENDING)
                    .summary("summary")
                    .surface(AuditEntry.Surface.DASHBOARD)
                    .error(AuditEntry.Error.builder().code("code").message("message").build())
                    .response(
                        AuditEntry.Response.builder()
                            .bodyBytes(0)
                            .httpStatus(0)
                            .body("body")
                            .headers(JsonValue.from(mapOf<String, Any>()))
                            .build()
                    )
                    .build()
            )
        assertThat(securityHistoryListPageResponse.nextCursor()).isEqualTo("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val securityHistoryListPageResponse =
            SecurityHistoryListPageResponse.builder()
                .addItem(
                    AuditEntry.builder()
                        .id("id")
                        .action("action")
                        .actor(
                            AuditEntry.Actor.builder()
                                .type(AuditEntry.Actor.Type.MERCHANT_USER)
                                .credentialId("credential_id")
                                .credentialName("credential_name")
                                .customerId("customer_id")
                                .email("email")
                                .name("name")
                                .role("role")
                                .build()
                        )
                        .category("category")
                        .changes(JsonValue.from(mapOf<String, Any>()))
                        .context(
                            AuditEntry.Context.builder()
                                .businessId("business_id")
                                .brandId("brand_id")
                                .liveMode(true)
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .device(
                            AuditEntry.Device.builder().id("id").userAgent("user_agent").build()
                        )
                        .ip(
                            AuditEntry.Ip.builder()
                                .address("address")
                                .city("city")
                                .country("country")
                                .latitude(0.0)
                                .longitude(0.0)
                                .build()
                        )
                        .log(AuditEntry.Log.SECURITY)
                        .addObjectId("string")
                        .request(
                            AuditEntry.Request.builder()
                                .bodyBytes(0)
                                .id("id")
                                .body("body")
                                .endpoint("endpoint")
                                .headers(JsonValue.from(mapOf<String, Any>()))
                                .method("method")
                                .build()
                        )
                        .status(AuditEntry.Status.PENDING)
                        .summary("summary")
                        .surface(AuditEntry.Surface.DASHBOARD)
                        .error(AuditEntry.Error.builder().code("code").message("message").build())
                        .response(
                            AuditEntry.Response.builder()
                                .bodyBytes(0)
                                .httpStatus(0)
                                .body("body")
                                .headers(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedSecurityHistoryListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(securityHistoryListPageResponse),
                jacksonTypeRef<SecurityHistoryListPageResponse>(),
            )

        assertThat(roundtrippedSecurityHistoryListPageResponse)
            .isEqualTo(securityHistoryListPageResponse)
    }
}
