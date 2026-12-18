package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.IntakePredictionDetailResponse
import com.chemicalinsightsapi.models.IntakePredictionSeem3ConsensusPathTilesResponse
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

/** Exposure prediction row for search by CiChem ID; the projection property selects the variant. */
@Serializable(with = IntakePredictionLookupProjectionResponse.Serializer::class)
sealed class IntakePredictionLookupProjectionResponse private constructor() : JsonSerializable {

    /** Predicted exposures from the SEEM framework for chemicals (detail projection) */
    class IntakePredictionDetailResponseArm
    internal constructor(@get:JvmName("value") val value: IntakePredictionDetailResponse) :
        IntakePredictionLookupProjectionResponse()

    class IntakePredictionSeem3ConsensusPathTilesResponseArm
    internal constructor(
        @get:JvmName("value") val value: IntakePredictionSeem3ConsensusPathTilesResponse
    ) : IntakePredictionLookupProjectionResponse()

    interface Visitor<R> {
        fun visitIntakePredictionDetailResponse(
            intakePredictionDetailResponse: IntakePredictionDetailResponse
        ): R

        fun visitIntakePredictionSeem3ConsensusPathTilesResponse(
            intakePredictionSeem3ConsensusPathTilesResponse:
                IntakePredictionSeem3ConsensusPathTilesResponse
        ): R
    }

    fun isIntakePredictionDetailResponse(): Boolean = this is IntakePredictionDetailResponseArm

    fun isIntakePredictionSeem3ConsensusPathTilesResponse(): Boolean =
        this is IntakePredictionSeem3ConsensusPathTilesResponseArm

    fun intakePredictionDetailResponse(): Optional<IntakePredictionDetailResponse> =
        if (this is IntakePredictionDetailResponseArm) Optional.of(value) else Optional.empty()

    fun intakePredictionSeem3ConsensusPathTilesResponse():
        Optional<IntakePredictionSeem3ConsensusPathTilesResponse> =
        if (this is IntakePredictionSeem3ConsensusPathTilesResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is IntakePredictionDetailResponseArm ->
                visitor.visitIntakePredictionDetailResponse(value)
            is IntakePredictionSeem3ConsensusPathTilesResponseArm ->
                visitor.visitIntakePredictionSeem3ConsensusPathTilesResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is IntakePredictionDetailResponseArm -> value
            is IntakePredictionSeem3ConsensusPathTilesResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePredictionLookupProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is IntakePredictionDetailResponseArm ->
                "IntakePredictionLookupProjectionResponse{intakePredictionDetailResponse=$value}"
            is IntakePredictionSeem3ConsensusPathTilesResponseArm ->
                "IntakePredictionLookupProjectionResponse{intakePredictionSeem3ConsensusPathTilesResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<IntakePredictionLookupProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): IntakePredictionLookupProjectionResponse {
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
                    IntakePredictionDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<IntakePredictionDetailResponse>(root)
                    )
                "seem3-consensus-path-tiles" ->
                    IntakePredictionSeem3ConsensusPathTilesResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            IntakePredictionSeem3ConsensusPathTilesResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match IntakePredictionDetailResponse or IntakePredictionSeem3ConsensusPathTilesResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: IntakePredictionLookupProjectionResponse) {
            when (value) {
                is IntakePredictionDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        IntakePredictionDetailResponse.serializer(),
                        value.value,
                    )
                is IntakePredictionSeem3ConsensusPathTilesResponseArm ->
                    encoder.encodeSerializableValue(
                        IntakePredictionSeem3ConsensusPathTilesResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofIntakePredictionDetailResponse(
            intakePredictionDetailResponse: IntakePredictionDetailResponse
        ): IntakePredictionLookupProjectionResponse =
            IntakePredictionDetailResponseArm(intakePredictionDetailResponse)

        @JvmStatic
        fun ofIntakePredictionSeem3ConsensusPathTilesResponse(
            intakePredictionSeem3ConsensusPathTilesResponse:
                IntakePredictionSeem3ConsensusPathTilesResponse
        ): IntakePredictionLookupProjectionResponse =
            IntakePredictionSeem3ConsensusPathTilesResponseArm(
                intakePredictionSeem3ConsensusPathTilesResponse
            )
    }
}
