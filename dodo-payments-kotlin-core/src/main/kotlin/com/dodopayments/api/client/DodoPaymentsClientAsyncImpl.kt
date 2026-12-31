// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.client

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.getPackageVersion
import com.dodopayments.api.services.async.AddonServiceAsync
import com.dodopayments.api.services.async.AddonServiceAsyncImpl
import com.dodopayments.api.services.async.AppInstallationServiceAsync
import com.dodopayments.api.services.async.AppInstallationServiceAsyncImpl
import com.dodopayments.api.services.async.AuditLogServiceAsync
import com.dodopayments.api.services.async.AuditLogServiceAsyncImpl
import com.dodopayments.api.services.async.BalanceServiceAsync
import com.dodopayments.api.services.async.BalanceServiceAsyncImpl
import com.dodopayments.api.services.async.BlocklistServiceAsync
import com.dodopayments.api.services.async.BlocklistServiceAsyncImpl
import com.dodopayments.api.services.async.BrandServiceAsync
import com.dodopayments.api.services.async.BrandServiceAsyncImpl
import com.dodopayments.api.services.async.CheckoutSessionServiceAsync
import com.dodopayments.api.services.async.CheckoutSessionServiceAsyncImpl
import com.dodopayments.api.services.async.CreditEntitlementServiceAsync
import com.dodopayments.api.services.async.CreditEntitlementServiceAsyncImpl
import com.dodopayments.api.services.async.CustomerServiceAsync
import com.dodopayments.api.services.async.CustomerServiceAsyncImpl
import com.dodopayments.api.services.async.DiscountServiceAsync
import com.dodopayments.api.services.async.DiscountServiceAsyncImpl
import com.dodopayments.api.services.async.DisputeServiceAsync
import com.dodopayments.api.services.async.DisputeServiceAsyncImpl
import com.dodopayments.api.services.async.EntitlementServiceAsync
import com.dodopayments.api.services.async.EntitlementServiceAsyncImpl
import com.dodopayments.api.services.async.InvoiceServiceAsync
import com.dodopayments.api.services.async.InvoiceServiceAsyncImpl
import com.dodopayments.api.services.async.LicenseKeyInstanceServiceAsync
import com.dodopayments.api.services.async.LicenseKeyInstanceServiceAsyncImpl
import com.dodopayments.api.services.async.LicenseKeyServiceAsync
import com.dodopayments.api.services.async.LicenseKeyServiceAsyncImpl
import com.dodopayments.api.services.async.LicenseServiceAsync
import com.dodopayments.api.services.async.LicenseServiceAsyncImpl
import com.dodopayments.api.services.async.MeServiceAsync
import com.dodopayments.api.services.async.MeServiceAsyncImpl
import com.dodopayments.api.services.async.MeterServiceAsync
import com.dodopayments.api.services.async.MeterServiceAsyncImpl
import com.dodopayments.api.services.async.MiscServiceAsync
import com.dodopayments.api.services.async.MiscServiceAsyncImpl
import com.dodopayments.api.services.async.ModerationServiceAsync
import com.dodopayments.api.services.async.ModerationServiceAsyncImpl
import com.dodopayments.api.services.async.PaymentServiceAsync
import com.dodopayments.api.services.async.PaymentServiceAsyncImpl
import com.dodopayments.api.services.async.PayoutServiceAsync
import com.dodopayments.api.services.async.PayoutServiceAsyncImpl
import com.dodopayments.api.services.async.ProductCollectionServiceAsync
import com.dodopayments.api.services.async.ProductCollectionServiceAsyncImpl
import com.dodopayments.api.services.async.ProductServiceAsync
import com.dodopayments.api.services.async.ProductServiceAsyncImpl
import com.dodopayments.api.services.async.RefundServiceAsync
import com.dodopayments.api.services.async.RefundServiceAsyncImpl
import com.dodopayments.api.services.async.SecurityHistoryServiceAsync
import com.dodopayments.api.services.async.SecurityHistoryServiceAsyncImpl
import com.dodopayments.api.services.async.SubscriptionServiceAsync
import com.dodopayments.api.services.async.SubscriptionServiceAsyncImpl
import com.dodopayments.api.services.async.UpsellFunnelServiceAsync
import com.dodopayments.api.services.async.UpsellFunnelServiceAsyncImpl
import com.dodopayments.api.services.async.UpsellJourneyServiceAsync
import com.dodopayments.api.services.async.UpsellJourneyServiceAsyncImpl
import com.dodopayments.api.services.async.UsageEventServiceAsync
import com.dodopayments.api.services.async.UsageEventServiceAsyncImpl
import com.dodopayments.api.services.async.WebhookEventServiceAsync
import com.dodopayments.api.services.async.WebhookEventServiceAsyncImpl
import com.dodopayments.api.services.async.WebhookServiceAsync
import com.dodopayments.api.services.async.WebhookServiceAsyncImpl
import com.dodopayments.api.workloadidentity.WorkloadIdentityTokenManager

class DodoPaymentsClientAsyncImpl(private val clientOptions: ClientOptions) :
    DodoPaymentsClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Kotlin ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: DodoPaymentsClient by lazy { DodoPaymentsClientImpl(clientOptions) }

    private val withRawResponse: DodoPaymentsClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val checkoutSessions: CheckoutSessionServiceAsync by lazy {
        CheckoutSessionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val payments: PaymentServiceAsync by lazy {
        PaymentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val subscriptions: SubscriptionServiceAsync by lazy {
        SubscriptionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val invoices: InvoiceServiceAsync by lazy {
        InvoiceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val licenses: LicenseServiceAsync by lazy {
        LicenseServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val licenseKeys: LicenseKeyServiceAsync by lazy {
        LicenseKeyServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val licenseKeyInstances: LicenseKeyInstanceServiceAsync by lazy {
        LicenseKeyInstanceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val customers: CustomerServiceAsync by lazy {
        CustomerServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val blocklist: BlocklistServiceAsync by lazy {
        BlocklistServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val refunds: RefundServiceAsync by lazy {
        RefundServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val disputes: DisputeServiceAsync by lazy {
        DisputeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val payouts: PayoutServiceAsync by lazy {
        PayoutServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val products: ProductServiceAsync by lazy {
        ProductServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val misc: MiscServiceAsync by lazy { MiscServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val discounts: DiscountServiceAsync by lazy {
        DiscountServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val upsellFunnels: UpsellFunnelServiceAsync by lazy {
        UpsellFunnelServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val upsellJourneys: UpsellJourneyServiceAsync by lazy {
        UpsellJourneyServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val addons: AddonServiceAsync by lazy {
        AddonServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val brands: BrandServiceAsync by lazy {
        BrandServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhooks: WebhookServiceAsync by lazy {
        WebhookServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhookEvents: WebhookEventServiceAsync by lazy {
        WebhookEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val usageEvents: UsageEventServiceAsync by lazy {
        UsageEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val meters: MeterServiceAsync by lazy {
        MeterServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val balances: BalanceServiceAsync by lazy {
        BalanceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val creditEntitlements: CreditEntitlementServiceAsync by lazy {
        CreditEntitlementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val entitlements: EntitlementServiceAsync by lazy {
        EntitlementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val productCollections: ProductCollectionServiceAsync by lazy {
        ProductCollectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val moderation: ModerationServiceAsync by lazy {
        ModerationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val appInstallation: AppInstallationServiceAsync by lazy {
        AppInstallationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val auditLogs: AuditLogServiceAsync by lazy {
        AuditLogServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val securityHistory: SecurityHistoryServiceAsync by lazy {
        SecurityHistoryServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val me: MeServiceAsync by lazy { MeServiceAsyncImpl(clientOptionsWithUserAgent) }

    override fun sync(): DodoPaymentsClient = sync

    override fun withRawResponse(): DodoPaymentsClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): DodoPaymentsClientAsync =
        DodoPaymentsClientAsyncImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun checkoutSessions(): CheckoutSessionServiceAsync = checkoutSessions

    override fun payments(): PaymentServiceAsync = payments

    override fun subscriptions(): SubscriptionServiceAsync = subscriptions

    override fun invoices(): InvoiceServiceAsync = invoices

    override fun licenses(): LicenseServiceAsync = licenses

    override fun licenseKeys(): LicenseKeyServiceAsync = licenseKeys

    override fun licenseKeyInstances(): LicenseKeyInstanceServiceAsync = licenseKeyInstances

    override fun customers(): CustomerServiceAsync = customers

    override fun blocklist(): BlocklistServiceAsync = blocklist

    override fun refunds(): RefundServiceAsync = refunds

    override fun disputes(): DisputeServiceAsync = disputes

    override fun payouts(): PayoutServiceAsync = payouts

    override fun products(): ProductServiceAsync = products

    override fun misc(): MiscServiceAsync = misc

    override fun discounts(): DiscountServiceAsync = discounts

    override fun upsellFunnels(): UpsellFunnelServiceAsync = upsellFunnels

    override fun upsellJourneys(): UpsellJourneyServiceAsync = upsellJourneys

    override fun addons(): AddonServiceAsync = addons

    override fun brands(): BrandServiceAsync = brands

    override fun webhooks(): WebhookServiceAsync = webhooks

    override fun webhookEvents(): WebhookEventServiceAsync = webhookEvents

    override fun usageEvents(): UsageEventServiceAsync = usageEvents

    override fun meters(): MeterServiceAsync = meters

    override fun balances(): BalanceServiceAsync = balances

    override fun creditEntitlements(): CreditEntitlementServiceAsync = creditEntitlements

    override fun entitlements(): EntitlementServiceAsync = entitlements

    override fun productCollections(): ProductCollectionServiceAsync = productCollections

    override fun moderation(): ModerationServiceAsync = moderation

    override fun appInstallation(): AppInstallationServiceAsync = appInstallation

    override fun auditLogs(): AuditLogServiceAsync = auditLogs

    override fun securityHistory(): SecurityHistoryServiceAsync = securityHistory

    override fun me(): MeServiceAsync = me

    override fun workloadIdentity(): WorkloadIdentityTokenManager? =
        clientOptions.workloadIdentityTokens

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DodoPaymentsClientAsync.WithRawResponse {

        private val checkoutSessions: CheckoutSessionServiceAsync.WithRawResponse by lazy {
            CheckoutSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val payments: PaymentServiceAsync.WithRawResponse by lazy {
            PaymentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val subscriptions: SubscriptionServiceAsync.WithRawResponse by lazy {
            SubscriptionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val invoices: InvoiceServiceAsync.WithRawResponse by lazy {
            InvoiceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val licenses: LicenseServiceAsync.WithRawResponse by lazy {
            LicenseServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val licenseKeys: LicenseKeyServiceAsync.WithRawResponse by lazy {
            LicenseKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val licenseKeyInstances: LicenseKeyInstanceServiceAsync.WithRawResponse by lazy {
            LicenseKeyInstanceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val customers: CustomerServiceAsync.WithRawResponse by lazy {
            CustomerServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val blocklist: BlocklistServiceAsync.WithRawResponse by lazy {
            BlocklistServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val refunds: RefundServiceAsync.WithRawResponse by lazy {
            RefundServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val disputes: DisputeServiceAsync.WithRawResponse by lazy {
            DisputeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val payouts: PayoutServiceAsync.WithRawResponse by lazy {
            PayoutServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val products: ProductServiceAsync.WithRawResponse by lazy {
            ProductServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val misc: MiscServiceAsync.WithRawResponse by lazy {
            MiscServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val discounts: DiscountServiceAsync.WithRawResponse by lazy {
            DiscountServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val upsellFunnels: UpsellFunnelServiceAsync.WithRawResponse by lazy {
            UpsellFunnelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val upsellJourneys: UpsellJourneyServiceAsync.WithRawResponse by lazy {
            UpsellJourneyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val addons: AddonServiceAsync.WithRawResponse by lazy {
            AddonServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val brands: BrandServiceAsync.WithRawResponse by lazy {
            BrandServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhookEvents: WebhookEventServiceAsync.WithRawResponse by lazy {
            WebhookEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val usageEvents: UsageEventServiceAsync.WithRawResponse by lazy {
            UsageEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val meters: MeterServiceAsync.WithRawResponse by lazy {
            MeterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val balances: BalanceServiceAsync.WithRawResponse by lazy {
            BalanceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val creditEntitlements: CreditEntitlementServiceAsync.WithRawResponse by lazy {
            CreditEntitlementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val entitlements: EntitlementServiceAsync.WithRawResponse by lazy {
            EntitlementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val productCollections: ProductCollectionServiceAsync.WithRawResponse by lazy {
            ProductCollectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val moderation: ModerationServiceAsync.WithRawResponse by lazy {
            ModerationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val appInstallation: AppInstallationServiceAsync.WithRawResponse by lazy {
            AppInstallationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val auditLogs: AuditLogServiceAsync.WithRawResponse by lazy {
            AuditLogServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val securityHistory: SecurityHistoryServiceAsync.WithRawResponse by lazy {
            SecurityHistoryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val me: MeServiceAsync.WithRawResponse by lazy {
            MeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): DodoPaymentsClientAsync.WithRawResponse =
            DodoPaymentsClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        override fun checkoutSessions(): CheckoutSessionServiceAsync.WithRawResponse =
            checkoutSessions

        override fun payments(): PaymentServiceAsync.WithRawResponse = payments

        override fun subscriptions(): SubscriptionServiceAsync.WithRawResponse = subscriptions

        override fun invoices(): InvoiceServiceAsync.WithRawResponse = invoices

        override fun licenses(): LicenseServiceAsync.WithRawResponse = licenses

        override fun licenseKeys(): LicenseKeyServiceAsync.WithRawResponse = licenseKeys

        override fun licenseKeyInstances(): LicenseKeyInstanceServiceAsync.WithRawResponse =
            licenseKeyInstances

        override fun customers(): CustomerServiceAsync.WithRawResponse = customers

        override fun blocklist(): BlocklistServiceAsync.WithRawResponse = blocklist

        override fun refunds(): RefundServiceAsync.WithRawResponse = refunds

        override fun disputes(): DisputeServiceAsync.WithRawResponse = disputes

        override fun payouts(): PayoutServiceAsync.WithRawResponse = payouts

        override fun products(): ProductServiceAsync.WithRawResponse = products

        override fun misc(): MiscServiceAsync.WithRawResponse = misc

        override fun discounts(): DiscountServiceAsync.WithRawResponse = discounts

        override fun upsellFunnels(): UpsellFunnelServiceAsync.WithRawResponse = upsellFunnels

        override fun upsellJourneys(): UpsellJourneyServiceAsync.WithRawResponse = upsellJourneys

        override fun addons(): AddonServiceAsync.WithRawResponse = addons

        override fun brands(): BrandServiceAsync.WithRawResponse = brands

        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        override fun webhookEvents(): WebhookEventServiceAsync.WithRawResponse = webhookEvents

        override fun usageEvents(): UsageEventServiceAsync.WithRawResponse = usageEvents

        override fun meters(): MeterServiceAsync.WithRawResponse = meters

        override fun balances(): BalanceServiceAsync.WithRawResponse = balances

        override fun creditEntitlements(): CreditEntitlementServiceAsync.WithRawResponse =
            creditEntitlements

        override fun entitlements(): EntitlementServiceAsync.WithRawResponse = entitlements

        override fun productCollections(): ProductCollectionServiceAsync.WithRawResponse =
            productCollections

        override fun moderation(): ModerationServiceAsync.WithRawResponse = moderation

        override fun appInstallation(): AppInstallationServiceAsync.WithRawResponse =
            appInstallation

        override fun auditLogs(): AuditLogServiceAsync.WithRawResponse = auditLogs

        override fun securityHistory(): SecurityHistoryServiceAsync.WithRawResponse =
            securityHistory

        override fun me(): MeServiceAsync.WithRawResponse = me
    }
}
