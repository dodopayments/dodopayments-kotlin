// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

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
import java.util.Collections
import java.util.Objects

/** The full draft of a funnel. It replaces the stored draft. */
class UpsellFunnelDraft
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val offers: JsonField<List<UpsellDraftOffer>>,
    private val triggers: JsonField<List<UpsellFunnelTrigger>>,
    private val firstOffer: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("offers")
        @ExcludeMissing
        offers: JsonField<List<UpsellDraftOffer>> = JsonMissing.of(),
        @JsonProperty("triggers")
        @ExcludeMissing
        triggers: JsonField<List<UpsellFunnelTrigger>> = JsonMissing.of(),
        @JsonProperty("first_offer")
        @ExcludeMissing
        firstOffer: JsonField<String> = JsonMissing.of(),
    ) : this(offers, triggers, firstOffer, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun offers(): List<UpsellDraftOffer> = offers.getRequired("offers")

    /**
     * One or more products, or exactly one collection.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun triggers(): List<UpsellFunnelTrigger> = triggers.getRequired("triggers")

    /**
     * The key of the first offer. Necessary when the draft has offers.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun firstOffer(): String? = firstOffer.getNullable("first_offer")

    /**
     * Returns the raw JSON value of [offers].
     *
     * Unlike [offers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offers")
    @ExcludeMissing
    fun _offers(): JsonField<List<UpsellDraftOffer>> = offers

    /**
     * Returns the raw JSON value of [triggers].
     *
     * Unlike [triggers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("triggers")
    @ExcludeMissing
    fun _triggers(): JsonField<List<UpsellFunnelTrigger>> = triggers

    /**
     * Returns the raw JSON value of [firstOffer].
     *
     * Unlike [firstOffer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("first_offer") @ExcludeMissing fun _firstOffer(): JsonField<String> = firstOffer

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
         * Returns a mutable builder for constructing an instance of [UpsellFunnelDraft].
         *
         * The following fields are required:
         * ```kotlin
         * .offers()
         * .triggers()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellFunnelDraft]. */
    class Builder internal constructor() {

        private var offers: JsonField<MutableList<UpsellDraftOffer>>? = null
        private var triggers: JsonField<MutableList<UpsellFunnelTrigger>>? = null
        private var firstOffer: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellFunnelDraft: UpsellFunnelDraft) = apply {
            offers = upsellFunnelDraft.offers.map { it.toMutableList() }
            triggers = upsellFunnelDraft.triggers.map { it.toMutableList() }
            firstOffer = upsellFunnelDraft.firstOffer
            additionalProperties = upsellFunnelDraft.additionalProperties.toMutableMap()
        }

        fun offers(offers: List<UpsellDraftOffer>) = offers(JsonField.of(offers))

        /**
         * Sets [Builder.offers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offers] with a well-typed `List<UpsellDraftOffer>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun offers(offers: JsonField<List<UpsellDraftOffer>>) = apply {
            this.offers = offers.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellDraftOffer] to [offers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOffer(offer: UpsellDraftOffer) = apply {
            offers =
                (offers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("offers", it).add(offer)
                }
        }

        /** One or more products, or exactly one collection. */
        fun triggers(triggers: List<UpsellFunnelTrigger>) = triggers(JsonField.of(triggers))

        /**
         * Sets [Builder.triggers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.triggers] with a well-typed `List<UpsellFunnelTrigger>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun triggers(triggers: JsonField<List<UpsellFunnelTrigger>>) = apply {
            this.triggers = triggers.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellFunnelTrigger] to [triggers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTrigger(trigger: UpsellFunnelTrigger) = apply {
            triggers =
                (triggers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("triggers", it).add(trigger)
                }
        }

        /** The key of the first offer. Necessary when the draft has offers. */
        fun firstOffer(firstOffer: String?) = firstOffer(JsonField.ofNullable(firstOffer))

        /**
         * Sets [Builder.firstOffer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstOffer] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun firstOffer(firstOffer: JsonField<String>) = apply { this.firstOffer = firstOffer }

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
         * Returns an immutable instance of [UpsellFunnelDraft].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .offers()
         * .triggers()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellFunnelDraft =
            UpsellFunnelDraft(
                checkRequired("offers", offers).map { it.toImmutable() },
                checkRequired("triggers", triggers).map { it.toImmutable() },
                firstOffer,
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
    fun validate(): UpsellFunnelDraft = apply {
        if (validated) {
            return@apply
        }

        offers().forEach { it.validate() }
        triggers().forEach { it.validate() }
        firstOffer()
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
        (offers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (triggers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (firstOffer.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelDraft &&
            offers == other.offers &&
            triggers == other.triggers &&
            firstOffer == other.firstOffer &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(offers, triggers, firstOffer, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellFunnelDraft{offers=$offers, triggers=$triggers, firstOffer=$firstOffer, additionalProperties=$additionalProperties}"
}
