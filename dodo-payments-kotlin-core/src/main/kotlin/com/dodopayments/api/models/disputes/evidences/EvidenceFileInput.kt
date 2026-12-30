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

/** A file of the evidence in the request. */
class EvidenceFileInput
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val fileId: JsonField<String>,
    private val fileName: JsonField<String>,
    private val evidenceType: JsonField<EvidenceFileType>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("file_id") @ExcludeMissing fileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("file_name") @ExcludeMissing fileName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("evidence_type")
        @ExcludeMissing
        evidenceType: JsonField<EvidenceFileType> = JsonMissing.of(),
    ) : this(fileId, fileName, evidenceType, mutableMapOf())

    /**
     * The ID of the uploaded file, from `POST /disputes/{dispute_id}/evidence-files` or `POST
     * /dashboard/private-files`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun fileId(): String = fileId.getRequired("file_id")

    /**
     * The file name to show, for example `receipt.pdf`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun fileName(): String = fileName.getRequired("file_name")

    /**
     * The type of the file.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun evidenceType(): EvidenceFileType? = evidenceType.getNullable("evidence_type")

    /**
     * Returns the raw JSON value of [fileId].
     *
     * Unlike [fileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_id") @ExcludeMissing fun _fileId(): JsonField<String> = fileId

    /**
     * Returns the raw JSON value of [fileName].
     *
     * Unlike [fileName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_name") @ExcludeMissing fun _fileName(): JsonField<String> = fileName

    /**
     * Returns the raw JSON value of [evidenceType].
     *
     * Unlike [evidenceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("evidence_type")
    @ExcludeMissing
    fun _evidenceType(): JsonField<EvidenceFileType> = evidenceType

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
         * Returns a mutable builder for constructing an instance of [EvidenceFileInput].
         *
         * The following fields are required:
         * ```kotlin
         * .fileId()
         * .fileName()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [EvidenceFileInput]. */
    class Builder internal constructor() {

        private var fileId: JsonField<String>? = null
        private var fileName: JsonField<String>? = null
        private var evidenceType: JsonField<EvidenceFileType> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(evidenceFileInput: EvidenceFileInput) = apply {
            fileId = evidenceFileInput.fileId
            fileName = evidenceFileInput.fileName
            evidenceType = evidenceFileInput.evidenceType
            additionalProperties = evidenceFileInput.additionalProperties.toMutableMap()
        }

        /**
         * The ID of the uploaded file, from `POST /disputes/{dispute_id}/evidence-files` or `POST
         * /dashboard/private-files`.
         */
        fun fileId(fileId: String) = fileId(JsonField.of(fileId))

        /**
         * Sets [Builder.fileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fileId(fileId: JsonField<String>) = apply { this.fileId = fileId }

        /** The file name to show, for example `receipt.pdf`. */
        fun fileName(fileName: String) = fileName(JsonField.of(fileName))

        /**
         * Sets [Builder.fileName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fileName(fileName: JsonField<String>) = apply { this.fileName = fileName }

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
         * Returns an immutable instance of [EvidenceFileInput].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .fileId()
         * .fileName()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): EvidenceFileInput =
            EvidenceFileInput(
                checkRequired("fileId", fileId),
                checkRequired("fileName", fileName),
                evidenceType,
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
    fun validate(): EvidenceFileInput = apply {
        if (validated) {
            return@apply
        }

        fileId()
        fileName()
        evidenceType()?.validate()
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
            (if (fileName.asKnown() == null) 0 else 1) +
            (evidenceType.asKnown()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EvidenceFileInput &&
            fileId == other.fileId &&
            fileName == other.fileName &&
            evidenceType == other.evidenceType &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(fileId, fileName, evidenceType, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "EvidenceFileInput{fileId=$fileId, fileName=$fileName, evidenceType=$evidenceType, additionalProperties=$additionalProperties}"
}
