package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Cipher targeted-assay executive summary projection: compact per-substance mc/sc endpoint counts
 * and percentages.
 */
@Serializable(with = BioactivitySummaryNavigatorTaExecSumResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryNavigatorTaExecSumResponse
private constructor(
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** Count of mc endpoints active for the chemical (in the collection) */
    @SerialName("nAssayEndpointsActive")
    @get:JvmName("nAssayEndpointsActive")
    val nAssayEndpointsActive: Long? = null,
    /** Count of mc endpoints tested for the chemical (in the collection) */
    @SerialName("nAssayEndpointsTested")
    @get:JvmName("nAssayEndpointsTested")
    val nAssayEndpointsTested: Long? = null,
    /** Percent of tested mc endpoints active: active/tested x 100 */
    @SerialName("pctAssayEndpointsActive")
    @get:JvmName("pctAssayEndpointsActive")
    val pctAssayEndpointsActive: Double? = null,
    /** Count of sc endpoints active for the chemical (in the collection) */
    @SerialName("nAssayEndpointsActiveSc")
    @get:JvmName("nAssayEndpointsActiveSc")
    val nAssayEndpointsActiveSc: Long? = null,
    /** Count of sc endpoints tested for the chemical (in the collection) */
    @SerialName("nAssayEndpointsTestedSc")
    @get:JvmName("nAssayEndpointsTestedSc")
    val nAssayEndpointsTestedSc: Long? = null,
    /** Percent of tested sc endpoints active: active/tested x 100 */
    @SerialName("pctAssayEndpointsActiveSc")
    @get:JvmName("pctAssayEndpointsActiveSc")
    val pctAssayEndpointsActiveSc: Double? = null,
    /** Date the source data were exported from invitrodb/HTTK */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Version tag of the served data snapshot */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): FinalStage

        fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): FinalStage

        fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivitySummaryNavigatorTaExecSumResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var nAssayEndpointsActive: Long? = null
        private var nAssayEndpointsTested: Long? = null
        private var pctAssayEndpointsActive: Double? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryNavigatorTaExecSumResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            nAssayEndpointsActive = from.nAssayEndpointsActive
            nAssayEndpointsTested = from.nAssayEndpointsTested
            pctAssayEndpointsActive = from.pctAssayEndpointsActive
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): Builder = apply {
            this.nAssayEndpointsActive = nAssayEndpointsActive
        }

        override fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): Builder = apply {
            this.nAssayEndpointsTested = nAssayEndpointsTested
        }

        override fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): Builder = apply {
            this.pctAssayEndpointsActive = pctAssayEndpointsActive
        }

        override fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): Builder = apply {
            this.nAssayEndpointsActiveSc = nAssayEndpointsActiveSc
        }

        override fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): Builder = apply {
            this.nAssayEndpointsTestedSc = nAssayEndpointsTestedSc
        }

        override fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): Builder =
            apply {
                this.pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc
            }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivitySummaryNavigatorTaExecSumResponse =
            BioactivitySummaryNavigatorTaExecSumResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                nAssayEndpointsActive = nAssayEndpointsActive,
                nAssayEndpointsTested = nAssayEndpointsTested,
                pctAssayEndpointsActive = pctAssayEndpointsActive,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryNavigatorTaExecSumResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                nAssayEndpointsActive == other.nAssayEndpointsActive &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                pctAssayEndpointsActive == other.pctAssayEndpointsActive &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            dsstoxSubstanceId,
            nAssayEndpointsActive,
            nAssayEndpointsTested,
            pctAssayEndpointsActive,
            nAssayEndpointsActiveSc,
            nAssayEndpointsTestedSc,
            pctAssayEndpointsActiveSc,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivitySummaryNavigatorTaExecSumResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, nAssayEndpointsActive=$nAssayEndpointsActive, nAssayEndpointsTested=$nAssayEndpointsTested, pctAssayEndpointsActive=$pctAssayEndpointsActive, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryNavigatorTaExecSumResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
