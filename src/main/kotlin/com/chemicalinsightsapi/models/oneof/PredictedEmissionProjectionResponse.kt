package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.NavigatorEmissionSummaryResponse
import com.chemicalinsightsapi.models.PredictedEmissionDetailResponse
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
 * Predicted emission row for GET search by chemical ID; the projection property selects the
 * variant.
 */
@Serializable(with = PredictedEmissionProjectionResponse.Serializer::class)
sealed class PredictedEmissionProjectionResponse private constructor() : JsonSerializable {

    /** Detailed response for predicted emission data with all available fields */
    class PredictedEmissionDetailResponseArm
    internal constructor(@get:JvmName("value") val value: PredictedEmissionDetailResponse) :
        PredictedEmissionProjectionResponse()

    /** Cipher emission summary with source, country/region grouping, and record count */
    class NavigatorEmissionSummaryResponseArm
    internal constructor(@get:JvmName("value") val value: NavigatorEmissionSummaryResponse) :
        PredictedEmissionProjectionResponse()

    interface Visitor<R> {
        fun visitPredictedEmissionDetailResponse(
            predictedEmissionDetailResponse: PredictedEmissionDetailResponse
        ): R

        fun visitNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): R
    }

    fun isPredictedEmissionDetailResponse(): Boolean = this is PredictedEmissionDetailResponseArm

    fun isNavigatorEmissionSummaryResponse(): Boolean = this is NavigatorEmissionSummaryResponseArm

    fun predictedEmissionDetailResponse(): Optional<PredictedEmissionDetailResponse> =
        if (this is PredictedEmissionDetailResponseArm) Optional.of(value) else Optional.empty()

    fun navigatorEmissionSummaryResponse(): Optional<NavigatorEmissionSummaryResponse> =
        if (this is NavigatorEmissionSummaryResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is PredictedEmissionDetailResponseArm ->
                visitor.visitPredictedEmissionDetailResponse(value)
            is NavigatorEmissionSummaryResponseArm ->
                visitor.visitNavigatorEmissionSummaryResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is PredictedEmissionDetailResponseArm -> value
            is NavigatorEmissionSummaryResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PredictedEmissionProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is PredictedEmissionDetailResponseArm ->
                "PredictedEmissionProjectionResponse{predictedEmissionDetailResponse=$value}"
            is NavigatorEmissionSummaryResponseArm ->
                "PredictedEmissionProjectionResponse{navigatorEmissionSummaryResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<PredictedEmissionProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): PredictedEmissionProjectionResponse {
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
                    PredictedEmissionDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<PredictedEmissionDetailResponse>(
                            root
                        )
                    )
                "cipher-emission-summary" ->
                    NavigatorEmissionSummaryResponseArm(
                        SdkJson.instance.decodeFromJsonElement<NavigatorEmissionSummaryResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match PredictedEmissionDetailResponse or NavigatorEmissionSummaryResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: PredictedEmissionProjectionResponse) {
            when (value) {
                is PredictedEmissionDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        PredictedEmissionDetailResponse.serializer(),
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
        fun ofPredictedEmissionDetailResponse(
            predictedEmissionDetailResponse: PredictedEmissionDetailResponse
        ): PredictedEmissionProjectionResponse =
            PredictedEmissionDetailResponseArm(predictedEmissionDetailResponse)

        @JvmStatic
        fun ofNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): PredictedEmissionProjectionResponse =
            NavigatorEmissionSummaryResponseArm(navigatorEmissionSummaryResponse)
    }
}
