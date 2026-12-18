package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Chemical identifier synonym row (synonyms projection) */
@Serializable(with = ChemicalIdentifierSynonymsResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalIdentifierSynonymsResponse
private constructor(
    /** Name of identifier type (e.g., DTXSID, DTXCID, PubChem CID) */
    @SerialName("typeName") @get:JvmName("typeName") val typeName: String? = null,
    /** Description of identifier type */
    @SerialName("typeDescription")
    @get:JvmName("typeDescription")
    val typeDescription: String? = null,
    /** Chemical identifier value */
    @SerialName("value") @get:JvmName("value") val value: String? = null,
    /** The substituted URL for this identifier */
    @SerialName("url") @get:JvmName("url") val url: String? = null,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "synonyms"

    interface FinalStage {
        fun typeName(typeName: String?): FinalStage

        fun typeDescription(typeDescription: String?): FinalStage

        fun value(value: String?): FinalStage

        fun url(url: String?): FinalStage

        fun build(): ChemicalIdentifierSynonymsResponse
    }

    private class Builder : FinalStage {
        private var typeName: String? = null
        private var typeDescription: String? = null
        private var value: String? = null
        private var url: String? = null

        constructor()

        constructor(from: ChemicalIdentifierSynonymsResponse) {
            typeName = from.typeName
            typeDescription = from.typeDescription
            value = from.value
            url = from.url
        }

        override fun typeName(typeName: String?): Builder = apply { this.typeName = typeName }

        override fun typeDescription(typeDescription: String?): Builder = apply {
            this.typeDescription = typeDescription
        }

        override fun value(value: String?): Builder = apply { this.value = value }

        override fun url(url: String?): Builder = apply { this.url = url }

        override fun build(): ChemicalIdentifierSynonymsResponse =
            ChemicalIdentifierSynonymsResponse(
                typeName = typeName,
                typeDescription = typeDescription,
                value = value,
                url = url,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalIdentifierSynonymsResponse &&
                typeName == other.typeName &&
                typeDescription == other.typeDescription &&
                value == other.value &&
                url == other.url)

    override fun hashCode(): Int = Objects.hash(typeName, typeDescription, value, url)

    override fun toString(): String =
        "ChemicalIdentifierSynonymsResponse{typeName=$typeName, typeDescription=$typeDescription, value=$value, url=$url, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalIdentifierSynonymsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
