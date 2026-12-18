package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ChemicalIdentifierFullResponse
import com.chemicalinsightsapi.models.ChemicalIdentifierHeaderResponse
import com.chemicalinsightsapi.models.ChemicalIdentifierSynonymsResponse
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

/** Chemical identifier row; the projection property selects the variant */
@Serializable(with = ChemicalIdentifierResponse.Serializer::class)
sealed class ChemicalIdentifierResponse private constructor() : JsonSerializable {

    /**
     * Extended chemical identifier data from CIIW chemistry (cichem_views.mv_chemical_identifiers)
     */
    class ChemicalIdentifierFullResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalIdentifierFullResponse) :
        ChemicalIdentifierResponse()

    /** Chemical identifier header-link row (header projection) */
    class ChemicalIdentifierHeaderResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalIdentifierHeaderResponse) :
        ChemicalIdentifierResponse()

    /** Chemical identifier synonym row (synonyms projection) */
    class ChemicalIdentifierSynonymsResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalIdentifierSynonymsResponse) :
        ChemicalIdentifierResponse()

    interface Visitor<R> {
        fun visitChemicalIdentifierFullResponse(
            chemicalIdentifierFullResponse: ChemicalIdentifierFullResponse
        ): R

        fun visitChemicalIdentifierHeaderResponse(
            chemicalIdentifierHeaderResponse: ChemicalIdentifierHeaderResponse
        ): R

        fun visitChemicalIdentifierSynonymsResponse(
            chemicalIdentifierSynonymsResponse: ChemicalIdentifierSynonymsResponse
        ): R
    }

    fun isChemicalIdentifierFullResponse(): Boolean = this is ChemicalIdentifierFullResponseArm

    fun isChemicalIdentifierHeaderResponse(): Boolean = this is ChemicalIdentifierHeaderResponseArm

    fun isChemicalIdentifierSynonymsResponse(): Boolean =
        this is ChemicalIdentifierSynonymsResponseArm

    fun chemicalIdentifierFullResponse(): Optional<ChemicalIdentifierFullResponse> =
        if (this is ChemicalIdentifierFullResponseArm) Optional.of(value) else Optional.empty()

    fun chemicalIdentifierHeaderResponse(): Optional<ChemicalIdentifierHeaderResponse> =
        if (this is ChemicalIdentifierHeaderResponseArm) Optional.of(value) else Optional.empty()

    fun chemicalIdentifierSynonymsResponse(): Optional<ChemicalIdentifierSynonymsResponse> =
        if (this is ChemicalIdentifierSynonymsResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ChemicalIdentifierFullResponseArm ->
                visitor.visitChemicalIdentifierFullResponse(value)
            is ChemicalIdentifierHeaderResponseArm ->
                visitor.visitChemicalIdentifierHeaderResponse(value)
            is ChemicalIdentifierSynonymsResponseArm ->
                visitor.visitChemicalIdentifierSynonymsResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ChemicalIdentifierFullResponseArm -> value
            is ChemicalIdentifierHeaderResponseArm -> value
            is ChemicalIdentifierSynonymsResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalIdentifierResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ChemicalIdentifierFullResponseArm ->
                "ChemicalIdentifierResponse{chemicalIdentifierFullResponse=$value}"
            is ChemicalIdentifierHeaderResponseArm ->
                "ChemicalIdentifierResponse{chemicalIdentifierHeaderResponse=$value}"
            is ChemicalIdentifierSynonymsResponseArm ->
                "ChemicalIdentifierResponse{chemicalIdentifierSynonymsResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ChemicalIdentifierResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ChemicalIdentifierResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "full" ->
                    ChemicalIdentifierFullResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ChemicalIdentifierFullResponse>(root)
                    )
                "header" ->
                    ChemicalIdentifierHeaderResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ChemicalIdentifierHeaderResponse>(
                            root
                        )
                    )
                "synonyms" ->
                    ChemicalIdentifierSynonymsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ChemicalIdentifierSynonymsResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ChemicalIdentifierFullResponse, ChemicalIdentifierHeaderResponse or ChemicalIdentifierSynonymsResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ChemicalIdentifierResponse) {
            when (value) {
                is ChemicalIdentifierFullResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalIdentifierFullResponse.serializer(),
                        value.value,
                    )
                is ChemicalIdentifierHeaderResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalIdentifierHeaderResponse.serializer(),
                        value.value,
                    )
                is ChemicalIdentifierSynonymsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalIdentifierSynonymsResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofChemicalIdentifierFullResponse(
            chemicalIdentifierFullResponse: ChemicalIdentifierFullResponse
        ): ChemicalIdentifierResponse =
            ChemicalIdentifierFullResponseArm(chemicalIdentifierFullResponse)

        @JvmStatic
        fun ofChemicalIdentifierHeaderResponse(
            chemicalIdentifierHeaderResponse: ChemicalIdentifierHeaderResponse
        ): ChemicalIdentifierResponse =
            ChemicalIdentifierHeaderResponseArm(chemicalIdentifierHeaderResponse)

        @JvmStatic
        fun ofChemicalIdentifierSynonymsResponse(
            chemicalIdentifierSynonymsResponse: ChemicalIdentifierSynonymsResponse
        ): ChemicalIdentifierResponse =
            ChemicalIdentifierSynonymsResponseArm(chemicalIdentifierSynonymsResponse)
    }
}
