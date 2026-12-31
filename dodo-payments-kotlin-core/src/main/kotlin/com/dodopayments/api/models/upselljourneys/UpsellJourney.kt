// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upselljourneys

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

/** The journey that one first payment started, for the merchant. */
class UpsellJourney
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val customerId: JsonField<String>,
    private val expiresAt: JsonField<OffsetDateTime>,
    private val firstPaymentId: JsonField<String>,
    private val funnelId: JsonField<String>,
    private val status: JsonField<UpsellJourneyStatus>,
    private val steps: JsonField<List<UpsellJourneyStep>>,
    private val versionNo: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("customer_id")
        @ExcludeMissing
        customerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expires_at")
        @ExcludeMissing
        expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("first_payment_id")
        @ExcludeMissing
        firstPaymentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("funnel_id") @ExcludeMissing funnelId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<UpsellJourneyStatus> = JsonMissing.of(),
        @JsonProperty("steps")
        @ExcludeMissing
        steps: JsonField<List<UpsellJourneyStep>> = JsonMissing.of(),
        @JsonProperty("version_no") @ExcludeMissing versionNo: JsonField<Int> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        customerId,
        expiresAt,
        firstPaymentId,
        funnelId,
        status,
        steps,
        versionNo,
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
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customerId(): String = customerId.getRequired("customer_id")

    /**
     * The customer gets no offer after this time.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun expiresAt(): OffsetDateTime = expiresAt.getRequired("expires_at")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun firstPaymentId(): String = firstPaymentId.getRequired("first_payment_id")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun funnelId(): String = funnelId.getRequired("funnel_id")

    /**
     * The state of an upsell journey.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): UpsellJourneyStatus = status.getRequired("status")

    /**
     * The offers of the journey, in the order that the customer reached them.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun steps(): List<UpsellJourneyStep> = steps.getRequired("steps")

    /**
     * The version of the funnel that the customer saw.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun versionNo(): Int = versionNo.getRequired("version_no")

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
     * Returns the raw JSON value of [customerId].
     *
     * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer_id") @ExcludeMissing fun _customerId(): JsonField<String> = customerId

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_at")
    @ExcludeMissing
    fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

    /**
     * Returns the raw JSON value of [firstPaymentId].
     *
     * Unlike [firstPaymentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("first_payment_id")
    @ExcludeMissing
    fun _firstPaymentId(): JsonField<String> = firstPaymentId

    /**
     * Returns the raw JSON value of [funnelId].
     *
     * Unlike [funnelId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("funnel_id") @ExcludeMissing fun _funnelId(): JsonField<String> = funnelId

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<UpsellJourneyStatus> = status

    /**
     * Returns the raw JSON value of [steps].
     *
     * Unlike [steps], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("steps") @ExcludeMissing fun _steps(): JsonField<List<UpsellJourneyStep>> = steps

    /**
     * Returns the raw JSON value of [versionNo].
     *
     * Unlike [versionNo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version_no") @ExcludeMissing fun _versionNo(): JsonField<Int> = versionNo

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
         * Returns a mutable builder for constructing an instance of [UpsellJourney].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .customerId()
         * .expiresAt()
         * .firstPaymentId()
         * .funnelId()
         * .status()
         * .steps()
         * .versionNo()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellJourney]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var customerId: JsonField<String>? = null
        private var expiresAt: JsonField<OffsetDateTime>? = null
        private var firstPaymentId: JsonField<String>? = null
        private var funnelId: JsonField<String>? = null
        private var status: JsonField<UpsellJourneyStatus>? = null
        private var steps: JsonField<MutableList<UpsellJourneyStep>>? = null
        private var versionNo: JsonField<Int>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellJourney: UpsellJourney) = apply {
            id = upsellJourney.id
            createdAt = upsellJourney.createdAt
            customerId = upsellJourney.customerId
            expiresAt = upsellJourney.expiresAt
            firstPaymentId = upsellJourney.firstPaymentId
            funnelId = upsellJourney.funnelId
            status = upsellJourney.status
            steps = upsellJourney.steps.map { it.toMutableList() }
            versionNo = upsellJourney.versionNo
            additionalProperties = upsellJourney.additionalProperties.toMutableMap()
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

        fun customerId(customerId: String) = customerId(JsonField.of(customerId))

        /**
         * Sets [Builder.customerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun customerId(customerId: JsonField<String>) = apply { this.customerId = customerId }

        /** The customer gets no offer after this time. */
        fun expiresAt(expiresAt: OffsetDateTime) = expiresAt(JsonField.of(expiresAt))

        /**
         * Sets [Builder.expiresAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply { this.expiresAt = expiresAt }

        fun firstPaymentId(firstPaymentId: String) = firstPaymentId(JsonField.of(firstPaymentId))

        /**
         * Sets [Builder.firstPaymentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firstPaymentId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun firstPaymentId(firstPaymentId: JsonField<String>) = apply {
            this.firstPaymentId = firstPaymentId
        }

        fun funnelId(funnelId: String) = funnelId(JsonField.of(funnelId))

        /**
         * Sets [Builder.funnelId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.funnelId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun funnelId(funnelId: JsonField<String>) = apply { this.funnelId = funnelId }

        /** The state of an upsell journey. */
        fun status(status: UpsellJourneyStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [UpsellJourneyStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<UpsellJourneyStatus>) = apply { this.status = status }

        /** The offers of the journey, in the order that the customer reached them. */
        fun steps(steps: List<UpsellJourneyStep>) = steps(JsonField.of(steps))

        /**
         * Sets [Builder.steps] to an arbitrary JSON value.
         *
         * You should usually call [Builder.steps] with a well-typed `List<UpsellJourneyStep>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun steps(steps: JsonField<List<UpsellJourneyStep>>) = apply {
            this.steps = steps.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellJourneyStep] to [steps].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStep(step: UpsellJourneyStep) = apply {
            steps =
                (steps ?: JsonField.of(mutableListOf())).also { checkKnown("steps", it).add(step) }
        }

        /** The version of the funnel that the customer saw. */
        fun versionNo(versionNo: Int) = versionNo(JsonField.of(versionNo))

        /**
         * Sets [Builder.versionNo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.versionNo] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun versionNo(versionNo: JsonField<Int>) = apply { this.versionNo = versionNo }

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
         * Returns an immutable instance of [UpsellJourney].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .customerId()
         * .expiresAt()
         * .firstPaymentId()
         * .funnelId()
         * .status()
         * .steps()
         * .versionNo()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellJourney =
            UpsellJourney(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("customerId", customerId),
                checkRequired("expiresAt", expiresAt),
                checkRequired("firstPaymentId", firstPaymentId),
                checkRequired("funnelId", funnelId),
                checkRequired("status", status),
                checkRequired("steps", steps).map { it.toImmutable() },
                checkRequired("versionNo", versionNo),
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
    fun validate(): UpsellJourney = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        customerId()
        expiresAt()
        firstPaymentId()
        funnelId()
        status().validate()
        steps().forEach { it.validate() }
        versionNo()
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
            (if (customerId.asKnown() == null) 0 else 1) +
            (if (expiresAt.asKnown() == null) 0 else 1) +
            (if (firstPaymentId.asKnown() == null) 0 else 1) +
            (if (funnelId.asKnown() == null) 0 else 1) +
            (status.asKnown()?.validity() ?: 0) +
            (steps.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (versionNo.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellJourney &&
            id == other.id &&
            createdAt == other.createdAt &&
            customerId == other.customerId &&
            expiresAt == other.expiresAt &&
            firstPaymentId == other.firstPaymentId &&
            funnelId == other.funnelId &&
            status == other.status &&
            steps == other.steps &&
            versionNo == other.versionNo &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            customerId,
            expiresAt,
            firstPaymentId,
            funnelId,
            status,
            steps,
            versionNo,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellJourney{id=$id, createdAt=$createdAt, customerId=$customerId, expiresAt=$expiresAt, firstPaymentId=$firstPaymentId, funnelId=$funnelId, status=$status, steps=$steps, versionNo=$versionNo, additionalProperties=$additionalProperties}"
}
