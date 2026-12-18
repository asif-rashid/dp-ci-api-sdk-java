package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.HtppFeatureDetailResponse
import com.chemicalinsightsapi.models.HtppFeatureNavigatorWrapperResponse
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
 * HtppFeature item returned by the by-cichem-id endpoints; the projection property selects the
 * variant.
 */
@Serializable(with = HtppFeatureProjectionResponse.Serializer::class)
sealed class HtppFeatureProjectionResponse private constructor() : JsonSerializable {

    /** HTPP feature detail response */
    class HtppFeatureDetailResponseArm
    internal constructor(@get:JvmName("value") val value: HtppFeatureDetailResponse) :
        HtppFeatureProjectionResponse()

    /** HTPP feature navigator wrapper response with features and category data */
    class HtppFeatureNavigatorWrapperResponseArm
    internal constructor(@get:JvmName("value") val value: HtppFeatureNavigatorWrapperResponse) :
        HtppFeatureProjectionResponse()

    interface Visitor<R> {
        fun visitHtppFeatureDetailResponse(htppFeatureDetailResponse: HtppFeatureDetailResponse): R

        fun visitHtppFeatureNavigatorWrapperResponse(
            htppFeatureNavigatorWrapperResponse: HtppFeatureNavigatorWrapperResponse
        ): R
    }

    fun isHtppFeatureDetailResponse(): Boolean = this is HtppFeatureDetailResponseArm

    fun isHtppFeatureNavigatorWrapperResponse(): Boolean =
        this is HtppFeatureNavigatorWrapperResponseArm

    fun htppFeatureDetailResponse(): Optional<HtppFeatureDetailResponse> =
        if (this is HtppFeatureDetailResponseArm) Optional.of(value) else Optional.empty()

    fun htppFeatureNavigatorWrapperResponse(): Optional<HtppFeatureNavigatorWrapperResponse> =
        if (this is HtppFeatureNavigatorWrapperResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is HtppFeatureDetailResponseArm -> visitor.visitHtppFeatureDetailResponse(value)
            is HtppFeatureNavigatorWrapperResponseArm ->
                visitor.visitHtppFeatureNavigatorWrapperResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is HtppFeatureDetailResponseArm -> value
            is HtppFeatureNavigatorWrapperResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppFeatureProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is HtppFeatureDetailResponseArm ->
                "HtppFeatureProjectionResponse{htppFeatureDetailResponse=$value}"
            is HtppFeatureNavigatorWrapperResponseArm ->
                "HtppFeatureProjectionResponse{htppFeatureNavigatorWrapperResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<HtppFeatureProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): HtppFeatureProjectionResponse {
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
                    HtppFeatureDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HtppFeatureDetailResponse>(root)
                    )
                "cipher-htpp-feature" ->
                    HtppFeatureNavigatorWrapperResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HtppFeatureNavigatorWrapperResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match HtppFeatureDetailResponse or HtppFeatureNavigatorWrapperResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: HtppFeatureProjectionResponse) {
            when (value) {
                is HtppFeatureDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        HtppFeatureDetailResponse.serializer(),
                        value.value,
                    )
                is HtppFeatureNavigatorWrapperResponseArm ->
                    encoder.encodeSerializableValue(
                        HtppFeatureNavigatorWrapperResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofHtppFeatureDetailResponse(
            htppFeatureDetailResponse: HtppFeatureDetailResponse
        ): HtppFeatureProjectionResponse = HtppFeatureDetailResponseArm(htppFeatureDetailResponse)

        @JvmStatic
        fun ofHtppFeatureNavigatorWrapperResponse(
            htppFeatureNavigatorWrapperResponse: HtppFeatureNavigatorWrapperResponse
        ): HtppFeatureProjectionResponse =
            HtppFeatureNavigatorWrapperResponseArm(htppFeatureNavigatorWrapperResponse)
    }
}
