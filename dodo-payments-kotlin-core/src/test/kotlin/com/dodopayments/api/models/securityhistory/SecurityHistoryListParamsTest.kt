// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.securityhistory

import com.dodopayments.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SecurityHistoryListParamsTest {

    @Test
    fun create() {
        SecurityHistoryListParams.builder()
            .addAction("string")
            .addActorType(SecurityHistoryListParams.ActorType.MERCHANT_USER)
            .addActorUserId("string")
            .addCategory("string")
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .addCredentialId("string")
            .cursor("cursor")
            .addDeviceId("string")
            .ipAddress("ip_address")
            .mode(SecurityHistoryListParams.Mode.LIVE)
            .pageSize(0)
            .addSurface(SecurityHistoryListParams.Surface.DASHBOARD)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SecurityHistoryListParams.builder()
                .addAction("string")
                .addActorType(SecurityHistoryListParams.ActorType.MERCHANT_USER)
                .addActorUserId("string")
                .addCategory("string")
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addCredentialId("string")
                .cursor("cursor")
                .addDeviceId("string")
                .ipAddress("ip_address")
                .mode(SecurityHistoryListParams.Mode.LIVE)
                .pageSize(0)
                .addSurface(SecurityHistoryListParams.Surface.DASHBOARD)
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
                    .put("device_id", "string")
                    .put("ip_address", "ip_address")
                    .put("mode", "live")
                    .put("page_size", "0")
                    .put("surface", "dashboard")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SecurityHistoryListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
