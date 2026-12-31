// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.moderation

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
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

/** Your moderation usage. */
class ModerationRetrieveUsageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val daily: JsonField<List<Daily>>,
    private val screensToNextBlock: JsonField<Long>,
    private val testScreens: JsonField<TestScreens>,
    private val unbilledScreens: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("daily") @ExcludeMissing daily: JsonField<List<Daily>> = JsonMissing.of(),
        @JsonProperty("screens_to_next_block")
        @ExcludeMissing
        screensToNextBlock: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("test_screens")
        @ExcludeMissing
        testScreens: JsonField<TestScreens> = JsonMissing.of(),
        @JsonProperty("unbilled_screens")
        @ExcludeMissing
        unbilledScreens: JsonField<Long> = JsonMissing.of(),
    ) : this(daily, screensToNextBlock, testScreens, unbilledScreens, mutableMapOf())

    /**
     * Your billable screens per UTC day for the last 30 days, charged or not. A day with no screens
     * is not in the list.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun daily(): List<Daily> = daily.getRequired("daily")

    /**
     * Billable screens still needed to fill the next block of 1000. A full block is charged within
     * one hour, so this value is 1000 when your unbilled screens fill whole blocks.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun screensToNextBlock(): Long = screensToNextBlock.getRequired("screens_to_next_block")

    /**
     * Your real test-mode screens for this week. Null in live mode, and when test mode has no real
     * screens at this time.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun testScreens(): TestScreens? = testScreens.getNullable("test_screens")

    /**
     * Billable screens that Dodo Payments has not charged for yet.
     *
     * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun unbilledScreens(): Long = unbilledScreens.getRequired("unbilled_screens")

    /**
     * Returns the raw JSON value of [daily].
     *
     * Unlike [daily], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("daily") @ExcludeMissing fun _daily(): JsonField<List<Daily>> = daily

    /**
     * Returns the raw JSON value of [screensToNextBlock].
     *
     * Unlike [screensToNextBlock], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("screens_to_next_block")
    @ExcludeMissing
    fun _screensToNextBlock(): JsonField<Long> = screensToNextBlock

    /**
     * Returns the raw JSON value of [testScreens].
     *
     * Unlike [testScreens], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("test_screens")
    @ExcludeMissing
    fun _testScreens(): JsonField<TestScreens> = testScreens

    /**
     * Returns the raw JSON value of [unbilledScreens].
     *
     * Unlike [unbilledScreens], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("unbilled_screens")
    @ExcludeMissing
    fun _unbilledScreens(): JsonField<Long> = unbilledScreens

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
         * Returns a mutable builder for constructing an instance of
         * [ModerationRetrieveUsageResponse].
         *
         * The following fields are required:
         * ```kotlin
         * .daily()
         * .screensToNextBlock()
         * .testScreens()
         * .unbilledScreens()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [ModerationRetrieveUsageResponse]. */
    class Builder internal constructor() {

        private var daily: JsonField<MutableList<Daily>>? = null
        private var screensToNextBlock: JsonField<Long>? = null
        private var testScreens: JsonField<TestScreens>? = null
        private var unbilledScreens: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(moderationRetrieveUsageResponse: ModerationRetrieveUsageResponse) =
            apply {
                daily = moderationRetrieveUsageResponse.daily.map { it.toMutableList() }
                screensToNextBlock = moderationRetrieveUsageResponse.screensToNextBlock
                testScreens = moderationRetrieveUsageResponse.testScreens
                unbilledScreens = moderationRetrieveUsageResponse.unbilledScreens
                additionalProperties =
                    moderationRetrieveUsageResponse.additionalProperties.toMutableMap()
            }

        /**
         * Your billable screens per UTC day for the last 30 days, charged or not. A day with no
         * screens is not in the list.
         */
        fun daily(daily: List<Daily>) = daily(JsonField.of(daily))

        /**
         * Sets [Builder.daily] to an arbitrary JSON value.
         *
         * You should usually call [Builder.daily] with a well-typed `List<Daily>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun daily(daily: JsonField<List<Daily>>) = apply {
            this.daily = daily.map { it.toMutableList() }
        }

        /**
         * Adds a single [Daily] to [Builder.daily].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDaily(daily: Daily) = apply {
            this.daily =
                (this.daily ?: JsonField.of(mutableListOf())).also {
                    checkKnown("daily", it).add(daily)
                }
        }

        /**
         * Billable screens still needed to fill the next block of 1000. A full block is charged
         * within one hour, so this value is 1000 when your unbilled screens fill whole blocks.
         */
        fun screensToNextBlock(screensToNextBlock: Long) =
            screensToNextBlock(JsonField.of(screensToNextBlock))

        /**
         * Sets [Builder.screensToNextBlock] to an arbitrary JSON value.
         *
         * You should usually call [Builder.screensToNextBlock] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun screensToNextBlock(screensToNextBlock: JsonField<Long>) = apply {
            this.screensToNextBlock = screensToNextBlock
        }

        /**
         * Your real test-mode screens for this week. Null in live mode, and when test mode has no
         * real screens at this time.
         */
        fun testScreens(testScreens: TestScreens?) = testScreens(JsonField.ofNullable(testScreens))

        /**
         * Sets [Builder.testScreens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.testScreens] with a well-typed [TestScreens] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun testScreens(testScreens: JsonField<TestScreens>) = apply {
            this.testScreens = testScreens
        }

        /** Billable screens that Dodo Payments has not charged for yet. */
        fun unbilledScreens(unbilledScreens: Long) = unbilledScreens(JsonField.of(unbilledScreens))

        /**
         * Sets [Builder.unbilledScreens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unbilledScreens] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun unbilledScreens(unbilledScreens: JsonField<Long>) = apply {
            this.unbilledScreens = unbilledScreens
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
         * Returns an immutable instance of [ModerationRetrieveUsageResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .daily()
         * .screensToNextBlock()
         * .testScreens()
         * .unbilledScreens()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ModerationRetrieveUsageResponse =
            ModerationRetrieveUsageResponse(
                checkRequired("daily", daily).map { it.toImmutable() },
                checkRequired("screensToNextBlock", screensToNextBlock),
                checkRequired("testScreens", testScreens),
                checkRequired("unbilledScreens", unbilledScreens),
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
    fun validate(): ModerationRetrieveUsageResponse = apply {
        if (validated) {
            return@apply
        }

        daily().forEach { it.validate() }
        screensToNextBlock()
        testScreens()?.validate()
        unbilledScreens()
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
        (daily.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (screensToNextBlock.asKnown() == null) 0 else 1) +
            (testScreens.asKnown()?.validity() ?: 0) +
            (if (unbilledScreens.asKnown() == null) 0 else 1)

    class Daily
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val date: JsonField<LocalDate>,
        private val screens: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("date") @ExcludeMissing date: JsonField<LocalDate> = JsonMissing.of(),
            @JsonProperty("screens") @ExcludeMissing screens: JsonField<Long> = JsonMissing.of(),
        ) : this(date, screens, mutableMapOf())

        /**
         * The UTC day.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun date(): LocalDate = date.getRequired("date")

        /**
         * Billable screens on that day.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun screens(): Long = screens.getRequired("screens")

        /**
         * Returns the raw JSON value of [date].
         *
         * Unlike [date], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("date") @ExcludeMissing fun _date(): JsonField<LocalDate> = date

        /**
         * Returns the raw JSON value of [screens].
         *
         * Unlike [screens], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("screens") @ExcludeMissing fun _screens(): JsonField<Long> = screens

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
             * Returns a mutable builder for constructing an instance of [Daily].
             *
             * The following fields are required:
             * ```kotlin
             * .date()
             * .screens()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Daily]. */
        class Builder internal constructor() {

            private var date: JsonField<LocalDate>? = null
            private var screens: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(daily: Daily) = apply {
                date = daily.date
                screens = daily.screens
                additionalProperties = daily.additionalProperties.toMutableMap()
            }

            /** The UTC day. */
            fun date(date: LocalDate) = date(JsonField.of(date))

            /**
             * Sets [Builder.date] to an arbitrary JSON value.
             *
             * You should usually call [Builder.date] with a well-typed [LocalDate] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun date(date: JsonField<LocalDate>) = apply { this.date = date }

            /** Billable screens on that day. */
            fun screens(screens: Long) = screens(JsonField.of(screens))

            /**
             * Sets [Builder.screens] to an arbitrary JSON value.
             *
             * You should usually call [Builder.screens] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun screens(screens: JsonField<Long>) = apply { this.screens = screens }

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
             * Returns an immutable instance of [Daily].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .date()
             * .screens()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Daily =
                Daily(
                    checkRequired("date", date),
                    checkRequired("screens", screens),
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
        fun validate(): Daily = apply {
            if (validated) {
                return@apply
            }

            date()
            screens()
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
            (if (date.asKnown() == null) 0 else 1) + (if (screens.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Daily &&
                date == other.date &&
                screens == other.screens &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(date, screens, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Daily{date=$date, screens=$screens, additionalProperties=$additionalProperties}"
    }

    /**
     * Your real test-mode screens for this week. Null in live mode, and when test mode has no real
     * screens at this time.
     */
    class TestScreens
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val remaining: JsonField<Int>,
        private val resetsAt: JsonField<OffsetDateTime>,
        private val used: JsonField<Int>,
        private val weeklyLimit: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("remaining") @ExcludeMissing remaining: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("resets_at")
            @ExcludeMissing
            resetsAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("used") @ExcludeMissing used: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("weekly_limit")
            @ExcludeMissing
            weeklyLimit: JsonField<Int> = JsonMissing.of(),
        ) : this(remaining, resetsAt, used, weeklyLimit, mutableMapOf())

        /**
         * The real test-mode screens that remain this week.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun remaining(): Int = remaining.getRequired("remaining")

        /**
         * The start of the next week, Monday at 00:00 UTC. `used` then starts at 0 again.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun resetsAt(): OffsetDateTime = resetsAt.getRequired("resets_at")

        /**
         * The real test-mode screens that you used this week. A screen in progress also counts. A
         * screen that returns an error does not count.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun used(): Int = used.getRequired("used")

        /**
         * The number of real test-mode screens for each week.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun weeklyLimit(): Int = weeklyLimit.getRequired("weekly_limit")

        /**
         * Returns the raw JSON value of [remaining].
         *
         * Unlike [remaining], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("remaining") @ExcludeMissing fun _remaining(): JsonField<Int> = remaining

        /**
         * Returns the raw JSON value of [resetsAt].
         *
         * Unlike [resetsAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("resets_at")
        @ExcludeMissing
        fun _resetsAt(): JsonField<OffsetDateTime> = resetsAt

        /**
         * Returns the raw JSON value of [used].
         *
         * Unlike [used], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("used") @ExcludeMissing fun _used(): JsonField<Int> = used

        /**
         * Returns the raw JSON value of [weeklyLimit].
         *
         * Unlike [weeklyLimit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("weekly_limit")
        @ExcludeMissing
        fun _weeklyLimit(): JsonField<Int> = weeklyLimit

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
             * Returns a mutable builder for constructing an instance of [TestScreens].
             *
             * The following fields are required:
             * ```kotlin
             * .remaining()
             * .resetsAt()
             * .used()
             * .weeklyLimit()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [TestScreens]. */
        class Builder internal constructor() {

            private var remaining: JsonField<Int>? = null
            private var resetsAt: JsonField<OffsetDateTime>? = null
            private var used: JsonField<Int>? = null
            private var weeklyLimit: JsonField<Int>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(testScreens: TestScreens) = apply {
                remaining = testScreens.remaining
                resetsAt = testScreens.resetsAt
                used = testScreens.used
                weeklyLimit = testScreens.weeklyLimit
                additionalProperties = testScreens.additionalProperties.toMutableMap()
            }

            /** The real test-mode screens that remain this week. */
            fun remaining(remaining: Int) = remaining(JsonField.of(remaining))

            /**
             * Sets [Builder.remaining] to an arbitrary JSON value.
             *
             * You should usually call [Builder.remaining] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun remaining(remaining: JsonField<Int>) = apply { this.remaining = remaining }

            /** The start of the next week, Monday at 00:00 UTC. `used` then starts at 0 again. */
            fun resetsAt(resetsAt: OffsetDateTime) = resetsAt(JsonField.of(resetsAt))

            /**
             * Sets [Builder.resetsAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resetsAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun resetsAt(resetsAt: JsonField<OffsetDateTime>) = apply { this.resetsAt = resetsAt }

            /**
             * The real test-mode screens that you used this week. A screen in progress also counts.
             * A screen that returns an error does not count.
             */
            fun used(used: Int) = used(JsonField.of(used))

            /**
             * Sets [Builder.used] to an arbitrary JSON value.
             *
             * You should usually call [Builder.used] with a well-typed [Int] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun used(used: JsonField<Int>) = apply { this.used = used }

            /** The number of real test-mode screens for each week. */
            fun weeklyLimit(weeklyLimit: Int) = weeklyLimit(JsonField.of(weeklyLimit))

            /**
             * Sets [Builder.weeklyLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.weeklyLimit] with a well-typed [Int] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun weeklyLimit(weeklyLimit: JsonField<Int>) = apply { this.weeklyLimit = weeklyLimit }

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
             * Returns an immutable instance of [TestScreens].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .remaining()
             * .resetsAt()
             * .used()
             * .weeklyLimit()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TestScreens =
                TestScreens(
                    checkRequired("remaining", remaining),
                    checkRequired("resetsAt", resetsAt),
                    checkRequired("used", used),
                    checkRequired("weeklyLimit", weeklyLimit),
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
        fun validate(): TestScreens = apply {
            if (validated) {
                return@apply
            }

            remaining()
            resetsAt()
            used()
            weeklyLimit()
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
            (if (remaining.asKnown() == null) 0 else 1) +
                (if (resetsAt.asKnown() == null) 0 else 1) +
                (if (used.asKnown() == null) 0 else 1) +
                (if (weeklyLimit.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TestScreens &&
                remaining == other.remaining &&
                resetsAt == other.resetsAt &&
                used == other.used &&
                weeklyLimit == other.weeklyLimit &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(remaining, resetsAt, used, weeklyLimit, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TestScreens{remaining=$remaining, resetsAt=$resetsAt, used=$used, weeklyLimit=$weeklyLimit, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ModerationRetrieveUsageResponse &&
            daily == other.daily &&
            screensToNextBlock == other.screensToNextBlock &&
            testScreens == other.testScreens &&
            unbilledScreens == other.unbilledScreens &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(daily, screensToNextBlock, testScreens, unbilledScreens, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ModerationRetrieveUsageResponse{daily=$daily, screensToNextBlock=$screensToNextBlock, testScreens=$testScreens, unbilledScreens=$unbilledScreens, additionalProperties=$additionalProperties}"
}
