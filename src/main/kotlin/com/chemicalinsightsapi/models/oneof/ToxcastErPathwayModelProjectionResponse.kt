package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ToxcastErPathwayModelDetailResponse
import com.chemicalinsightsapi.models.ToxcastErPathwayModelNavigatorResponse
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
 * ToxcastErPathwayModel row returned by the by-cichem-id endpoints; the projection property selects
 * the variant.
 */
@Serializable(with = ToxcastErPathwayModelProjectionResponse.Serializer::class)
sealed class ToxcastErPathwayModelProjectionResponse private constructor() : JsonSerializable {

    /**
     * Detail projection of ToxCast ER pathway model (all fields including threshold values and
     * references)
     */
    class ToxcastErPathwayModelDetailResponseArm
    internal constructor(@get:JvmName("value") val value: ToxcastErPathwayModelDetailResponse) :
        ToxcastErPathwayModelProjectionResponse()

    /** Cipher projection of ToxCast ER pathway model, flattened for UI presentation */
    class ToxcastErPathwayModelNavigatorResponseArm
    internal constructor(@get:JvmName("value") val value: ToxcastErPathwayModelNavigatorResponse) :
        ToxcastErPathwayModelProjectionResponse()

    interface Visitor<R> {
        fun visitToxcastErPathwayModelDetailResponse(
            toxcastErPathwayModelDetailResponse: ToxcastErPathwayModelDetailResponse
        ): R

        fun visitToxcastErPathwayModelNavigatorResponse(
            toxcastErPathwayModelNavigatorResponse: ToxcastErPathwayModelNavigatorResponse
        ): R
    }

    fun isToxcastErPathwayModelDetailResponse(): Boolean =
        this is ToxcastErPathwayModelDetailResponseArm

    fun isToxcastErPathwayModelNavigatorResponse(): Boolean =
        this is ToxcastErPathwayModelNavigatorResponseArm

    fun toxcastErPathwayModelDetailResponse(): Optional<ToxcastErPathwayModelDetailResponse> =
        if (this is ToxcastErPathwayModelDetailResponseArm) Optional.of(value) else Optional.empty()

    fun toxcastErPathwayModelNavigatorResponse(): Optional<ToxcastErPathwayModelNavigatorResponse> =
        if (this is ToxcastErPathwayModelNavigatorResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ToxcastErPathwayModelDetailResponseArm ->
                visitor.visitToxcastErPathwayModelDetailResponse(value)
            is ToxcastErPathwayModelNavigatorResponseArm ->
                visitor.visitToxcastErPathwayModelNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ToxcastErPathwayModelDetailResponseArm -> value
            is ToxcastErPathwayModelNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ToxcastErPathwayModelProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ToxcastErPathwayModelDetailResponseArm ->
                "ToxcastErPathwayModelProjectionResponse{toxcastErPathwayModelDetailResponse=$value}"
            is ToxcastErPathwayModelNavigatorResponseArm ->
                "ToxcastErPathwayModelProjectionResponse{toxcastErPathwayModelNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ToxcastErPathwayModelProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ToxcastErPathwayModelProjectionResponse {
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
                    ToxcastErPathwayModelDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ToxcastErPathwayModelDetailResponse>(
                            root
                        )
                    )
                "cipher-toxcast-er" ->
                    ToxcastErPathwayModelNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ToxcastErPathwayModelNavigatorResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ToxcastErPathwayModelDetailResponse or ToxcastErPathwayModelNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ToxcastErPathwayModelProjectionResponse) {
            when (value) {
                is ToxcastErPathwayModelDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        ToxcastErPathwayModelDetailResponse.serializer(),
                        value.value,
                    )
                is ToxcastErPathwayModelNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        ToxcastErPathwayModelNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofToxcastErPathwayModelDetailResponse(
            toxcastErPathwayModelDetailResponse: ToxcastErPathwayModelDetailResponse
        ): ToxcastErPathwayModelProjectionResponse =
            ToxcastErPathwayModelDetailResponseArm(toxcastErPathwayModelDetailResponse)

        @JvmStatic
        fun ofToxcastErPathwayModelNavigatorResponse(
            toxcastErPathwayModelNavigatorResponse: ToxcastErPathwayModelNavigatorResponse
        ): ToxcastErPathwayModelProjectionResponse =
            ToxcastErPathwayModelNavigatorResponseArm(toxcastErPathwayModelNavigatorResponse)
    }
}
