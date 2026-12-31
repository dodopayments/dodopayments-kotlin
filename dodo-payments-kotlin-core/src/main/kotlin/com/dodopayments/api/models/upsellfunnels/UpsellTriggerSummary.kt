// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

class UpsellTriggerSummary
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val refId: JsonField<String>,
    private val scope: JsonField<UpsellTriggerScope>,
    private val name: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("ref_id") @ExcludeMissing refId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("scope")
        @ExcludeMissing
        scope: JsonField<UpsellTriggerScope> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
    ) : this(refId, scope, name, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun refId(): String = refId.getRequired("ref_id")

    /**
     * The kind of item that `ref_id` of a trigger names.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun scope(): UpsellTriggerScope = scope.getRequired("scope")

    /**
     * The name of the product or of the collection.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): String? = name.getNullable("name")

    /**
     * Returns the raw JSON value of [refId].
     *
     * Unlike [refId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ref_id") @ExcludeMissing fun _refId(): JsonField<String> = refId

    /**
     * Returns the raw JSON value of [scope].
     *
     * Unlike [scope], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<UpsellTriggerScope> = scope

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
         * Returns a mutable builder for constructing an instance of [UpsellTriggerSummary].
         *
         * The following fields are required:
         * ```kotlin
         * .refId()
         * .scope()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellTriggerSummary]. */
    class Builder internal constructor() {

        private var refId: JsonField<String>? = null
        private var scope: JsonField<UpsellTriggerScope>? = null
        private var name: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellTriggerSummary: UpsellTriggerSummary) = apply {
            refId = upsellTriggerSummary.refId
            scope = upsellTriggerSummary.scope
            name = upsellTriggerSummary.name
            additionalProperties = upsellTriggerSummary.additionalProperties.toMutableMap()
        }

        fun refId(refId: String) = refId(JsonField.of(refId))

        /**
         * Sets [Builder.refId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.refId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun refId(refId: JsonField<String>) = apply { this.refId = refId }

        /** The kind of item that `ref_id` of a trigger names. */
        fun scope(scope: UpsellTriggerScope) = scope(JsonField.of(scope))

        /**
         * Sets [Builder.scope] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scope] with a well-typed [UpsellTriggerScope] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun scope(scope: JsonField<UpsellTriggerScope>) = apply { this.scope = scope }

        /** The name of the product or of the collection. */
        fun name(name: String?) = name(JsonField.ofNullable(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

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
         * Returns an immutable instance of [UpsellTriggerSummary].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .refId()
         * .scope()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellTriggerSummary =
            UpsellTriggerSummary(
                checkRequired("refId", refId),
                checkRequired("scope", scope),
                name,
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
    fun validate(): UpsellTriggerSummary = apply {
        if (validated) {
            return@apply
        }

        refId()
        scope().validate()
        name()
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
        (if (refId.asKnown() == null) 0 else 1) +
            (scope.asKnown()?.validity() ?: 0) +
            (if (name.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellTriggerSummary &&
            refId == other.refId &&
            scope == other.scope &&
            name == other.name &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(refId, scope, name, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellTriggerSummary{refId=$refId, scope=$scope, name=$name, additionalProperties=$additionalProperties}"
}
