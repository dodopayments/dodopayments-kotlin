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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

class UpsellFunnelVersion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val offers: JsonField<List<UpsellOffer>>,
    private val triggers: JsonField<List<UpsellFunnelTrigger>>,
    private val versionNo: JsonField<Int>,
    private val firstOffer: JsonField<String>,
    private val publishedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("offers")
        @ExcludeMissing
        offers: JsonField<List<UpsellOffer>> = JsonMissing.of(),
        @JsonProperty("triggers")
        @ExcludeMissing
        triggers: JsonField<List<UpsellFunnelTrigger>> = JsonMissing.of(),
        @JsonProperty("version_no") @ExcludeMissing versionNo: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("first_offer")
        @ExcludeMissing
        firstOffer: JsonField<String> = JsonMissing.of(),
        @JsonProperty("published_at")
        @ExcludeMissing
        publishedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(id, offers, triggers, versionNo, firstOffer, publishedAt, mutableMapOf())

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun offers(): List<UpsellOffer> = offers.getRequired("offers")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun triggers(): List<UpsellFunnelTrigger> = triggers.getRequired("triggers")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun versionNo(): Int = versionNo.getRequired("version_no")

    /**
     * The ID of the first offer.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun firstOffer(): String? = firstOffer.getNullable("first_offer")

    /**
     * `null` for a draft.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun publishedAt(): OffsetDateTime? = publishedAt.getNullable("published_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [offers].
     *
     * Unlike [offers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offers") @ExcludeMissing fun _offers(): JsonField<List<UpsellOffer>> = offers

    /**
     * Returns the raw JSON value of [triggers].
     *
     * Unlike [triggers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("triggers")
    @ExcludeMissing
    fun _triggers(): JsonField<List<UpsellFunnelTrigger>> = triggers

    /**
     * Returns the raw JSON value of [versionNo].
     *
     * Unlike [versionNo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version_no") @ExcludeMissing fun _versionNo(): JsonField<Int> = versionNo

    /**
     * Returns the raw JSON value of [firstOffer].
     *
     * Unlike [firstOffer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("first_offer") @ExcludeMissing fun _firstOffer(): JsonField<String> = firstOffer

    /**
     * Returns the raw JSON value of [publishedAt].
     *
     * Unlike [publishedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("published_at")
    @ExcludeMissing
    fun _publishedAt(): JsonField<OffsetDateTime> = publishedAt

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
         * Returns a mutable builder for constructing an instance of [UpsellFunnelVersion].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .offers()
         * .triggers()
         * .versionNo()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellFunnelVersion]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var offers: JsonField<MutableList<UpsellOffer>>? = null
        private var triggers: JsonField<MutableList<UpsellFunnelTrigger>>? = null
        private var versionNo: JsonField<Int>? = null
        private var firstOffer: JsonField<String> = JsonMissing.of()
        private var publishedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellFunnelVersion: UpsellFunnelVersion) = apply {
            id = upsellFunnelVersion.id
            offers = upsellFunnelVersion.offers.map { it.toMutableList() }
            triggers = upsellFunnelVersion.triggers.map { it.toMutableList() }
            versionNo = upsellFunnelVersion.versionNo
            firstOffer = upsellFunnelVersion.firstOffer
            publishedAt = upsellFunnelVersion.publishedAt
            additionalProperties = upsellFunnelVersion.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun offers(offers: List<UpsellOffer>) = offers(JsonField.of(offers))

        /**
         * Sets [Builder.offers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offers] with a well-typed `List<UpsellOffer>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun offers(offers: JsonField<List<UpsellOffer>>) = apply {
            this.offers = offers.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellOffer] to [offers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOffer(offer: UpsellOffer) = apply {
            offers =
                (offers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("offers", it).add(offer)
                }
        }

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

        fun versionNo(versionNo: Int) = versionNo(JsonField.of(versionNo))

        /**
         * Sets [Builder.versionNo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.versionNo] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun versionNo(versionNo: JsonField<Int>) = apply { this.versionNo = versionNo }

        /** The ID of the first offer. */
        fun firstOffer(firstOffer: String?) = firstOffer(JsonField.ofNullable(firstOffer))

        /**
         * Sets [Builder.firstOffer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstOffer] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun firstOffer(firstOffer: JsonField<String>) = apply { this.firstOffer = firstOffer }

        /** `null` for a draft. */
        fun publishedAt(publishedAt: OffsetDateTime?) =
            publishedAt(JsonField.ofNullable(publishedAt))

        /**
         * Sets [Builder.publishedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.publishedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun publishedAt(publishedAt: JsonField<OffsetDateTime>) = apply {
            this.publishedAt = publishedAt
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
         * Returns an immutable instance of [UpsellFunnelVersion].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .offers()
         * .triggers()
         * .versionNo()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellFunnelVersion =
            UpsellFunnelVersion(
                checkRequired("id", id),
                checkRequired("offers", offers).map { it.toImmutable() },
                checkRequired("triggers", triggers).map { it.toImmutable() },
                checkRequired("versionNo", versionNo),
                firstOffer,
                publishedAt,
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
    fun validate(): UpsellFunnelVersion = apply {
        if (validated) {
            return@apply
        }

        id()
        offers().forEach { it.validate() }
        triggers().forEach { it.validate() }
        versionNo()
        firstOffer()
        publishedAt()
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
        (if (id.asKnown() == null) 0 else 1) +
            (offers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (triggers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (versionNo.asKnown() == null) 0 else 1) +
            (if (firstOffer.asKnown() == null) 0 else 1) +
            (if (publishedAt.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelVersion &&
            id == other.id &&
            offers == other.offers &&
            triggers == other.triggers &&
            versionNo == other.versionNo &&
            firstOffer == other.firstOffer &&
            publishedAt == other.publishedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, offers, triggers, versionNo, firstOffer, publishedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellFunnelVersion{id=$id, offers=$offers, triggers=$triggers, versionNo=$versionNo, firstOffer=$firstOffer, publishedAt=$publishedAt, additionalProperties=$additionalProperties}"
}
