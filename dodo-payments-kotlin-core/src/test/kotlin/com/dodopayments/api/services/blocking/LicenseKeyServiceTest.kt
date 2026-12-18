// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.models.licensekeys.LicenseKeyCreateParams
import com.dodopayments.api.models.licensekeys.LicenseKeyUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class LicenseKeyServiceTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val licenseKeyService = client.licenseKeys()

        val licenseKey =
            licenseKeyService.create(
                LicenseKeyCreateParams.builder()
                    .customerId("customer_id")
                    .key("key")
                    .productId("product_id")
                    .activationsLimit(0)
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .externalLicenseId("external_license_id")
                    .subscriptionId("subscription_id")
                    .build()
            )

        licenseKey.validate()
    }

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val licenseKeyService = client.licenseKeys()

        val licenseKey = licenseKeyService.retrieve("lic_7namTC0VcgrnzrF3GTSwB")

        licenseKey.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val licenseKeyService = client.licenseKeys()

        val licenseKey =
            licenseKeyService.update(
                LicenseKeyUpdateParams.builder()
                    .id("lic_7namTC0VcgrnzrF3GTSwB")
                    .activationsLimit(0)
                    .disabled(true)
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        licenseKey.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val licenseKeyService = client.licenseKeys()

        val page = licenseKeyService.list()

        page.response().validate()
    }
}
