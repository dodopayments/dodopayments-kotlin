// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.me

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class MeCredential
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val allowedCidrs: JsonField<List<String>>,
    private val scopes: JsonField<List<String>>,
    private val type: JsonField<CredentialKind>,
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val expiresAt: JsonField<OffsetDateTime>,
    private val name: JsonField<String>,
    private val neverExpires: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("allowed_cidrs")
        @ExcludeMissing
        allowedCidrs: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("scopes") @ExcludeMissing scopes: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<CredentialKind> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("expires_at")
        @ExcludeMissing
        expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("never_expires")
        @ExcludeMissing
        neverExpires: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        allowedCidrs,
        scopes,
        type,
        id,
        createdAt,
        expiresAt,
        name,
        neverExpires,
        mutableMapOf(),
    )

    /**
     * The IP ranges that can use the credential. Empty means no IP limit.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun allowedCidrs(): List<String> = allowedCidrs.getRequired("allowed_cidrs")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun scopes(): List<String> = scopes.getRequired("scopes")

    /**
     * The kind of credential that a bearer token is.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): CredentialKind = type.getRequired("type")

    /**
     * The prefix of an API key, the grant ID of an OAuth token, or the token reference of a
     * workload token.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun id(): String? = id.getNullable("id")

    /**
     * Absent for an OAuth token and a workload token.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime? = createdAt.getNullable("created_at")

    /**
     * The time when the credential stops working.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun expiresAt(): OffsetDateTime? = expiresAt.getNullable("expires_at")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): String? = name.getNullable("name")

    /**
     * True for an API key with no chosen expiry. Absent for an OAuth token and a workload token.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun neverExpires(): Boolean? = neverExpires.getNullable("never_expires")

    /**
     * Returns the raw JSON value of [allowedCidrs].
     *
     * Unlike [allowedCidrs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allowed_cidrs")
    @ExcludeMissing
    fun _allowedCidrs(): JsonField<List<String>> = allowedCidrs

    /**
     * Returns the raw JSON value of [scopes].
     *
     * Unlike [scopes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scopes") @ExcludeMissing fun _scopes(): JsonField<List<String>> = scopes

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<CredentialKind> = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_at")
    @ExcludeMissing
    fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [neverExpires].
     *
     * Unlike [neverExpires], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("never_expires")
    @ExcludeMissing
    fun _neverExpires(): JsonField<Boolean> = neverExpires

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MeCredential].
         *
         * The following fields are required:
         * ```kotlin
         * .allowedCidrs()
         * .scopes()
         * .type()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [MeCredential]. */
    class Builder internal constructor() {

        private var allowedCidrs: JsonField<MutableList<String>>? = null
        private var scopes: JsonField<MutableList<String>>? = null
        private var type: JsonField<CredentialKind>? = null
        private var id: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var expiresAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var neverExpires: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(meCredential: MeCredential) = apply {
            allowedCidrs = meCredential.allowedCidrs.map { it.toMutableList() }
            scopes = meCredential.scopes.map { it.toMutableList() }
            type = meCredential.type
            id = meCredential.id
            createdAt = meCredential.createdAt
            expiresAt = meCredential.expiresAt
            name = meCredential.name
            neverExpires = meCredential.neverExpires
            additionalProperties = meCredential.additionalProperties.toMutableMap()
        }

        /** The IP ranges that can use the credential. Empty means no IP limit. */
        fun allowedCidrs(allowedCidrs: List<String>) = allowedCidrs(JsonField.of(allowedCidrs))

        /**
         * Sets [Builder.allowedCidrs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowedCidrs] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowedCidrs(allowedCidrs: JsonField<List<String>>) = apply {
            this.allowedCidrs = allowedCidrs.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [allowedCidrs].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllowedCidr(allowedCidr: String) = apply {
            allowedCidrs =
                (allowedCidrs ?: JsonField.of(mutableListOf())).also {
                    checkKnown("allowedCidrs", it).add(allowedCidr)
                }
        }

        fun scopes(scopes: List<String>) = scopes(JsonField.of(scopes))

        /**
         * Sets [Builder.scopes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scopes] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun scopes(scopes: JsonField<List<String>>) = apply {
            this.scopes = scopes.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [scopes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addScope(scope: String) = apply {
            scopes =
                (scopes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("scopes", it).add(scope)
                }
        }

        /** The kind of credential that a bearer token is. */
        fun type(type: CredentialKind) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [CredentialKind] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonField<CredentialKind>) = apply { this.type = type }

        /**
         * The prefix of an API key, the grant ID of an OAuth token, or the token reference of a
         * workload token.
         */
        fun id(id: String?) = id(JsonField.ofNullable(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Absent for an OAuth token and a workload token. */
        fun createdAt(createdAt: OffsetDateTime?) = createdAt(JsonField.ofNullable(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The time when the credential stops working. */
        fun expiresAt(expiresAt: OffsetDateTime?) = expiresAt(JsonField.ofNullable(expiresAt))

        /**
         * Sets [Builder.expiresAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply { this.expiresAt = expiresAt }

        fun name(name: String?) = name(JsonField.ofNullable(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * True for an API key with no chosen expiry. Absent for an OAuth token and a workload
         * token.
         */
        fun neverExpires(neverExpires: Boolean?) = neverExpires(JsonField.ofNullable(neverExpires))

        /**
         * Alias for [Builder.neverExpires].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun neverExpires(neverExpires: Boolean) = neverExpires(neverExpires as Boolean?)

        /**
         * Sets [Builder.neverExpires] to an arbitrary JSON value.
         *
         * You should usually call [Builder.neverExpires] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun neverExpires(neverExpires: JsonField<Boolean>) = apply {
            this.neverExpires = neverExpires
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [MeCredential].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .allowedCidrs()
         * .scopes()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MeCredential =
            MeCredential(
                checkRequired("allowedCidrs", allowedCidrs).map { it.toImmutable() },
                checkRequired("scopes", scopes).map { it.toImmutable() },
                checkRequired("type", type),
                id,
                createdAt,
                expiresAt,
                name,
                neverExpires,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): MeCredential = apply {
        if (validated) {
            return@apply
        }

        allowedCidrs()
        scopes()
        type().validate()
        id()
        createdAt()
        expiresAt()
        name()
        neverExpires()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    internal fun validity(): Int =
        (allowedCidrs.asKnown()?.size ?: 0) +
            (scopes.asKnown()?.size ?: 0) +
            (type.asKnown()?.validity() ?: 0) +
            (if (id.asKnown() == null) 0 else 1) +
            (if (createdAt.asKnown() == null) 0 else 1) +
            (if (expiresAt.asKnown() == null) 0 else 1) +
            (if (name.asKnown() == null) 0 else 1) +
            (if (neverExpires.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MeCredential &&
            allowedCidrs == other.allowedCidrs &&
            scopes == other.scopes &&
            type == other.type &&
            id == other.id &&
            createdAt == other.createdAt &&
            expiresAt == other.expiresAt &&
            name == other.name &&
            neverExpires == other.neverExpires &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            allowedCidrs,
            scopes,
            type,
            id,
            createdAt,
            expiresAt,
            name,
            neverExpires,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MeCredential{allowedCidrs=$allowedCidrs, scopes=$scopes, type=$type, id=$id, createdAt=$createdAt, expiresAt=$expiresAt, name=$name, neverExpires=$neverExpires, additionalProperties=$additionalProperties}"
}
