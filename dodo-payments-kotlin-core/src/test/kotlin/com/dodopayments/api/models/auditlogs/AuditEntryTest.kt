// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.auditlogs

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AuditEntryTest {

    @Test
    fun create() {
        val auditEntry =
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

        assertThat(auditEntry.id()).isEqualTo("id")
        assertThat(auditEntry.action()).isEqualTo("action")
        assertThat(auditEntry.actor())
            .isEqualTo(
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
        assertThat(auditEntry.category()).isEqualTo("category")
        assertThat(auditEntry._changes()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(auditEntry.context())
            .isEqualTo(
                AuditEntry.Context.builder()
                    .businessId("business_id")
                    .brandId("brand_id")
                    .liveMode(true)
                    .build()
            )
        assertThat(auditEntry.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(auditEntry.device())
            .isEqualTo(AuditEntry.Device.builder().id("id").userAgent("user_agent").build())
        assertThat(auditEntry.ip())
            .isEqualTo(
                AuditEntry.Ip.builder()
                    .address("address")
                    .city("city")
                    .country("country")
                    .latitude(0.0)
                    .longitude(0.0)
                    .build()
            )
        assertThat(auditEntry.log()).isEqualTo(AuditEntry.Log.SECURITY)
        assertThat(auditEntry.objectIds()).containsExactly("string")
        assertThat(auditEntry.request())
            .isEqualTo(
                AuditEntry.Request.builder()
                    .bodyBytes(0)
                    .id("id")
                    .body("body")
                    .endpoint("endpoint")
                    .headers(JsonValue.from(mapOf<String, Any>()))
                    .method("method")
                    .build()
            )
        assertThat(auditEntry.status()).isEqualTo(AuditEntry.Status.PENDING)
        assertThat(auditEntry.summary()).isEqualTo("summary")
        assertThat(auditEntry.surface()).isEqualTo(AuditEntry.Surface.DASHBOARD)
        assertThat(auditEntry.error())
            .isEqualTo(AuditEntry.Error.builder().code("code").message("message").build())
        assertThat(auditEntry.response())
            .isEqualTo(
                AuditEntry.Response.builder()
                    .bodyBytes(0)
                    .httpStatus(0)
                    .body("body")
                    .headers(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val auditEntry =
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

        val roundtrippedAuditEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(auditEntry),
                jacksonTypeRef<AuditEntry>(),
            )

        assertThat(roundtrippedAuditEntry).isEqualTo(auditEntry)
    }
}
