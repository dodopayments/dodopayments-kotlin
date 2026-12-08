// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.brands

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClient
import com.dodopayments.api.models.brands.policies.PolicyUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PolicyServiceTest {

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val policyService = client.brands().policies()

        val brandPolicies = policyService.retrieve("brnd_8dFiAW42v28JzhlVSocjq")

        brandPolicies.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val policyService = client.brands().policies()

        val brandPolicies =
            policyService.update(
                PolicyUpdateParams.builder()
                    .id("brnd_8dFiAW42v28JzhlVSocjq")
                    .termsOfService("terms_of_service")
                    .privacyPolicy("privacy_policy")
                    .refundPolicy("refund_policy")
                    .build()
            )

        brandPolicies.validate()
    }
}
