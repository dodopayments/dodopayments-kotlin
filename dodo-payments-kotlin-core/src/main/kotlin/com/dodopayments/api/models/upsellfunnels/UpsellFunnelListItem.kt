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

/**
 * `triggers` and `offer_count` come from the live version, or from the draft of a funnel that is
 * not live.
 */
class UpsellFunnelListItem
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val hasDraft: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val offerCount: JsonField<Long>,
    private val status: JsonField<UpsellFunnelStatus>,
    private val triggers: JsonField<List<UpsellTriggerSummary>>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val liveVersionId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("has_draft") @ExcludeMissing hasDraft: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("offer_count") @ExcludeMissing offerCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<UpsellFunnelStatus> = JsonMissing.of(),
        @JsonProperty("triggers")
        @ExcludeMissing
        triggers: JsonField<List<UpsellTriggerSummary>> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("live_version_id")
        @ExcludeMissing
        liveVersionId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        hasDraft,
        name,
        offerCount,
        status,
        triggers,
        updatedAt,
        liveVersionId,
        mutableMapOf(),
    )

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * For a live funnel, `true` means that it has changes to publish. Always `true` for a funnel
     * that is not live.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun hasDraft(): Boolean = hasDraft.getRequired("has_draft")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun offerCount(): Long = offerCount.getRequired("offer_count")

    /**
     * The status of an upsell funnel. Only a live funnel shows offers.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): UpsellFunnelStatus = status.getRequired("status")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun triggers(): List<UpsellTriggerSummary> = triggers.getRequired("triggers")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun liveVersionId(): String? = liveVersionId.getNullable("live_version_id")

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
     * Returns the raw JSON value of [hasDraft].
     *
     * Unlike [hasDraft], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_draft") @ExcludeMissing fun _hasDraft(): JsonField<Boolean> = hasDraft

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [offerCount].
     *
     * Unlike [offerCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offer_count") @ExcludeMissing fun _offerCount(): JsonField<Long> = offerCount

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<UpsellFunnelStatus> = status

    /**
     * Returns the raw JSON value of [triggers].
     *
     * Unlike [triggers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("triggers")
    @ExcludeMissing
    fun _triggers(): JsonField<List<UpsellTriggerSummary>> = triggers

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [liveVersionId].
     *
     * Unlike [liveVersionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("live_version_id")
    @ExcludeMissing
    fun _liveVersionId(): JsonField<String> = liveVersionId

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
         * Returns a mutable builder for constructing an instance of [UpsellFunnelListItem].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .hasDraft()
         * .name()
         * .offerCount()
         * .status()
         * .triggers()
         * .updatedAt()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellFunnelListItem]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var hasDraft: JsonField<Boolean>? = null
        private var name: JsonField<String>? = null
        private var offerCount: JsonField<Long>? = null
        private var status: JsonField<UpsellFunnelStatus>? = null
        private var triggers: JsonField<MutableList<UpsellTriggerSummary>>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var liveVersionId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellFunnelListItem: UpsellFunnelListItem) = apply {
            id = upsellFunnelListItem.id
            createdAt = upsellFunnelListItem.createdAt
            hasDraft = upsellFunnelListItem.hasDraft
            name = upsellFunnelListItem.name
            offerCount = upsellFunnelListItem.offerCount
            status = upsellFunnelListItem.status
            triggers = upsellFunnelListItem.triggers.map { it.toMutableList() }
            updatedAt = upsellFunnelListItem.updatedAt
            liveVersionId = upsellFunnelListItem.liveVersionId
            additionalProperties = upsellFunnelListItem.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * For a live funnel, `true` means that it has changes to publish. Always `true` for a
         * funnel that is not live.
         */
        fun hasDraft(hasDraft: Boolean) = hasDraft(JsonField.of(hasDraft))

        /**
         * Sets [Builder.hasDraft] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasDraft] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun hasDraft(hasDraft: JsonField<Boolean>) = apply { this.hasDraft = hasDraft }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun offerCount(offerCount: Long) = offerCount(JsonField.of(offerCount))

        /**
         * Sets [Builder.offerCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offerCount] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun offerCount(offerCount: JsonField<Long>) = apply { this.offerCount = offerCount }

        /** The status of an upsell funnel. Only a live funnel shows offers. */
        fun status(status: UpsellFunnelStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [UpsellFunnelStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<UpsellFunnelStatus>) = apply { this.status = status }

        fun triggers(triggers: List<UpsellTriggerSummary>) = triggers(JsonField.of(triggers))

        /**
         * Sets [Builder.triggers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.triggers] with a well-typed `List<UpsellTriggerSummary>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun triggers(triggers: JsonField<List<UpsellTriggerSummary>>) = apply {
            this.triggers = triggers.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellTriggerSummary] to [triggers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTrigger(trigger: UpsellTriggerSummary) = apply {
            triggers =
                (triggers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("triggers", it).add(trigger)
                }
        }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        fun liveVersionId(liveVersionId: String?) =
            liveVersionId(JsonField.ofNullable(liveVersionId))

        /**
         * Sets [Builder.liveVersionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.liveVersionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun liveVersionId(liveVersionId: JsonField<String>) = apply {
            this.liveVersionId = liveVersionId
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
         * Returns an immutable instance of [UpsellFunnelListItem].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .hasDraft()
         * .name()
         * .offerCount()
         * .status()
         * .triggers()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellFunnelListItem =
            UpsellFunnelListItem(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("hasDraft", hasDraft),
                checkRequired("name", name),
                checkRequired("offerCount", offerCount),
                checkRequired("status", status),
                checkRequired("triggers", triggers).map { it.toImmutable() },
                checkRequired("updatedAt", updatedAt),
                liveVersionId,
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
    fun validate(): UpsellFunnelListItem = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        hasDraft()
        name()
        offerCount()
        status().validate()
        triggers().forEach { it.validate() }
        updatedAt()
        liveVersionId()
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
            (if (createdAt.asKnown() == null) 0 else 1) +
            (if (hasDraft.asKnown() == null) 0 else 1) +
            (if (name.asKnown() == null) 0 else 1) +
            (if (offerCount.asKnown() == null) 0 else 1) +
            (status.asKnown()?.validity() ?: 0) +
            (triggers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (updatedAt.asKnown() == null) 0 else 1) +
            (if (liveVersionId.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellFunnelListItem &&
            id == other.id &&
            createdAt == other.createdAt &&
            hasDraft == other.hasDraft &&
            name == other.name &&
            offerCount == other.offerCount &&
            status == other.status &&
            triggers == other.triggers &&
            updatedAt == other.updatedAt &&
            liveVersionId == other.liveVersionId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            hasDraft,
            name,
            offerCount,
            status,
            triggers,
            updatedAt,
            liveVersionId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellFunnelListItem{id=$id, createdAt=$createdAt, hasDraft=$hasDraft, name=$name, offerCount=$offerCount, status=$status, triggers=$triggers, updatedAt=$updatedAt, liveVersionId=$liveVersionId, additionalProperties=$additionalProperties}"
}
