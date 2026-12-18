package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.SampleSummaryDetailResponse
import com.chemicalinsightsapi.models.SampleSummaryNavigatorPlotResponse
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

/** Sample summary row search by CiChem ID; the projection property selects the variant. */
@Serializable(with = SampleSummaryProjectionResponse.Serializer::class)
sealed class SampleSummaryProjectionResponse private constructor() : JsonSerializable {

    /** Sample summary detailed response with all available fields */
    class SampleSummaryDetailResponseArm
    internal constructor(@get:JvmName("value") val value: SampleSummaryDetailResponse) :
        SampleSummaryProjectionResponse()

    /** Sample summary aggregated data for Navigator plot visualization */
    class SampleSummaryNavigatorPlotResponseArm
    internal constructor(@get:JvmName("value") val value: SampleSummaryNavigatorPlotResponse) :
        SampleSummaryProjectionResponse()

    interface Visitor<R> {
        fun visitSampleSummaryDetailResponse(
            sampleSummaryDetailResponse: SampleSummaryDetailResponse
        ): R

        fun visitSampleSummaryNavigatorPlotResponse(
            sampleSummaryNavigatorPlotResponse: SampleSummaryNavigatorPlotResponse
        ): R
    }

    fun isSampleSummaryDetailResponse(): Boolean = this is SampleSummaryDetailResponseArm

    fun isSampleSummaryNavigatorPlotResponse(): Boolean =
        this is SampleSummaryNavigatorPlotResponseArm

    fun sampleSummaryDetailResponse(): Optional<SampleSummaryDetailResponse> =
        if (this is SampleSummaryDetailResponseArm) Optional.of(value) else Optional.empty()

    fun sampleSummaryNavigatorPlotResponse(): Optional<SampleSummaryNavigatorPlotResponse> =
        if (this is SampleSummaryNavigatorPlotResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is SampleSummaryDetailResponseArm -> visitor.visitSampleSummaryDetailResponse(value)
            is SampleSummaryNavigatorPlotResponseArm ->
                visitor.visitSampleSummaryNavigatorPlotResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is SampleSummaryDetailResponseArm -> value
            is SampleSummaryNavigatorPlotResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SampleSummaryProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is SampleSummaryDetailResponseArm ->
                "SampleSummaryProjectionResponse{sampleSummaryDetailResponse=$value}"
            is SampleSummaryNavigatorPlotResponseArm ->
                "SampleSummaryProjectionResponse{sampleSummaryNavigatorPlotResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<SampleSummaryProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): SampleSummaryProjectionResponse {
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
                    SampleSummaryDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<SampleSummaryDetailResponse>(root)
                    )
                "cipher-smpl-smry-plot" ->
                    SampleSummaryNavigatorPlotResponseArm(
                        SdkJson.instance.decodeFromJsonElement<SampleSummaryNavigatorPlotResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match SampleSummaryDetailResponse or SampleSummaryNavigatorPlotResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: SampleSummaryProjectionResponse) {
            when (value) {
                is SampleSummaryDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        SampleSummaryDetailResponse.serializer(),
                        value.value,
                    )
                is SampleSummaryNavigatorPlotResponseArm ->
                    encoder.encodeSerializableValue(
                        SampleSummaryNavigatorPlotResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofSampleSummaryDetailResponse(
            sampleSummaryDetailResponse: SampleSummaryDetailResponse
        ): SampleSummaryProjectionResponse =
            SampleSummaryDetailResponseArm(sampleSummaryDetailResponse)

        @JvmStatic
        fun ofSampleSummaryNavigatorPlotResponse(
            sampleSummaryNavigatorPlotResponse: SampleSummaryNavigatorPlotResponse
        ): SampleSummaryProjectionResponse =
            SampleSummaryNavigatorPlotResponseArm(sampleSummaryNavigatorPlotResponse)
    }
}
