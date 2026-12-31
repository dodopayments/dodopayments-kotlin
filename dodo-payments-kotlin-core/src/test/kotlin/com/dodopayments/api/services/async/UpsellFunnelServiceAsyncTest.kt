// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.upsellfunnels.UpsellDraftOffer
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelDraft
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveProductOptionsParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveReportParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelTrigger
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateDraftParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateParams
import com.dodopayments.api.models.upsellfunnels.UpsellOfferAddon
import com.dodopayments.api.models.upsellfunnels.UpsellOfferKind
import com.dodopayments.api.models.upsellfunnels.UpsellTriggerScope
import java.time.OffsetDateTime
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class UpsellFunnelServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelServiceAsync.create(UpsellFunnelCreateParams.builder().name("name").build())

        upsellFunnel.validate()
    }

    @Test
    suspend fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel = upsellFunnelServiceAsync.retrieve("id")

        upsellFunnel.validate()
    }

    @Test
    suspend fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelServiceAsync.update(
                UpsellFunnelUpdateParams.builder().id("id").name("name").build()
            )

        upsellFunnel.validate()
    }

    @Test
    suspend fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val page = upsellFunnelServiceAsync.list()

        page.response().validate()
    }

    @Test
    suspend fun archive() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel = upsellFunnelServiceAsync.archive("id")

        upsellFunnel.validate()
    }

    @Test
    suspend fun publish() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel = upsellFunnelServiceAsync.publish("id")

        upsellFunnel.validate()
    }

    @Test
    suspend fun restore() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel = upsellFunnelServiceAsync.restore("id")

        upsellFunnel.validate()
    }

    @Test
    suspend fun retrieveProductOptions() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellProductOptions =
            upsellFunnelServiceAsync.retrieveProductOptions(
                UpsellFunnelRetrieveProductOptionsParams.builder()
                    .upgradeFrom("upgrade_from")
                    .build()
            )

        upsellProductOptions.validate()
    }

    @Test
    suspend fun retrieveReport() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellReport =
            upsellFunnelServiceAsync.retrieveReport(
                UpsellFunnelRetrieveReportParams.builder()
                    .id("id")
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .version(0)
                    .build()
            )

        upsellReport.validate()
    }

    @Test
    suspend fun unpublish() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel = upsellFunnelServiceAsync.unpublish("id")

        upsellFunnel.validate()
    }

    @Test
    suspend fun updateDraft() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelServiceAsync.updateDraft(
                UpsellFunnelUpdateDraftParams.builder()
                    .id("id")
                    .upsellFunnelDraft(
                        UpsellFunnelDraft.builder()
                            .addOffer(
                                UpsellDraftOffer.builder()
                                    .key("key")
                                    .kind(UpsellOfferKind.PURCHASE)
                                    .productId("product_id")
                                    .accepted("accepted")
                                    .addAddon(
                                        UpsellOfferAddon.builder()
                                            .addonId("addon_id")
                                            .defaultQuantity(0)
                                            .maxQuantity(0)
                                            .build()
                                    )
                                    .oneClickAvailableCondition(
                                        JsonValue.from(mapOf<String, Any>())
                                    )
                                    .declined("declined")
                                    .discountId("discount_id")
                                    .headline("headline")
                                    .timerSeconds(0)
                                    .build()
                            )
                            .addTrigger(
                                UpsellFunnelTrigger.builder()
                                    .refId("ref_id")
                                    .scope(UpsellTriggerScope.PRODUCT)
                                    .build()
                            )
                            .firstOffer("first_offer")
                            .build()
                    )
                    .build()
            )

        upsellFunnel.validate()
    }
}
