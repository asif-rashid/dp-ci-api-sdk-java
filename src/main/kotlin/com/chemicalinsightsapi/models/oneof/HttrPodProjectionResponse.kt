package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.HttrPodDetailResponse
import com.chemicalinsightsapi.models.HttrPodNavigatorResponse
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
 * HttrPod item returned by the by-cichem-id endpoints; the projection property selects the variant.
 */
@Serializable(with = HttrPodProjectionResponse.Serializer::class)
sealed class HttrPodProjectionResponse private constructor() : JsonSerializable {

    /** HTTR POD detail response */
    class HttrPodDetailResponseArm
    internal constructor(@get:JvmName("value") val value: HttrPodDetailResponse) :
        HttrPodProjectionResponse()

    /** HTTR POD navigator response */
    class HttrPodNavigatorResponseArm
    internal constructor(@get:JvmName("value") val value: HttrPodNavigatorResponse) :
        HttrPodProjectionResponse()

    interface Visitor<R> {
        fun visitHttrPodDetailResponse(httrPodDetailResponse: HttrPodDetailResponse): R

        fun visitHttrPodNavigatorResponse(httrPodNavigatorResponse: HttrPodNavigatorResponse): R
    }

    fun isHttrPodDetailResponse(): Boolean = this is HttrPodDetailResponseArm

    fun isHttrPodNavigatorResponse(): Boolean = this is HttrPodNavigatorResponseArm

    fun httrPodDetailResponse(): Optional<HttrPodDetailResponse> =
        if (this is HttrPodDetailResponseArm) Optional.of(value) else Optional.empty()

    fun httrPodNavigatorResponse(): Optional<HttrPodNavigatorResponse> =
        if (this is HttrPodNavigatorResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is HttrPodDetailResponseArm -> visitor.visitHttrPodDetailResponse(value)
            is HttrPodNavigatorResponseArm -> visitor.visitHttrPodNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is HttrPodDetailResponseArm -> value
            is HttrPodNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttrPodProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is HttrPodDetailResponseArm -> "HttrPodProjectionResponse{httrPodDetailResponse=$value}"
            is HttrPodNavigatorResponseArm ->
                "HttrPodProjectionResponse{httrPodNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<HttrPodProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): HttrPodProjectionResponse {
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
                    HttrPodDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HttrPodDetailResponse>(root)
                    )
                "cipher-httr-pod" ->
                    HttrPodNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HttrPodNavigatorResponse>(root)
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match HttrPodDetailResponse or HttrPodNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: HttrPodProjectionResponse) {
            when (value) {
                is HttrPodDetailResponseArm ->
                    encoder.encodeSerializableValue(HttrPodDetailResponse.serializer(), value.value)
                is HttrPodNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        HttrPodNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofHttrPodDetailResponse(
            httrPodDetailResponse: HttrPodDetailResponse
        ): HttrPodProjectionResponse = HttrPodDetailResponseArm(httrPodDetailResponse)

        @JvmStatic
        fun ofHttrPodNavigatorResponse(
            httrPodNavigatorResponse: HttrPodNavigatorResponse
        ): HttrPodProjectionResponse = HttrPodNavigatorResponseArm(httrPodNavigatorResponse)
    }
}
