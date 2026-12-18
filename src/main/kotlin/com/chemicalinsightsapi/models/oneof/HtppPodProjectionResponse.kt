package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.HtppPodDetailResponse
import com.chemicalinsightsapi.models.ProfilingPodNavigatorWrapperResponse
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
 * HtppPod item returned by the by-cichem-id endpoints; the projection property selects the variant.
 */
@Serializable(with = HtppPodProjectionResponse.Serializer::class)
sealed class HtppPodProjectionResponse private constructor() : JsonSerializable {

    /** HTPP POD detail response */
    class HtppPodDetailResponseArm
    internal constructor(@get:JvmName("value") val value: HtppPodDetailResponse) :
        HtppPodProjectionResponse()

    /** POD navigator wrapper response with HTPP and HTTR POD data */
    class ProfilingPodNavigatorWrapperResponseArm
    internal constructor(@get:JvmName("value") val value: ProfilingPodNavigatorWrapperResponse) :
        HtppPodProjectionResponse()

    interface Visitor<R> {
        fun visitHtppPodDetailResponse(htppPodDetailResponse: HtppPodDetailResponse): R

        fun visitProfilingPodNavigatorWrapperResponse(
            profilingPodNavigatorWrapperResponse: ProfilingPodNavigatorWrapperResponse
        ): R
    }

    fun isHtppPodDetailResponse(): Boolean = this is HtppPodDetailResponseArm

    fun isProfilingPodNavigatorWrapperResponse(): Boolean =
        this is ProfilingPodNavigatorWrapperResponseArm

    fun htppPodDetailResponse(): Optional<HtppPodDetailResponse> =
        if (this is HtppPodDetailResponseArm) Optional.of(value) else Optional.empty()

    fun profilingPodNavigatorWrapperResponse(): Optional<ProfilingPodNavigatorWrapperResponse> =
        if (this is ProfilingPodNavigatorWrapperResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is HtppPodDetailResponseArm -> visitor.visitHtppPodDetailResponse(value)
            is ProfilingPodNavigatorWrapperResponseArm ->
                visitor.visitProfilingPodNavigatorWrapperResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is HtppPodDetailResponseArm -> value
            is ProfilingPodNavigatorWrapperResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppPodProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is HtppPodDetailResponseArm -> "HtppPodProjectionResponse{htppPodDetailResponse=$value}"
            is ProfilingPodNavigatorWrapperResponseArm ->
                "HtppPodProjectionResponse{profilingPodNavigatorWrapperResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<HtppPodProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): HtppPodProjectionResponse {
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
                    HtppPodDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HtppPodDetailResponse>(root)
                    )
                "cipher-pod" ->
                    ProfilingPodNavigatorWrapperResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ProfilingPodNavigatorWrapperResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match HtppPodDetailResponse or ProfilingPodNavigatorWrapperResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: HtppPodProjectionResponse) {
            when (value) {
                is HtppPodDetailResponseArm ->
                    encoder.encodeSerializableValue(HtppPodDetailResponse.serializer(), value.value)
                is ProfilingPodNavigatorWrapperResponseArm ->
                    encoder.encodeSerializableValue(
                        ProfilingPodNavigatorWrapperResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofHtppPodDetailResponse(
            htppPodDetailResponse: HtppPodDetailResponse
        ): HtppPodProjectionResponse = HtppPodDetailResponseArm(htppPodDetailResponse)

        @JvmStatic
        fun ofProfilingPodNavigatorWrapperResponse(
            profilingPodNavigatorWrapperResponse: ProfilingPodNavigatorWrapperResponse
        ): HtppPodProjectionResponse =
            ProfilingPodNavigatorWrapperResponseArm(profilingPodNavigatorWrapperResponse)
    }
}
