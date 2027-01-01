// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.balances

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects

class BalanceRetrieveLedgerParams
private constructor(
    private val createdAtGte: OffsetDateTime?,
    private val createdAtLte: OffsetDateTime?,
    private val currency: Currency?,
    private val eventType: EventType?,
    private val limit: Long?,
    private val pageNumber: Int?,
    private val pageSize: Int?,
    private val referenceObjectId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Get events after this created time */
    fun createdAtGte(): OffsetDateTime? = createdAtGte

    /** Get events created before this time */
    fun createdAtLte(): OffsetDateTime? = createdAtLte

    /** Filter by currency */
    fun currency(): Currency? = currency

    /** Filter by Ledger Event Type */
    fun eventType(): EventType? = eventType

    /** Min : 1, Max : 100, default 10 */
    fun limit(): Long? = limit

    /** Page number default is 0 */
    fun pageNumber(): Int? = pageNumber

    /** Page size default is 10 max is 100 */
    fun pageSize(): Int? = pageSize

    /** Get events history of a specific object like payment/subscription/refund/dispute */
    fun referenceObjectId(): String? = referenceObjectId

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): BalanceRetrieveLedgerParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [BalanceRetrieveLedgerParams].
         */
        fun builder() = Builder()
    }

    /** A builder for [BalanceRetrieveLedgerParams]. */
    class Builder internal constructor() {

        private var createdAtGte: OffsetDateTime? = null
        private var createdAtLte: OffsetDateTime? = null
        private var currency: Currency? = null
        private var eventType: EventType? = null
        private var limit: Long? = null
        private var pageNumber: Int? = null
        private var pageSize: Int? = null
        private var referenceObjectId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(balanceRetrieveLedgerParams: BalanceRetrieveLedgerParams) = apply {
            createdAtGte = balanceRetrieveLedgerParams.createdAtGte
            createdAtLte = balanceRetrieveLedgerParams.createdAtLte
            currency = balanceRetrieveLedgerParams.currency
            eventType = balanceRetrieveLedgerParams.eventType
            limit = balanceRetrieveLedgerParams.limit
            pageNumber = balanceRetrieveLedgerParams.pageNumber
            pageSize = balanceRetrieveLedgerParams.pageSize
            referenceObjectId = balanceRetrieveLedgerParams.referenceObjectId
            additionalHeaders = balanceRetrieveLedgerParams.additionalHeaders.toBuilder()
            additionalQueryParams = balanceRetrieveLedgerParams.additionalQueryParams.toBuilder()
        }

        /** Get events after this created time */
        fun createdAtGte(createdAtGte: OffsetDateTime?) = apply { this.createdAtGte = createdAtGte }

        /** Get events created before this time */
        fun createdAtLte(createdAtLte: OffsetDateTime?) = apply { this.createdAtLte = createdAtLte }

        /** Filter by currency */
        fun currency(currency: Currency?) = apply { this.currency = currency }

        /** Filter by Ledger Event Type */
        fun eventType(eventType: EventType?) = apply { this.eventType = eventType }

        /** Min : 1, Max : 100, default 10 */
        fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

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

        /** Get events history of a specific object like payment/subscription/refund/dispute */
        fun referenceObjectId(referenceObjectId: String?) = apply {
            this.referenceObjectId = referenceObjectId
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
         * Returns an immutable instance of [BalanceRetrieveLedgerParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BalanceRetrieveLedgerParams =
            BalanceRetrieveLedgerParams(
                createdAtGte,
                createdAtLte,
                currency,
                eventType,
                limit,
                pageNumber,
                pageSize,
                referenceObjectId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                createdAtGte?.let {
                    put("created_at_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdAtLte?.let {
                    put("created_at_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                currency?.let { put("currency", it.toString()) }
                eventType?.let { put("event_type", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                pageNumber?.let { put("page_number", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                referenceObjectId?.let { put("reference_object_id", it) }
                putAll(additionalQueryParams)
            }
            .build()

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
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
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

    /** Filter by Ledger Event Type */
    class EventType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            val PAYMENT = of("payment")

            val REFUND = of("refund")

            val REFUND_REVERSAL = of("refund_reversal")

            val DISPUTE = of("dispute")

            val DISPUTE_REVERSAL = of("dispute_reversal")

            val TAX = of("tax")

            val TAX_REVERSAL = of("tax_reversal")

            val PAYMENT_FEES = of("payment_fees")

            val REFUND_FEES = of("refund_fees")

            val REFUND_FEES_REVERSAL = of("refund_fees_reversal")

            val DISPUTE_FEES = of("dispute_fees")

            val PAYOUT = of("payout")

            val PAYOUT_FEES = of("payout_fees")

            val PAYOUT_REVERSAL = of("payout_reversal")

            val PAYOUT_FEES_REVERSAL = of("payout_fees_reversal")

            val DODO_CREDITS = of("dodo_credits")

            val ADJUSTMENT = of("adjustment")

            val CURRENCY_CONVERSION = of("currency_conversion")

            val ABANDONED_CART_RECOVERY_FEE = of("abandoned_cart_recovery_fee")

            val DUNNING_FEES = of("dunning_fees")

            val PAYMENT_RETRY_FEE = of("payment_retry_fee")

            val BYOP_FEE = of("byop_fee")

            val ETHOCA_FEES = of("ethoca_fees")

            val ETHOCA_FEES_REVERSAL = of("ethoca_fees_reversal")

            val VISA_RDR_FEE = of("visa_rdr_fee")

            val DISPUTE_FEES_REVERSAL = of("dispute_fees_reversal")

            val DEFLECTION_FEES = of("deflection_fees")

            val DEFLECTION_FEES_REVERSAL = of("deflection_fees_reversal")

            val RESERVE_HOLD = of("reserve_hold")

            val RESERVE_RELEASE = of("reserve_release")

            val MODERATION_FEES = of("moderation_fees")

            val DODO_FIXED_FEE = of("dodo_fixed_fee")

            val INTERCHANGE_FEE = of("interchange_fee")

            val SCHEME_FEE = of("scheme_fee")

            val OPENING_BALANCE = of("opening_balance")

            val FEE_CREDIT = of("fee_credit")

            val CONNECTED_ACCOUNT_TRANSFER = of("connected_account_transfer")

            val CONNECTED_ACCOUNT_TRANSFER_REVERSAL = of("connected_account_transfer_reversal")

            val CONNECTED_ACCOUNT_FEE = of("connected_account_fee")

            val CONNECTED_ACCOUNT_FEE_REVERSAL = of("connected_account_fee_reversal")

            val CONNECTED_ACCOUNT_ONBOARDING_FEE = of("connected_account_onboarding_fee")

            fun of(value: String) = EventType(JsonField.of(value))
        }

        /** An enum containing [EventType]'s known values. */
        enum class Known {
            PAYMENT,
            REFUND,
            REFUND_REVERSAL,
            DISPUTE,
            DISPUTE_REVERSAL,
            TAX,
            TAX_REVERSAL,
            PAYMENT_FEES,
            REFUND_FEES,
            REFUND_FEES_REVERSAL,
            DISPUTE_FEES,
            PAYOUT,
            PAYOUT_FEES,
            PAYOUT_REVERSAL,
            PAYOUT_FEES_REVERSAL,
            DODO_CREDITS,
            ADJUSTMENT,
            CURRENCY_CONVERSION,
            ABANDONED_CART_RECOVERY_FEE,
            DUNNING_FEES,
            PAYMENT_RETRY_FEE,
            BYOP_FEE,
            ETHOCA_FEES,
            ETHOCA_FEES_REVERSAL,
            VISA_RDR_FEE,
            DISPUTE_FEES_REVERSAL,
            DEFLECTION_FEES,
            DEFLECTION_FEES_REVERSAL,
            RESERVE_HOLD,
            RESERVE_RELEASE,
            MODERATION_FEES,
            DODO_FIXED_FEE,
            INTERCHANGE_FEE,
            SCHEME_FEE,
            OPENING_BALANCE,
            FEE_CREDIT,
            CONNECTED_ACCOUNT_TRANSFER,
            CONNECTED_ACCOUNT_TRANSFER_REVERSAL,
            CONNECTED_ACCOUNT_FEE,
            CONNECTED_ACCOUNT_FEE_REVERSAL,
            CONNECTED_ACCOUNT_ONBOARDING_FEE,
        }

        /**
         * An enum containing [EventType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EventType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PAYMENT,
            REFUND,
            REFUND_REVERSAL,
            DISPUTE,
            DISPUTE_REVERSAL,
            TAX,
            TAX_REVERSAL,
            PAYMENT_FEES,
            REFUND_FEES,
            REFUND_FEES_REVERSAL,
            DISPUTE_FEES,
            PAYOUT,
            PAYOUT_FEES,
            PAYOUT_REVERSAL,
            PAYOUT_FEES_REVERSAL,
            DODO_CREDITS,
            ADJUSTMENT,
            CURRENCY_CONVERSION,
            ABANDONED_CART_RECOVERY_FEE,
            DUNNING_FEES,
            PAYMENT_RETRY_FEE,
            BYOP_FEE,
            ETHOCA_FEES,
            ETHOCA_FEES_REVERSAL,
            VISA_RDR_FEE,
            DISPUTE_FEES_REVERSAL,
            DEFLECTION_FEES,
            DEFLECTION_FEES_REVERSAL,
            RESERVE_HOLD,
            RESERVE_RELEASE,
            MODERATION_FEES,
            DODO_FIXED_FEE,
            INTERCHANGE_FEE,
            SCHEME_FEE,
            OPENING_BALANCE,
            FEE_CREDIT,
            CONNECTED_ACCOUNT_TRANSFER,
            CONNECTED_ACCOUNT_TRANSFER_REVERSAL,
            CONNECTED_ACCOUNT_FEE,
            CONNECTED_ACCOUNT_FEE_REVERSAL,
            CONNECTED_ACCOUNT_ONBOARDING_FEE,
            /**
             * An enum member indicating that [EventType] was instantiated with an unknown value.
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
                PAYMENT -> Value.PAYMENT
                REFUND -> Value.REFUND
                REFUND_REVERSAL -> Value.REFUND_REVERSAL
                DISPUTE -> Value.DISPUTE
                DISPUTE_REVERSAL -> Value.DISPUTE_REVERSAL
                TAX -> Value.TAX
                TAX_REVERSAL -> Value.TAX_REVERSAL
                PAYMENT_FEES -> Value.PAYMENT_FEES
                REFUND_FEES -> Value.REFUND_FEES
                REFUND_FEES_REVERSAL -> Value.REFUND_FEES_REVERSAL
                DISPUTE_FEES -> Value.DISPUTE_FEES
                PAYOUT -> Value.PAYOUT
                PAYOUT_FEES -> Value.PAYOUT_FEES
                PAYOUT_REVERSAL -> Value.PAYOUT_REVERSAL
                PAYOUT_FEES_REVERSAL -> Value.PAYOUT_FEES_REVERSAL
                DODO_CREDITS -> Value.DODO_CREDITS
                ADJUSTMENT -> Value.ADJUSTMENT
                CURRENCY_CONVERSION -> Value.CURRENCY_CONVERSION
                ABANDONED_CART_RECOVERY_FEE -> Value.ABANDONED_CART_RECOVERY_FEE
                DUNNING_FEES -> Value.DUNNING_FEES
                PAYMENT_RETRY_FEE -> Value.PAYMENT_RETRY_FEE
                BYOP_FEE -> Value.BYOP_FEE
                ETHOCA_FEES -> Value.ETHOCA_FEES
                ETHOCA_FEES_REVERSAL -> Value.ETHOCA_FEES_REVERSAL
                VISA_RDR_FEE -> Value.VISA_RDR_FEE
                DISPUTE_FEES_REVERSAL -> Value.DISPUTE_FEES_REVERSAL
                DEFLECTION_FEES -> Value.DEFLECTION_FEES
                DEFLECTION_FEES_REVERSAL -> Value.DEFLECTION_FEES_REVERSAL
                RESERVE_HOLD -> Value.RESERVE_HOLD
                RESERVE_RELEASE -> Value.RESERVE_RELEASE
                MODERATION_FEES -> Value.MODERATION_FEES
                DODO_FIXED_FEE -> Value.DODO_FIXED_FEE
                INTERCHANGE_FEE -> Value.INTERCHANGE_FEE
                SCHEME_FEE -> Value.SCHEME_FEE
                OPENING_BALANCE -> Value.OPENING_BALANCE
                FEE_CREDIT -> Value.FEE_CREDIT
                CONNECTED_ACCOUNT_TRANSFER -> Value.CONNECTED_ACCOUNT_TRANSFER
                CONNECTED_ACCOUNT_TRANSFER_REVERSAL -> Value.CONNECTED_ACCOUNT_TRANSFER_REVERSAL
                CONNECTED_ACCOUNT_FEE -> Value.CONNECTED_ACCOUNT_FEE
                CONNECTED_ACCOUNT_FEE_REVERSAL -> Value.CONNECTED_ACCOUNT_FEE_REVERSAL
                CONNECTED_ACCOUNT_ONBOARDING_FEE -> Value.CONNECTED_ACCOUNT_ONBOARDING_FEE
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
                PAYMENT -> Known.PAYMENT
                REFUND -> Known.REFUND
                REFUND_REVERSAL -> Known.REFUND_REVERSAL
                DISPUTE -> Known.DISPUTE
                DISPUTE_REVERSAL -> Known.DISPUTE_REVERSAL
                TAX -> Known.TAX
                TAX_REVERSAL -> Known.TAX_REVERSAL
                PAYMENT_FEES -> Known.PAYMENT_FEES
                REFUND_FEES -> Known.REFUND_FEES
                REFUND_FEES_REVERSAL -> Known.REFUND_FEES_REVERSAL
                DISPUTE_FEES -> Known.DISPUTE_FEES
                PAYOUT -> Known.PAYOUT
                PAYOUT_FEES -> Known.PAYOUT_FEES
                PAYOUT_REVERSAL -> Known.PAYOUT_REVERSAL
                PAYOUT_FEES_REVERSAL -> Known.PAYOUT_FEES_REVERSAL
                DODO_CREDITS -> Known.DODO_CREDITS
                ADJUSTMENT -> Known.ADJUSTMENT
                CURRENCY_CONVERSION -> Known.CURRENCY_CONVERSION
                ABANDONED_CART_RECOVERY_FEE -> Known.ABANDONED_CART_RECOVERY_FEE
                DUNNING_FEES -> Known.DUNNING_FEES
                PAYMENT_RETRY_FEE -> Known.PAYMENT_RETRY_FEE
                BYOP_FEE -> Known.BYOP_FEE
                ETHOCA_FEES -> Known.ETHOCA_FEES
                ETHOCA_FEES_REVERSAL -> Known.ETHOCA_FEES_REVERSAL
                VISA_RDR_FEE -> Known.VISA_RDR_FEE
                DISPUTE_FEES_REVERSAL -> Known.DISPUTE_FEES_REVERSAL
                DEFLECTION_FEES -> Known.DEFLECTION_FEES
                DEFLECTION_FEES_REVERSAL -> Known.DEFLECTION_FEES_REVERSAL
                RESERVE_HOLD -> Known.RESERVE_HOLD
                RESERVE_RELEASE -> Known.RESERVE_RELEASE
                MODERATION_FEES -> Known.MODERATION_FEES
                DODO_FIXED_FEE -> Known.DODO_FIXED_FEE
                INTERCHANGE_FEE -> Known.INTERCHANGE_FEE
                SCHEME_FEE -> Known.SCHEME_FEE
                OPENING_BALANCE -> Known.OPENING_BALANCE
                FEE_CREDIT -> Known.FEE_CREDIT
                CONNECTED_ACCOUNT_TRANSFER -> Known.CONNECTED_ACCOUNT_TRANSFER
                CONNECTED_ACCOUNT_TRANSFER_REVERSAL -> Known.CONNECTED_ACCOUNT_TRANSFER_REVERSAL
                CONNECTED_ACCOUNT_FEE -> Known.CONNECTED_ACCOUNT_FEE
                CONNECTED_ACCOUNT_FEE_REVERSAL -> Known.CONNECTED_ACCOUNT_FEE_REVERSAL
                CONNECTED_ACCOUNT_ONBOARDING_FEE -> Known.CONNECTED_ACCOUNT_ONBOARDING_FEE
                else -> throw DodoPaymentsInvalidDataException("Unknown EventType: $value")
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
        fun validate(): EventType = apply {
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

            return other is EventType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BalanceRetrieveLedgerParams &&
            createdAtGte == other.createdAtGte &&
            createdAtLte == other.createdAtLte &&
            currency == other.currency &&
            eventType == other.eventType &&
            limit == other.limit &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            referenceObjectId == other.referenceObjectId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            createdAtGte,
            createdAtLte,
            currency,
            eventType,
            limit,
            pageNumber,
            pageSize,
            referenceObjectId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "BalanceRetrieveLedgerParams{createdAtGte=$createdAtGte, createdAtLte=$createdAtLte, currency=$currency, eventType=$eventType, limit=$limit, pageNumber=$pageNumber, pageSize=$pageSize, referenceObjectId=$referenceObjectId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
