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

@Serializable(with = IntakePredictionSeem3ConsensusPathTilesResponse.Serializer::class)
@KeepGeneratedSerializer
class IntakePredictionSeem3ConsensusPathTilesResponse
private constructor(
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Probability of dietary pathway from SEEM framework, rounded to two decimal places */
    @SerialName("probabilityDietary")
    @get:JvmName("probabilityDietary")
    val probabilityDietary: Double? = null,
    /**
     * Probability of residential/consumer pathway from SEEM framework, rounded to two decimal
     * places
     */
    @SerialName("probabilityResidential")
    @get:JvmName("probabilityResidential")
    val probabilityResidential: Double? = null,
    /**
     * Probability of far field pesticide pathway from SEEM framework, rounded to two decimal places
     */
    @SerialName("probabilityFfpesticide")
    @get:JvmName("probabilityFfpesticide")
    val probabilityFfpesticide: Double? = null,
    /** Probability of industrial pathway from SEEM framework, rounded to two decimal places */
    @SerialName("probabilityIndustrial")
    @get:JvmName("probabilityIndustrial")
    val probabilityIndustrial: Double? = null,
    /** Chemical within SEEM domain; null when no matching SEEM3-Consensus prediction exists */
    @SerialName("inSeemAd") @get:JvmName("inSeemAd") val inSeemAd: Boolean? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "seem3-consensus-path-tiles"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun probabilityDietary(probabilityDietary: Double?): FinalStage

        fun probabilityResidential(probabilityResidential: Double?): FinalStage

        fun probabilityFfpesticide(probabilityFfpesticide: Double?): FinalStage

        fun probabilityIndustrial(probabilityIndustrial: Double?): FinalStage

        fun inSeemAd(inSeemAd: Boolean?): FinalStage

        fun build(): IntakePredictionSeem3ConsensusPathTilesResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var probabilityDietary: Double? = null
        private var probabilityResidential: Double? = null
        private var probabilityFfpesticide: Double? = null
        private var probabilityIndustrial: Double? = null
        private var inSeemAd: Boolean? = null

        constructor()

        constructor(from: IntakePredictionSeem3ConsensusPathTilesResponse) {
            cichemId = from.cichemId
            probabilityDietary = from.probabilityDietary
            probabilityResidential = from.probabilityResidential
            probabilityFfpesticide = from.probabilityFfpesticide
            probabilityIndustrial = from.probabilityIndustrial
            inSeemAd = from.inSeemAd
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun probabilityDietary(probabilityDietary: Double?): Builder = apply {
            this.probabilityDietary = probabilityDietary
        }

        override fun probabilityResidential(probabilityResidential: Double?): Builder = apply {
            this.probabilityResidential = probabilityResidential
        }

        override fun probabilityFfpesticide(probabilityFfpesticide: Double?): Builder = apply {
            this.probabilityFfpesticide = probabilityFfpesticide
        }

        override fun probabilityIndustrial(probabilityIndustrial: Double?): Builder = apply {
            this.probabilityIndustrial = probabilityIndustrial
        }

        override fun inSeemAd(inSeemAd: Boolean?): Builder = apply { this.inSeemAd = inSeemAd }

        override fun build(): IntakePredictionSeem3ConsensusPathTilesResponse =
            IntakePredictionSeem3ConsensusPathTilesResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                probabilityDietary = probabilityDietary,
                probabilityResidential = probabilityResidential,
                probabilityFfpesticide = probabilityFfpesticide,
                probabilityIndustrial = probabilityIndustrial,
                inSeemAd = inSeemAd,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePredictionSeem3ConsensusPathTilesResponse &&
                cichemId == other.cichemId &&
                probabilityDietary == other.probabilityDietary &&
                probabilityResidential == other.probabilityResidential &&
                probabilityFfpesticide == other.probabilityFfpesticide &&
                probabilityIndustrial == other.probabilityIndustrial &&
                inSeemAd == other.inSeemAd)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            probabilityDietary,
            probabilityResidential,
            probabilityFfpesticide,
            probabilityIndustrial,
            inSeemAd,
        )

    override fun toString(): String =
        "IntakePredictionSeem3ConsensusPathTilesResponse{cichemId=$cichemId, probabilityDietary=$probabilityDietary, probabilityResidential=$probabilityResidential, probabilityFfpesticide=$probabilityFfpesticide, probabilityIndustrial=$probabilityIndustrial, inSeemAd=$inSeemAd, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IntakePredictionSeem3ConsensusPathTilesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
