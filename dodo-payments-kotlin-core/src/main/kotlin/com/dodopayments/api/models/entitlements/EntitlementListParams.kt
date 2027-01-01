// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.entitlements

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import java.util.Objects

/** GET /entitlements */
class EntitlementListParams
private constructor(
    private val integrationType: IntegrationType?,
    private val locale: String?,
    private val pageNumber: Int?,
    private val pageSize: Int?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Filter by integration type */
    fun integrationType(): IntegrationType? = integrationType

    /**
     * Shows the translated name, description and unit of the catalog entities in this locale. The
     * value must be a code from `GET /locales`, for example `fr`. A field with no translation, an
     * unknown code, or no code shows the base text.
     *
     * Do not send a text from a localized response back in a create or update request. The base
     * text then changes to the translated text.
     */
    fun locale(): String? = locale

    /** Page number (default 0) */
    fun pageNumber(): Int? = pageNumber

    /** Page size (default 10, max 100) */
    fun pageSize(): Int? = pageSize

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): EntitlementListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [EntitlementListParams]. */
        fun builder() = Builder()
    }

    /** A builder for [EntitlementListParams]. */
    class Builder internal constructor() {

        private var integrationType: IntegrationType? = null
        private var locale: String? = null
        private var pageNumber: Int? = null
        private var pageSize: Int? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(entitlementListParams: EntitlementListParams) = apply {
            integrationType = entitlementListParams.integrationType
            locale = entitlementListParams.locale
            pageNumber = entitlementListParams.pageNumber
            pageSize = entitlementListParams.pageSize
            additionalHeaders = entitlementListParams.additionalHeaders.toBuilder()
            additionalQueryParams = entitlementListParams.additionalQueryParams.toBuilder()
        }

        /** Filter by integration type */
        fun integrationType(integrationType: IntegrationType?) = apply {
            this.integrationType = integrationType
        }

        /**
         * Shows the translated name, description and unit of the catalog entities in this locale.
         * The value must be a code from `GET /locales`, for example `fr`. A field with no
         * translation, an unknown code, or no code shows the base text.
         *
         * Do not send a text from a localized response back in a create or update request. The base
         * text then changes to the translated text.
         */
        fun locale(locale: String?) = apply { this.locale = locale }

        /** Page number (default 0) */
        fun pageNumber(pageNumber: Int?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Int) = pageNumber(pageNumber as Int?)

        /** Page size (default 10, max 100) */
        fun pageSize(pageSize: Int?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Int) = pageSize(pageSize as Int?)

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
         * Returns an immutable instance of [EntitlementListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): EntitlementListParams =
            EntitlementListParams(
                integrationType,
                locale,
                pageNumber,
                pageSize,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                integrationType?.let { put("integration_type", it.toString()) }
                locale?.let { put("locale", it) }
                pageNumber?.let { put("page_number", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** Filter by integration type */
    class IntegrationType @JsonCreator private constructor(private val value: JsonField<String>) :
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

            val DISCORD = of("discord")

            val TELEGRAM = of("telegram")

            val GITHUB = of("github")

            val FIGMA = of("figma")

            val FRAMER = of("framer")

            val NOTION = of("notion")

            val DIGITAL_FILES = of("digital_files")

            val LICENSE_KEY = of("license_key")

            val FEATURE_FLAG = of("feature_flag")

            fun of(value: String) = IntegrationType(JsonField.of(value))
        }

        /** An enum containing [IntegrationType]'s known values. */
        enum class Known {
            DISCORD,
            TELEGRAM,
            GITHUB,
            FIGMA,
            FRAMER,
            NOTION,
            DIGITAL_FILES,
            LICENSE_KEY,
            FEATURE_FLAG,
        }

        /**
         * An enum containing [IntegrationType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [IntegrationType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISCORD,
            TELEGRAM,
            GITHUB,
            FIGMA,
            FRAMER,
            NOTION,
            DIGITAL_FILES,
            LICENSE_KEY,
            FEATURE_FLAG,
            /**
             * An enum member indicating that [IntegrationType] was instantiated with an unknown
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
                DISCORD -> Value.DISCORD
                TELEGRAM -> Value.TELEGRAM
                GITHUB -> Value.GITHUB
                FIGMA -> Value.FIGMA
                FRAMER -> Value.FRAMER
                NOTION -> Value.NOTION
                DIGITAL_FILES -> Value.DIGITAL_FILES
                LICENSE_KEY -> Value.LICENSE_KEY
                FEATURE_FLAG -> Value.FEATURE_FLAG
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
                DISCORD -> Known.DISCORD
                TELEGRAM -> Known.TELEGRAM
                GITHUB -> Known.GITHUB
                FIGMA -> Known.FIGMA
                FRAMER -> Known.FRAMER
                NOTION -> Known.NOTION
                DIGITAL_FILES -> Known.DIGITAL_FILES
                LICENSE_KEY -> Known.LICENSE_KEY
                FEATURE_FLAG -> Known.FEATURE_FLAG
                else -> throw DodoPaymentsInvalidDataException("Unknown IntegrationType: $value")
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
        fun validate(): IntegrationType = apply {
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

            return other is IntegrationType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EntitlementListParams &&
            integrationType == other.integrationType &&
            locale == other.locale &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            integrationType,
            locale,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "EntitlementListParams{integrationType=$integrationType, locale=$locale, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
