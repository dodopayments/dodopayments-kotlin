// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes.evidences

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

/** A file of the evidence in a response. */
class DisputeEvidenceFile
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val fileId: JsonField<String>,
    private val contentType: JsonField<String>,
    private val evidenceType: JsonField<EvidenceFileType>,
    private val fileName: JsonField<String>,
    private val sizeBytes: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("file_id") @ExcludeMissing fileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content_type")
        @ExcludeMissing
        contentType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("evidence_type")
        @ExcludeMissing
        evidenceType: JsonField<EvidenceFileType> = JsonMissing.of(),
        @JsonProperty("file_name") @ExcludeMissing fileName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("size_bytes") @ExcludeMissing sizeBytes: JsonField<Long> = JsonMissing.of(),
    ) : this(fileId, contentType, evidenceType, fileName, sizeBytes, mutableMapOf())

    /**
     * The ID of the file. Only the dashboard can download the file.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun fileId(): String = fileId.getRequired("file_id")

    /**
     * The content type of the file, for example `application/pdf`. Null for a file of an evidence
     * from before the file list.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun contentType(): String? = contentType.getNullable("content_type")

    /**
     * The type of the file.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun evidenceType(): EvidenceFileType? = evidenceType.getNullable("evidence_type")

    /**
     * The file name. Null for a file of an evidence from before the file list.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun fileName(): String? = fileName.getNullable("file_name")

    /**
     * The size of the file in bytes. Null for a file of an evidence from before the file list.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun sizeBytes(): Long? = sizeBytes.getNullable("size_bytes")

    /**
     * Returns the raw JSON value of [fileId].
     *
     * Unlike [fileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_id") @ExcludeMissing fun _fileId(): JsonField<String> = fileId

    /**
     * Returns the raw JSON value of [contentType].
     *
     * Unlike [contentType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_type")
    @ExcludeMissing
    fun _contentType(): JsonField<String> = contentType

    /**
     * Returns the raw JSON value of [evidenceType].
     *
     * Unlike [evidenceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("evidence_type")
    @ExcludeMissing
    fun _evidenceType(): JsonField<EvidenceFileType> = evidenceType

    /**
     * Returns the raw JSON value of [fileName].
     *
     * Unlike [fileName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_name") @ExcludeMissing fun _fileName(): JsonField<String> = fileName

    /**
     * Returns the raw JSON value of [sizeBytes].
     *
     * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("size_bytes") @ExcludeMissing fun _sizeBytes(): JsonField<Long> = sizeBytes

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
         * Returns a mutable builder for constructing an instance of [DisputeEvidenceFile].
         *
         * The following fields are required:
         * ```kotlin
         * .fileId()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [DisputeEvidenceFile]. */
    class Builder internal constructor() {

        private var fileId: JsonField<String>? = null
        private var contentType: JsonField<String> = JsonMissing.of()
        private var evidenceType: JsonField<EvidenceFileType> = JsonMissing.of()
        private var fileName: JsonField<String> = JsonMissing.of()
        private var sizeBytes: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(disputeEvidenceFile: DisputeEvidenceFile) = apply {
            fileId = disputeEvidenceFile.fileId
            contentType = disputeEvidenceFile.contentType
            evidenceType = disputeEvidenceFile.evidenceType
            fileName = disputeEvidenceFile.fileName
            sizeBytes = disputeEvidenceFile.sizeBytes
            additionalProperties = disputeEvidenceFile.additionalProperties.toMutableMap()
        }

        /** The ID of the file. Only the dashboard can download the file. */
        fun fileId(fileId: String) = fileId(JsonField.of(fileId))

        /**
         * Sets [Builder.fileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fileId(fileId: JsonField<String>) = apply { this.fileId = fileId }

        /**
         * The content type of the file, for example `application/pdf`. Null for a file of an
         * evidence from before the file list.
         */
        fun contentType(contentType: String?) = contentType(JsonField.ofNullable(contentType))

        /**
         * Sets [Builder.contentType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentType(contentType: JsonField<String>) = apply { this.contentType = contentType }

        /** The type of the file. */
        fun evidenceType(evidenceType: EvidenceFileType?) =
            evidenceType(JsonField.ofNullable(evidenceType))

        /**
         * Sets [Builder.evidenceType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evidenceType] with a well-typed [EvidenceFileType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun evidenceType(evidenceType: JsonField<EvidenceFileType>) = apply {
            this.evidenceType = evidenceType
        }

        /** The file name. Null for a file of an evidence from before the file list. */
        fun fileName(fileName: String?) = fileName(JsonField.ofNullable(fileName))

        /**
         * Sets [Builder.fileName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fileName(fileName: JsonField<String>) = apply { this.fileName = fileName }

        /**
         * The size of the file in bytes. Null for a file of an evidence from before the file list.
         */
        fun sizeBytes(sizeBytes: Long?) = sizeBytes(JsonField.ofNullable(sizeBytes))

        /**
         * Alias for [Builder.sizeBytes].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun sizeBytes(sizeBytes: Long) = sizeBytes(sizeBytes as Long?)

        /**
         * Sets [Builder.sizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sizeBytes] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sizeBytes(sizeBytes: JsonField<Long>) = apply { this.sizeBytes = sizeBytes }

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
         * Returns an immutable instance of [DisputeEvidenceFile].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .fileId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DisputeEvidenceFile =
            DisputeEvidenceFile(
                checkRequired("fileId", fileId),
                contentType,
                evidenceType,
                fileName,
                sizeBytes,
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
    fun validate(): DisputeEvidenceFile = apply {
        if (validated) {
            return@apply
        }

        fileId()
        contentType()
        evidenceType()?.validate()
        fileName()
        sizeBytes()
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
        (if (fileId.asKnown() == null) 0 else 1) +
            (if (contentType.asKnown() == null) 0 else 1) +
            (evidenceType.asKnown()?.validity() ?: 0) +
            (if (fileName.asKnown() == null) 0 else 1) +
            (if (sizeBytes.asKnown() == null) 0 else 1)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DisputeEvidenceFile &&
            fileId == other.fileId &&
            contentType == other.contentType &&
            evidenceType == other.evidenceType &&
            fileName == other.fileName &&
            sizeBytes == other.sizeBytes &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(fileId, contentType, evidenceType, fileName, sizeBytes, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DisputeEvidenceFile{fileId=$fileId, contentType=$contentType, evidenceType=$evidenceType, fileName=$fileName, sizeBytes=$sizeBytes, additionalProperties=$additionalProperties}"
}
