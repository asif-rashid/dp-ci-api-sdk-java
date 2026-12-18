package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.HttrSignatureDetailResponse
import com.chemicalinsightsapi.models.HttrSignatureNavigatorWrapperResponse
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
 * HttrSignature item returned by the by-cichem-id endpoints; the projection property selects the
 * variant.
 */
@Serializable(with = HttrSignatureProjectionResponse.Serializer::class)
sealed class HttrSignatureProjectionResponse private constructor() : JsonSerializable {

    /** HTTR signature detail response */
    class HttrSignatureDetailResponseArm
    internal constructor(@get:JvmName("value") val value: HttrSignatureDetailResponse) :
        HttrSignatureProjectionResponse()

    /** HTTR signature navigator wrapper response with signatures and celltype data */
    class HttrSignatureNavigatorWrapperResponseArm
    internal constructor(@get:JvmName("value") val value: HttrSignatureNavigatorWrapperResponse) :
        HttrSignatureProjectionResponse()

    interface Visitor<R> {
        fun visitHttrSignatureDetailResponse(
            httrSignatureDetailResponse: HttrSignatureDetailResponse
        ): R

        fun visitHttrSignatureNavigatorWrapperResponse(
            httrSignatureNavigatorWrapperResponse: HttrSignatureNavigatorWrapperResponse
        ): R
    }

    fun isHttrSignatureDetailResponse(): Boolean = this is HttrSignatureDetailResponseArm

    fun isHttrSignatureNavigatorWrapperResponse(): Boolean =
        this is HttrSignatureNavigatorWrapperResponseArm

    fun httrSignatureDetailResponse(): Optional<HttrSignatureDetailResponse> =
        if (this is HttrSignatureDetailResponseArm) Optional.of(value) else Optional.empty()

    fun httrSignatureNavigatorWrapperResponse(): Optional<HttrSignatureNavigatorWrapperResponse> =
        if (this is HttrSignatureNavigatorWrapperResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is HttrSignatureDetailResponseArm -> visitor.visitHttrSignatureDetailResponse(value)
            is HttrSignatureNavigatorWrapperResponseArm ->
                visitor.visitHttrSignatureNavigatorWrapperResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is HttrSignatureDetailResponseArm -> value
            is HttrSignatureNavigatorWrapperResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttrSignatureProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is HttrSignatureDetailResponseArm ->
                "HttrSignatureProjectionResponse{httrSignatureDetailResponse=$value}"
            is HttrSignatureNavigatorWrapperResponseArm ->
                "HttrSignatureProjectionResponse{httrSignatureNavigatorWrapperResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<HttrSignatureProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): HttrSignatureProjectionResponse {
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
                    HttrSignatureDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<HttrSignatureDetailResponse>(root)
                    )
                "cipher-httr-signature" ->
                    HttrSignatureNavigatorWrapperResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            HttrSignatureNavigatorWrapperResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match HttrSignatureDetailResponse or HttrSignatureNavigatorWrapperResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: HttrSignatureProjectionResponse) {
            when (value) {
                is HttrSignatureDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        HttrSignatureDetailResponse.serializer(),
                        value.value,
                    )
                is HttrSignatureNavigatorWrapperResponseArm ->
                    encoder.encodeSerializableValue(
                        HttrSignatureNavigatorWrapperResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofHttrSignatureDetailResponse(
            httrSignatureDetailResponse: HttrSignatureDetailResponse
        ): HttrSignatureProjectionResponse =
            HttrSignatureDetailResponseArm(httrSignatureDetailResponse)

        @JvmStatic
        fun ofHttrSignatureNavigatorWrapperResponse(
            httrSignatureNavigatorWrapperResponse: HttrSignatureNavigatorWrapperResponse
        ): HttrSignatureProjectionResponse =
            HttrSignatureNavigatorWrapperResponseArm(httrSignatureNavigatorWrapperResponse)
    }
}
