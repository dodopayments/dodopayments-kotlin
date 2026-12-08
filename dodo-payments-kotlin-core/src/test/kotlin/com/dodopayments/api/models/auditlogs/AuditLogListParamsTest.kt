// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.auditlogs

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AuditLogListParamsTest {

    @Test
    fun create() {
        AuditLogListParams.builder()
            .addAction("string")
            .addActorType(AuditLogListParams.ActorType.MERCHANT_USER)
            .addActorUserId("string")
            .addCategory("string")
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .addCredentialId("string")
            .cursor("cursor")
            .customerEmail("customer_email")
            .addHttpMethod("string")
            .ipAddress("ip_address")
            .pageSize(0)
            .search("search")
            .addStatus(AuditLogListParams.Status.PENDING)
            .addSurface(AuditLogListParams.Surface.DASHBOARD)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AuditLogListParams.builder()
                .addAction("string")
                .addActorType(AuditLogListParams.ActorType.MERCHANT_USER)
                .addActorUserId("string")
                .addCategory("string")
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addCredentialId("string")
                .cursor("cursor")
                .customerEmail("customer_email")
                .addHttpMethod("string")
                .ipAddress("ip_address")
                .pageSize(0)
                .search("search")
                .addStatus(AuditLogListParams.Status.PENDING)
                .addSurface(AuditLogListParams.Surface.DASHBOARD)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("action", "string")
                    .put("actor_type", "merchant_user")
                    .put("actor_user_id", "string")
                    .put("category", "string")
                    .put("created_at_gte", "2019-12-27T18:11:19.117Z")
                    .put("created_at_lte", "2019-12-27T18:11:19.117Z")
                    .put("credential_id", "string")
                    .put("cursor", "cursor")
                    .put("customer_email", "customer_email")
                    .put("http_method", "string")
                    .put("ip_address", "ip_address")
                    .put("page_size", "0")
                    .put("search", "search")
                    .put("status", "pending")
                    .put("surface", "dashboard")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = AuditLogListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
