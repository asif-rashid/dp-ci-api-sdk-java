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
 * Cipher assay summary projection with chemical-property enrichment for the requested bioactivity
 * summary row.
 */
@Serializable(with = BioactivitySummaryCipherAssaySummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryCipherAssaySummaryResponse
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
    /** AC50 range as text min - max at 2 significant figures (uM) */
    @SerialName("rangeAc50") @get:JvmName("rangeAc50") val rangeAc50: String? = null,
    /** Numeric AC50 range: max_ac50_active - min_ac50_active (uM) */
    @SerialName("ac50RangeNum") @get:JvmName("ac50RangeNum") val ac50RangeNum: Double? = null,
    /** Median AC50 among active mc endpoints, 2 significant figures (uM) */
    @SerialName("medianAc50") @get:JvmName("medianAc50") val medianAc50: Double? = null,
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
    /** Predicted octanol-water partition coefficient (log Kow) from OPERA */
    @SerialName("logkow") @get:JvmName("logkow") val logkow: Double? = null,
    /** Units for the log Kow measurement */
    @SerialName("logkowUnits") @get:JvmName("logkowUnits") val logkowUnits: String? = null,
    /** Average molecular mass of the chemical */
    @SerialName("averageMass") @get:JvmName("averageMass") val averageMass: Double? = null,
    /** Predicted vapor pressure value for the chemical */
    @SerialName("vaporPressure") @get:JvmName("vaporPressure") val vaporPressure: Double? = null,
    /** Units for the vapor pressure measurement */
    @SerialName("vaporPressureUnits")
    @get:JvmName("vaporPressureUnits")
    val vaporPressureUnits: String? = null,
    /** Analytical QC call for the substance sample (pass or caution) */
    @SerialName("representativeQuality")
    @get:JvmName("representativeQuality")
    val representativeQuality: String? = null,
    /** Analytical QC sample purity/stability grade at time 0 */
    @SerialName("t0") @get:JvmName("t0") val t0: String? = null,
    /** Analytical QC sample purity/stability grade at time 4 */
    @SerialName("t4") @get:JvmName("t4") val t4: String? = null,
    /** Analytical QC stability call comparing the t0 and t4 timepoints */
    @SerialName("stabilityOverTime")
    @get:JvmName("stabilityOverTime")
    val stabilityOverTime: String? = null,
    /** Free-text analytical QC annotation for the substance */
    @SerialName("annotation") @get:JvmName("annotation") val annotation: String? = null,
    /** Analytical QC flags for the substance sample */
    @SerialName("flags") @get:JvmName("flags") val flags: String? = null,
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

        fun rangeAc50(rangeAc50: String?): FinalStage

        fun ac50RangeNum(ac50RangeNum: Double?): FinalStage

        fun medianAc50(medianAc50: Double?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun logkow(logkow: Double?): FinalStage

        fun logkowUnits(logkowUnits: String?): FinalStage

        fun averageMass(averageMass: Double?): FinalStage

        fun vaporPressure(vaporPressure: Double?): FinalStage

        fun vaporPressureUnits(vaporPressureUnits: String?): FinalStage

        fun representativeQuality(representativeQuality: String?): FinalStage

        fun t0(t0: String?): FinalStage

        fun t4(t4: String?): FinalStage

        fun stabilityOverTime(stabilityOverTime: String?): FinalStage

        fun annotation(annotation: String?): FinalStage

        fun flags(flags: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivitySummaryCipherAssaySummaryResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var nAssayEndpointsActive: Long? = null
        private var nAssayEndpointsTested: Long? = null
        private var pctAssayEndpointsActive: Double? = null
        private var rangeAc50: String? = null
        private var ac50RangeNum: Double? = null
        private var medianAc50: Double? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var logkow: Double? = null
        private var logkowUnits: String? = null
        private var averageMass: Double? = null
        private var vaporPressure: Double? = null
        private var vaporPressureUnits: String? = null
        private var representativeQuality: String? = null
        private var t0: String? = null
        private var t4: String? = null
        private var stabilityOverTime: String? = null
        private var annotation: String? = null
        private var flags: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryCipherAssaySummaryResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            nAssayEndpointsActive = from.nAssayEndpointsActive
            nAssayEndpointsTested = from.nAssayEndpointsTested
            pctAssayEndpointsActive = from.pctAssayEndpointsActive
            rangeAc50 = from.rangeAc50
            ac50RangeNum = from.ac50RangeNum
            medianAc50 = from.medianAc50
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            logkow = from.logkow
            logkowUnits = from.logkowUnits
            averageMass = from.averageMass
            vaporPressure = from.vaporPressure
            vaporPressureUnits = from.vaporPressureUnits
            representativeQuality = from.representativeQuality
            t0 = from.t0
            t4 = from.t4
            stabilityOverTime = from.stabilityOverTime
            annotation = from.annotation
            flags = from.flags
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

        override fun rangeAc50(rangeAc50: String?): Builder = apply { this.rangeAc50 = rangeAc50 }

        override fun ac50RangeNum(ac50RangeNum: Double?): Builder = apply {
            this.ac50RangeNum = ac50RangeNum
        }

        override fun medianAc50(medianAc50: Double?): Builder = apply {
            this.medianAc50 = medianAc50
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

        override fun logkow(logkow: Double?): Builder = apply { this.logkow = logkow }

        override fun logkowUnits(logkowUnits: String?): Builder = apply {
            this.logkowUnits = logkowUnits
        }

        override fun averageMass(averageMass: Double?): Builder = apply {
            this.averageMass = averageMass
        }

        override fun vaporPressure(vaporPressure: Double?): Builder = apply {
            this.vaporPressure = vaporPressure
        }

        override fun vaporPressureUnits(vaporPressureUnits: String?): Builder = apply {
            this.vaporPressureUnits = vaporPressureUnits
        }

        override fun representativeQuality(representativeQuality: String?): Builder = apply {
            this.representativeQuality = representativeQuality
        }

        override fun t0(t0: String?): Builder = apply { this.t0 = t0 }

        override fun t4(t4: String?): Builder = apply { this.t4 = t4 }

        override fun stabilityOverTime(stabilityOverTime: String?): Builder = apply {
            this.stabilityOverTime = stabilityOverTime
        }

        override fun annotation(annotation: String?): Builder = apply {
            this.annotation = annotation
        }

        override fun flags(flags: String?): Builder = apply { this.flags = flags }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivitySummaryCipherAssaySummaryResponse =
            BioactivitySummaryCipherAssaySummaryResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                nAssayEndpointsActive = nAssayEndpointsActive,
                nAssayEndpointsTested = nAssayEndpointsTested,
                pctAssayEndpointsActive = pctAssayEndpointsActive,
                rangeAc50 = rangeAc50,
                ac50RangeNum = ac50RangeNum,
                medianAc50 = medianAc50,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                logkow = logkow,
                logkowUnits = logkowUnits,
                averageMass = averageMass,
                vaporPressure = vaporPressure,
                vaporPressureUnits = vaporPressureUnits,
                representativeQuality = representativeQuality,
                t0 = t0,
                t4 = t4,
                stabilityOverTime = stabilityOverTime,
                annotation = annotation,
                flags = flags,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryCipherAssaySummaryResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                nAssayEndpointsActive == other.nAssayEndpointsActive &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                pctAssayEndpointsActive == other.pctAssayEndpointsActive &&
                rangeAc50 == other.rangeAc50 &&
                ac50RangeNum == other.ac50RangeNum &&
                medianAc50 == other.medianAc50 &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                logkow == other.logkow &&
                logkowUnits == other.logkowUnits &&
                averageMass == other.averageMass &&
                vaporPressure == other.vaporPressure &&
                vaporPressureUnits == other.vaporPressureUnits &&
                representativeQuality == other.representativeQuality &&
                t0 == other.t0 &&
                t4 == other.t4 &&
                stabilityOverTime == other.stabilityOverTime &&
                annotation == other.annotation &&
                flags == other.flags &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            dsstoxSubstanceId,
            nAssayEndpointsActive,
            nAssayEndpointsTested,
            pctAssayEndpointsActive,
            rangeAc50,
            ac50RangeNum,
            medianAc50,
            nAssayEndpointsActiveSc,
            nAssayEndpointsTestedSc,
            pctAssayEndpointsActiveSc,
            logkow,
            logkowUnits,
            averageMass,
            vaporPressure,
            vaporPressureUnits,
            representativeQuality,
            t0,
            t4,
            stabilityOverTime,
            annotation,
            flags,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivitySummaryCipherAssaySummaryResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, nAssayEndpointsActive=$nAssayEndpointsActive, nAssayEndpointsTested=$nAssayEndpointsTested, pctAssayEndpointsActive=$pctAssayEndpointsActive, rangeAc50=$rangeAc50, ac50RangeNum=$ac50RangeNum, medianAc50=$medianAc50, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, logkow=$logkow, logkowUnits=$logkowUnits, averageMass=$averageMass, vaporPressure=$vaporPressure, vaporPressureUnits=$vaporPressureUnits, representativeQuality=$representativeQuality, t0=$t0, t4=$t4, stabilityOverTime=$stabilityOverTime, annotation=$annotation, flags=$flags, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryCipherAssaySummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
