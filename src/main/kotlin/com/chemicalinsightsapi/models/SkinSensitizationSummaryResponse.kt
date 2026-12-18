package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Skin sensitization search result */
@Serializable(with = SkinSensitizationSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class SkinSensitizationSummaryResponse
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Common name of the species */
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    /** The institution or group that the observation was taken from to insert into toxval */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun species(species: String?): FinalStage

        fun source(source: String?): FinalStage

        fun build(): SkinSensitizationSummaryResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var species: String? = null
        private var source: String? = null

        constructor()

        constructor(from: SkinSensitizationSummaryResponse) {
            cichemId = from.cichemId
            species = from.species
            source = from.source
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun build(): SkinSensitizationSummaryResponse =
            SkinSensitizationSummaryResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                species = species,
                source = source,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SkinSensitizationSummaryResponse &&
                cichemId == other.cichemId &&
                species == other.species &&
                source == other.source)

    override fun hashCode(): Int = Objects.hash(cichemId, species, source)

    override fun toString(): String =
        "SkinSensitizationSummaryResponse{cichemId=$cichemId, species=$species, source=$source}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SkinSensitizationSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
