package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.EmissionDetailResponse
import com.chemicalinsightsapi.models.NavigatorEmissionSummaryResponse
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
 * Emission row for search by chemical ID (GET and batch POST); the projection property selects the
 * variant.
 */
@Serializable(with = EmissionProjectionResponse.Serializer::class)
sealed class EmissionProjectionResponse private constructor() : JsonSerializable {

    /** Detailed response for emission data with all available fields */
    class EmissionDetailResponseArm
    internal constructor(@get:JvmName("value") val value: EmissionDetailResponse) :
        EmissionProjectionResponse()

    /** Cipher emission summary with source, country/region grouping, and record count */
    class NavigatorEmissionSummaryResponseArm
    internal constructor(@get:JvmName("value") val value: NavigatorEmissionSummaryResponse) :
        EmissionProjectionResponse()

    interface Visitor<R> {
        fun visitEmissionDetailResponse(emissionDetailResponse: EmissionDetailResponse): R

        fun visitNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): R
    }

    fun isEmissionDetailResponse(): Boolean = this is EmissionDetailResponseArm

    fun isNavigatorEmissionSummaryResponse(): Boolean = this is NavigatorEmissionSummaryResponseArm

    fun emissionDetailResponse(): Optional<EmissionDetailResponse> =
        if (this is EmissionDetailResponseArm) Optional.of(value) else Optional.empty()

    fun navigatorEmissionSummaryResponse(): Optional<NavigatorEmissionSummaryResponse> =
        if (this is NavigatorEmissionSummaryResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is EmissionDetailResponseArm -> visitor.visitEmissionDetailResponse(value)
            is NavigatorEmissionSummaryResponseArm ->
                visitor.visitNavigatorEmissionSummaryResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is EmissionDetailResponseArm -> value
            is NavigatorEmissionSummaryResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is EmissionProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is EmissionDetailResponseArm ->
                "EmissionProjectionResponse{emissionDetailResponse=$value}"
            is NavigatorEmissionSummaryResponseArm ->
                "EmissionProjectionResponse{navigatorEmissionSummaryResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<EmissionProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): EmissionProjectionResponse {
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
                    EmissionDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<EmissionDetailResponse>(root)
                    )
                "cipher-emission-summary" ->
                    NavigatorEmissionSummaryResponseArm(
                        SdkJson.instance.decodeFromJsonElement<NavigatorEmissionSummaryResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match EmissionDetailResponse or NavigatorEmissionSummaryResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: EmissionProjectionResponse) {
            when (value) {
                is EmissionDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        EmissionDetailResponse.serializer(),
                        value.value,
                    )
                is NavigatorEmissionSummaryResponseArm ->
                    encoder.encodeSerializableValue(
                        NavigatorEmissionSummaryResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofEmissionDetailResponse(
            emissionDetailResponse: EmissionDetailResponse
        ): EmissionProjectionResponse = EmissionDetailResponseArm(emissionDetailResponse)

        @JvmStatic
        fun ofNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): EmissionProjectionResponse =
            NavigatorEmissionSummaryResponseArm(navigatorEmissionSummaryResponse)
    }
}
