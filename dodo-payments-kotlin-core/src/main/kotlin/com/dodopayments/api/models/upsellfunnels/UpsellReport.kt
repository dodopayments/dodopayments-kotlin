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

/** The result of one version of a funnel. */
class UpsellReport
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val edges: JsonField<List<UpsellReportEdge>>,
    private val journeys: JsonField<Long>,
    private val offers: JsonField<List<UpsellReportOffer>>,
    private val versionNo: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("edges")
        @ExcludeMissing
        edges: JsonField<List<UpsellReportEdge>> = JsonMissing.of(),
        @JsonProperty("journeys") @ExcludeMissing journeys: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("offers")
        @ExcludeMissing
        offers: JsonField<List<UpsellReportOffer>> = JsonMissing.of(),
        @JsonProperty("version_no") @ExcludeMissing versionNo: JsonField<Int> = JsonMissing.of(),
    ) : this(edges, journeys, offers, versionNo, mutableMapOf())

    /**
     * The paths of the customers. An edge with no customer is not in the list.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun edges(): List<UpsellReportEdge> = edges.getRequired("edges")

    /**
     * How many journeys started in the date range.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun journeys(): Long = journeys.getRequired("journeys")

    /**
     * Each offer of the version, the first offer first.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun offers(): List<UpsellReportOffer> = offers.getRequired("offers")

    /**
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun versionNo(): Int = versionNo.getRequired("version_no")

    /**
     * Returns the raw JSON value of [edges].
     *
     * Unlike [edges], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("edges") @ExcludeMissing fun _edges(): JsonField<List<UpsellReportEdge>> = edges

    /**
     * Returns the raw JSON value of [journeys].
     *
     * Unlike [journeys], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("journeys") @ExcludeMissing fun _journeys(): JsonField<Long> = journeys

    /**
     * Returns the raw JSON value of [offers].
     *
     * Unlike [offers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offers")
    @ExcludeMissing
    fun _offers(): JsonField<List<UpsellReportOffer>> = offers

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
         * Returns a mutable builder for constructing an instance of [UpsellReport].
         *
         * The following fields are required:
         * ```kotlin
         * .edges()
         * .journeys()
         * .offers()
         * .versionNo()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [UpsellReport]. */
    class Builder internal constructor() {

        private var edges: JsonField<MutableList<UpsellReportEdge>>? = null
        private var journeys: JsonField<Long>? = null
        private var offers: JsonField<MutableList<UpsellReportOffer>>? = null
        private var versionNo: JsonField<Int>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(upsellReport: UpsellReport) = apply {
            edges = upsellReport.edges.map { it.toMutableList() }
            journeys = upsellReport.journeys
            offers = upsellReport.offers.map { it.toMutableList() }
            versionNo = upsellReport.versionNo
            additionalProperties = upsellReport.additionalProperties.toMutableMap()
        }

        /** The paths of the customers. An edge with no customer is not in the list. */
        fun edges(edges: List<UpsellReportEdge>) = edges(JsonField.of(edges))

        /**
         * Sets [Builder.edges] to an arbitrary JSON value.
         *
         * You should usually call [Builder.edges] with a well-typed `List<UpsellReportEdge>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun edges(edges: JsonField<List<UpsellReportEdge>>) = apply {
            this.edges = edges.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellReportEdge] to [edges].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEdge(edge: UpsellReportEdge) = apply {
            edges =
                (edges ?: JsonField.of(mutableListOf())).also { checkKnown("edges", it).add(edge) }
        }

        /** How many journeys started in the date range. */
        fun journeys(journeys: Long) = journeys(JsonField.of(journeys))

        /**
         * Sets [Builder.journeys] to an arbitrary JSON value.
         *
         * You should usually call [Builder.journeys] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun journeys(journeys: JsonField<Long>) = apply { this.journeys = journeys }

        /** Each offer of the version, the first offer first. */
        fun offers(offers: List<UpsellReportOffer>) = offers(JsonField.of(offers))

        /**
         * Sets [Builder.offers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offers] with a well-typed `List<UpsellReportOffer>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun offers(offers: JsonField<List<UpsellReportOffer>>) = apply {
            this.offers = offers.map { it.toMutableList() }
        }

        /**
         * Adds a single [UpsellReportOffer] to [offers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOffer(offer: UpsellReportOffer) = apply {
            offers =
                (offers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("offers", it).add(offer)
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
         * Returns an immutable instance of [UpsellReport].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .edges()
         * .journeys()
         * .offers()
         * .versionNo()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UpsellReport =
            UpsellReport(
                checkRequired("edges", edges).map { it.toImmutable() },
                checkRequired("journeys", journeys),
                checkRequired("offers", offers).map { it.toImmutable() },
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
    fun validate(): UpsellReport = apply {
        if (validated) {
            return@apply
        }

        edges().forEach { it.validate() }
        journeys()
        offers().forEach { it.validate() }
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
        (edges.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (journeys.asKnown() == null) 0 else 1) +
            (offers.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (versionNo.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellReport &&
            edges == other.edges &&
            journeys == other.journeys &&
            offers == other.offers &&
            versionNo == other.versionNo &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(edges, journeys, offers, versionNo, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UpsellReport{edges=$edges, journeys=$journeys, offers=$offers, versionNo=$versionNo, additionalProperties=$additionalProperties}"
}
