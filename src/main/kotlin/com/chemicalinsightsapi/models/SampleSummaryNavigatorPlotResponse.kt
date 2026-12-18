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

/** Sample summary aggregated data for Navigator plot visualization */
@Serializable(with = SampleSummaryNavigatorPlotResponse.Serializer::class)
@KeepGeneratedSerializer
class SampleSummaryNavigatorPlotResponse
private constructor(
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Short source name for grouping */
    @SerialName("shortSourceName")
    @get:JvmName("shortSourceName")
    val shortSourceName: String? = null,
    /** Harmonized medium classification */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null,
    /** Type of count: n_samples or n_detections */
    @SerialName("countType") @get:JvmName("countType") val countType: String? = null,
    /** Human-readable count type label: Samples or Detections */
    @SerialName("countTypeLabel") @get:JvmName("countTypeLabel") val countTypeLabel: String? = null,
    /** Count value for plotting (minimum 0.0001 for log scale) */
    @SerialName("countPlot") @get:JvmName("countPlot") val countPlot: Double? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-smpl-smry-plot"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun shortSourceName(shortSourceName: String?): FinalStage

        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun countType(countType: String?): FinalStage

        fun countTypeLabel(countTypeLabel: String?): FinalStage

        fun countPlot(countPlot: Double?): FinalStage

        fun build(): SampleSummaryNavigatorPlotResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var shortSourceName: String? = null
        private var harmonizedMedium: String? = null
        private var countType: String? = null
        private var countTypeLabel: String? = null
        private var countPlot: Double? = null

        constructor()

        constructor(from: SampleSummaryNavigatorPlotResponse) {
            cichemId = from.cichemId
            shortSourceName = from.shortSourceName
            harmonizedMedium = from.harmonizedMedium
            countType = from.countType
            countTypeLabel = from.countTypeLabel
            countPlot = from.countPlot
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun shortSourceName(shortSourceName: String?): Builder = apply {
            this.shortSourceName = shortSourceName
        }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun countType(countType: String?): Builder = apply { this.countType = countType }

        override fun countTypeLabel(countTypeLabel: String?): Builder = apply {
            this.countTypeLabel = countTypeLabel
        }

        override fun countPlot(countPlot: Double?): Builder = apply { this.countPlot = countPlot }

        override fun build(): SampleSummaryNavigatorPlotResponse =
            SampleSummaryNavigatorPlotResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                shortSourceName = shortSourceName,
                harmonizedMedium = harmonizedMedium,
                countType = countType,
                countTypeLabel = countTypeLabel,
                countPlot = countPlot,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SampleSummaryNavigatorPlotResponse &&
                cichemId == other.cichemId &&
                shortSourceName == other.shortSourceName &&
                harmonizedMedium == other.harmonizedMedium &&
                countType == other.countType &&
                countTypeLabel == other.countTypeLabel &&
                countPlot == other.countPlot)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            shortSourceName,
            harmonizedMedium,
            countType,
            countTypeLabel,
            countPlot,
        )

    override fun toString(): String =
        "SampleSummaryNavigatorPlotResponse{cichemId=$cichemId, shortSourceName=$shortSourceName, harmonizedMedium=$harmonizedMedium, countType=$countType, countTypeLabel=$countTypeLabel, countPlot=$countPlot, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SampleSummaryNavigatorPlotResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
