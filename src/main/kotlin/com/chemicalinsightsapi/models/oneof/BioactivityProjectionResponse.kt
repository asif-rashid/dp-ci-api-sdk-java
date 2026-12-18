package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.BioactivityNavigatorPotencyDetailsSearchResponse
import com.chemicalinsightsapi.models.BioactivitySearchResponse
import java.util.Optional
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement

/** Response for the bioactivity endpoint; the projection property selects the variant. */
@Serializable(with = BioactivityProjectionResponse.Serializer::class)
sealed class BioactivityProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for bioactivity */
    class BioactivitySearchResponseArm
    internal constructor(@get:JvmName("value") val value: BioactivitySearchResponse) :
        BioactivityProjectionResponse()

    /** Search result wrapper for the cipher-potency-details projection of bioactivity. */
    class BioactivityNavigatorPotencyDetailsSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivityNavigatorPotencyDetailsSearchResponse
    ) : BioactivityProjectionResponse()

    interface Visitor<R> {
        fun visitBioactivitySearchResponse(bioactivitySearchResponse: BioactivitySearchResponse): R

        fun visitBioactivityNavigatorPotencyDetailsSearchResponse(
            bioactivityNavigatorPotencyDetailsSearchResponse:
                BioactivityNavigatorPotencyDetailsSearchResponse
        ): R
    }

    fun isBioactivitySearchResponse(): Boolean = this is BioactivitySearchResponseArm

    fun isBioactivityNavigatorPotencyDetailsSearchResponse(): Boolean =
        this is BioactivityNavigatorPotencyDetailsSearchResponseArm

    fun bioactivitySearchResponse(): Optional<BioactivitySearchResponse> =
        if (this is BioactivitySearchResponseArm) Optional.of(value) else Optional.empty()

    fun bioactivityNavigatorPotencyDetailsSearchResponse():
        Optional<BioactivityNavigatorPotencyDetailsSearchResponse> =
        if (this is BioactivityNavigatorPotencyDetailsSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is BioactivitySearchResponseArm -> visitor.visitBioactivitySearchResponse(value)
            is BioactivityNavigatorPotencyDetailsSearchResponseArm ->
                visitor.visitBioactivityNavigatorPotencyDetailsSearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is BioactivitySearchResponseArm -> value
            is BioactivityNavigatorPotencyDetailsSearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivityProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is BioactivitySearchResponseArm ->
                "BioactivityProjectionResponse{bioactivitySearchResponse=$value}"
            is BioactivityNavigatorPotencyDetailsSearchResponseArm ->
                "BioactivityProjectionResponse{bioactivityNavigatorPotencyDetailsSearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<BioactivityProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): BioactivityProjectionResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "detail" ->
                    BioactivitySearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<BioactivitySearchResponse>(root)
                    )
                "cipher-potency-details" ->
                    BioactivityNavigatorPotencyDetailsSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivityNavigatorPotencyDetailsSearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match BioactivitySearchResponse or BioactivityNavigatorPotencyDetailsSearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: BioactivityProjectionResponse) {
            when (value) {
                is BioactivitySearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySearchResponse.serializer(),
                        value.value,
                    )
                is BioactivityNavigatorPotencyDetailsSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivityNavigatorPotencyDetailsSearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofBioactivitySearchResponse(
            bioactivitySearchResponse: BioactivitySearchResponse
        ): BioactivityProjectionResponse = BioactivitySearchResponseArm(bioactivitySearchResponse)

        @JvmStatic
        fun ofBioactivityNavigatorPotencyDetailsSearchResponse(
            bioactivityNavigatorPotencyDetailsSearchResponse:
                BioactivityNavigatorPotencyDetailsSearchResponse
        ): BioactivityProjectionResponse =
            BioactivityNavigatorPotencyDetailsSearchResponseArm(
                bioactivityNavigatorPotencyDetailsSearchResponse
            )
    }
}
