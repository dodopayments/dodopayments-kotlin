// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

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

class DisputeEvidence
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val files: JsonField<List<DisputeEvidenceFile>>,
    private val accessLogId: JsonField<String>,
    private val disputeId: JsonField<String>,
    private val evidenceDocId: JsonField<String>,
    private val productServiceDetails: JsonField<String>,
    private val productType: JsonField<String>,
    private val reasonToWin: JsonField<String>,
    private val remarks: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("files")
        @ExcludeMissing
        files: JsonField<List<DisputeEvidenceFile>> = JsonMissing.of(),
        @JsonProperty("access_log_id")
        @ExcludeMissing
        accessLogId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("dispute_id") @ExcludeMissing disputeId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("evidence_doc_id")
        @ExcludeMissing
        evidenceDocId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("product_service_details")
        @ExcludeMissing
        productServiceDetails: JsonField<String> = JsonMissing.of(),
        @JsonProperty("product_type")
        @ExcludeMissing
        productType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason_to_win")
        @ExcludeMissing
        reasonToWin: JsonField<String> = JsonMissing.of(),
        @JsonProperty("remarks") @ExcludeMissing remarks: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        files,
        accessLogId,
        disputeId,
        evidenceDocId,
        productServiceDetails,
        productType,
        reasonToWin,
        remarks,
        mutableMapOf(),
    )

    /**
     * Unique identifier for the evidence record
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * When the evidence was created
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The files of the evidence. For an evidence from before the file list, the files are
     * `evidence_doc_id` and `access_log_id`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun files(): List<DisputeEvidenceFile> = files.getRequired("files")

    /**
     * UUID of the access log
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun accessLogId(): String? = accessLogId.getNullable("access_log_id")

    /**
     * The dispute ID this evidence is associated with
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun disputeId(): String? = disputeId.getNullable("dispute_id")

    /**
     * UUID of the evidence document
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun evidenceDocId(): String? = evidenceDocId.getNullable("evidence_doc_id")

    /**
     * Details about the product or service
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productServiceDetails(): String? =
        productServiceDetails.getNullable("product_service_details")

    /**
     * Product type
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productType(): String? = productType.getNullable("product_type")

    /**
     * Reason why the merchant believes they should win the dispute
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reasonToWin(): String? = reasonToWin.getNullable("reason_to_win")

    /**
     * Remarks about the evidence
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun remarks(): String? = remarks.getNullable("remarks")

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
     * Returns the raw JSON value of [files].
     *
     * Unlike [files], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("files")
    @ExcludeMissing
    fun _files(): JsonField<List<DisputeEvidenceFile>> = files

    /**
     * Returns the raw JSON value of [accessLogId].
     *
     * Unlike [accessLogId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("access_log_id")
    @ExcludeMissing
    fun _accessLogId(): JsonField<String> = accessLogId

    /**
     * Returns the raw JSON value of [disputeId].
     *
     * Unlike [disputeId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dispute_id") @ExcludeMissing fun _disputeId(): JsonField<String> = disputeId

    /**
     * Returns the raw JSON value of [evidenceDocId].
     *
     * Unlike [evidenceDocId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("evidence_doc_id")
    @ExcludeMissing
    fun _evidenceDocId(): JsonField<String> = evidenceDocId

    /**
     * Returns the raw JSON value of [productServiceDetails].
     *
     * Unlike [productServiceDetails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("product_service_details")
    @ExcludeMissing
    fun _productServiceDetails(): JsonField<String> = productServiceDetails

    /**
     * Returns the raw JSON value of [productType].
     *
     * Unlike [productType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product_type")
    @ExcludeMissing
    fun _productType(): JsonField<String> = productType

    /**
     * Returns the raw JSON value of [reasonToWin].
     *
     * Unlike [reasonToWin], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason_to_win")
    @ExcludeMissing
    fun _reasonToWin(): JsonField<String> = reasonToWin

    /**
     * Returns the raw JSON value of [remarks].
     *
     * Unlike [remarks], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("remarks") @ExcludeMissing fun _remarks(): JsonField<String> = remarks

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
         * Returns a mutable builder for constructing an instance of [DisputeEvidence].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .files()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [DisputeEvidence]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var files: JsonField<MutableList<DisputeEvidenceFile>>? = null
        private var accessLogId: JsonField<String> = JsonMissing.of()
        private var disputeId: JsonField<String> = JsonMissing.of()
        private var evidenceDocId: JsonField<String> = JsonMissing.of()
        private var productServiceDetails: JsonField<String> = JsonMissing.of()
        private var productType: JsonField<String> = JsonMissing.of()
        private var reasonToWin: JsonField<String> = JsonMissing.of()
        private var remarks: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(disputeEvidence: DisputeEvidence) = apply {
            id = disputeEvidence.id
            createdAt = disputeEvidence.createdAt
            files = disputeEvidence.files.map { it.toMutableList() }
            accessLogId = disputeEvidence.accessLogId
            disputeId = disputeEvidence.disputeId
            evidenceDocId = disputeEvidence.evidenceDocId
            productServiceDetails = disputeEvidence.productServiceDetails
            productType = disputeEvidence.productType
            reasonToWin = disputeEvidence.reasonToWin
            remarks = disputeEvidence.remarks
            additionalProperties = disputeEvidence.additionalProperties.toMutableMap()
        }

        /** Unique identifier for the evidence record */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** When the evidence was created */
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
         * The files of the evidence. For an evidence from before the file list, the files are
         * `evidence_doc_id` and `access_log_id`.
         */
        fun files(files: List<DisputeEvidenceFile>) = files(JsonField.of(files))

        /**
         * Sets [Builder.files] to an arbitrary JSON value.
         *
         * You should usually call [Builder.files] with a well-typed `List<DisputeEvidenceFile>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun files(files: JsonField<List<DisputeEvidenceFile>>) = apply {
            this.files = files.map { it.toMutableList() }
        }

        /**
         * Adds a single [DisputeEvidenceFile] to [files].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFile(file: DisputeEvidenceFile) = apply {
            files =
                (files ?: JsonField.of(mutableListOf())).also { checkKnown("files", it).add(file) }
        }

        /** UUID of the access log */
        fun accessLogId(accessLogId: String?) = accessLogId(JsonField.ofNullable(accessLogId))

        /**
         * Sets [Builder.accessLogId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accessLogId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun accessLogId(accessLogId: JsonField<String>) = apply { this.accessLogId = accessLogId }

        /** The dispute ID this evidence is associated with */
        fun disputeId(disputeId: String?) = disputeId(JsonField.ofNullable(disputeId))

        /**
         * Sets [Builder.disputeId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disputeId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun disputeId(disputeId: JsonField<String>) = apply { this.disputeId = disputeId }

        /** UUID of the evidence document */
        fun evidenceDocId(evidenceDocId: String?) =
            evidenceDocId(JsonField.ofNullable(evidenceDocId))

        /**
         * Sets [Builder.evidenceDocId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evidenceDocId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun evidenceDocId(evidenceDocId: JsonField<String>) = apply {
            this.evidenceDocId = evidenceDocId
        }

        /** Details about the product or service */
        fun productServiceDetails(productServiceDetails: String?) =
            productServiceDetails(JsonField.ofNullable(productServiceDetails))

        /**
         * Sets [Builder.productServiceDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productServiceDetails] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun productServiceDetails(productServiceDetails: JsonField<String>) = apply {
            this.productServiceDetails = productServiceDetails
        }

        /** Product type */
        fun productType(productType: String?) = productType(JsonField.ofNullable(productType))

        /**
         * Sets [Builder.productType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productType(productType: JsonField<String>) = apply { this.productType = productType }

        /** Reason why the merchant believes they should win the dispute */
        fun reasonToWin(reasonToWin: String?) = reasonToWin(JsonField.ofNullable(reasonToWin))

        /**
         * Sets [Builder.reasonToWin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasonToWin] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reasonToWin(reasonToWin: JsonField<String>) = apply { this.reasonToWin = reasonToWin }

        /** Remarks about the evidence */
        fun remarks(remarks: String?) = remarks(JsonField.ofNullable(remarks))

        /**
         * Sets [Builder.remarks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.remarks] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun remarks(remarks: JsonField<String>) = apply { this.remarks = remarks }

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
         * Returns an immutable instance of [DisputeEvidence].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .createdAt()
         * .files()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DisputeEvidence =
            DisputeEvidence(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("files", files).map { it.toImmutable() },
                accessLogId,
                disputeId,
                evidenceDocId,
                productServiceDetails,
                productType,
                reasonToWin,
                remarks,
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
    fun validate(): DisputeEvidence = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        files().forEach { it.validate() }
        accessLogId()
        disputeId()
        evidenceDocId()
        productServiceDetails()
        productType()
        reasonToWin()
        remarks()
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
            (files.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (accessLogId.asKnown() == null) 0 else 1) +
            (if (disputeId.asKnown() == null) 0 else 1) +
            (if (evidenceDocId.asKnown() == null) 0 else 1) +
            (if (productServiceDetails.asKnown() == null) 0 else 1) +
            (if (productType.asKnown() == null) 0 else 1) +
            (if (reasonToWin.asKnown() == null) 0 else 1) +
            (if (remarks.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DisputeEvidence &&
            id == other.id &&
            createdAt == other.createdAt &&
            files == other.files &&
            accessLogId == other.accessLogId &&
            disputeId == other.disputeId &&
            evidenceDocId == other.evidenceDocId &&
            productServiceDetails == other.productServiceDetails &&
            productType == other.productType &&
            reasonToWin == other.reasonToWin &&
            remarks == other.remarks &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            files,
            accessLogId,
            disputeId,
            evidenceDocId,
            productServiceDetails,
            productType,
            reasonToWin,
            remarks,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DisputeEvidence{id=$id, createdAt=$createdAt, files=$files, accessLogId=$accessLogId, disputeId=$disputeId, evidenceDocId=$evidenceDocId, productServiceDetails=$productServiceDetails, productType=$productType, reasonToWin=$reasonToWin, remarks=$remarks, additionalProperties=$additionalProperties}"
}
