package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Cipher mc summary median AC50 projection: cichem/DTXSID, median AC50, and its log10. */
@Serializable(with = McSummaryNavigatorMcSumMedAc50Response.Serializer::class)
@KeepGeneratedSerializer
class McSummaryNavigatorMcSumMedAc50Response
private constructor(
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("medianAc50") @get:JvmName("medianAc50") val medianAc50: Double? = null,
    @SerialName("log10MedianAc50")
    @get:JvmName("log10MedianAc50")
    val log10MedianAc50: Double? = null,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun medianAc50(medianAc50: Double?): FinalStage

        fun log10MedianAc50(log10MedianAc50: Double?): FinalStage

        fun build(): McSummaryNavigatorMcSumMedAc50Response
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var medianAc50: Double? = null
        private var log10MedianAc50: Double? = null

        constructor()

        constructor(from: McSummaryNavigatorMcSumMedAc50Response) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            medianAc50 = from.medianAc50
            log10MedianAc50 = from.log10MedianAc50
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun medianAc50(medianAc50: Double?): Builder = apply {
            this.medianAc50 = medianAc50
        }

        override fun log10MedianAc50(log10MedianAc50: Double?): Builder = apply {
            this.log10MedianAc50 = log10MedianAc50
        }

        override fun build(): McSummaryNavigatorMcSumMedAc50Response =
            McSummaryNavigatorMcSumMedAc50Response(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                medianAc50 = medianAc50,
                log10MedianAc50 = log10MedianAc50,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McSummaryNavigatorMcSumMedAc50Response &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                medianAc50 == other.medianAc50 &&
                log10MedianAc50 == other.log10MedianAc50)

    override fun hashCode(): Int =
        Objects.hash(cichemId, dsstoxSubstanceId, medianAc50, log10MedianAc50)

    override fun toString(): String =
        "McSummaryNavigatorMcSumMedAc50Response{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, medianAc50=$medianAc50, log10MedianAc50=$log10MedianAc50}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<McSummaryNavigatorMcSumMedAc50Response>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
