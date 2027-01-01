// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.auditlogs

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

/** Gives one page of the Audit Log of the business in the mode of the API key, newest first. */
class AuditLogListParams
private constructor(
    private val action: List<String>?,
    private val actorType: List<ActorType>?,
    private val actorUserId: List<String>?,
    private val category: List<String>?,
    private val createdAtGte: OffsetDateTime?,
    private val createdAtLte: OffsetDateTime?,
    private val credentialId: List<String>?,
    private val cursor: String?,
    private val customerEmail: String?,
    private val httpMethod: List<String>?,
    private val ipAddress: String?,
    private val pageSize: Int?,
    private val search: String?,
    private val status: List<Status>?,
    private val surface: List<Surface>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** A maximum of 50 values, each with a maximum of 256 characters. */
    fun action(): List<String>? = action

    /** A maximum of 50 values. */
    fun actorType(): List<ActorType>? = actorType

    /** A maximum of 50 values, each with a maximum of 256 characters. */
    fun actorUserId(): List<String>? = actorUserId

    /** A maximum of 50 values, each with a maximum of 256 characters. */
    fun category(): List<String>? = category

    /**
     * Only the entries at this time or later, in UTC. The default is 30 days before
     * `created_at_lte`.
     */
    fun createdAtGte(): OffsetDateTime? = createdAtGte

    /** Only the entries at this time or before, in UTC. The default is the current time. */
    fun createdAtLte(): OffsetDateTime? = createdAtLte

    /** A maximum of 50 values, each with a maximum of 256 characters. */
    fun credentialId(): List<String>? = credentialId

    /** The `next_cursor` value of the page before. */
    fun cursor(): String? = cursor

    /** Only the entries of the customer with this email. A maximum of 256 characters. */
    fun customerEmail(): String? = customerEmail

    /** For example `POST`. A maximum of 50 values, each with a maximum of 256 characters. */
    fun httpMethod(): List<String>? = httpMethod

    /** A maximum of 256 characters. */
    fun ipAddress(): String? = ipAddress

    /** From 1 to 100. The default is 50. */
    fun pageSize(): Int? = pageSize

    /** An object ID or a request ID, with a maximum of 256 characters. */
    fun search(): String? = search

    /** A maximum of 50 values. */
    fun status(): List<Status>? = status

    /** A maximum of 50 values. */
    fun surface(): List<Surface>? = surface

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): AuditLogListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [AuditLogListParams]. */
        fun builder() = Builder()
    }

    /** A builder for [AuditLogListParams]. */
    class Builder internal constructor() {

        private var action: MutableList<String>? = null
        private var actorType: MutableList<ActorType>? = null
        private var actorUserId: MutableList<String>? = null
        private var category: MutableList<String>? = null
        private var createdAtGte: OffsetDateTime? = null
        private var createdAtLte: OffsetDateTime? = null
        private var credentialId: MutableList<String>? = null
        private var cursor: String? = null
        private var customerEmail: String? = null
        private var httpMethod: MutableList<String>? = null
        private var ipAddress: String? = null
        private var pageSize: Int? = null
        private var search: String? = null
        private var status: MutableList<Status>? = null
        private var surface: MutableList<Surface>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(auditLogListParams: AuditLogListParams) = apply {
            action = auditLogListParams.action?.toMutableList()
            actorType = auditLogListParams.actorType?.toMutableList()
            actorUserId = auditLogListParams.actorUserId?.toMutableList()
            category = auditLogListParams.category?.toMutableList()
            createdAtGte = auditLogListParams.createdAtGte
            createdAtLte = auditLogListParams.createdAtLte
            credentialId = auditLogListParams.credentialId?.toMutableList()
            cursor = auditLogListParams.cursor
            customerEmail = auditLogListParams.customerEmail
            httpMethod = auditLogListParams.httpMethod?.toMutableList()
            ipAddress = auditLogListParams.ipAddress
            pageSize = auditLogListParams.pageSize
            search = auditLogListParams.search
            status = auditLogListParams.status?.toMutableList()
            surface = auditLogListParams.surface?.toMutableList()
            additionalHeaders = auditLogListParams.additionalHeaders.toBuilder()
            additionalQueryParams = auditLogListParams.additionalQueryParams.toBuilder()
        }

        /** A maximum of 50 values, each with a maximum of 256 characters. */
        fun action(action: List<String>?) = apply { this.action = action?.toMutableList() }

        /**
         * Adds a single [String] to [Builder.action].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAction(action: String) = apply {
            this.action = (this.action ?: mutableListOf()).apply { add(action) }
        }

        /** A maximum of 50 values. */
        fun actorType(actorType: List<ActorType>?) = apply {
            this.actorType = actorType?.toMutableList()
        }

        /**
         * Adds a single [ActorType] to [Builder.actorType].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addActorType(actorType: ActorType) = apply {
            this.actorType = (this.actorType ?: mutableListOf()).apply { add(actorType) }
        }

        /** A maximum of 50 values, each with a maximum of 256 characters. */
        fun actorUserId(actorUserId: List<String>?) = apply {
            this.actorUserId = actorUserId?.toMutableList()
        }

        /**
         * Adds a single [String] to [Builder.actorUserId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addActorUserId(actorUserId: String) = apply {
            this.actorUserId = (this.actorUserId ?: mutableListOf()).apply { add(actorUserId) }
        }

        /** A maximum of 50 values, each with a maximum of 256 characters. */
        fun category(category: List<String>?) = apply { this.category = category?.toMutableList() }

        /**
         * Adds a single [String] to [Builder.category].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCategory(category: String) = apply {
            this.category = (this.category ?: mutableListOf()).apply { add(category) }
        }

        /**
         * Only the entries at this time or later, in UTC. The default is 30 days before
         * `created_at_lte`.
         */
        fun createdAtGte(createdAtGte: OffsetDateTime?) = apply { this.createdAtGte = createdAtGte }

        /** Only the entries at this time or before, in UTC. The default is the current time. */
        fun createdAtLte(createdAtLte: OffsetDateTime?) = apply { this.createdAtLte = createdAtLte }

        /** A maximum of 50 values, each with a maximum of 256 characters. */
        fun credentialId(credentialId: List<String>?) = apply {
            this.credentialId = credentialId?.toMutableList()
        }

        /**
         * Adds a single [String] to [Builder.credentialId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCredentialId(credentialId: String) = apply {
            this.credentialId = (this.credentialId ?: mutableListOf()).apply { add(credentialId) }
        }

        /** The `next_cursor` value of the page before. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Only the entries of the customer with this email. A maximum of 256 characters. */
        fun customerEmail(customerEmail: String?) = apply { this.customerEmail = customerEmail }

        /** For example `POST`. A maximum of 50 values, each with a maximum of 256 characters. */
        fun httpMethod(httpMethod: List<String>?) = apply {
            this.httpMethod = httpMethod?.toMutableList()
        }

        /**
         * Adds a single [String] to [Builder.httpMethod].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addHttpMethod(httpMethod: String) = apply {
            this.httpMethod = (this.httpMethod ?: mutableListOf()).apply { add(httpMethod) }
        }

        /** A maximum of 256 characters. */
        fun ipAddress(ipAddress: String?) = apply { this.ipAddress = ipAddress }

        /** From 1 to 100. The default is 50. */
        fun pageSize(pageSize: Int?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Int) = pageSize(pageSize as Int?)

        /** An object ID or a request ID, with a maximum of 256 characters. */
        fun search(search: String?) = apply { this.search = search }

        /** A maximum of 50 values. */
        fun status(status: List<Status>?) = apply { this.status = status?.toMutableList() }

        /**
         * Adds a single [Status] to [Builder.status].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStatus(status: Status) = apply {
            this.status = (this.status ?: mutableListOf()).apply { add(status) }
        }

        /** A maximum of 50 values. */
        fun surface(surface: List<Surface>?) = apply { this.surface = surface?.toMutableList() }

        /**
         * Adds a single [Surface] to [Builder.surface].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSurface(surface: Surface) = apply {
            this.surface = (this.surface ?: mutableListOf()).apply { add(surface) }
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
         * Returns an immutable instance of [AuditLogListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AuditLogListParams =
            AuditLogListParams(
                action?.toImmutable(),
                actorType?.toImmutable(),
                actorUserId?.toImmutable(),
                category?.toImmutable(),
                createdAtGte,
                createdAtLte,
                credentialId?.toImmutable(),
                cursor,
                customerEmail,
                httpMethod?.toImmutable(),
                ipAddress,
                pageSize,
                search,
                status?.toImmutable(),
                surface?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                action?.forEach { put("action", it) }
                actorType?.forEach { put("actor_type", it.toString()) }
                actorUserId?.forEach { put("actor_user_id", it) }
                category?.forEach { put("category", it) }
                createdAtGte?.let {
                    put("created_at_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdAtLte?.let {
                    put("created_at_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                credentialId?.forEach { put("credential_id", it) }
                cursor?.let { put("cursor", it) }
                customerEmail?.let { put("customer_email", it) }
                httpMethod?.forEach { put("http_method", it) }
                ipAddress?.let { put("ip_address", it) }
                pageSize?.let { put("page_size", it.toString()) }
                search?.let { put("search", it) }
                status?.forEach { put("status", it.toString()) }
                surface?.forEach { put("surface", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** The type of the Actor of an Audit Entry. */
    class ActorType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            val MERCHANT_USER = of("merchant_user")

            val API_KEY = of("api_key")

            val OAUTH_CLIENT = of("oauth_client")

            val CUSTOMER = of("customer")

            val DODO_TEAM = of("dodo_team")

            val SYSTEM = of("system")

            val CONNECTED_ACCOUNT = of("connected_account")

            fun of(value: String) = ActorType(JsonField.of(value))
        }

        /** An enum containing [ActorType]'s known values. */
        enum class Known {
            MERCHANT_USER,
            API_KEY,
            OAUTH_CLIENT,
            CUSTOMER,
            DODO_TEAM,
            SYSTEM,
            CONNECTED_ACCOUNT,
        }

        /**
         * An enum containing [ActorType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ActorType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MERCHANT_USER,
            API_KEY,
            OAUTH_CLIENT,
            CUSTOMER,
            DODO_TEAM,
            SYSTEM,
            CONNECTED_ACCOUNT,
            /**
             * An enum member indicating that [ActorType] was instantiated with an unknown value.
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
                MERCHANT_USER -> Value.MERCHANT_USER
                API_KEY -> Value.API_KEY
                OAUTH_CLIENT -> Value.OAUTH_CLIENT
                CUSTOMER -> Value.CUSTOMER
                DODO_TEAM -> Value.DODO_TEAM
                SYSTEM -> Value.SYSTEM
                CONNECTED_ACCOUNT -> Value.CONNECTED_ACCOUNT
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
                MERCHANT_USER -> Known.MERCHANT_USER
                API_KEY -> Known.API_KEY
                OAUTH_CLIENT -> Known.OAUTH_CLIENT
                CUSTOMER -> Known.CUSTOMER
                DODO_TEAM -> Known.DODO_TEAM
                SYSTEM -> Known.SYSTEM
                CONNECTED_ACCOUNT -> Known.CONNECTED_ACCOUNT
                else -> throw DodoPaymentsInvalidDataException("Unknown ActorType: $value")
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
        fun validate(): ActorType = apply {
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

            return other is ActorType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The status that a read shows. The table stores `interrupted` as `pending`. */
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

            val SUCCEEDED = of("succeeded")

            val FAILED = of("failed")

            val INTERRUPTED = of("interrupted")

            fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            SUCCEEDED,
            FAILED,
            INTERRUPTED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            SUCCEEDED,
            FAILED,
            INTERRUPTED,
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
                SUCCEEDED -> Value.SUCCEEDED
                FAILED -> Value.FAILED
                INTERRUPTED -> Value.INTERRUPTED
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
                SUCCEEDED -> Known.SUCCEEDED
                FAILED -> Known.FAILED
                INTERRUPTED -> Known.INTERRUPTED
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

    /** The Surface of an Audit Entry. */
    class Surface @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            val DASHBOARD = of("dashboard")

            val API = of("api")

            val MCP = of("mcp")

            val SENTRA = of("sentra")

            val CUSTOMER_PORTAL = of("customer_portal")

            val DODO_INTERNAL = of("dodo_internal")

            val SYSTEM = of("system")

            val CONNECTED_ACCOUNT_PORTAL = of("connected_account_portal")

            fun of(value: String) = Surface(JsonField.of(value))
        }

        /** An enum containing [Surface]'s known values. */
        enum class Known {
            DASHBOARD,
            API,
            MCP,
            SENTRA,
            CUSTOMER_PORTAL,
            DODO_INTERNAL,
            SYSTEM,
            CONNECTED_ACCOUNT_PORTAL,
        }

        /**
         * An enum containing [Surface]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Surface] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DASHBOARD,
            API,
            MCP,
            SENTRA,
            CUSTOMER_PORTAL,
            DODO_INTERNAL,
            SYSTEM,
            CONNECTED_ACCOUNT_PORTAL,
            /** An enum member indicating that [Surface] was instantiated with an unknown value. */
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
                DASHBOARD -> Value.DASHBOARD
                API -> Value.API
                MCP -> Value.MCP
                SENTRA -> Value.SENTRA
                CUSTOMER_PORTAL -> Value.CUSTOMER_PORTAL
                DODO_INTERNAL -> Value.DODO_INTERNAL
                SYSTEM -> Value.SYSTEM
                CONNECTED_ACCOUNT_PORTAL -> Value.CONNECTED_ACCOUNT_PORTAL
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
                DASHBOARD -> Known.DASHBOARD
                API -> Known.API
                MCP -> Known.MCP
                SENTRA -> Known.SENTRA
                CUSTOMER_PORTAL -> Known.CUSTOMER_PORTAL
                DODO_INTERNAL -> Known.DODO_INTERNAL
                SYSTEM -> Known.SYSTEM
                CONNECTED_ACCOUNT_PORTAL -> Known.CONNECTED_ACCOUNT_PORTAL
                else -> throw DodoPaymentsInvalidDataException("Unknown Surface: $value")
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
        fun validate(): Surface = apply {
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

            return other is Surface && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuditLogListParams &&
            action == other.action &&
            actorType == other.actorType &&
            actorUserId == other.actorUserId &&
            category == other.category &&
            createdAtGte == other.createdAtGte &&
            createdAtLte == other.createdAtLte &&
            credentialId == other.credentialId &&
            cursor == other.cursor &&
            customerEmail == other.customerEmail &&
            httpMethod == other.httpMethod &&
            ipAddress == other.ipAddress &&
            pageSize == other.pageSize &&
            search == other.search &&
            status == other.status &&
            surface == other.surface &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            action,
            actorType,
            actorUserId,
            category,
            createdAtGte,
            createdAtLte,
            credentialId,
            cursor,
            customerEmail,
            httpMethod,
            ipAddress,
            pageSize,
            search,
            status,
            surface,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AuditLogListParams{action=$action, actorType=$actorType, actorUserId=$actorUserId, category=$category, createdAtGte=$createdAtGte, createdAtLte=$createdAtLte, credentialId=$credentialId, cursor=$cursor, customerEmail=$customerEmail, httpMethod=$httpMethod, ipAddress=$ipAddress, pageSize=$pageSize, search=$search, status=$status, surface=$surface, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
