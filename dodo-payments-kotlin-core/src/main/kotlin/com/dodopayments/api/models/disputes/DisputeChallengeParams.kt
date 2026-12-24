// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.disputes

import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.disputes.evidences.EvidenceFileInput
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

/**
 * If the dispute has a draft evidence from the dashboard, the draft becomes the evidence. Each
 * field that you send replaces the draft value. Each field that you do not send keeps the draft
 * value. A `files` list replaces the draft files.
 */
class DisputeChallengeParams
private constructor(
    private val disputeId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun disputeId(): String? = disputeId

    /**
     * The files of the evidence, a maximum of 10. Each file must be a PDF, JPG, PNG or ZIP file of
     * 5 MB or less. Get each `file_id` from `POST /disputes/{dispute_id}/evidence-files`.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun files(): List<EvidenceFileInput>? = body.files()

    /**
     * Details about the product or the service.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productServiceDetails(): String? = body.productServiceDetails()

    /**
     * The type of the product or of the service.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun productType(): String? = body.productType()

    /**
     * The reason that the merchant gives to win the dispute.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun reasonToWin(): String? = body.reasonToWin()

    /**
     * Remarks about the evidence.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun remarks(): String? = body.remarks()

    /**
     * Returns the raw JSON value of [files].
     *
     * Unlike [files], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _files(): JsonField<List<EvidenceFileInput>> = body._files()

    /**
     * Returns the raw JSON value of [productServiceDetails].
     *
     * Unlike [productServiceDetails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _productServiceDetails(): JsonField<String> = body._productServiceDetails()

    /**
     * Returns the raw JSON value of [productType].
     *
     * Unlike [productType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _productType(): JsonField<String> = body._productType()

    /**
     * Returns the raw JSON value of [reasonToWin].
     *
     * Unlike [reasonToWin], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _reasonToWin(): JsonField<String> = body._reasonToWin()

    /**
     * Returns the raw JSON value of [remarks].
     *
     * Unlike [remarks], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _remarks(): JsonField<String> = body._remarks()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): DisputeChallengeParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [DisputeChallengeParams]. */
        fun builder() = Builder()
    }

    /** A builder for [DisputeChallengeParams]. */
    class Builder internal constructor() {

        private var disputeId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(disputeChallengeParams: DisputeChallengeParams) = apply {
            disputeId = disputeChallengeParams.disputeId
            body = disputeChallengeParams.body.toBuilder()
            additionalHeaders = disputeChallengeParams.additionalHeaders.toBuilder()
            additionalQueryParams = disputeChallengeParams.additionalQueryParams.toBuilder()
        }

        fun disputeId(disputeId: String?) = apply { this.disputeId = disputeId }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [files]
         * - [productServiceDetails]
         * - [productType]
         * - [reasonToWin]
         * - [remarks]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The files of the evidence, a maximum of 10. Each file must be a PDF, JPG, PNG or ZIP file
         * of 5 MB or less. Get each `file_id` from `POST /disputes/{dispute_id}/evidence-files`.
         */
        fun files(files: List<EvidenceFileInput>?) = apply { body.files(files) }

        /**
         * Sets [Builder.files] to an arbitrary JSON value.
         *
         * You should usually call [Builder.files] with a well-typed `List<EvidenceFileInput>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun files(files: JsonField<List<EvidenceFileInput>>) = apply { body.files(files) }

        /**
         * Adds a single [EvidenceFileInput] to [files].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFile(file: EvidenceFileInput) = apply { body.addFile(file) }

        /** Details about the product or the service. */
        fun productServiceDetails(productServiceDetails: String?) = apply {
            body.productServiceDetails(productServiceDetails)
        }

        /**
         * Sets [Builder.productServiceDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productServiceDetails] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun productServiceDetails(productServiceDetails: JsonField<String>) = apply {
            body.productServiceDetails(productServiceDetails)
        }

        /** The type of the product or of the service. */
        fun productType(productType: String?) = apply { body.productType(productType) }

        /**
         * Sets [Builder.productType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.productType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun productType(productType: JsonField<String>) = apply { body.productType(productType) }

        /** The reason that the merchant gives to win the dispute. */
        fun reasonToWin(reasonToWin: String?) = apply { body.reasonToWin(reasonToWin) }

        /**
         * Sets [Builder.reasonToWin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasonToWin] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reasonToWin(reasonToWin: JsonField<String>) = apply { body.reasonToWin(reasonToWin) }

        /** Remarks about the evidence. */
        fun remarks(remarks: String?) = apply { body.remarks(remarks) }

        /**
         * Sets [Builder.remarks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.remarks] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun remarks(remarks: JsonField<String>) = apply { body.remarks(remarks) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [DisputeChallengeParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DisputeChallengeParams =
            DisputeChallengeParams(
                disputeId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> disputeId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** The evidence of a challenge of a dispute. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val files: JsonField<List<EvidenceFileInput>>,
        private val productServiceDetails: JsonField<String>,
        private val productType: JsonField<String>,
        private val reasonToWin: JsonField<String>,
        private val remarks: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("files")
            @ExcludeMissing
            files: JsonField<List<EvidenceFileInput>> = JsonMissing.of(),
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
        ) : this(files, productServiceDetails, productType, reasonToWin, remarks, mutableMapOf())

        /**
         * The files of the evidence, a maximum of 10. Each file must be a PDF, JPG, PNG or ZIP file
         * of 5 MB or less. Get each `file_id` from `POST /disputes/{dispute_id}/evidence-files`.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun files(): List<EvidenceFileInput>? = files.getNullable("files")

        /**
         * Details about the product or the service.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun productServiceDetails(): String? =
            productServiceDetails.getNullable("product_service_details")

        /**
         * The type of the product or of the service.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun productType(): String? = productType.getNullable("product_type")

        /**
         * The reason that the merchant gives to win the dispute.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun reasonToWin(): String? = reasonToWin.getNullable("reason_to_win")

        /**
         * Remarks about the evidence.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun remarks(): String? = remarks.getNullable("remarks")

        /**
         * Returns the raw JSON value of [files].
         *
         * Unlike [files], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("files")
        @ExcludeMissing
        fun _files(): JsonField<List<EvidenceFileInput>> = files

        /**
         * Returns the raw JSON value of [productServiceDetails].
         *
         * Unlike [productServiceDetails], this method doesn't throw if the JSON field has an
         * unexpected type.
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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var files: JsonField<MutableList<EvidenceFileInput>>? = null
            private var productServiceDetails: JsonField<String> = JsonMissing.of()
            private var productType: JsonField<String> = JsonMissing.of()
            private var reasonToWin: JsonField<String> = JsonMissing.of()
            private var remarks: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                files = body.files.map { it.toMutableList() }
                productServiceDetails = body.productServiceDetails
                productType = body.productType
                reasonToWin = body.reasonToWin
                remarks = body.remarks
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The files of the evidence, a maximum of 10. Each file must be a PDF, JPG, PNG or ZIP
             * file of 5 MB or less. Get each `file_id` from `POST
             * /disputes/{dispute_id}/evidence-files`.
             */
            fun files(files: List<EvidenceFileInput>?) = files(JsonField.ofNullable(files))

            /**
             * Sets [Builder.files] to an arbitrary JSON value.
             *
             * You should usually call [Builder.files] with a well-typed `List<EvidenceFileInput>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun files(files: JsonField<List<EvidenceFileInput>>) = apply {
                this.files = files.map { it.toMutableList() }
            }

            /**
             * Adds a single [EvidenceFileInput] to [files].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addFile(file: EvidenceFileInput) = apply {
                files =
                    (files ?: JsonField.of(mutableListOf())).also {
                        checkKnown("files", it).add(file)
                    }
            }

            /** Details about the product or the service. */
            fun productServiceDetails(productServiceDetails: String?) =
                productServiceDetails(JsonField.ofNullable(productServiceDetails))

            /**
             * Sets [Builder.productServiceDetails] to an arbitrary JSON value.
             *
             * You should usually call [Builder.productServiceDetails] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun productServiceDetails(productServiceDetails: JsonField<String>) = apply {
                this.productServiceDetails = productServiceDetails
            }

            /** The type of the product or of the service. */
            fun productType(productType: String?) = productType(JsonField.ofNullable(productType))

            /**
             * Sets [Builder.productType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.productType] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun productType(productType: JsonField<String>) = apply {
                this.productType = productType
            }

            /** The reason that the merchant gives to win the dispute. */
            fun reasonToWin(reasonToWin: String?) = reasonToWin(JsonField.ofNullable(reasonToWin))

            /**
             * Sets [Builder.reasonToWin] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reasonToWin] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reasonToWin(reasonToWin: JsonField<String>) = apply {
                this.reasonToWin = reasonToWin
            }

            /** Remarks about the evidence. */
            fun remarks(remarks: String?) = remarks(JsonField.ofNullable(remarks))

            /**
             * Sets [Builder.remarks] to an arbitrary JSON value.
             *
             * You should usually call [Builder.remarks] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    (files ?: JsonMissing.of()).map { it.toImmutable() },
                    productServiceDetails,
                    productType,
                    reasonToWin,
                    remarks,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            files()?.forEach { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (files.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (productServiceDetails.asKnown() == null) 0 else 1) +
                (if (productType.asKnown() == null) 0 else 1) +
                (if (reasonToWin.asKnown() == null) 0 else 1) +
                (if (remarks.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                files == other.files &&
                productServiceDetails == other.productServiceDetails &&
                productType == other.productType &&
                reasonToWin == other.reasonToWin &&
                remarks == other.remarks &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                files,
                productServiceDetails,
                productType,
                reasonToWin,
                remarks,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{files=$files, productServiceDetails=$productServiceDetails, productType=$productType, reasonToWin=$reasonToWin, remarks=$remarks, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DisputeChallengeParams &&
            disputeId == other.disputeId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(disputeId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "DisputeChallengeParams{disputeId=$disputeId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
