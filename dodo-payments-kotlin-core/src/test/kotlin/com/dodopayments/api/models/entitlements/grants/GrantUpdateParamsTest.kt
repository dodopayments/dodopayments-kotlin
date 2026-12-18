// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantUpdateParamsTest {

    @Test
    fun create() {
        GrantUpdateParams.builder()
            .id("ent_jt7jcvI79Xh8eehqgWdcm")
            .grantId("entg_w0ZCJZgNXuNDdMVzvja6p")
            .licenseKey(
                GrantUpdateParams.LicenseKey.builder()
                    .externalLicenseId("external_license_id")
                    .build()
            )
            .subscriptionId("subscription_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            GrantUpdateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .grantId("entg_w0ZCJZgNXuNDdMVzvja6p")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("ent_jt7jcvI79Xh8eehqgWdcm")
        assertThat(params._pathParam(1)).isEqualTo("entg_w0ZCJZgNXuNDdMVzvja6p")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            GrantUpdateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .grantId("entg_w0ZCJZgNXuNDdMVzvja6p")
                .licenseKey(
                    GrantUpdateParams.LicenseKey.builder()
                        .externalLicenseId("external_license_id")
                        .build()
                )
                .subscriptionId("subscription_id")
                .build()

        val body = params._body()

        assertThat(body.licenseKey())
            .isEqualTo(
                GrantUpdateParams.LicenseKey.builder()
                    .externalLicenseId("external_license_id")
                    .build()
            )
        assertThat(body.subscriptionId()).isEqualTo("subscription_id")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            GrantUpdateParams.builder()
                .id("ent_jt7jcvI79Xh8eehqgWdcm")
                .grantId("entg_w0ZCJZgNXuNDdMVzvja6p")
                .build()

        val body = params._body()
    }
}
