// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.upsellfunnels

import com.dodopayments.api.core.BaseDeserializer
import com.dodopayments.api.core.BaseSerializer
import com.dodopayments.api.core.ExcludeMissing
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.JsonMissing
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.checkKnown
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.getOrThrow
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.dodopayments.api.models.misc.CountryCode
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Collections
import java.util.Objects

/** A customer who does not match the condition skips the offer. */
@JsonDeserialize(using = UpsellOfferCondition.Deserializer::class)
@JsonSerialize(using = UpsellOfferCondition.Serializer::class)
class UpsellOfferCondition
private constructor(
    private val oneClickAvailable: OneClickAvailable? = null,
    private val countryIn: CountryIn? = null,
    private val productBoughtIn: ProductBoughtIn? = null,
    private val _json: JsonValue? = null,
) {

    /** The customer can pay for the offer with one click. */
    fun oneClickAvailable(): OneClickAvailable? = oneClickAvailable

    /** The billing country of the first payment is one of `countries`. */
    fun countryIn(): CountryIn? = countryIn

    /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
    fun productBoughtIn(): ProductBoughtIn? = productBoughtIn

    fun isOneClickAvailable(): Boolean = oneClickAvailable != null

    fun isCountryIn(): Boolean = countryIn != null

    fun isProductBoughtIn(): Boolean = productBoughtIn != null

    /** The customer can pay for the offer with one click. */
    fun asOneClickAvailable(): OneClickAvailable = oneClickAvailable.getOrThrow("oneClickAvailable")

    /** The billing country of the first payment is one of `countries`. */
    fun asCountryIn(): CountryIn = countryIn.getOrThrow("countryIn")

    /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
    fun asProductBoughtIn(): ProductBoughtIn = productBoughtIn.getOrThrow("productBoughtIn")

    fun _json(): JsonValue? = _json

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```kotlin
     * import com.dodopayments.api.core.JsonValue
     *
     * val result: String? = upsellOfferCondition.accept(object : UpsellOfferCondition.Visitor<String?> {
     *     override fun visitOneClickAvailable(oneClickAvailable: OneClickAvailable): String? = oneClickAvailable.toString()
     *
     *     // ...
     *
     *     override fun unknown(json: JsonValue?): String? {
     *         // Or inspect the `json`.
     *         return null
     *     }
     * })
     * ```
     *
     * @throws DodoPaymentsInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
     *   and the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            oneClickAvailable != null -> visitor.visitOneClickAvailable(oneClickAvailable)
            countryIn != null -> visitor.visitCountryIn(countryIn)
            productBoughtIn != null -> visitor.visitProductBoughtIn(productBoughtIn)
            else -> visitor.unknown(_json)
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
    fun validate(): UpsellOfferCondition = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitOneClickAvailable(oneClickAvailable: OneClickAvailable) {
                    oneClickAvailable.validate()
                }

                override fun visitCountryIn(countryIn: CountryIn) {
                    countryIn.validate()
                }

                override fun visitProductBoughtIn(productBoughtIn: ProductBoughtIn) {
                    productBoughtIn.validate()
                }
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitOneClickAvailable(oneClickAvailable: OneClickAvailable) =
                    oneClickAvailable.validity()

                override fun visitCountryIn(countryIn: CountryIn) = countryIn.validity()

                override fun visitProductBoughtIn(productBoughtIn: ProductBoughtIn) =
                    productBoughtIn.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UpsellOfferCondition &&
            oneClickAvailable == other.oneClickAvailable &&
            countryIn == other.countryIn &&
            productBoughtIn == other.productBoughtIn
    }

    override fun hashCode(): Int = Objects.hash(oneClickAvailable, countryIn, productBoughtIn)

    override fun toString(): String =
        when {
            oneClickAvailable != null ->
                "UpsellOfferCondition{oneClickAvailable=$oneClickAvailable}"
            countryIn != null -> "UpsellOfferCondition{countryIn=$countryIn}"
            productBoughtIn != null -> "UpsellOfferCondition{productBoughtIn=$productBoughtIn}"
            _json != null -> "UpsellOfferCondition{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid UpsellOfferCondition")
        }

    companion object {

        /** The customer can pay for the offer with one click. */
        fun ofOneClickAvailable(oneClickAvailable: OneClickAvailable) =
            UpsellOfferCondition(oneClickAvailable = oneClickAvailable)

        /** The billing country of the first payment is one of `countries`. */
        fun ofCountryIn(countryIn: CountryIn) = UpsellOfferCondition(countryIn = countryIn)

        /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
        fun ofProductBoughtIn(productBoughtIn: ProductBoughtIn) =
            UpsellOfferCondition(productBoughtIn = productBoughtIn)
    }

    /**
     * An interface that defines how to map each variant of [UpsellOfferCondition] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** The customer can pay for the offer with one click. */
        fun visitOneClickAvailable(oneClickAvailable: OneClickAvailable): T

        /** The billing country of the first payment is one of `countries`. */
        fun visitCountryIn(countryIn: CountryIn): T

        /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
        fun visitProductBoughtIn(productBoughtIn: ProductBoughtIn): T

        /**
         * Maps an unknown variant of [UpsellOfferCondition] to a value of type [T].
         *
         * An instance of [UpsellOfferCondition] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws DodoPaymentsInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw DodoPaymentsInvalidDataException("Unknown UpsellOfferCondition: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<UpsellOfferCondition>(UpsellOfferCondition::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): UpsellOfferCondition {
            val json = JsonValue.fromJsonNode(node)
            val kind = json.asObject()?.get("kind")?.asString()

            when (kind) {
                "one_click_available" -> {
                    return tryDeserialize(node, jacksonTypeRef<OneClickAvailable>())?.let {
                        UpsellOfferCondition(oneClickAvailable = it, _json = json)
                    } ?: UpsellOfferCondition(_json = json)
                }
                "country_in" -> {
                    return tryDeserialize(node, jacksonTypeRef<CountryIn>())?.let {
                        UpsellOfferCondition(countryIn = it, _json = json)
                    } ?: UpsellOfferCondition(_json = json)
                }
                "product_bought_in" -> {
                    return tryDeserialize(node, jacksonTypeRef<ProductBoughtIn>())?.let {
                        UpsellOfferCondition(productBoughtIn = it, _json = json)
                    } ?: UpsellOfferCondition(_json = json)
                }
            }

            return UpsellOfferCondition(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<UpsellOfferCondition>(UpsellOfferCondition::class) {

        override fun serialize(
            value: UpsellOfferCondition,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.oneClickAvailable != null -> generator.writeObject(value.oneClickAvailable)
                value.countryIn != null -> generator.writeObject(value.countryIn)
                value.productBoughtIn != null -> generator.writeObject(value.productBoughtIn)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid UpsellOfferCondition")
            }
        }
    }

    /** The customer can pay for the offer with one click. */
    class OneClickAvailable
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val kind: JsonValue,
        private val params: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("kind") @ExcludeMissing kind: JsonValue = JsonMissing.of(),
            @JsonProperty("params") @ExcludeMissing params: JsonValue = JsonMissing.of(),
        ) : this(kind, params, mutableMapOf())

        /**
         * Expected to always return the following:
         * ```kotlin
         * JsonValue.from("one_click_available")
         * ```
         *
         * However, this method can be useful for debugging and logging (e.g. if the server
         * responded with an unexpected value).
         */
        @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonValue = kind

        /**
         * The customer can pay for the offer with one click.
         *
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```kotlin
         * val myObject: MyClass = oneClickAvailable.params().convert(MyClass::class.java)
         * ```
         */
        @JsonProperty("params") @ExcludeMissing fun _params(): JsonValue = params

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
             * Returns a mutable builder for constructing an instance of [OneClickAvailable].
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [OneClickAvailable]. */
        class Builder internal constructor() {

            private var kind: JsonValue = JsonValue.from("one_click_available")
            private var params: JsonValue? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(oneClickAvailable: OneClickAvailable) = apply {
                kind = oneClickAvailable.kind
                params = oneClickAvailable.params
                additionalProperties = oneClickAvailable.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```kotlin
             * JsonValue.from("one_click_available")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun kind(kind: JsonValue) = apply { this.kind = kind }

            /** The customer can pay for the offer with one click. */
            fun params(params: JsonValue) = apply { this.params = params }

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
             * Returns an immutable instance of [OneClickAvailable].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): OneClickAvailable =
                OneClickAvailable(
                    kind,
                    checkRequired("params", params),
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
        fun validate(): OneClickAvailable = apply {
            if (validated) {
                return@apply
            }

            _kind().let {
                if (it != JsonValue.from("one_click_available")) {
                    throw DodoPaymentsInvalidDataException("'kind' is invalid, received $it")
                }
            }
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
            kind.let { if (it == JsonValue.from("one_click_available")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is OneClickAvailable &&
                kind == other.kind &&
                params == other.params &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(kind, params, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "OneClickAvailable{kind=$kind, params=$params, additionalProperties=$additionalProperties}"
    }

    /** The billing country of the first payment is one of `countries`. */
    class CountryIn
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val kind: JsonValue,
        private val params: JsonField<Params>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("kind") @ExcludeMissing kind: JsonValue = JsonMissing.of(),
            @JsonProperty("params") @ExcludeMissing params: JsonField<Params> = JsonMissing.of(),
        ) : this(kind, params, mutableMapOf())

        /**
         * Expected to always return the following:
         * ```kotlin
         * JsonValue.from("country_in")
         * ```
         *
         * However, this method can be useful for debugging and logging (e.g. if the server
         * responded with an unexpected value).
         */
        @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonValue = kind

        /**
         * The billing country of the first payment is one of `countries`.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun params(): Params = params.getRequired("params")

        /**
         * Returns the raw JSON value of [params].
         *
         * Unlike [params], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("params") @ExcludeMissing fun _params(): JsonField<Params> = params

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
             * Returns a mutable builder for constructing an instance of [CountryIn].
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [CountryIn]. */
        class Builder internal constructor() {

            private var kind: JsonValue = JsonValue.from("country_in")
            private var params: JsonField<Params>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(countryIn: CountryIn) = apply {
                kind = countryIn.kind
                params = countryIn.params
                additionalProperties = countryIn.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```kotlin
             * JsonValue.from("country_in")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun kind(kind: JsonValue) = apply { this.kind = kind }

            /** The billing country of the first payment is one of `countries`. */
            fun params(params: Params) = params(JsonField.of(params))

            /**
             * Sets [Builder.params] to an arbitrary JSON value.
             *
             * You should usually call [Builder.params] with a well-typed [Params] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun params(params: JsonField<Params>) = apply { this.params = params }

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
             * Returns an immutable instance of [CountryIn].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CountryIn =
                CountryIn(
                    kind,
                    checkRequired("params", params),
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
        fun validate(): CountryIn = apply {
            if (validated) {
                return@apply
            }

            _kind().let {
                if (it != JsonValue.from("country_in")) {
                    throw DodoPaymentsInvalidDataException("'kind' is invalid, received $it")
                }
            }
            params().validate()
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
            kind.let { if (it == JsonValue.from("country_in")) 1 else 0 } +
                (params.asKnown()?.validity() ?: 0)

        /** The billing country of the first payment is one of `countries`. */
        class Params
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val countries: JsonField<List<CountryCode>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("countries")
                @ExcludeMissing
                countries: JsonField<List<CountryCode>> = JsonMissing.of()
            ) : this(countries, mutableMapOf())

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun countries(): List<CountryCode> = countries.getRequired("countries")

            /**
             * Returns the raw JSON value of [countries].
             *
             * Unlike [countries], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("countries")
            @ExcludeMissing
            fun _countries(): JsonField<List<CountryCode>> = countries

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
                 * Returns a mutable builder for constructing an instance of [Params].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .countries()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Params]. */
            class Builder internal constructor() {

                private var countries: JsonField<MutableList<CountryCode>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(params: Params) = apply {
                    countries = params.countries.map { it.toMutableList() }
                    additionalProperties = params.additionalProperties.toMutableMap()
                }

                fun countries(countries: List<CountryCode>) = countries(JsonField.of(countries))

                /**
                 * Sets [Builder.countries] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.countries] with a well-typed `List<CountryCode>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun countries(countries: JsonField<List<CountryCode>>) = apply {
                    this.countries = countries.map { it.toMutableList() }
                }

                /**
                 * Adds a single [CountryCode] to [countries].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addCountry(country: CountryCode) = apply {
                    countries =
                        (countries ?: JsonField.of(mutableListOf())).also {
                            checkKnown("countries", it).add(country)
                        }
                }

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
                 * Returns an immutable instance of [Params].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .countries()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Params =
                    Params(
                        checkRequired("countries", countries).map { it.toImmutable() },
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
            fun validate(): Params = apply {
                if (validated) {
                    return@apply
                }

                countries().forEach { it.validate() }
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
                (countries.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Params &&
                    countries == other.countries &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(countries, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Params{countries=$countries, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CountryIn &&
                kind == other.kind &&
                params == other.params &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(kind, params, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CountryIn{kind=$kind, params=$params, additionalProperties=$additionalProperties}"
    }

    /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
    class ProductBoughtIn
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val kind: JsonValue,
        private val params: JsonField<Params>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("kind") @ExcludeMissing kind: JsonValue = JsonMissing.of(),
            @JsonProperty("params") @ExcludeMissing params: JsonField<Params> = JsonMissing.of(),
        ) : this(kind, params, mutableMapOf())

        /**
         * Expected to always return the following:
         * ```kotlin
         * JsonValue.from("product_bought_in")
         * ```
         *
         * However, this method can be useful for debugging and logging (e.g. if the server
         * responded with an unexpected value).
         */
        @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonValue = kind

        /**
         * The first payment has one of `product_ids`. The funnel trigger must be a collection.
         *
         * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun params(): Params = params.getRequired("params")

        /**
         * Returns the raw JSON value of [params].
         *
         * Unlike [params], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("params") @ExcludeMissing fun _params(): JsonField<Params> = params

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
             * Returns a mutable builder for constructing an instance of [ProductBoughtIn].
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [ProductBoughtIn]. */
        class Builder internal constructor() {

            private var kind: JsonValue = JsonValue.from("product_bought_in")
            private var params: JsonField<Params>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(productBoughtIn: ProductBoughtIn) = apply {
                kind = productBoughtIn.kind
                params = productBoughtIn.params
                additionalProperties = productBoughtIn.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```kotlin
             * JsonValue.from("product_bought_in")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun kind(kind: JsonValue) = apply { this.kind = kind }

            /**
             * The first payment has one of `product_ids`. The funnel trigger must be a collection.
             */
            fun params(params: Params) = params(JsonField.of(params))

            /**
             * Sets [Builder.params] to an arbitrary JSON value.
             *
             * You should usually call [Builder.params] with a well-typed [Params] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun params(params: JsonField<Params>) = apply { this.params = params }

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
             * Returns an immutable instance of [ProductBoughtIn].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .params()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ProductBoughtIn =
                ProductBoughtIn(
                    kind,
                    checkRequired("params", params),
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
        fun validate(): ProductBoughtIn = apply {
            if (validated) {
                return@apply
            }

            _kind().let {
                if (it != JsonValue.from("product_bought_in")) {
                    throw DodoPaymentsInvalidDataException("'kind' is invalid, received $it")
                }
            }
            params().validate()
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
            kind.let { if (it == JsonValue.from("product_bought_in")) 1 else 0 } +
                (params.asKnown()?.validity() ?: 0)

        /** The first payment has one of `product_ids`. The funnel trigger must be a collection. */
        class Params
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val productIds: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("product_ids")
                @ExcludeMissing
                productIds: JsonField<List<String>> = JsonMissing.of()
            ) : this(productIds, mutableMapOf())

            /**
             * @throws DodoPaymentsInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun productIds(): List<String> = productIds.getRequired("product_ids")

            /**
             * Returns the raw JSON value of [productIds].
             *
             * Unlike [productIds], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("product_ids")
            @ExcludeMissing
            fun _productIds(): JsonField<List<String>> = productIds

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
                 * Returns a mutable builder for constructing an instance of [Params].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .productIds()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Params]. */
            class Builder internal constructor() {

                private var productIds: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(params: Params) = apply {
                    productIds = params.productIds.map { it.toMutableList() }
                    additionalProperties = params.additionalProperties.toMutableMap()
                }

                fun productIds(productIds: List<String>) = productIds(JsonField.of(productIds))

                /**
                 * Sets [Builder.productIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.productIds] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun productIds(productIds: JsonField<List<String>>) = apply {
                    this.productIds = productIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [productIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addProductId(productId: String) = apply {
                    productIds =
                        (productIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("productIds", it).add(productId)
                        }
                }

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
                 * Returns an immutable instance of [Params].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .productIds()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Params =
                    Params(
                        checkRequired("productIds", productIds).map { it.toImmutable() },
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
            fun validate(): Params = apply {
                if (validated) {
                    return@apply
                }

                productIds()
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
            internal fun validity(): Int = (productIds.asKnown()?.size ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Params &&
                    productIds == other.productIds &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(productIds, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Params{productIds=$productIds, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ProductBoughtIn &&
                kind == other.kind &&
                params == other.params &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(kind, params, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ProductBoughtIn{kind=$kind, params=$params, additionalProperties=$additionalProperties}"
    }
}
