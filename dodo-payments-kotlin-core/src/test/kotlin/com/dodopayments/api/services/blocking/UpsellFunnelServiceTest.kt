// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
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
internal class UpsellFunnelServiceTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelService.create(UpsellFunnelCreateParams.builder().name("name").build())

        upsellFunnel.validate()
    }

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel = upsellFunnelService.retrieve("id")

        upsellFunnel.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelService.update(
                UpsellFunnelUpdateParams.builder().id("id").name("name").build()
            )

        upsellFunnel.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val page = upsellFunnelService.list()

        page.response().validate()
    }

    @Test
    fun archive() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel = upsellFunnelService.archive("id")

        upsellFunnel.validate()
    }

    @Test
    fun publish() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel = upsellFunnelService.publish("id")

        upsellFunnel.validate()
    }

    @Test
    fun restore() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel = upsellFunnelService.restore("id")

        upsellFunnel.validate()
    }

    @Test
    fun retrieveProductOptions() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellProductOptions =
            upsellFunnelService.retrieveProductOptions(
                UpsellFunnelRetrieveProductOptionsParams.builder()
                    .upgradeFrom("upgrade_from")
                    .build()
            )

        upsellProductOptions.validate()
    }

    @Test
    fun retrieveReport() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellReport =
            upsellFunnelService.retrieveReport(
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
    fun unpublish() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel = upsellFunnelService.unpublish("id")

        upsellFunnel.validate()
    }

    @Test
    fun updateDraft() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelService = client.upsellFunnels()

        val upsellFunnel =
            upsellFunnelService.updateDraft(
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
