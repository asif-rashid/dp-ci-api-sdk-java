package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.McRepresentativeSampleNavigatorMbcDistHistoSearchResponse
import com.chemicalinsightsapi.models.McRepresentativeSampleSearchResponse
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

/**
 * Response for the mc representative sample endpoint; the projection property selects the variant.
 */
@Serializable(with = McRepresentativeSampleProjectionResponse.Serializer::class)
sealed class McRepresentativeSampleProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for mc representative sample */
    class McRepresentativeSampleSearchResponseArm
    internal constructor(@get:JvmName("value") val value: McRepresentativeSampleSearchResponse) :
        McRepresentativeSampleProjectionResponse()

    /** Search response wrapper for mc representative sample cipher-mbc-dist-histo projection */
    class McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: McRepresentativeSampleNavigatorMbcDistHistoSearchResponse
    ) : McRepresentativeSampleProjectionResponse()

    interface Visitor<R> {
        fun visitMcRepresentativeSampleSearchResponse(
            mcRepresentativeSampleSearchResponse: McRepresentativeSampleSearchResponse
        ): R

        fun visitMcRepresentativeSampleNavigatorMbcDistHistoSearchResponse(
            mcRepresentativeSampleNavigatorMbcDistHistoSearchResponse:
                McRepresentativeSampleNavigatorMbcDistHistoSearchResponse
        ): R
    }

    fun isMcRepresentativeSampleSearchResponse(): Boolean =
        this is McRepresentativeSampleSearchResponseArm

    fun isMcRepresentativeSampleNavigatorMbcDistHistoSearchResponse(): Boolean =
        this is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm

    fun mcRepresentativeSampleSearchResponse(): Optional<McRepresentativeSampleSearchResponse> =
        if (this is McRepresentativeSampleSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun mcRepresentativeSampleNavigatorMbcDistHistoSearchResponse():
        Optional<McRepresentativeSampleNavigatorMbcDistHistoSearchResponse> =
        if (this is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is McRepresentativeSampleSearchResponseArm ->
                visitor.visitMcRepresentativeSampleSearchResponse(value)
            is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm ->
                visitor.visitMcRepresentativeSampleNavigatorMbcDistHistoSearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is McRepresentativeSampleSearchResponseArm -> value
            is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McRepresentativeSampleProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is McRepresentativeSampleSearchResponseArm ->
                "McRepresentativeSampleProjectionResponse{mcRepresentativeSampleSearchResponse=$value}"
            is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm ->
                "McRepresentativeSampleProjectionResponse{mcRepresentativeSampleNavigatorMbcDistHistoSearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<McRepresentativeSampleProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): McRepresentativeSampleProjectionResponse {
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
                    McRepresentativeSampleSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            McRepresentativeSampleSearchResponse
                        >(
                            root
                        )
                    )
                "cipher-mbc-dist-histo" ->
                    McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            McRepresentativeSampleNavigatorMbcDistHistoSearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match McRepresentativeSampleSearchResponse or McRepresentativeSampleNavigatorMbcDistHistoSearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: McRepresentativeSampleProjectionResponse) {
            when (value) {
                is McRepresentativeSampleSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        McRepresentativeSampleSearchResponse.serializer(),
                        value.value,
                    )
                is McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        McRepresentativeSampleNavigatorMbcDistHistoSearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofMcRepresentativeSampleSearchResponse(
            mcRepresentativeSampleSearchResponse: McRepresentativeSampleSearchResponse
        ): McRepresentativeSampleProjectionResponse =
            McRepresentativeSampleSearchResponseArm(mcRepresentativeSampleSearchResponse)

        @JvmStatic
        fun ofMcRepresentativeSampleNavigatorMbcDistHistoSearchResponse(
            mcRepresentativeSampleNavigatorMbcDistHistoSearchResponse:
                McRepresentativeSampleNavigatorMbcDistHistoSearchResponse
        ): McRepresentativeSampleProjectionResponse =
            McRepresentativeSampleNavigatorMbcDistHistoSearchResponseArm(
                mcRepresentativeSampleNavigatorMbcDistHistoSearchResponse
            )
    }
}
