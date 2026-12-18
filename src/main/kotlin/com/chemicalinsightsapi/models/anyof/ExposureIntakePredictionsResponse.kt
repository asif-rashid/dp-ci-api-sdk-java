package com.chemicalinsightsapi.models.anyof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.IntakePredictionListResponse
import com.chemicalinsightsapi.models.IntakePredictionSeem3ConsensusHistoResponse
import java.util.Optional
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.decodeFromJsonElement

@Serializable(with = ExposureIntakePredictionsResponse.Serializer::class)
sealed class ExposureIntakePredictionsResponse private constructor() : JsonSerializable {

    /** Keyset page of exposure predictions */
    class IntakePredictionListResponseArm
    internal constructor(@get:JvmName("value") val value: IntakePredictionListResponse) :
        ExposureIntakePredictionsResponse()

    class ListOfIntakePredictionSeem3ConsensusHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: List<IntakePredictionSeem3ConsensusHistoResponse>
    ) : ExposureIntakePredictionsResponse()

    interface Visitor<R> {
        fun visitIntakePredictionListResponse(
            intakePredictionListResponse: IntakePredictionListResponse
        ): R

        fun visitListOfIntakePredictionSeem3ConsensusHistoResponse(
            listOfIntakePredictionSeem3ConsensusHistoResponse:
                List<IntakePredictionSeem3ConsensusHistoResponse>
        ): R
    }

    fun isIntakePredictionListResponse(): Boolean = this is IntakePredictionListResponseArm

    fun isListOfIntakePredictionSeem3ConsensusHistoResponse(): Boolean =
        this is ListOfIntakePredictionSeem3ConsensusHistoResponseArm

    fun intakePredictionListResponse(): Optional<IntakePredictionListResponse> =
        if (this is IntakePredictionListResponseArm) Optional.of(value) else Optional.empty()

    fun listOfIntakePredictionSeem3ConsensusHistoResponse():
        Optional<List<IntakePredictionSeem3ConsensusHistoResponse>> =
        if (this is ListOfIntakePredictionSeem3ConsensusHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is IntakePredictionListResponseArm -> visitor.visitIntakePredictionListResponse(value)
            is ListOfIntakePredictionSeem3ConsensusHistoResponseArm ->
                visitor.visitListOfIntakePredictionSeem3ConsensusHistoResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is IntakePredictionListResponseArm -> value
            is ListOfIntakePredictionSeem3ConsensusHistoResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureIntakePredictionsResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is IntakePredictionListResponseArm ->
                "ExposureIntakePredictionsResponse{intakePredictionListResponse=$value}"
            is ListOfIntakePredictionSeem3ConsensusHistoResponseArm ->
                "ExposureIntakePredictionsResponse{listOfIntakePredictionSeem3ConsensusHistoResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ExposureIntakePredictionsResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ExposureIntakePredictionsResponse {
            val root = decoder.decodeSerializableValue(JsonElement.serializer())

            try {
                return IntakePredictionListResponseArm(
                    SdkJson.instance.decodeFromJsonElement<IntakePredictionListResponse>(root)
                )
            } catch (_: SerializationException) {}
            try {
                return ListOfIntakePredictionSeem3ConsensusHistoResponseArm(
                    SdkJson.instance.decodeFromJsonElement(
                        ListSerializer(IntakePredictionSeem3ConsensusHistoResponse.serializer()),
                        root,
                    )
                )
            } catch (_: SerializationException) {}
            throw SerializationException(
                "JSON does not match IntakePredictionListResponse or ListOfIntakePredictionSeem3ConsensusHistoResponse schemas: $root"
            )
        }

        override fun serialize(encoder: Encoder, value: ExposureIntakePredictionsResponse) {
            when (value) {
                is IntakePredictionListResponseArm ->
                    encoder.encodeSerializableValue(
                        IntakePredictionListResponse.serializer(),
                        value.value,
                    )
                is ListOfIntakePredictionSeem3ConsensusHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        ListSerializer(IntakePredictionSeem3ConsensusHistoResponse.serializer()),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofIntakePredictionListResponse(
            intakePredictionListResponse: IntakePredictionListResponse
        ): ExposureIntakePredictionsResponse =
            IntakePredictionListResponseArm(intakePredictionListResponse)

        @JvmStatic
        fun ofListOfIntakePredictionSeem3ConsensusHistoResponse(
            listOfIntakePredictionSeem3ConsensusHistoResponse:
                List<IntakePredictionSeem3ConsensusHistoResponse>
        ): ExposureIntakePredictionsResponse =
            ListOfIntakePredictionSeem3ConsensusHistoResponseArm(
                listOfIntakePredictionSeem3ConsensusHistoResponse
            )
    }
}
