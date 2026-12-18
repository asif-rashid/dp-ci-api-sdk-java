package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.OperaCatmosEndpointDetailResponse
import com.chemicalinsightsapi.models.OperaCatmosEndpointNavigatorResponse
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
 * OperaCatmosEndpoint row returned by the by-cichem-id endpoints; the projection property selects
 * the variant.
 */
@Serializable(with = OperaCatmosEndpointProjectionResponse.Serializer::class)
sealed class OperaCatmosEndpointProjectionResponse private constructor() : JsonSerializable {

    /**
     * Detail projection of OPERA CatMOS endpoint predictions (all fields including array columns)
     */
    class OperaCatmosEndpointDetailResponseArm
    internal constructor(@get:JvmName("value") val value: OperaCatmosEndpointDetailResponse) :
        OperaCatmosEndpointProjectionResponse()

    /** Cipher projection of OPERA CatMOS endpoint predictions (optimized for Navigator UI) */
    class OperaCatmosEndpointNavigatorResponseArm
    internal constructor(@get:JvmName("value") val value: OperaCatmosEndpointNavigatorResponse) :
        OperaCatmosEndpointProjectionResponse()

    interface Visitor<R> {
        fun visitOperaCatmosEndpointDetailResponse(
            operaCatmosEndpointDetailResponse: OperaCatmosEndpointDetailResponse
        ): R

        fun visitOperaCatmosEndpointNavigatorResponse(
            operaCatmosEndpointNavigatorResponse: OperaCatmosEndpointNavigatorResponse
        ): R
    }

    fun isOperaCatmosEndpointDetailResponse(): Boolean =
        this is OperaCatmosEndpointDetailResponseArm

    fun isOperaCatmosEndpointNavigatorResponse(): Boolean =
        this is OperaCatmosEndpointNavigatorResponseArm

    fun operaCatmosEndpointDetailResponse(): Optional<OperaCatmosEndpointDetailResponse> =
        if (this is OperaCatmosEndpointDetailResponseArm) Optional.of(value) else Optional.empty()

    fun operaCatmosEndpointNavigatorResponse(): Optional<OperaCatmosEndpointNavigatorResponse> =
        if (this is OperaCatmosEndpointNavigatorResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is OperaCatmosEndpointDetailResponseArm ->
                visitor.visitOperaCatmosEndpointDetailResponse(value)
            is OperaCatmosEndpointNavigatorResponseArm ->
                visitor.visitOperaCatmosEndpointNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is OperaCatmosEndpointDetailResponseArm -> value
            is OperaCatmosEndpointNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OperaCatmosEndpointProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is OperaCatmosEndpointDetailResponseArm ->
                "OperaCatmosEndpointProjectionResponse{operaCatmosEndpointDetailResponse=$value}"
            is OperaCatmosEndpointNavigatorResponseArm ->
                "OperaCatmosEndpointProjectionResponse{operaCatmosEndpointNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<OperaCatmosEndpointProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): OperaCatmosEndpointProjectionResponse {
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
                    OperaCatmosEndpointDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<OperaCatmosEndpointDetailResponse>(
                            root
                        )
                    )
                "cipher-catmos" ->
                    OperaCatmosEndpointNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            OperaCatmosEndpointNavigatorResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match OperaCatmosEndpointDetailResponse or OperaCatmosEndpointNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: OperaCatmosEndpointProjectionResponse) {
            when (value) {
                is OperaCatmosEndpointDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        OperaCatmosEndpointDetailResponse.serializer(),
                        value.value,
                    )
                is OperaCatmosEndpointNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        OperaCatmosEndpointNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofOperaCatmosEndpointDetailResponse(
            operaCatmosEndpointDetailResponse: OperaCatmosEndpointDetailResponse
        ): OperaCatmosEndpointProjectionResponse =
            OperaCatmosEndpointDetailResponseArm(operaCatmosEndpointDetailResponse)

        @JvmStatic
        fun ofOperaCatmosEndpointNavigatorResponse(
            operaCatmosEndpointNavigatorResponse: OperaCatmosEndpointNavigatorResponse
        ): OperaCatmosEndpointProjectionResponse =
            OperaCatmosEndpointNavigatorResponseArm(operaCatmosEndpointNavigatorResponse)
    }
}
