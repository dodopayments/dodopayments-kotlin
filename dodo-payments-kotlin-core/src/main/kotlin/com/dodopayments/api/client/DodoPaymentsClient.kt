// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.client

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.services.blocking.AddonService
import com.dodopayments.api.services.blocking.AppInstallationService
import com.dodopayments.api.services.blocking.AuditLogService
import com.dodopayments.api.services.blocking.BalanceService
import com.dodopayments.api.services.blocking.BlocklistService
import com.dodopayments.api.services.blocking.BrandService
import com.dodopayments.api.services.blocking.CheckoutSessionService
import com.dodopayments.api.services.blocking.CreditEntitlementService
import com.dodopayments.api.services.blocking.CustomerService
import com.dodopayments.api.services.blocking.DiscountService
import com.dodopayments.api.services.blocking.DisputeService
import com.dodopayments.api.services.blocking.EntitlementService
import com.dodopayments.api.services.blocking.InvoiceService
import com.dodopayments.api.services.blocking.LicenseKeyInstanceService
import com.dodopayments.api.services.blocking.LicenseKeyService
import com.dodopayments.api.services.blocking.LicenseService
import com.dodopayments.api.services.blocking.MeService
import com.dodopayments.api.services.blocking.MeterService
import com.dodopayments.api.services.blocking.MiscService
import com.dodopayments.api.services.blocking.ModerationService
import com.dodopayments.api.services.blocking.PaymentService
import com.dodopayments.api.services.blocking.PayoutService
import com.dodopayments.api.services.blocking.ProductCollectionService
import com.dodopayments.api.services.blocking.ProductService
import com.dodopayments.api.services.blocking.RefundService
import com.dodopayments.api.services.blocking.SecurityHistoryService
import com.dodopayments.api.services.blocking.SubscriptionService
import com.dodopayments.api.services.blocking.UpsellFunnelService
import com.dodopayments.api.services.blocking.UpsellJourneyService
import com.dodopayments.api.services.blocking.UsageEventService
import com.dodopayments.api.services.blocking.WebhookEventService
import com.dodopayments.api.services.blocking.WebhookService
import com.dodopayments.api.workloadidentity.WorkloadIdentityTokenManager

/**
 * A client for interacting with the Dodo Payments REST API synchronously. You can also switch to
 * asynchronous execution via the [async] method.
 *
 * This client performs best when you create a single instance and reuse it for all interactions
 * with the REST API. This is because each client holds its own connection pool and thread pools.
 * Reusing connections and threads reduces latency and saves memory. The client also handles rate
 * limiting per client. This means that creating and using multiple instances at the same time will
 * not respect rate limits.
 *
 * The threads and connections that are held will be released automatically if they remain idle. But
 * if you are writing an application that needs to aggressively release unused resources, then you
 * may call [close].
 */
interface DodoPaymentsClient {

    /**
     * Returns a version of this client that uses asynchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun async(): DodoPaymentsClientAsync

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DodoPaymentsClient

    /**
     * The workload identity token cache, or null when the client does not use workload identity.
     *
     * Call `revoke` on it to revoke the cached access token.
     */
    fun workloadIdentity(): WorkloadIdentityTokenManager?

    fun checkoutSessions(): CheckoutSessionService

    fun payments(): PaymentService

    fun subscriptions(): SubscriptionService

    fun invoices(): InvoiceService

    fun licenses(): LicenseService

    fun licenseKeys(): LicenseKeyService

    fun licenseKeyInstances(): LicenseKeyInstanceService

    fun customers(): CustomerService

    fun blocklist(): BlocklistService

    fun refunds(): RefundService

    fun disputes(): DisputeService

    fun payouts(): PayoutService

    fun products(): ProductService

    fun misc(): MiscService

    fun discounts(): DiscountService

    fun upsellFunnels(): UpsellFunnelService

    fun upsellJourneys(): UpsellJourneyService

    fun addons(): AddonService

    fun brands(): BrandService

    fun webhooks(): WebhookService

    fun webhookEvents(): WebhookEventService

    fun usageEvents(): UsageEventService

    fun meters(): MeterService

    fun balances(): BalanceService

    fun creditEntitlements(): CreditEntitlementService

    fun entitlements(): EntitlementService

    fun productCollections(): ProductCollectionService

    fun moderation(): ModerationService

    fun appInstallation(): AppInstallationService

    fun auditLogs(): AuditLogService

    fun securityHistory(): SecurityHistoryService

    fun me(): MeService

    /**
     * Closes this client, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client is long-lived and
     * usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default HTTP client
     * automatically releases threads and connections if they remain idle, but if you are writing an
     * application that needs to aggressively release unused resources, then you may call this
     * method.
     */
    fun close()

    /**
     * A view of [DodoPaymentsClient] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): DodoPaymentsClient.WithRawResponse

        fun checkoutSessions(): CheckoutSessionService.WithRawResponse

        fun payments(): PaymentService.WithRawResponse

        fun subscriptions(): SubscriptionService.WithRawResponse

        fun invoices(): InvoiceService.WithRawResponse

        fun licenses(): LicenseService.WithRawResponse

        fun licenseKeys(): LicenseKeyService.WithRawResponse

        fun licenseKeyInstances(): LicenseKeyInstanceService.WithRawResponse

        fun customers(): CustomerService.WithRawResponse

        fun blocklist(): BlocklistService.WithRawResponse

        fun refunds(): RefundService.WithRawResponse

        fun disputes(): DisputeService.WithRawResponse

        fun payouts(): PayoutService.WithRawResponse

        fun products(): ProductService.WithRawResponse

        fun misc(): MiscService.WithRawResponse

        fun discounts(): DiscountService.WithRawResponse

        fun upsellFunnels(): UpsellFunnelService.WithRawResponse

        fun upsellJourneys(): UpsellJourneyService.WithRawResponse

        fun addons(): AddonService.WithRawResponse

        fun brands(): BrandService.WithRawResponse

        fun webhooks(): WebhookService.WithRawResponse

        fun webhookEvents(): WebhookEventService.WithRawResponse

        fun usageEvents(): UsageEventService.WithRawResponse

        fun meters(): MeterService.WithRawResponse

        fun balances(): BalanceService.WithRawResponse

        fun creditEntitlements(): CreditEntitlementService.WithRawResponse

        fun entitlements(): EntitlementService.WithRawResponse

        fun productCollections(): ProductCollectionService.WithRawResponse

        fun moderation(): ModerationService.WithRawResponse

        fun appInstallation(): AppInstallationService.WithRawResponse

        fun auditLogs(): AuditLogService.WithRawResponse

        fun securityHistory(): SecurityHistoryService.WithRawResponse

        fun me(): MeService.WithRawResponse
    }
}
