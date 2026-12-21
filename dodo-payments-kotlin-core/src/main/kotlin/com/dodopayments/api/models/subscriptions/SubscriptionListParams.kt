// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects

class SubscriptionListParams
private constructor(
    private val billingCountry: List<BillingCountry>?,
    private val brandId: String?,
    private val cancelAtNextBillingDate: Boolean?,
    private val createdAtGte: OffsetDateTime?,
    private val createdAtLte: OffsetDateTime?,
    private val currency: Currency?,
    private val customerId: String?,
    private val locale: String?,
    private val nextBillingDateGte: OffsetDateTime?,
    private val nextBillingDateLte: OffsetDateTime?,
    private val pageNumber: Int?,
    private val pageSize: Int?,
    private val paymentFrequencyInterval: List<PaymentFrequencyInterval>?,
    private val productId: String?,
    private val q: String?,
    private val recurringPreTaxAmountGte: Long?,
    private val recurringPreTaxAmountLte: Long?,
    private val sortBy: SortBy?,
    private val sortOrder: SortOrder?,
    private val status: Status?,
    private val statuses: List<Status>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Filter by the billing country. Each subscription in the list has one of these countries. */
    fun billingCountry(): List<BillingCountry>? = billingCountry

    /** filter by Brand id */
    fun brandId(): String? = brandId

    /** Filter by cancel_at_next_billing_date (subscriptions scheduled for cancellation) */
    fun cancelAtNextBillingDate(): Boolean? = cancelAtNextBillingDate

    /** Get events after this created time */
    fun createdAtGte(): OffsetDateTime? = createdAtGte

    /** Get events created before this time */
    fun createdAtLte(): OffsetDateTime? = createdAtLte

    /** Filter by currency */
    fun currency(): Currency? = currency

    /** Filter by customer id */
    fun customerId(): String? = customerId

    /**
     * Shows the translated name, description and unit of the catalog entities in this locale. The
     * value must be a code from `GET /locales`, for example `fr`. A field with no translation, an
     * unknown code, or no code shows the base text.
     *
     * Do not send a text from a localized response back in a create or update request. The base
     * text then changes to the translated text.
     */
    fun locale(): String? = locale

    /** Get the subscriptions with a next billing date at or after this time */
    fun nextBillingDateGte(): OffsetDateTime? = nextBillingDateGte

    /** Get the subscriptions with a next billing date at or before this time */
    fun nextBillingDateLte(): OffsetDateTime? = nextBillingDateLte

    /** Page number default is 0 */
    fun pageNumber(): Int? = pageNumber

    /** Page size default is 10 max is 100 */
    fun pageSize(): Int? = pageSize

    /**
     * Filter by the payment interval, for example `Month` or `Year`. Each subscription in the list
     * has one of these intervals.
     */
    fun paymentFrequencyInterval(): List<PaymentFrequencyInterval>? = paymentFrequencyInterval

    /** Filter by product id */
    fun productId(): String? = productId

    /**
     * Find the subscriptions that contain this text in the subscription id, the metadata, or the
     * id, name or email of the customer. The text has 3 to 100 characters.
     */
    fun q(): String? = q

    /**
     * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or more than this
     * value, in the smallest unit of the subscription currency.
     */
    fun recurringPreTaxAmountGte(): Long? = recurringPreTaxAmountGte

    /**
     * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or less than this
     * value, in the smallest unit of the subscription currency.
     */
    fun recurringPreTaxAmountLte(): Long? = recurringPreTaxAmountLte

    /**
     * The field that sets the order of the list. The default is `created_at`. `amount` compares
     * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
     * value are in `created_at` order, then in `subscription_id` order. These orders also follow
     * `sort_order`.
     */
    fun sortBy(): SortBy? = sortBy

    /** The direction of the sort. The default is `desc`. */
    fun sortOrder(): SortOrder? = sortOrder

    /** Filter by status */
    fun status(): Status? = status

    /**
     * Filter by more than one status. Each subscription in the list has one of these statuses. With
     * `status`, each subscription must also have that status.
     */
    fun statuses(): List<Status>? = statuses

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): SubscriptionListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SubscriptionListParams]. */
        fun builder() = Builder()
    }

    /** A builder for [SubscriptionListParams]. */
    class Builder internal constructor() {

        private var billingCountry: MutableList<BillingCountry>? = null
        private var brandId: String? = null
        private var cancelAtNextBillingDate: Boolean? = null
        private var createdAtGte: OffsetDateTime? = null
        private var createdAtLte: OffsetDateTime? = null
        private var currency: Currency? = null
        private var customerId: String? = null
        private var locale: String? = null
        private var nextBillingDateGte: OffsetDateTime? = null
        private var nextBillingDateLte: OffsetDateTime? = null
        private var pageNumber: Int? = null
        private var pageSize: Int? = null
        private var paymentFrequencyInterval: MutableList<PaymentFrequencyInterval>? = null
        private var productId: String? = null
        private var q: String? = null
        private var recurringPreTaxAmountGte: Long? = null
        private var recurringPreTaxAmountLte: Long? = null
        private var sortBy: SortBy? = null
        private var sortOrder: SortOrder? = null
        private var status: Status? = null
        private var statuses: MutableList<Status>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(subscriptionListParams: SubscriptionListParams) = apply {
            billingCountry = subscriptionListParams.billingCountry?.toMutableList()
            brandId = subscriptionListParams.brandId
            cancelAtNextBillingDate = subscriptionListParams.cancelAtNextBillingDate
            createdAtGte = subscriptionListParams.createdAtGte
            createdAtLte = subscriptionListParams.createdAtLte
            currency = subscriptionListParams.currency
            customerId = subscriptionListParams.customerId
            locale = subscriptionListParams.locale
            nextBillingDateGte = subscriptionListParams.nextBillingDateGte
            nextBillingDateLte = subscriptionListParams.nextBillingDateLte
            pageNumber = subscriptionListParams.pageNumber
            pageSize = subscriptionListParams.pageSize
            paymentFrequencyInterval =
                subscriptionListParams.paymentFrequencyInterval?.toMutableList()
            productId = subscriptionListParams.productId
            q = subscriptionListParams.q
            recurringPreTaxAmountGte = subscriptionListParams.recurringPreTaxAmountGte
            recurringPreTaxAmountLte = subscriptionListParams.recurringPreTaxAmountLte
            sortBy = subscriptionListParams.sortBy
            sortOrder = subscriptionListParams.sortOrder
            status = subscriptionListParams.status
            statuses = subscriptionListParams.statuses?.toMutableList()
            additionalHeaders = subscriptionListParams.additionalHeaders.toBuilder()
            additionalQueryParams = subscriptionListParams.additionalQueryParams.toBuilder()
        }

        /**
         * Filter by the billing country. Each subscription in the list has one of these countries.
         */
        fun billingCountry(billingCountry: List<BillingCountry>?) = apply {
            this.billingCountry = billingCountry?.toMutableList()
        }

        /**
         * Adds a single [BillingCountry] to [Builder.billingCountry].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBillingCountry(billingCountry: BillingCountry) = apply {
            this.billingCountry =
                (this.billingCountry ?: mutableListOf()).apply { add(billingCountry) }
        }

        /** filter by Brand id */
        fun brandId(brandId: String?) = apply { this.brandId = brandId }

        /** Filter by cancel_at_next_billing_date (subscriptions scheduled for cancellation) */
        fun cancelAtNextBillingDate(cancelAtNextBillingDate: Boolean?) = apply {
            this.cancelAtNextBillingDate = cancelAtNextBillingDate
        }

        /**
         * Alias for [Builder.cancelAtNextBillingDate].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun cancelAtNextBillingDate(cancelAtNextBillingDate: Boolean) =
            cancelAtNextBillingDate(cancelAtNextBillingDate as Boolean?)

        /** Get events after this created time */
        fun createdAtGte(createdAtGte: OffsetDateTime?) = apply { this.createdAtGte = createdAtGte }

        /** Get events created before this time */
        fun createdAtLte(createdAtLte: OffsetDateTime?) = apply { this.createdAtLte = createdAtLte }

        /** Filter by currency */
        fun currency(currency: Currency?) = apply { this.currency = currency }

        /** Filter by customer id */
        fun customerId(customerId: String?) = apply { this.customerId = customerId }

        /**
         * Shows the translated name, description and unit of the catalog entities in this locale.
         * The value must be a code from `GET /locales`, for example `fr`. A field with no
         * translation, an unknown code, or no code shows the base text.
         *
         * Do not send a text from a localized response back in a create or update request. The base
         * text then changes to the translated text.
         */
        fun locale(locale: String?) = apply { this.locale = locale }

        /** Get the subscriptions with a next billing date at or after this time */
        fun nextBillingDateGte(nextBillingDateGte: OffsetDateTime?) = apply {
            this.nextBillingDateGte = nextBillingDateGte
        }

        /** Get the subscriptions with a next billing date at or before this time */
        fun nextBillingDateLte(nextBillingDateLte: OffsetDateTime?) = apply {
            this.nextBillingDateLte = nextBillingDateLte
        }

        /** Page number default is 0 */
        fun pageNumber(pageNumber: Int?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Int) = pageNumber(pageNumber as Int?)

        /** Page size default is 10 max is 100 */
        fun pageSize(pageSize: Int?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Int) = pageSize(pageSize as Int?)

        /**
         * Filter by the payment interval, for example `Month` or `Year`. Each subscription in the
         * list has one of these intervals.
         */
        fun paymentFrequencyInterval(paymentFrequencyInterval: List<PaymentFrequencyInterval>?) =
            apply {
                this.paymentFrequencyInterval = paymentFrequencyInterval?.toMutableList()
            }

        /**
         * Adds a single [PaymentFrequencyInterval] to [Builder.paymentFrequencyInterval].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPaymentFrequencyInterval(paymentFrequencyInterval: PaymentFrequencyInterval) =
            apply {
                this.paymentFrequencyInterval =
                    (this.paymentFrequencyInterval ?: mutableListOf()).apply {
                        add(paymentFrequencyInterval)
                    }
            }

        /** Filter by product id */
        fun productId(productId: String?) = apply { this.productId = productId }

        /**
         * Find the subscriptions that contain this text in the subscription id, the metadata, or
         * the id, name or email of the customer. The text has 3 to 100 characters.
         */
        fun q(q: String?) = apply { this.q = q }

        /**
         * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or more than
         * this value, in the smallest unit of the subscription currency.
         */
        fun recurringPreTaxAmountGte(recurringPreTaxAmountGte: Long?) = apply {
            this.recurringPreTaxAmountGte = recurringPreTaxAmountGte
        }

        /**
         * Alias for [Builder.recurringPreTaxAmountGte].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun recurringPreTaxAmountGte(recurringPreTaxAmountGte: Long) =
            recurringPreTaxAmountGte(recurringPreTaxAmountGte as Long?)

        /**
         * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or less than
         * this value, in the smallest unit of the subscription currency.
         */
        fun recurringPreTaxAmountLte(recurringPreTaxAmountLte: Long?) = apply {
            this.recurringPreTaxAmountLte = recurringPreTaxAmountLte
        }

        /**
         * Alias for [Builder.recurringPreTaxAmountLte].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun recurringPreTaxAmountLte(recurringPreTaxAmountLte: Long) =
            recurringPreTaxAmountLte(recurringPreTaxAmountLte as Long?)

        /**
         * The field that sets the order of the list. The default is `created_at`. `amount` compares
         * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
         * value are in `created_at` order, then in `subscription_id` order. These orders also
         * follow `sort_order`.
         */
        fun sortBy(sortBy: SortBy?) = apply { this.sortBy = sortBy }

        /** The direction of the sort. The default is `desc`. */
        fun sortOrder(sortOrder: SortOrder?) = apply { this.sortOrder = sortOrder }

        /** Filter by status */
        fun status(status: Status?) = apply { this.status = status }

        /**
         * Filter by more than one status. Each subscription in the list has one of these statuses.
         * With `status`, each subscription must also have that status.
         */
        fun statuses(statuses: List<Status>?) = apply { this.statuses = statuses?.toMutableList() }

        /**
         * Adds a single [Status] to [statuses].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStatus(status: Status) = apply {
            statuses = (statuses ?: mutableListOf()).apply { add(status) }
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SubscriptionListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SubscriptionListParams =
            SubscriptionListParams(
                billingCountry?.toImmutable(),
                brandId,
                cancelAtNextBillingDate,
                createdAtGte,
                createdAtLte,
                currency,
                customerId,
                locale,
                nextBillingDateGte,
                nextBillingDateLte,
                pageNumber,
                pageSize,
                paymentFrequencyInterval?.toImmutable(),
                productId,
                q,
                recurringPreTaxAmountGte,
                recurringPreTaxAmountLte,
                sortBy,
                sortOrder,
                status,
                statuses?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                billingCountry?.forEach { put("billing_country", it.toString()) }
                brandId?.let { put("brand_id", it) }
                cancelAtNextBillingDate?.let { put("cancel_at_next_billing_date", it.toString()) }
                createdAtGte?.let {
                    put("created_at_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdAtLte?.let {
                    put("created_at_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                currency?.let { put("currency", it.toString()) }
                customerId?.let { put("customer_id", it) }
                locale?.let { put("locale", it) }
                nextBillingDateGte?.let {
                    put("next_billing_date_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                nextBillingDateLte?.let {
                    put("next_billing_date_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                pageNumber?.let { put("page_number", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                paymentFrequencyInterval?.forEach {
                    put("payment_frequency_interval", it.toString())
                }
                productId?.let { put("product_id", it) }
                q?.let { put("q", it) }
                recurringPreTaxAmountGte?.let { put("recurring_pre_tax_amount_gte", it.toString()) }
                recurringPreTaxAmountLte?.let { put("recurring_pre_tax_amount_lte", it.toString()) }
                sortBy?.let { put("sort_by", it.toString()) }
                sortOrder?.let { put("sort_order", it.toString()) }
                status?.let { put("status", it.toString()) }
                statuses?.forEach { put("statuses", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** ISO country code alpha2 variant */
    class BillingCountry @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val AF = of("AF")

            val AX = of("AX")

            val AL = of("AL")

            val DZ = of("DZ")

            val AS = of("AS")

            val AD = of("AD")

            val AO = of("AO")

            val AI = of("AI")

            val AQ = of("AQ")

            val AG = of("AG")

            val AR = of("AR")

            val AM = of("AM")

            val AW = of("AW")

            val AU = of("AU")

            val AT = of("AT")

            val AZ = of("AZ")

            val BS = of("BS")

            val BH = of("BH")

            val BD = of("BD")

            val BB = of("BB")

            val BY = of("BY")

            val BE = of("BE")

            val BZ = of("BZ")

            val BJ = of("BJ")

            val BM = of("BM")

            val BT = of("BT")

            val BO = of("BO")

            val BQ = of("BQ")

            val BA = of("BA")

            val BW = of("BW")

            val BV = of("BV")

            val BR = of("BR")

            val IO = of("IO")

            val BN = of("BN")

            val BG = of("BG")

            val BF = of("BF")

            val BI = of("BI")

            val KH = of("KH")

            val CM = of("CM")

            val CA = of("CA")

            val CV = of("CV")

            val KY = of("KY")

            val CF = of("CF")

            val TD = of("TD")

            val CL = of("CL")

            val CN = of("CN")

            val CX = of("CX")

            val CC = of("CC")

            val CO = of("CO")

            val KM = of("KM")

            val CG = of("CG")

            val CD = of("CD")

            val CK = of("CK")

            val CR = of("CR")

            val CI = of("CI")

            val HR = of("HR")

            val CU = of("CU")

            val CW = of("CW")

            val CY = of("CY")

            val CZ = of("CZ")

            val DK = of("DK")

            val DJ = of("DJ")

            val DM = of("DM")

            val DO = of("DO")

            val EC = of("EC")

            val EG = of("EG")

            val SV = of("SV")

            val GQ = of("GQ")

            val ER = of("ER")

            val EE = of("EE")

            val ET = of("ET")

            val FK = of("FK")

            val FO = of("FO")

            val FJ = of("FJ")

            val FI = of("FI")

            val FR = of("FR")

            val GF = of("GF")

            val PF = of("PF")

            val TF = of("TF")

            val GA = of("GA")

            val GM = of("GM")

            val GE = of("GE")

            val DE = of("DE")

            val GH = of("GH")

            val GI = of("GI")

            val GR = of("GR")

            val GL = of("GL")

            val GD = of("GD")

            val GP = of("GP")

            val GU = of("GU")

            val GT = of("GT")

            val GG = of("GG")

            val GN = of("GN")

            val GW = of("GW")

            val GY = of("GY")

            val HT = of("HT")

            val HM = of("HM")

            val VA = of("VA")

            val HN = of("HN")

            val HK = of("HK")

            val HU = of("HU")

            val IS = of("IS")

            val IN = of("IN")

            val ID = of("ID")

            val IR = of("IR")

            val IQ = of("IQ")

            val IE = of("IE")

            val IM = of("IM")

            val IL = of("IL")

            val IT = of("IT")

            val JM = of("JM")

            val JP = of("JP")

            val JE = of("JE")

            val JO = of("JO")

            val KZ = of("KZ")

            val KE = of("KE")

            val KI = of("KI")

            val KP = of("KP")

            val KR = of("KR")

            val KW = of("KW")

            val KG = of("KG")

            val LA = of("LA")

            val LV = of("LV")

            val LB = of("LB")

            val LS = of("LS")

            val LR = of("LR")

            val LY = of("LY")

            val LI = of("LI")

            val LT = of("LT")

            val LU = of("LU")

            val MO = of("MO")

            val MK = of("MK")

            val MG = of("MG")

            val MW = of("MW")

            val MY = of("MY")

            val MV = of("MV")

            val ML = of("ML")

            val MT = of("MT")

            val MH = of("MH")

            val MQ = of("MQ")

            val MR = of("MR")

            val MU = of("MU")

            val YT = of("YT")

            val MX = of("MX")

            val FM = of("FM")

            val MD = of("MD")

            val MC = of("MC")

            val MN = of("MN")

            val ME = of("ME")

            val MS = of("MS")

            val MA = of("MA")

            val MZ = of("MZ")

            val MM = of("MM")

            val NA = of("NA")

            val NR = of("NR")

            val NP = of("NP")

            val NL = of("NL")

            val NC = of("NC")

            val NZ = of("NZ")

            val NI = of("NI")

            val NE = of("NE")

            val NG = of("NG")

            val NU = of("NU")

            val NF = of("NF")

            val MP = of("MP")

            val NO = of("NO")

            val OM = of("OM")

            val PK = of("PK")

            val PW = of("PW")

            val PS = of("PS")

            val PA = of("PA")

            val PG = of("PG")

            val PY = of("PY")

            val PE = of("PE")

            val PH = of("PH")

            val PN = of("PN")

            val PL = of("PL")

            val PT = of("PT")

            val PR = of("PR")

            val QA = of("QA")

            val RE = of("RE")

            val RO = of("RO")

            val RU = of("RU")

            val RW = of("RW")

            val BL = of("BL")

            val SH = of("SH")

            val KN = of("KN")

            val LC = of("LC")

            val MF = of("MF")

            val PM = of("PM")

            val VC = of("VC")

            val WS = of("WS")

            val SM = of("SM")

            val ST = of("ST")

            val SA = of("SA")

            val SN = of("SN")

            val RS = of("RS")

            val SC = of("SC")

            val SL = of("SL")

            val SG = of("SG")

            val SX = of("SX")

            val SK = of("SK")

            val SI = of("SI")

            val SB = of("SB")

            val SO = of("SO")

            val ZA = of("ZA")

            val GS = of("GS")

            val SS = of("SS")

            val ES = of("ES")

            val LK = of("LK")

            val SD = of("SD")

            val SR = of("SR")

            val SJ = of("SJ")

            val SZ = of("SZ")

            val SE = of("SE")

            val CH = of("CH")

            val SY = of("SY")

            val TW = of("TW")

            val TJ = of("TJ")

            val TZ = of("TZ")

            val TH = of("TH")

            val TL = of("TL")

            val TG = of("TG")

            val TK = of("TK")

            val TO = of("TO")

            val TT = of("TT")

            val TN = of("TN")

            val TR = of("TR")

            val TM = of("TM")

            val TC = of("TC")

            val TV = of("TV")

            val UG = of("UG")

            val UA = of("UA")

            val AE = of("AE")

            val GB = of("GB")

            val UM = of("UM")

            val US = of("US")

            val UY = of("UY")

            val UZ = of("UZ")

            val VU = of("VU")

            val VE = of("VE")

            val VN = of("VN")

            val VG = of("VG")

            val VI = of("VI")

            val WF = of("WF")

            val EH = of("EH")

            val YE = of("YE")

            val ZM = of("ZM")

            val ZW = of("ZW")

            fun of(value: String) = BillingCountry(JsonField.of(value))
        }

        /** An enum containing [BillingCountry]'s known values. */
        enum class Known {
            AF,
            AX,
            AL,
            DZ,
            AS,
            AD,
            AO,
            AI,
            AQ,
            AG,
            AR,
            AM,
            AW,
            AU,
            AT,
            AZ,
            BS,
            BH,
            BD,
            BB,
            BY,
            BE,
            BZ,
            BJ,
            BM,
            BT,
            BO,
            BQ,
            BA,
            BW,
            BV,
            BR,
            IO,
            BN,
            BG,
            BF,
            BI,
            KH,
            CM,
            CA,
            CV,
            KY,
            CF,
            TD,
            CL,
            CN,
            CX,
            CC,
            CO,
            KM,
            CG,
            CD,
            CK,
            CR,
            CI,
            HR,
            CU,
            CW,
            CY,
            CZ,
            DK,
            DJ,
            DM,
            DO,
            EC,
            EG,
            SV,
            GQ,
            ER,
            EE,
            ET,
            FK,
            FO,
            FJ,
            FI,
            FR,
            GF,
            PF,
            TF,
            GA,
            GM,
            GE,
            DE,
            GH,
            GI,
            GR,
            GL,
            GD,
            GP,
            GU,
            GT,
            GG,
            GN,
            GW,
            GY,
            HT,
            HM,
            VA,
            HN,
            HK,
            HU,
            IS,
            IN,
            ID,
            IR,
            IQ,
            IE,
            IM,
            IL,
            IT,
            JM,
            JP,
            JE,
            JO,
            KZ,
            KE,
            KI,
            KP,
            KR,
            KW,
            KG,
            LA,
            LV,
            LB,
            LS,
            LR,
            LY,
            LI,
            LT,
            LU,
            MO,
            MK,
            MG,
            MW,
            MY,
            MV,
            ML,
            MT,
            MH,
            MQ,
            MR,
            MU,
            YT,
            MX,
            FM,
            MD,
            MC,
            MN,
            ME,
            MS,
            MA,
            MZ,
            MM,
            NA,
            NR,
            NP,
            NL,
            NC,
            NZ,
            NI,
            NE,
            NG,
            NU,
            NF,
            MP,
            NO,
            OM,
            PK,
            PW,
            PS,
            PA,
            PG,
            PY,
            PE,
            PH,
            PN,
            PL,
            PT,
            PR,
            QA,
            RE,
            RO,
            RU,
            RW,
            BL,
            SH,
            KN,
            LC,
            MF,
            PM,
            VC,
            WS,
            SM,
            ST,
            SA,
            SN,
            RS,
            SC,
            SL,
            SG,
            SX,
            SK,
            SI,
            SB,
            SO,
            ZA,
            GS,
            SS,
            ES,
            LK,
            SD,
            SR,
            SJ,
            SZ,
            SE,
            CH,
            SY,
            TW,
            TJ,
            TZ,
            TH,
            TL,
            TG,
            TK,
            TO,
            TT,
            TN,
            TR,
            TM,
            TC,
            TV,
            UG,
            UA,
            AE,
            GB,
            UM,
            US,
            UY,
            UZ,
            VU,
            VE,
            VN,
            VG,
            VI,
            WF,
            EH,
            YE,
            ZM,
            ZW,
        }

        /**
         * An enum containing [BillingCountry]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [BillingCountry] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AF,
            AX,
            AL,
            DZ,
            AS,
            AD,
            AO,
            AI,
            AQ,
            AG,
            AR,
            AM,
            AW,
            AU,
            AT,
            AZ,
            BS,
            BH,
            BD,
            BB,
            BY,
            BE,
            BZ,
            BJ,
            BM,
            BT,
            BO,
            BQ,
            BA,
            BW,
            BV,
            BR,
            IO,
            BN,
            BG,
            BF,
            BI,
            KH,
            CM,
            CA,
            CV,
            KY,
            CF,
            TD,
            CL,
            CN,
            CX,
            CC,
            CO,
            KM,
            CG,
            CD,
            CK,
            CR,
            CI,
            HR,
            CU,
            CW,
            CY,
            CZ,
            DK,
            DJ,
            DM,
            DO,
            EC,
            EG,
            SV,
            GQ,
            ER,
            EE,
            ET,
            FK,
            FO,
            FJ,
            FI,
            FR,
            GF,
            PF,
            TF,
            GA,
            GM,
            GE,
            DE,
            GH,
            GI,
            GR,
            GL,
            GD,
            GP,
            GU,
            GT,
            GG,
            GN,
            GW,
            GY,
            HT,
            HM,
            VA,
            HN,
            HK,
            HU,
            IS,
            IN,
            ID,
            IR,
            IQ,
            IE,
            IM,
            IL,
            IT,
            JM,
            JP,
            JE,
            JO,
            KZ,
            KE,
            KI,
            KP,
            KR,
            KW,
            KG,
            LA,
            LV,
            LB,
            LS,
            LR,
            LY,
            LI,
            LT,
            LU,
            MO,
            MK,
            MG,
            MW,
            MY,
            MV,
            ML,
            MT,
            MH,
            MQ,
            MR,
            MU,
            YT,
            MX,
            FM,
            MD,
            MC,
            MN,
            ME,
            MS,
            MA,
            MZ,
            MM,
            NA,
            NR,
            NP,
            NL,
            NC,
            NZ,
            NI,
            NE,
            NG,
            NU,
            NF,
            MP,
            NO,
            OM,
            PK,
            PW,
            PS,
            PA,
            PG,
            PY,
            PE,
            PH,
            PN,
            PL,
            PT,
            PR,
            QA,
            RE,
            RO,
            RU,
            RW,
            BL,
            SH,
            KN,
            LC,
            MF,
            PM,
            VC,
            WS,
            SM,
            ST,
            SA,
            SN,
            RS,
            SC,
            SL,
            SG,
            SX,
            SK,
            SI,
            SB,
            SO,
            ZA,
            GS,
            SS,
            ES,
            LK,
            SD,
            SR,
            SJ,
            SZ,
            SE,
            CH,
            SY,
            TW,
            TJ,
            TZ,
            TH,
            TL,
            TG,
            TK,
            TO,
            TT,
            TN,
            TR,
            TM,
            TC,
            TV,
            UG,
            UA,
            AE,
            GB,
            UM,
            US,
            UY,
            UZ,
            VU,
            VE,
            VN,
            VG,
            VI,
            WF,
            EH,
            YE,
            ZM,
            ZW,
            /**
             * An enum member indicating that [BillingCountry] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AF -> Value.AF
                AX -> Value.AX
                AL -> Value.AL
                DZ -> Value.DZ
                AS -> Value.AS
                AD -> Value.AD
                AO -> Value.AO
                AI -> Value.AI
                AQ -> Value.AQ
                AG -> Value.AG
                AR -> Value.AR
                AM -> Value.AM
                AW -> Value.AW
                AU -> Value.AU
                AT -> Value.AT
                AZ -> Value.AZ
                BS -> Value.BS
                BH -> Value.BH
                BD -> Value.BD
                BB -> Value.BB
                BY -> Value.BY
                BE -> Value.BE
                BZ -> Value.BZ
                BJ -> Value.BJ
                BM -> Value.BM
                BT -> Value.BT
                BO -> Value.BO
                BQ -> Value.BQ
                BA -> Value.BA
                BW -> Value.BW
                BV -> Value.BV
                BR -> Value.BR
                IO -> Value.IO
                BN -> Value.BN
                BG -> Value.BG
                BF -> Value.BF
                BI -> Value.BI
                KH -> Value.KH
                CM -> Value.CM
                CA -> Value.CA
                CV -> Value.CV
                KY -> Value.KY
                CF -> Value.CF
                TD -> Value.TD
                CL -> Value.CL
                CN -> Value.CN
                CX -> Value.CX
                CC -> Value.CC
                CO -> Value.CO
                KM -> Value.KM
                CG -> Value.CG
                CD -> Value.CD
                CK -> Value.CK
                CR -> Value.CR
                CI -> Value.CI
                HR -> Value.HR
                CU -> Value.CU
                CW -> Value.CW
                CY -> Value.CY
                CZ -> Value.CZ
                DK -> Value.DK
                DJ -> Value.DJ
                DM -> Value.DM
                DO -> Value.DO
                EC -> Value.EC
                EG -> Value.EG
                SV -> Value.SV
                GQ -> Value.GQ
                ER -> Value.ER
                EE -> Value.EE
                ET -> Value.ET
                FK -> Value.FK
                FO -> Value.FO
                FJ -> Value.FJ
                FI -> Value.FI
                FR -> Value.FR
                GF -> Value.GF
                PF -> Value.PF
                TF -> Value.TF
                GA -> Value.GA
                GM -> Value.GM
                GE -> Value.GE
                DE -> Value.DE
                GH -> Value.GH
                GI -> Value.GI
                GR -> Value.GR
                GL -> Value.GL
                GD -> Value.GD
                GP -> Value.GP
                GU -> Value.GU
                GT -> Value.GT
                GG -> Value.GG
                GN -> Value.GN
                GW -> Value.GW
                GY -> Value.GY
                HT -> Value.HT
                HM -> Value.HM
                VA -> Value.VA
                HN -> Value.HN
                HK -> Value.HK
                HU -> Value.HU
                IS -> Value.IS
                IN -> Value.IN
                ID -> Value.ID
                IR -> Value.IR
                IQ -> Value.IQ
                IE -> Value.IE
                IM -> Value.IM
                IL -> Value.IL
                IT -> Value.IT
                JM -> Value.JM
                JP -> Value.JP
                JE -> Value.JE
                JO -> Value.JO
                KZ -> Value.KZ
                KE -> Value.KE
                KI -> Value.KI
                KP -> Value.KP
                KR -> Value.KR
                KW -> Value.KW
                KG -> Value.KG
                LA -> Value.LA
                LV -> Value.LV
                LB -> Value.LB
                LS -> Value.LS
                LR -> Value.LR
                LY -> Value.LY
                LI -> Value.LI
                LT -> Value.LT
                LU -> Value.LU
                MO -> Value.MO
                MK -> Value.MK
                MG -> Value.MG
                MW -> Value.MW
                MY -> Value.MY
                MV -> Value.MV
                ML -> Value.ML
                MT -> Value.MT
                MH -> Value.MH
                MQ -> Value.MQ
                MR -> Value.MR
                MU -> Value.MU
                YT -> Value.YT
                MX -> Value.MX
                FM -> Value.FM
                MD -> Value.MD
                MC -> Value.MC
                MN -> Value.MN
                ME -> Value.ME
                MS -> Value.MS
                MA -> Value.MA
                MZ -> Value.MZ
                MM -> Value.MM
                NA -> Value.NA
                NR -> Value.NR
                NP -> Value.NP
                NL -> Value.NL
                NC -> Value.NC
                NZ -> Value.NZ
                NI -> Value.NI
                NE -> Value.NE
                NG -> Value.NG
                NU -> Value.NU
                NF -> Value.NF
                MP -> Value.MP
                NO -> Value.NO
                OM -> Value.OM
                PK -> Value.PK
                PW -> Value.PW
                PS -> Value.PS
                PA -> Value.PA
                PG -> Value.PG
                PY -> Value.PY
                PE -> Value.PE
                PH -> Value.PH
                PN -> Value.PN
                PL -> Value.PL
                PT -> Value.PT
                PR -> Value.PR
                QA -> Value.QA
                RE -> Value.RE
                RO -> Value.RO
                RU -> Value.RU
                RW -> Value.RW
                BL -> Value.BL
                SH -> Value.SH
                KN -> Value.KN
                LC -> Value.LC
                MF -> Value.MF
                PM -> Value.PM
                VC -> Value.VC
                WS -> Value.WS
                SM -> Value.SM
                ST -> Value.ST
                SA -> Value.SA
                SN -> Value.SN
                RS -> Value.RS
                SC -> Value.SC
                SL -> Value.SL
                SG -> Value.SG
                SX -> Value.SX
                SK -> Value.SK
                SI -> Value.SI
                SB -> Value.SB
                SO -> Value.SO
                ZA -> Value.ZA
                GS -> Value.GS
                SS -> Value.SS
                ES -> Value.ES
                LK -> Value.LK
                SD -> Value.SD
                SR -> Value.SR
                SJ -> Value.SJ
                SZ -> Value.SZ
                SE -> Value.SE
                CH -> Value.CH
                SY -> Value.SY
                TW -> Value.TW
                TJ -> Value.TJ
                TZ -> Value.TZ
                TH -> Value.TH
                TL -> Value.TL
                TG -> Value.TG
                TK -> Value.TK
                TO -> Value.TO
                TT -> Value.TT
                TN -> Value.TN
                TR -> Value.TR
                TM -> Value.TM
                TC -> Value.TC
                TV -> Value.TV
                UG -> Value.UG
                UA -> Value.UA
                AE -> Value.AE
                GB -> Value.GB
                UM -> Value.UM
                US -> Value.US
                UY -> Value.UY
                UZ -> Value.UZ
                VU -> Value.VU
                VE -> Value.VE
                VN -> Value.VN
                VG -> Value.VG
                VI -> Value.VI
                WF -> Value.WF
                EH -> Value.EH
                YE -> Value.YE
                ZM -> Value.ZM
                ZW -> Value.ZW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AF -> Known.AF
                AX -> Known.AX
                AL -> Known.AL
                DZ -> Known.DZ
                AS -> Known.AS
                AD -> Known.AD
                AO -> Known.AO
                AI -> Known.AI
                AQ -> Known.AQ
                AG -> Known.AG
                AR -> Known.AR
                AM -> Known.AM
                AW -> Known.AW
                AU -> Known.AU
                AT -> Known.AT
                AZ -> Known.AZ
                BS -> Known.BS
                BH -> Known.BH
                BD -> Known.BD
                BB -> Known.BB
                BY -> Known.BY
                BE -> Known.BE
                BZ -> Known.BZ
                BJ -> Known.BJ
                BM -> Known.BM
                BT -> Known.BT
                BO -> Known.BO
                BQ -> Known.BQ
                BA -> Known.BA
                BW -> Known.BW
                BV -> Known.BV
                BR -> Known.BR
                IO -> Known.IO
                BN -> Known.BN
                BG -> Known.BG
                BF -> Known.BF
                BI -> Known.BI
                KH -> Known.KH
                CM -> Known.CM
                CA -> Known.CA
                CV -> Known.CV
                KY -> Known.KY
                CF -> Known.CF
                TD -> Known.TD
                CL -> Known.CL
                CN -> Known.CN
                CX -> Known.CX
                CC -> Known.CC
                CO -> Known.CO
                KM -> Known.KM
                CG -> Known.CG
                CD -> Known.CD
                CK -> Known.CK
                CR -> Known.CR
                CI -> Known.CI
                HR -> Known.HR
                CU -> Known.CU
                CW -> Known.CW
                CY -> Known.CY
                CZ -> Known.CZ
                DK -> Known.DK
                DJ -> Known.DJ
                DM -> Known.DM
                DO -> Known.DO
                EC -> Known.EC
                EG -> Known.EG
                SV -> Known.SV
                GQ -> Known.GQ
                ER -> Known.ER
                EE -> Known.EE
                ET -> Known.ET
                FK -> Known.FK
                FO -> Known.FO
                FJ -> Known.FJ
                FI -> Known.FI
                FR -> Known.FR
                GF -> Known.GF
                PF -> Known.PF
                TF -> Known.TF
                GA -> Known.GA
                GM -> Known.GM
                GE -> Known.GE
                DE -> Known.DE
                GH -> Known.GH
                GI -> Known.GI
                GR -> Known.GR
                GL -> Known.GL
                GD -> Known.GD
                GP -> Known.GP
                GU -> Known.GU
                GT -> Known.GT
                GG -> Known.GG
                GN -> Known.GN
                GW -> Known.GW
                GY -> Known.GY
                HT -> Known.HT
                HM -> Known.HM
                VA -> Known.VA
                HN -> Known.HN
                HK -> Known.HK
                HU -> Known.HU
                IS -> Known.IS
                IN -> Known.IN
                ID -> Known.ID
                IR -> Known.IR
                IQ -> Known.IQ
                IE -> Known.IE
                IM -> Known.IM
                IL -> Known.IL
                IT -> Known.IT
                JM -> Known.JM
                JP -> Known.JP
                JE -> Known.JE
                JO -> Known.JO
                KZ -> Known.KZ
                KE -> Known.KE
                KI -> Known.KI
                KP -> Known.KP
                KR -> Known.KR
                KW -> Known.KW
                KG -> Known.KG
                LA -> Known.LA
                LV -> Known.LV
                LB -> Known.LB
                LS -> Known.LS
                LR -> Known.LR
                LY -> Known.LY
                LI -> Known.LI
                LT -> Known.LT
                LU -> Known.LU
                MO -> Known.MO
                MK -> Known.MK
                MG -> Known.MG
                MW -> Known.MW
                MY -> Known.MY
                MV -> Known.MV
                ML -> Known.ML
                MT -> Known.MT
                MH -> Known.MH
                MQ -> Known.MQ
                MR -> Known.MR
                MU -> Known.MU
                YT -> Known.YT
                MX -> Known.MX
                FM -> Known.FM
                MD -> Known.MD
                MC -> Known.MC
                MN -> Known.MN
                ME -> Known.ME
                MS -> Known.MS
                MA -> Known.MA
                MZ -> Known.MZ
                MM -> Known.MM
                NA -> Known.NA
                NR -> Known.NR
                NP -> Known.NP
                NL -> Known.NL
                NC -> Known.NC
                NZ -> Known.NZ
                NI -> Known.NI
                NE -> Known.NE
                NG -> Known.NG
                NU -> Known.NU
                NF -> Known.NF
                MP -> Known.MP
                NO -> Known.NO
                OM -> Known.OM
                PK -> Known.PK
                PW -> Known.PW
                PS -> Known.PS
                PA -> Known.PA
                PG -> Known.PG
                PY -> Known.PY
                PE -> Known.PE
                PH -> Known.PH
                PN -> Known.PN
                PL -> Known.PL
                PT -> Known.PT
                PR -> Known.PR
                QA -> Known.QA
                RE -> Known.RE
                RO -> Known.RO
                RU -> Known.RU
                RW -> Known.RW
                BL -> Known.BL
                SH -> Known.SH
                KN -> Known.KN
                LC -> Known.LC
                MF -> Known.MF
                PM -> Known.PM
                VC -> Known.VC
                WS -> Known.WS
                SM -> Known.SM
                ST -> Known.ST
                SA -> Known.SA
                SN -> Known.SN
                RS -> Known.RS
                SC -> Known.SC
                SL -> Known.SL
                SG -> Known.SG
                SX -> Known.SX
                SK -> Known.SK
                SI -> Known.SI
                SB -> Known.SB
                SO -> Known.SO
                ZA -> Known.ZA
                GS -> Known.GS
                SS -> Known.SS
                ES -> Known.ES
                LK -> Known.LK
                SD -> Known.SD
                SR -> Known.SR
                SJ -> Known.SJ
                SZ -> Known.SZ
                SE -> Known.SE
                CH -> Known.CH
                SY -> Known.SY
                TW -> Known.TW
                TJ -> Known.TJ
                TZ -> Known.TZ
                TH -> Known.TH
                TL -> Known.TL
                TG -> Known.TG
                TK -> Known.TK
                TO -> Known.TO
                TT -> Known.TT
                TN -> Known.TN
                TR -> Known.TR
                TM -> Known.TM
                TC -> Known.TC
                TV -> Known.TV
                UG -> Known.UG
                UA -> Known.UA
                AE -> Known.AE
                GB -> Known.GB
                UM -> Known.UM
                US -> Known.US
                UY -> Known.UY
                UZ -> Known.UZ
                VU -> Known.VU
                VE -> Known.VE
                VN -> Known.VN
                VG -> Known.VG
                VI -> Known.VI
                WF -> Known.WF
                EH -> Known.EH
                YE -> Known.YE
                ZM -> Known.ZM
                ZW -> Known.ZW
                else -> throw DodoPaymentsInvalidDataException("Unknown BillingCountry: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): BillingCountry = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BillingCountry && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter by currency */
    class Currency @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val AED = of("AED")

            val ALL = of("ALL")

            val AMD = of("AMD")

            val ANG = of("ANG")

            val AOA = of("AOA")

            val ARS = of("ARS")

            val AUD = of("AUD")

            val AWG = of("AWG")

            val AZN = of("AZN")

            val BAM = of("BAM")

            val BBD = of("BBD")

            val BDT = of("BDT")

            val BGN = of("BGN")

            val BHD = of("BHD")

            val BIF = of("BIF")

            val BMD = of("BMD")

            val BND = of("BND")

            val BOB = of("BOB")

            val BRL = of("BRL")

            val BSD = of("BSD")

            val BWP = of("BWP")

            val BYN = of("BYN")

            val BZD = of("BZD")

            val CAD = of("CAD")

            val CHF = of("CHF")

            val CLP = of("CLP")

            val CNY = of("CNY")

            val COP = of("COP")

            val CRC = of("CRC")

            val CUP = of("CUP")

            val CVE = of("CVE")

            val CZK = of("CZK")

            val DJF = of("DJF")

            val DKK = of("DKK")

            val DOP = of("DOP")

            val DZD = of("DZD")

            val EGP = of("EGP")

            val ETB = of("ETB")

            val EUR = of("EUR")

            val FJD = of("FJD")

            val FKP = of("FKP")

            val GBP = of("GBP")

            val GEL = of("GEL")

            val GHS = of("GHS")

            val GIP = of("GIP")

            val GMD = of("GMD")

            val GNF = of("GNF")

            val GTQ = of("GTQ")

            val GYD = of("GYD")

            val HKD = of("HKD")

            val HNL = of("HNL")

            val HRK = of("HRK")

            val HTG = of("HTG")

            val HUF = of("HUF")

            val IDR = of("IDR")

            val ILS = of("ILS")

            val INR = of("INR")

            val IQD = of("IQD")

            val JMD = of("JMD")

            val JOD = of("JOD")

            val JPY = of("JPY")

            val KES = of("KES")

            val KGS = of("KGS")

            val KHR = of("KHR")

            val KMF = of("KMF")

            val KRW = of("KRW")

            val KWD = of("KWD")

            val KYD = of("KYD")

            val KZT = of("KZT")

            val LAK = of("LAK")

            val LBP = of("LBP")

            val LKR = of("LKR")

            val LRD = of("LRD")

            val LSL = of("LSL")

            val LYD = of("LYD")

            val MAD = of("MAD")

            val MDL = of("MDL")

            val MGA = of("MGA")

            val MKD = of("MKD")

            val MMK = of("MMK")

            val MNT = of("MNT")

            val MOP = of("MOP")

            val MRU = of("MRU")

            val MUR = of("MUR")

            val MVR = of("MVR")

            val MWK = of("MWK")

            val MXN = of("MXN")

            val MYR = of("MYR")

            val MZN = of("MZN")

            val NAD = of("NAD")

            val NGN = of("NGN")

            val NIO = of("NIO")

            val NOK = of("NOK")

            val NPR = of("NPR")

            val NZD = of("NZD")

            val OMR = of("OMR")

            val PAB = of("PAB")

            val PEN = of("PEN")

            val PGK = of("PGK")

            val PHP = of("PHP")

            val PKR = of("PKR")

            val PLN = of("PLN")

            val PYG = of("PYG")

            val QAR = of("QAR")

            val RON = of("RON")

            val RSD = of("RSD")

            val RUB = of("RUB")

            val RWF = of("RWF")

            val SAR = of("SAR")

            val SBD = of("SBD")

            val SCR = of("SCR")

            val SEK = of("SEK")

            val SGD = of("SGD")

            val SHP = of("SHP")

            val SLE = of("SLE")

            val SLL = of("SLL")

            val SOS = of("SOS")

            val SRD = of("SRD")

            val SSP = of("SSP")

            val STN = of("STN")

            val SVC = of("SVC")

            val SZL = of("SZL")

            val THB = of("THB")

            val TND = of("TND")

            val TOP = of("TOP")

            val TRY = of("TRY")

            val TTD = of("TTD")

            val TWD = of("TWD")

            val TZS = of("TZS")

            val UAH = of("UAH")

            val UGX = of("UGX")

            val USD = of("USD")

            val UYU = of("UYU")

            val UZS = of("UZS")

            val VES = of("VES")

            val VND = of("VND")

            val VUV = of("VUV")

            val WST = of("WST")

            val XAF = of("XAF")

            val XCD = of("XCD")

            val XOF = of("XOF")

            val XPF = of("XPF")

            val YER = of("YER")

            val ZAR = of("ZAR")

            val ZMW = of("ZMW")

            fun of(value: String) = Currency(JsonField.of(value))
        }

        /** An enum containing [Currency]'s known values. */
        enum class Known {
            AED,
            ALL,
            AMD,
            ANG,
            AOA,
            ARS,
            AUD,
            AWG,
            AZN,
            BAM,
            BBD,
            BDT,
            BGN,
            BHD,
            BIF,
            BMD,
            BND,
            BOB,
            BRL,
            BSD,
            BWP,
            BYN,
            BZD,
            CAD,
            CHF,
            CLP,
            CNY,
            COP,
            CRC,
            CUP,
            CVE,
            CZK,
            DJF,
            DKK,
            DOP,
            DZD,
            EGP,
            ETB,
            EUR,
            FJD,
            FKP,
            GBP,
            GEL,
            GHS,
            GIP,
            GMD,
            GNF,
            GTQ,
            GYD,
            HKD,
            HNL,
            HRK,
            HTG,
            HUF,
            IDR,
            ILS,
            INR,
            IQD,
            JMD,
            JOD,
            JPY,
            KES,
            KGS,
            KHR,
            KMF,
            KRW,
            KWD,
            KYD,
            KZT,
            LAK,
            LBP,
            LKR,
            LRD,
            LSL,
            LYD,
            MAD,
            MDL,
            MGA,
            MKD,
            MMK,
            MNT,
            MOP,
            MRU,
            MUR,
            MVR,
            MWK,
            MXN,
            MYR,
            MZN,
            NAD,
            NGN,
            NIO,
            NOK,
            NPR,
            NZD,
            OMR,
            PAB,
            PEN,
            PGK,
            PHP,
            PKR,
            PLN,
            PYG,
            QAR,
            RON,
            RSD,
            RUB,
            RWF,
            SAR,
            SBD,
            SCR,
            SEK,
            SGD,
            SHP,
            SLE,
            SLL,
            SOS,
            SRD,
            SSP,
            STN,
            SVC,
            SZL,
            THB,
            TND,
            TOP,
            TRY,
            TTD,
            TWD,
            TZS,
            UAH,
            UGX,
            USD,
            UYU,
            UZS,
            VES,
            VND,
            VUV,
            WST,
            XAF,
            XCD,
            XOF,
            XPF,
            YER,
            ZAR,
            ZMW,
        }

        /**
         * An enum containing [Currency]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Currency] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AED,
            ALL,
            AMD,
            ANG,
            AOA,
            ARS,
            AUD,
            AWG,
            AZN,
            BAM,
            BBD,
            BDT,
            BGN,
            BHD,
            BIF,
            BMD,
            BND,
            BOB,
            BRL,
            BSD,
            BWP,
            BYN,
            BZD,
            CAD,
            CHF,
            CLP,
            CNY,
            COP,
            CRC,
            CUP,
            CVE,
            CZK,
            DJF,
            DKK,
            DOP,
            DZD,
            EGP,
            ETB,
            EUR,
            FJD,
            FKP,
            GBP,
            GEL,
            GHS,
            GIP,
            GMD,
            GNF,
            GTQ,
            GYD,
            HKD,
            HNL,
            HRK,
            HTG,
            HUF,
            IDR,
            ILS,
            INR,
            IQD,
            JMD,
            JOD,
            JPY,
            KES,
            KGS,
            KHR,
            KMF,
            KRW,
            KWD,
            KYD,
            KZT,
            LAK,
            LBP,
            LKR,
            LRD,
            LSL,
            LYD,
            MAD,
            MDL,
            MGA,
            MKD,
            MMK,
            MNT,
            MOP,
            MRU,
            MUR,
            MVR,
            MWK,
            MXN,
            MYR,
            MZN,
            NAD,
            NGN,
            NIO,
            NOK,
            NPR,
            NZD,
            OMR,
            PAB,
            PEN,
            PGK,
            PHP,
            PKR,
            PLN,
            PYG,
            QAR,
            RON,
            RSD,
            RUB,
            RWF,
            SAR,
            SBD,
            SCR,
            SEK,
            SGD,
            SHP,
            SLE,
            SLL,
            SOS,
            SRD,
            SSP,
            STN,
            SVC,
            SZL,
            THB,
            TND,
            TOP,
            TRY,
            TTD,
            TWD,
            TZS,
            UAH,
            UGX,
            USD,
            UYU,
            UZS,
            VES,
            VND,
            VUV,
            WST,
            XAF,
            XCD,
            XOF,
            XPF,
            YER,
            ZAR,
            ZMW,
            /** An enum member indicating that [Currency] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AED -> Value.AED
                ALL -> Value.ALL
                AMD -> Value.AMD
                ANG -> Value.ANG
                AOA -> Value.AOA
                ARS -> Value.ARS
                AUD -> Value.AUD
                AWG -> Value.AWG
                AZN -> Value.AZN
                BAM -> Value.BAM
                BBD -> Value.BBD
                BDT -> Value.BDT
                BGN -> Value.BGN
                BHD -> Value.BHD
                BIF -> Value.BIF
                BMD -> Value.BMD
                BND -> Value.BND
                BOB -> Value.BOB
                BRL -> Value.BRL
                BSD -> Value.BSD
                BWP -> Value.BWP
                BYN -> Value.BYN
                BZD -> Value.BZD
                CAD -> Value.CAD
                CHF -> Value.CHF
                CLP -> Value.CLP
                CNY -> Value.CNY
                COP -> Value.COP
                CRC -> Value.CRC
                CUP -> Value.CUP
                CVE -> Value.CVE
                CZK -> Value.CZK
                DJF -> Value.DJF
                DKK -> Value.DKK
                DOP -> Value.DOP
                DZD -> Value.DZD
                EGP -> Value.EGP
                ETB -> Value.ETB
                EUR -> Value.EUR
                FJD -> Value.FJD
                FKP -> Value.FKP
                GBP -> Value.GBP
                GEL -> Value.GEL
                GHS -> Value.GHS
                GIP -> Value.GIP
                GMD -> Value.GMD
                GNF -> Value.GNF
                GTQ -> Value.GTQ
                GYD -> Value.GYD
                HKD -> Value.HKD
                HNL -> Value.HNL
                HRK -> Value.HRK
                HTG -> Value.HTG
                HUF -> Value.HUF
                IDR -> Value.IDR
                ILS -> Value.ILS
                INR -> Value.INR
                IQD -> Value.IQD
                JMD -> Value.JMD
                JOD -> Value.JOD
                JPY -> Value.JPY
                KES -> Value.KES
                KGS -> Value.KGS
                KHR -> Value.KHR
                KMF -> Value.KMF
                KRW -> Value.KRW
                KWD -> Value.KWD
                KYD -> Value.KYD
                KZT -> Value.KZT
                LAK -> Value.LAK
                LBP -> Value.LBP
                LKR -> Value.LKR
                LRD -> Value.LRD
                LSL -> Value.LSL
                LYD -> Value.LYD
                MAD -> Value.MAD
                MDL -> Value.MDL
                MGA -> Value.MGA
                MKD -> Value.MKD
                MMK -> Value.MMK
                MNT -> Value.MNT
                MOP -> Value.MOP
                MRU -> Value.MRU
                MUR -> Value.MUR
                MVR -> Value.MVR
                MWK -> Value.MWK
                MXN -> Value.MXN
                MYR -> Value.MYR
                MZN -> Value.MZN
                NAD -> Value.NAD
                NGN -> Value.NGN
                NIO -> Value.NIO
                NOK -> Value.NOK
                NPR -> Value.NPR
                NZD -> Value.NZD
                OMR -> Value.OMR
                PAB -> Value.PAB
                PEN -> Value.PEN
                PGK -> Value.PGK
                PHP -> Value.PHP
                PKR -> Value.PKR
                PLN -> Value.PLN
                PYG -> Value.PYG
                QAR -> Value.QAR
                RON -> Value.RON
                RSD -> Value.RSD
                RUB -> Value.RUB
                RWF -> Value.RWF
                SAR -> Value.SAR
                SBD -> Value.SBD
                SCR -> Value.SCR
                SEK -> Value.SEK
                SGD -> Value.SGD
                SHP -> Value.SHP
                SLE -> Value.SLE
                SLL -> Value.SLL
                SOS -> Value.SOS
                SRD -> Value.SRD
                SSP -> Value.SSP
                STN -> Value.STN
                SVC -> Value.SVC
                SZL -> Value.SZL
                THB -> Value.THB
                TND -> Value.TND
                TOP -> Value.TOP
                TRY -> Value.TRY
                TTD -> Value.TTD
                TWD -> Value.TWD
                TZS -> Value.TZS
                UAH -> Value.UAH
                UGX -> Value.UGX
                USD -> Value.USD
                UYU -> Value.UYU
                UZS -> Value.UZS
                VES -> Value.VES
                VND -> Value.VND
                VUV -> Value.VUV
                WST -> Value.WST
                XAF -> Value.XAF
                XCD -> Value.XCD
                XOF -> Value.XOF
                XPF -> Value.XPF
                YER -> Value.YER
                ZAR -> Value.ZAR
                ZMW -> Value.ZMW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AED -> Known.AED
                ALL -> Known.ALL
                AMD -> Known.AMD
                ANG -> Known.ANG
                AOA -> Known.AOA
                ARS -> Known.ARS
                AUD -> Known.AUD
                AWG -> Known.AWG
                AZN -> Known.AZN
                BAM -> Known.BAM
                BBD -> Known.BBD
                BDT -> Known.BDT
                BGN -> Known.BGN
                BHD -> Known.BHD
                BIF -> Known.BIF
                BMD -> Known.BMD
                BND -> Known.BND
                BOB -> Known.BOB
                BRL -> Known.BRL
                BSD -> Known.BSD
                BWP -> Known.BWP
                BYN -> Known.BYN
                BZD -> Known.BZD
                CAD -> Known.CAD
                CHF -> Known.CHF
                CLP -> Known.CLP
                CNY -> Known.CNY
                COP -> Known.COP
                CRC -> Known.CRC
                CUP -> Known.CUP
                CVE -> Known.CVE
                CZK -> Known.CZK
                DJF -> Known.DJF
                DKK -> Known.DKK
                DOP -> Known.DOP
                DZD -> Known.DZD
                EGP -> Known.EGP
                ETB -> Known.ETB
                EUR -> Known.EUR
                FJD -> Known.FJD
                FKP -> Known.FKP
                GBP -> Known.GBP
                GEL -> Known.GEL
                GHS -> Known.GHS
                GIP -> Known.GIP
                GMD -> Known.GMD
                GNF -> Known.GNF
                GTQ -> Known.GTQ
                GYD -> Known.GYD
                HKD -> Known.HKD
                HNL -> Known.HNL
                HRK -> Known.HRK
                HTG -> Known.HTG
                HUF -> Known.HUF
                IDR -> Known.IDR
                ILS -> Known.ILS
                INR -> Known.INR
                IQD -> Known.IQD
                JMD -> Known.JMD
                JOD -> Known.JOD
                JPY -> Known.JPY
                KES -> Known.KES
                KGS -> Known.KGS
                KHR -> Known.KHR
                KMF -> Known.KMF
                KRW -> Known.KRW
                KWD -> Known.KWD
                KYD -> Known.KYD
                KZT -> Known.KZT
                LAK -> Known.LAK
                LBP -> Known.LBP
                LKR -> Known.LKR
                LRD -> Known.LRD
                LSL -> Known.LSL
                LYD -> Known.LYD
                MAD -> Known.MAD
                MDL -> Known.MDL
                MGA -> Known.MGA
                MKD -> Known.MKD
                MMK -> Known.MMK
                MNT -> Known.MNT
                MOP -> Known.MOP
                MRU -> Known.MRU
                MUR -> Known.MUR
                MVR -> Known.MVR
                MWK -> Known.MWK
                MXN -> Known.MXN
                MYR -> Known.MYR
                MZN -> Known.MZN
                NAD -> Known.NAD
                NGN -> Known.NGN
                NIO -> Known.NIO
                NOK -> Known.NOK
                NPR -> Known.NPR
                NZD -> Known.NZD
                OMR -> Known.OMR
                PAB -> Known.PAB
                PEN -> Known.PEN
                PGK -> Known.PGK
                PHP -> Known.PHP
                PKR -> Known.PKR
                PLN -> Known.PLN
                PYG -> Known.PYG
                QAR -> Known.QAR
                RON -> Known.RON
                RSD -> Known.RSD
                RUB -> Known.RUB
                RWF -> Known.RWF
                SAR -> Known.SAR
                SBD -> Known.SBD
                SCR -> Known.SCR
                SEK -> Known.SEK
                SGD -> Known.SGD
                SHP -> Known.SHP
                SLE -> Known.SLE
                SLL -> Known.SLL
                SOS -> Known.SOS
                SRD -> Known.SRD
                SSP -> Known.SSP
                STN -> Known.STN
                SVC -> Known.SVC
                SZL -> Known.SZL
                THB -> Known.THB
                TND -> Known.TND
                TOP -> Known.TOP
                TRY -> Known.TRY
                TTD -> Known.TTD
                TWD -> Known.TWD
                TZS -> Known.TZS
                UAH -> Known.UAH
                UGX -> Known.UGX
                USD -> Known.USD
                UYU -> Known.UYU
                UZS -> Known.UZS
                VES -> Known.VES
                VND -> Known.VND
                VUV -> Known.VUV
                WST -> Known.WST
                XAF -> Known.XAF
                XCD -> Known.XCD
                XOF -> Known.XOF
                XPF -> Known.XPF
                YER -> Known.YER
                ZAR -> Known.ZAR
                ZMW -> Known.ZMW
                else -> throw DodoPaymentsInvalidDataException("Unknown Currency: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Currency = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Currency && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Unit of a duration count (e.g. license-key validity period). */
    class PaymentFrequencyInterval
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val DAY = of("Day")

            val WEEK = of("Week")

            val MONTH = of("Month")

            val YEAR = of("Year")

            fun of(value: String) = PaymentFrequencyInterval(JsonField.of(value))
        }

        /** An enum containing [PaymentFrequencyInterval]'s known values. */
        enum class Known {
            DAY,
            WEEK,
            MONTH,
            YEAR,
        }

        /**
         * An enum containing [PaymentFrequencyInterval]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [PaymentFrequencyInterval] can contain an unknown value in a couple of
         * cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DAY,
            WEEK,
            MONTH,
            YEAR,
            /**
             * An enum member indicating that [PaymentFrequencyInterval] was instantiated with an
             * unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                DAY -> Value.DAY
                WEEK -> Value.WEEK
                MONTH -> Value.MONTH
                YEAR -> Value.YEAR
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                DAY -> Known.DAY
                WEEK -> Known.WEEK
                MONTH -> Known.MONTH
                YEAR -> Known.YEAR
                else ->
                    throw DodoPaymentsInvalidDataException(
                        "Unknown PaymentFrequencyInterval: $value"
                    )
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): PaymentFrequencyInterval = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PaymentFrequencyInterval && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The field that sets the order of the list. The default is `created_at`. `amount` compares
     * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
     * value are in `created_at` order, then in `subscription_id` order. These orders also follow
     * `sort_order`.
     */
    class SortBy @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val CREATED_AT = of("created_at")

            val NEXT_BILLING_DATE = of("next_billing_date")

            val AMOUNT = of("amount")

            fun of(value: String) = SortBy(JsonField.of(value))
        }

        /** An enum containing [SortBy]'s known values. */
        enum class Known {
            CREATED_AT,
            NEXT_BILLING_DATE,
            AMOUNT,
        }

        /**
         * An enum containing [SortBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREATED_AT,
            NEXT_BILLING_DATE,
            AMOUNT,
            /** An enum member indicating that [SortBy] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CREATED_AT -> Value.CREATED_AT
                NEXT_BILLING_DATE -> Value.NEXT_BILLING_DATE
                AMOUNT -> Value.AMOUNT
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CREATED_AT -> Known.CREATED_AT
                NEXT_BILLING_DATE -> Known.NEXT_BILLING_DATE
                AMOUNT -> Known.AMOUNT
                else -> throw DodoPaymentsInvalidDataException("Unknown SortBy: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): SortBy = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SortBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The direction of the sort. The default is `desc`. */
    class SortOrder @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val ASC = of("asc")

            val DESC = of("desc")

            fun of(value: String) = SortOrder(JsonField.of(value))
        }

        /** An enum containing [SortOrder]'s known values. */
        enum class Known {
            ASC,
            DESC,
        }

        /**
         * An enum containing [SortOrder]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortOrder] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ASC,
            DESC,
            /**
             * An enum member indicating that [SortOrder] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ASC -> Value.ASC
                DESC -> Value.DESC
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ASC -> Known.ASC
                DESC -> Known.DESC
                else -> throw DodoPaymentsInvalidDataException("Unknown SortOrder: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): SortOrder = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SortOrder && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter by status */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val PENDING = of("pending")

            val ACTIVE = of("active")

            val ON_HOLD = of("on_hold")

            val PAUSED = of("paused")

            val CANCELLED = of("cancelled")

            val FAILED = of("failed")

            val EXPIRED = of("expired")

            val PAST_DUE = of("past_due")

            fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PENDING -> Value.PENDING
                ACTIVE -> Value.ACTIVE
                ON_HOLD -> Value.ON_HOLD
                PAUSED -> Value.PAUSED
                CANCELLED -> Value.CANCELLED
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
                PAST_DUE -> Value.PAST_DUE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PENDING -> Known.PENDING
                ACTIVE -> Known.ACTIVE
                ON_HOLD -> Known.ON_HOLD
                PAUSED -> Known.PAUSED
                CANCELLED -> Known.CANCELLED
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                PAST_DUE -> Known.PAST_DUE
                else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val PENDING = of("pending")

            val ACTIVE = of("active")

            val ON_HOLD = of("on_hold")

            val PAUSED = of("paused")

            val CANCELLED = of("cancelled")

            val FAILED = of("failed")

            val EXPIRED = of("expired")

            val PAST_DUE = of("past_due")

            fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PENDING -> Value.PENDING
                ACTIVE -> Value.ACTIVE
                ON_HOLD -> Value.ON_HOLD
                PAUSED -> Value.PAUSED
                CANCELLED -> Value.CANCELLED
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
                PAST_DUE -> Value.PAST_DUE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PENDING -> Known.PENDING
                ACTIVE -> Known.ACTIVE
                ON_HOLD -> Known.ON_HOLD
                PAUSED -> Known.PAUSED
                CANCELLED -> Known.CANCELLED
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                PAST_DUE -> Known.PAST_DUE
                else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw DodoPaymentsInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SubscriptionListParams &&
            billingCountry == other.billingCountry &&
            brandId == other.brandId &&
            cancelAtNextBillingDate == other.cancelAtNextBillingDate &&
            createdAtGte == other.createdAtGte &&
            createdAtLte == other.createdAtLte &&
            currency == other.currency &&
            customerId == other.customerId &&
            locale == other.locale &&
            nextBillingDateGte == other.nextBillingDateGte &&
            nextBillingDateLte == other.nextBillingDateLte &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            paymentFrequencyInterval == other.paymentFrequencyInterval &&
            productId == other.productId &&
            q == other.q &&
            recurringPreTaxAmountGte == other.recurringPreTaxAmountGte &&
            recurringPreTaxAmountLte == other.recurringPreTaxAmountLte &&
            sortBy == other.sortBy &&
            sortOrder == other.sortOrder &&
            status == other.status &&
            statuses == other.statuses &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            billingCountry,
            brandId,
            cancelAtNextBillingDate,
            createdAtGte,
            createdAtLte,
            currency,
            customerId,
            locale,
            nextBillingDateGte,
            nextBillingDateLte,
            pageNumber,
            pageSize,
            paymentFrequencyInterval,
            productId,
            q,
            recurringPreTaxAmountGte,
            recurringPreTaxAmountLte,
            sortBy,
            sortOrder,
            status,
            statuses,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "SubscriptionListParams{billingCountry=$billingCountry, brandId=$brandId, cancelAtNextBillingDate=$cancelAtNextBillingDate, createdAtGte=$createdAtGte, createdAtLte=$createdAtLte, currency=$currency, customerId=$customerId, locale=$locale, nextBillingDateGte=$nextBillingDateGte, nextBillingDateLte=$nextBillingDateLte, pageNumber=$pageNumber, pageSize=$pageSize, paymentFrequencyInterval=$paymentFrequencyInterval, productId=$productId, q=$q, recurringPreTaxAmountGte=$recurringPreTaxAmountGte, recurringPreTaxAmountLte=$recurringPreTaxAmountLte, sortBy=$sortBy, sortOrder=$sortOrder, status=$status, statuses=$statuses, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
