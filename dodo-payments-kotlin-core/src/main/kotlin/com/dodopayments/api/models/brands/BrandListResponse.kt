// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.brands

import com.dodopayments.api.core.Enum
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

class BrandListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val items: JsonField<List<Brand>>,
    private val websiteDomains: JsonField<List<WebsiteDomain>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("items") @ExcludeMissing items: JsonField<List<Brand>> = JsonMissing.of(),
        @JsonProperty("website_domains")
        @ExcludeMissing
        websiteDomains: JsonField<List<WebsiteDomain>> = JsonMissing.of(),
    ) : this(items, websiteDomains, mutableMapOf())

    /**
     * List of brands for this business
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun items(): List<Brand> = items.getRequired("items")

    /**
     * The active website domains of the business, the oldest first. The `brand_id` of each domain
     * is its brand, and the business id is the primary brand. The response does not have this field
     * while website approval is not available.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun websiteDomains(): List<WebsiteDomain>? = websiteDomains.getNullable("website_domains")

    /**
     * Returns the raw JSON value of [items].
     *
     * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Brand>> = items

    /**
     * Returns the raw JSON value of [websiteDomains].
     *
     * Unlike [websiteDomains], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("website_domains")
    @ExcludeMissing
    fun _websiteDomains(): JsonField<List<WebsiteDomain>> = websiteDomains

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
         * Returns a mutable builder for constructing an instance of [BrandListResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .items()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [BrandListResponse]. */
    class Builder internal constructor() {

        private var items: JsonField<MutableList<Brand>>? = null
        private var websiteDomains: JsonField<MutableList<WebsiteDomain>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(brandListResponse: BrandListResponse) = apply {
            items = brandListResponse.items.map { it.toMutableList() }
            websiteDomains = brandListResponse.websiteDomains.map { it.toMutableList() }
            additionalProperties = brandListResponse.additionalProperties.toMutableMap()
        }

        /** List of brands for this business */
        fun items(items: List<Brand>) = items(JsonField.of(items))

        /**
         * Sets [Builder.items] to an arbitrary JSON value.
         *
         * You should usually call [Builder.items] with a well-typed `List<Brand>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun items(items: JsonField<List<Brand>>) = apply {
            this.items = items.map { it.toMutableList() }
        }

        /**
         * Adds a single [Brand] to [items].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addItem(item: Brand) = apply {
            items =
                (items ?: JsonField.of(mutableListOf())).also { checkKnown("items", it).add(item) }
        }

        /**
         * The active website domains of the business, the oldest first. The `brand_id` of each
         * domain is its brand, and the business id is the primary brand. The response does not have
         * this field while website approval is not available.
         */
        fun websiteDomains(websiteDomains: List<WebsiteDomain>) =
            websiteDomains(JsonField.of(websiteDomains))

        /**
         * Sets [Builder.websiteDomains] to an arbitrary JSON value.
         *
         * You should usually call [Builder.websiteDomains] with a well-typed `List<WebsiteDomain>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun websiteDomains(websiteDomains: JsonField<List<WebsiteDomain>>) = apply {
            this.websiteDomains = websiteDomains.map { it.toMutableList() }
        }

        /**
         * Adds a single [WebsiteDomain] to [websiteDomains].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWebsiteDomain(websiteDomain: WebsiteDomain) = apply {
            websiteDomains =
                (websiteDomains ?: JsonField.of(mutableListOf())).also {
                    checkKnown("websiteDomains", it).add(websiteDomain)
                }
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
         * Returns an immutable instance of [BrandListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .items()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BrandListResponse =
            BrandListResponse(
                checkRequired("items", items).map { it.toImmutable() },
                (websiteDomains ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BrandListResponse = apply {
        if (validated) {
            return@apply
        }

        items().forEach { it.validate() }
        websiteDomains()?.forEach { it.validate() }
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
        (items.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (websiteDomains.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

    class WebsiteDomain
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val appealAllowed: JsonField<Boolean>,
        private val brandId: JsonField<String>,
        private val canAppeal: JsonField<Boolean>,
        private val canResubmit: JsonField<Boolean>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val domainName: JsonField<String>,
        private val sharedHost: JsonField<Boolean>,
        private val status: JsonField<Status>,
        private val submittedUrls: JsonField<List<String>>,
        private val websiteDomainId: JsonField<String>,
        private val appeal: JsonField<Appeal>,
        private val failureReason: JsonField<String>,
        private val holdReason: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("appeal_allowed")
            @ExcludeMissing
            appealAllowed: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("brand_id") @ExcludeMissing brandId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("can_appeal")
            @ExcludeMissing
            canAppeal: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("can_resubmit")
            @ExcludeMissing
            canResubmit: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("domain_name")
            @ExcludeMissing
            domainName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("shared_host")
            @ExcludeMissing
            sharedHost: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            @JsonProperty("submitted_urls")
            @ExcludeMissing
            submittedUrls: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("website_domain_id")
            @ExcludeMissing
            websiteDomainId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("appeal") @ExcludeMissing appeal: JsonField<Appeal> = JsonMissing.of(),
            @JsonProperty("failure_reason")
            @ExcludeMissing
            failureReason: JsonField<String> = JsonMissing.of(),
            @JsonProperty("hold_reason")
            @ExcludeMissing
            holdReason: JsonField<String> = JsonMissing.of(),
        ) : this(
            appealAllowed,
            brandId,
            canAppeal,
            canResubmit,
            createdAt,
            domainName,
            sharedHost,
            status,
            submittedUrls,
            websiteDomainId,
            appeal,
            failureReason,
            holdReason,
            mutableMapOf(),
        )

        /**
         * False when the reviewer failed the domain with no appeal.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun appealAllowed(): Boolean = appealAllowed.getRequired("appeal_allowed")

        /**
         * The brand of the domain. The business id is the primary brand.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun brandId(): String = brandId.getRequired("brand_id")

        /**
         * True when the merchant can send an appeal now. A domain gets one appeal.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun canAppeal(): Boolean = canAppeal.getRequired("can_appeal")

        /**
         * True when the reviewer lets the merchant change this on hold or failed domain and submit
         * it again. The merchant deletes it and adds the changed domain, which gets a new review.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun canResubmit(): Boolean = canResubmit.getRequired("can_resubmit")

        /**
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

        /**
         * The normalized name, for example `cakecoco.com`.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun domainName(): String = domainName.getRequired("domain_name")

        /**
         * True when a shared host, for example `vercel.app`, gives the domain. The approval applies
         * only to this host.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun sharedHost(): Boolean = sharedHost.getRequired("shared_host")

        /**
         * The review state of a website domain. The order matches the Postgres enum.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * The pages that the merchant sent, the oldest first, for example
         * `https://cakecoco.com/pricing`. The review is for the full host. Empty for a domain that
         * Dodo Payments found in earlier payments, and for a domain that is older than this field.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun submittedUrls(): List<String> = submittedUrls.getRequired("submitted_urls")

        /**
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun websiteDomainId(): String = websiteDomainId.getRequired("website_domain_id")

        /**
         * The last appeal of the domain. Null when the domain has no appeal, and after a reviewer
         * reopened the domain.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun appeal(): Appeal? = appeal.getNullable("appeal")

        /**
         * The reason of a failed review.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun failureReason(): String? = failureReason.getNullable("failure_reason")

        /**
         * The reason of an on hold domain. The merchant answers the request for information.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun holdReason(): String? = holdReason.getNullable("hold_reason")

        /**
         * Returns the raw JSON value of [appealAllowed].
         *
         * Unlike [appealAllowed], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("appeal_allowed")
        @ExcludeMissing
        fun _appealAllowed(): JsonField<Boolean> = appealAllowed

        /**
         * Returns the raw JSON value of [brandId].
         *
         * Unlike [brandId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_id") @ExcludeMissing fun _brandId(): JsonField<String> = brandId

        /**
         * Returns the raw JSON value of [canAppeal].
         *
         * Unlike [canAppeal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("can_appeal") @ExcludeMissing fun _canAppeal(): JsonField<Boolean> = canAppeal

        /**
         * Returns the raw JSON value of [canResubmit].
         *
         * Unlike [canResubmit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("can_resubmit")
        @ExcludeMissing
        fun _canResubmit(): JsonField<Boolean> = canResubmit

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [domainName].
         *
         * Unlike [domainName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("domain_name")
        @ExcludeMissing
        fun _domainName(): JsonField<String> = domainName

        /**
         * Returns the raw JSON value of [sharedHost].
         *
         * Unlike [sharedHost], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("shared_host")
        @ExcludeMissing
        fun _sharedHost(): JsonField<Boolean> = sharedHost

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        /**
         * Returns the raw JSON value of [submittedUrls].
         *
         * Unlike [submittedUrls], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("submitted_urls")
        @ExcludeMissing
        fun _submittedUrls(): JsonField<List<String>> = submittedUrls

        /**
         * Returns the raw JSON value of [websiteDomainId].
         *
         * Unlike [websiteDomainId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("website_domain_id")
        @ExcludeMissing
        fun _websiteDomainId(): JsonField<String> = websiteDomainId

        /**
         * Returns the raw JSON value of [appeal].
         *
         * Unlike [appeal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("appeal") @ExcludeMissing fun _appeal(): JsonField<Appeal> = appeal

        /**
         * Returns the raw JSON value of [failureReason].
         *
         * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("failure_reason")
        @ExcludeMissing
        fun _failureReason(): JsonField<String> = failureReason

        /**
         * Returns the raw JSON value of [holdReason].
         *
         * Unlike [holdReason], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hold_reason")
        @ExcludeMissing
        fun _holdReason(): JsonField<String> = holdReason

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
             * Returns a mutable builder for constructing an instance of [WebsiteDomain].
             *
             * The following fields are required:
             * ```kotlin
             * .appealAllowed()
             * .brandId()
             * .canAppeal()
             * .canResubmit()
             * .createdAt()
             * .domainName()
             * .sharedHost()
             * .status()
             * .submittedUrls()
             * .websiteDomainId()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [WebsiteDomain]. */
        class Builder internal constructor() {

            private var appealAllowed: JsonField<Boolean>? = null
            private var brandId: JsonField<String>? = null
            private var canAppeal: JsonField<Boolean>? = null
            private var canResubmit: JsonField<Boolean>? = null
            private var createdAt: JsonField<OffsetDateTime>? = null
            private var domainName: JsonField<String>? = null
            private var sharedHost: JsonField<Boolean>? = null
            private var status: JsonField<Status>? = null
            private var submittedUrls: JsonField<MutableList<String>>? = null
            private var websiteDomainId: JsonField<String>? = null
            private var appeal: JsonField<Appeal> = JsonMissing.of()
            private var failureReason: JsonField<String> = JsonMissing.of()
            private var holdReason: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(websiteDomain: WebsiteDomain) = apply {
                appealAllowed = websiteDomain.appealAllowed
                brandId = websiteDomain.brandId
                canAppeal = websiteDomain.canAppeal
                canResubmit = websiteDomain.canResubmit
                createdAt = websiteDomain.createdAt
                domainName = websiteDomain.domainName
                sharedHost = websiteDomain.sharedHost
                status = websiteDomain.status
                submittedUrls = websiteDomain.submittedUrls.map { it.toMutableList() }
                websiteDomainId = websiteDomain.websiteDomainId
                appeal = websiteDomain.appeal
                failureReason = websiteDomain.failureReason
                holdReason = websiteDomain.holdReason
                additionalProperties = websiteDomain.additionalProperties.toMutableMap()
            }

            /** False when the reviewer failed the domain with no appeal. */
            fun appealAllowed(appealAllowed: Boolean) = appealAllowed(JsonField.of(appealAllowed))

            /**
             * Sets [Builder.appealAllowed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.appealAllowed] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun appealAllowed(appealAllowed: JsonField<Boolean>) = apply {
                this.appealAllowed = appealAllowed
            }

            /** The brand of the domain. The business id is the primary brand. */
            fun brandId(brandId: String) = brandId(JsonField.of(brandId))

            /**
             * Sets [Builder.brandId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandId(brandId: JsonField<String>) = apply { this.brandId = brandId }

            /** True when the merchant can send an appeal now. A domain gets one appeal. */
            fun canAppeal(canAppeal: Boolean) = canAppeal(JsonField.of(canAppeal))

            /**
             * Sets [Builder.canAppeal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.canAppeal] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun canAppeal(canAppeal: JsonField<Boolean>) = apply { this.canAppeal = canAppeal }

            /**
             * True when the reviewer lets the merchant change this on hold or failed domain and
             * submit it again. The merchant deletes it and adds the changed domain, which gets a
             * new review.
             */
            fun canResubmit(canResubmit: Boolean) = canResubmit(JsonField.of(canResubmit))

            /**
             * Sets [Builder.canResubmit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.canResubmit] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun canResubmit(canResubmit: JsonField<Boolean>) = apply {
                this.canResubmit = canResubmit
            }

            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            /** The normalized name, for example `cakecoco.com`. */
            fun domainName(domainName: String) = domainName(JsonField.of(domainName))

            /**
             * Sets [Builder.domainName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.domainName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun domainName(domainName: JsonField<String>) = apply { this.domainName = domainName }

            /**
             * True when a shared host, for example `vercel.app`, gives the domain. The approval
             * applies only to this host.
             */
            fun sharedHost(sharedHost: Boolean) = sharedHost(JsonField.of(sharedHost))

            /**
             * Sets [Builder.sharedHost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sharedHost] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sharedHost(sharedHost: JsonField<Boolean>) = apply { this.sharedHost = sharedHost }

            /** The review state of a website domain. The order matches the Postgres enum. */
            fun status(status: Status) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Status] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<Status>) = apply { this.status = status }

            /**
             * The pages that the merchant sent, the oldest first, for example
             * `https://cakecoco.com/pricing`. The review is for the full host. Empty for a domain
             * that Dodo Payments found in earlier payments, and for a domain that is older than
             * this field.
             */
            fun submittedUrls(submittedUrls: List<String>) =
                submittedUrls(JsonField.of(submittedUrls))

            /**
             * Sets [Builder.submittedUrls] to an arbitrary JSON value.
             *
             * You should usually call [Builder.submittedUrls] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun submittedUrls(submittedUrls: JsonField<List<String>>) = apply {
                this.submittedUrls = submittedUrls.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [submittedUrls].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSubmittedUrl(submittedUrl: String) = apply {
                submittedUrls =
                    (submittedUrls ?: JsonField.of(mutableListOf())).also {
                        checkKnown("submittedUrls", it).add(submittedUrl)
                    }
            }

            fun websiteDomainId(websiteDomainId: String) =
                websiteDomainId(JsonField.of(websiteDomainId))

            /**
             * Sets [Builder.websiteDomainId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websiteDomainId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websiteDomainId(websiteDomainId: JsonField<String>) = apply {
                this.websiteDomainId = websiteDomainId
            }

            /**
             * The last appeal of the domain. Null when the domain has no appeal, and after a
             * reviewer reopened the domain.
             */
            fun appeal(appeal: Appeal?) = appeal(JsonField.ofNullable(appeal))

            /**
             * Sets [Builder.appeal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.appeal] with a well-typed [Appeal] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun appeal(appeal: JsonField<Appeal>) = apply { this.appeal = appeal }

            /** The reason of a failed review. */
            fun failureReason(failureReason: String?) =
                failureReason(JsonField.ofNullable(failureReason))

            /**
             * Sets [Builder.failureReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.failureReason] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun failureReason(failureReason: JsonField<String>) = apply {
                this.failureReason = failureReason
            }

            /**
             * The reason of an on hold domain. The merchant answers the request for information.
             */
            fun holdReason(holdReason: String?) = holdReason(JsonField.ofNullable(holdReason))

            /**
             * Sets [Builder.holdReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.holdReason] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun holdReason(holdReason: JsonField<String>) = apply { this.holdReason = holdReason }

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
             * Returns an immutable instance of [WebsiteDomain].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .appealAllowed()
             * .brandId()
             * .canAppeal()
             * .canResubmit()
             * .createdAt()
             * .domainName()
             * .sharedHost()
             * .status()
             * .submittedUrls()
             * .websiteDomainId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): WebsiteDomain =
                WebsiteDomain(
                    checkRequired("appealAllowed", appealAllowed),
                    checkRequired("brandId", brandId),
                    checkRequired("canAppeal", canAppeal),
                    checkRequired("canResubmit", canResubmit),
                    checkRequired("createdAt", createdAt),
                    checkRequired("domainName", domainName),
                    checkRequired("sharedHost", sharedHost),
                    checkRequired("status", status),
                    checkRequired("submittedUrls", submittedUrls).map { it.toImmutable() },
                    checkRequired("websiteDomainId", websiteDomainId),
                    appeal,
                    failureReason,
                    holdReason,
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
        fun validate(): WebsiteDomain = apply {
            if (validated) {
                return@apply
            }

            appealAllowed()
            brandId()
            canAppeal()
            canResubmit()
            createdAt()
            domainName()
            sharedHost()
            status().validate()
            submittedUrls()
            websiteDomainId()
            appeal()?.validate()
            failureReason()
            holdReason()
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
            (if (appealAllowed.asKnown() == null) 0 else 1) +
                (if (brandId.asKnown() == null) 0 else 1) +
                (if (canAppeal.asKnown() == null) 0 else 1) +
                (if (canResubmit.asKnown() == null) 0 else 1) +
                (if (createdAt.asKnown() == null) 0 else 1) +
                (if (domainName.asKnown() == null) 0 else 1) +
                (if (sharedHost.asKnown() == null) 0 else 1) +
                (status.asKnown()?.validity() ?: 0) +
                (submittedUrls.asKnown()?.size ?: 0) +
                (if (websiteDomainId.asKnown() == null) 0 else 1) +
                (appeal.asKnown()?.validity() ?: 0) +
                (if (failureReason.asKnown() == null) 0 else 1) +
                (if (holdReason.asKnown() == null) 0 else 1)

        /** The review state of a website domain. The order matches the Postgres enum. */
        class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                val DRAFT = of("draft")

                val UNDER_REVIEW = of("under_review")

                val ON_HOLD = of("on_hold")

                val APPROVED = of("approved")

                val FAILED = of("failed")

                fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                DRAFT,
                UNDER_REVIEW,
                ON_HOLD,
                APPROVED,
                FAILED,
            }

            /**
             * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Status] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                DRAFT,
                UNDER_REVIEW,
                ON_HOLD,
                APPROVED,
                FAILED,
                /**
                 * An enum member indicating that [Status] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    DRAFT -> Value.DRAFT
                    UNDER_REVIEW -> Value.UNDER_REVIEW
                    ON_HOLD -> Value.ON_HOLD
                    APPROVED -> Value.APPROVED
                    FAILED -> Value.FAILED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    DRAFT -> Known.DRAFT
                    UNDER_REVIEW -> Known.UNDER_REVIEW
                    ON_HOLD -> Known.ON_HOLD
                    APPROVED -> Known.APPROVED
                    FAILED -> Known.FAILED
                    else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws DodoPaymentsInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString()
                    ?: throw DodoPaymentsInvalidDataException("Value is not a String")

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Status = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Status && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * The last appeal of the domain. Null when the domain has no appeal, and after a reviewer
         * reopened the domain.
         */
        class Appeal
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val note: JsonField<String>,
            private val sentAt: JsonField<OffsetDateTime>,
            private val status: JsonField<Status>,
            private val decidedAt: JsonField<OffsetDateTime>,
            private val url: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("note") @ExcludeMissing note: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sent_at")
                @ExcludeMissing
                sentAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<Status> = JsonMissing.of(),
                @JsonProperty("decided_at")
                @ExcludeMissing
                decidedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
            ) : this(note, sentAt, status, decidedAt, url, mutableMapOf())

            /**
             * What the merchant changed after the failed review.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun note(): String = note.getRequired("note")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun sentAt(): OffsetDateTime = sentAt.getRequired("sent_at")

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): Status = status.getRequired("status")

            /**
             * Null while the appeal waits for a review.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun decidedAt(): OffsetDateTime? = decidedAt.getNullable("decided_at")

            /**
             * A page of the domain that shows the change.
             *
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun url(): String? = url.getNullable("url")

            /**
             * Returns the raw JSON value of [note].
             *
             * Unlike [note], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("note") @ExcludeMissing fun _note(): JsonField<String> = note

            /**
             * Returns the raw JSON value of [sentAt].
             *
             * Unlike [sentAt], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sent_at")
            @ExcludeMissing
            fun _sentAt(): JsonField<OffsetDateTime> = sentAt

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

            /**
             * Returns the raw JSON value of [decidedAt].
             *
             * Unlike [decidedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("decided_at")
            @ExcludeMissing
            fun _decidedAt(): JsonField<OffsetDateTime> = decidedAt

            /**
             * Returns the raw JSON value of [url].
             *
             * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
                 * Returns a mutable builder for constructing an instance of [Appeal].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .note()
                 * .sentAt()
                 * .status()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Appeal]. */
            class Builder internal constructor() {

                private var note: JsonField<String>? = null
                private var sentAt: JsonField<OffsetDateTime>? = null
                private var status: JsonField<Status>? = null
                private var decidedAt: JsonField<OffsetDateTime> = JsonMissing.of()
                private var url: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(appeal: Appeal) = apply {
                    note = appeal.note
                    sentAt = appeal.sentAt
                    status = appeal.status
                    decidedAt = appeal.decidedAt
                    url = appeal.url
                    additionalProperties = appeal.additionalProperties.toMutableMap()
                }

                /** What the merchant changed after the failed review. */
                fun note(note: String) = note(JsonField.of(note))

                /**
                 * Sets [Builder.note] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.note] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun note(note: JsonField<String>) = apply { this.note = note }

                fun sentAt(sentAt: OffsetDateTime) = sentAt(JsonField.of(sentAt))

                /**
                 * Sets [Builder.sentAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sentAt] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sentAt(sentAt: JsonField<OffsetDateTime>) = apply { this.sentAt = sentAt }

                fun status(status: Status) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

                /** Null while the appeal waits for a review. */
                fun decidedAt(decidedAt: OffsetDateTime?) =
                    decidedAt(JsonField.ofNullable(decidedAt))

                /**
                 * Sets [Builder.decidedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.decidedAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun decidedAt(decidedAt: JsonField<OffsetDateTime>) = apply {
                    this.decidedAt = decidedAt
                }

                /** A page of the domain that shows the change. */
                fun url(url: String?) = url(JsonField.ofNullable(url))

                /**
                 * Sets [Builder.url] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.url] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun url(url: JsonField<String>) = apply { this.url = url }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Appeal].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .note()
                 * .sentAt()
                 * .status()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Appeal =
                    Appeal(
                        checkRequired("note", note),
                        checkRequired("sentAt", sentAt),
                        checkRequired("status", status),
                        decidedAt,
                        url,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Appeal = apply {
                if (validated) {
                    return@apply
                }

                note()
                sentAt()
                status().validate()
                decidedAt()
                url()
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
                (if (note.asKnown() == null) 0 else 1) +
                    (if (sentAt.asKnown() == null) 0 else 1) +
                    (status.asKnown()?.validity() ?: 0) +
                    (if (decidedAt.asKnown() == null) 0 else 1) +
                    (if (url.asKnown() == null) 0 else 1)

            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    val PENDING = of("pending")

                    val APPROVED = of("approved")

                    val REJECTED = of("rejected")

                    fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    PENDING,
                    APPROVED,
                    REJECTED,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 *
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 *
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PENDING,
                    APPROVED,
                    REJECTED,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        PENDING -> Value.PENDING
                        APPROVED -> Value.APPROVED
                        REJECTED -> Value.REJECTED
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value is a not
                 *   a known member.
                 */
                fun known(): Known =
                    when (this) {
                        PENDING -> Known.PENDING
                        APPROVED -> Known.APPROVED
                        REJECTED -> Known.REJECTED
                        else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws DodoPaymentsInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw DodoPaymentsInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Status = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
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
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Appeal &&
                    note == other.note &&
                    sentAt == other.sentAt &&
                    status == other.status &&
                    decidedAt == other.decidedAt &&
                    url == other.url &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(note, sentAt, status, decidedAt, url, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Appeal{note=$note, sentAt=$sentAt, status=$status, decidedAt=$decidedAt, url=$url, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is WebsiteDomain &&
                appealAllowed == other.appealAllowed &&
                brandId == other.brandId &&
                canAppeal == other.canAppeal &&
                canResubmit == other.canResubmit &&
                createdAt == other.createdAt &&
                domainName == other.domainName &&
                sharedHost == other.sharedHost &&
                status == other.status &&
                submittedUrls == other.submittedUrls &&
                websiteDomainId == other.websiteDomainId &&
                appeal == other.appeal &&
                failureReason == other.failureReason &&
                holdReason == other.holdReason &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                appealAllowed,
                brandId,
                canAppeal,
                canResubmit,
                createdAt,
                domainName,
                sharedHost,
                status,
                submittedUrls,
                websiteDomainId,
                appeal,
                failureReason,
                holdReason,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "WebsiteDomain{appealAllowed=$appealAllowed, brandId=$brandId, canAppeal=$canAppeal, canResubmit=$canResubmit, createdAt=$createdAt, domainName=$domainName, sharedHost=$sharedHost, status=$status, submittedUrls=$submittedUrls, websiteDomainId=$websiteDomainId, appeal=$appeal, failureReason=$failureReason, holdReason=$holdReason, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BrandListResponse &&
            items == other.items &&
            websiteDomains == other.websiteDomains &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(items, websiteDomains, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BrandListResponse{items=$items, websiteDomains=$websiteDomains, additionalProperties=$additionalProperties}"
}
