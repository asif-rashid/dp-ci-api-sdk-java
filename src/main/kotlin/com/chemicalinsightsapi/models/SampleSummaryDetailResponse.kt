package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Sample summary detailed response with all available fields */
@Serializable(with = SampleSummaryDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class SampleSummaryDetailResponse
private constructor(
    /** Unique identifier */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Reported chemical name */
    @SerialName("reportedChemicalName")
    @get:JvmName("reportedChemicalName")
    val reportedChemicalName: String? = null,
    /** Reported CASRN */
    @SerialName("reportedCasrn") @get:JvmName("reportedCasrn") val reportedCasrn: String? = null,
    /** Reported medium */
    @SerialName("reportedMedium") @get:JvmName("reportedMedium") val reportedMedium: String? = null,
    /** Reported species */
    @SerialName("reportedSpecies")
    @get:JvmName("reportedSpecies")
    val reportedSpecies: String? = null,
    /** Harmonized medium classification */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null,
    /** Number of detections */
    @SerialName("detectionCount") @get:JvmName("detectionCount") val detectionCount: Int? = null,
    /** Number of measurements */
    @SerialName("measurementCount")
    @get:JvmName("measurementCount")
    val measurementCount: Int? = null,
    /** Full source name */
    @SerialName("fullSourceName") @get:JvmName("fullSourceName") val fullSourceName: String? = null,
    /** Short source name */
    @SerialName("shortSourceName")
    @get:JvmName("shortSourceName")
    val shortSourceName: String? = null,
    /** Source description */
    @SerialName("sourceDescription")
    @get:JvmName("sourceDescription")
    val sourceDescription: String? = null,
    /** Export timestamp */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "detail"

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun reportedChemicalName(reportedChemicalName: String?): FinalStage

        fun reportedCasrn(reportedCasrn: String?): FinalStage

        fun reportedMedium(reportedMedium: String?): FinalStage

        fun reportedSpecies(reportedSpecies: String?): FinalStage

        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun detectionCount(detectionCount: Int?): FinalStage

        fun measurementCount(measurementCount: Int?): FinalStage

        fun fullSourceName(fullSourceName: String?): FinalStage

        fun shortSourceName(shortSourceName: String?): FinalStage

        fun sourceDescription(sourceDescription: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): SampleSummaryDetailResponse
    }

    private class Builder :
        IdStage, CichemIdStage, DtxsidStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var reportedChemicalName: String? = null
        private var reportedCasrn: String? = null
        private var reportedMedium: String? = null
        private var reportedSpecies: String? = null
        private var harmonizedMedium: String? = null
        private var detectionCount: Int? = null
        private var measurementCount: Int? = null
        private var fullSourceName: String? = null
        private var shortSourceName: String? = null
        private var sourceDescription: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: SampleSummaryDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            reportedChemicalName = from.reportedChemicalName
            reportedCasrn = from.reportedCasrn
            reportedMedium = from.reportedMedium
            reportedSpecies = from.reportedSpecies
            harmonizedMedium = from.harmonizedMedium
            detectionCount = from.detectionCount
            measurementCount = from.measurementCount
            fullSourceName = from.fullSourceName
            shortSourceName = from.shortSourceName
            sourceDescription = from.sourceDescription
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun reportedChemicalName(reportedChemicalName: String?): Builder = apply {
            this.reportedChemicalName = reportedChemicalName
        }

        override fun reportedCasrn(reportedCasrn: String?): Builder = apply {
            this.reportedCasrn = reportedCasrn
        }

        override fun reportedMedium(reportedMedium: String?): Builder = apply {
            this.reportedMedium = reportedMedium
        }

        override fun reportedSpecies(reportedSpecies: String?): Builder = apply {
            this.reportedSpecies = reportedSpecies
        }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun detectionCount(detectionCount: Int?): Builder = apply {
            this.detectionCount = detectionCount
        }

        override fun measurementCount(measurementCount: Int?): Builder = apply {
            this.measurementCount = measurementCount
        }

        override fun fullSourceName(fullSourceName: String?): Builder = apply {
            this.fullSourceName = fullSourceName
        }

        override fun shortSourceName(shortSourceName: String?): Builder = apply {
            this.shortSourceName = shortSourceName
        }

        override fun sourceDescription(sourceDescription: String?): Builder = apply {
            this.sourceDescription = sourceDescription
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): SampleSummaryDetailResponse =
            SampleSummaryDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                reportedChemicalName = reportedChemicalName,
                reportedCasrn = reportedCasrn,
                reportedMedium = reportedMedium,
                reportedSpecies = reportedSpecies,
                harmonizedMedium = harmonizedMedium,
                detectionCount = detectionCount,
                measurementCount = measurementCount,
                fullSourceName = fullSourceName,
                shortSourceName = shortSourceName,
                sourceDescription = sourceDescription,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SampleSummaryDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                reportedChemicalName == other.reportedChemicalName &&
                reportedCasrn == other.reportedCasrn &&
                reportedMedium == other.reportedMedium &&
                reportedSpecies == other.reportedSpecies &&
                harmonizedMedium == other.harmonizedMedium &&
                detectionCount == other.detectionCount &&
                measurementCount == other.measurementCount &&
                fullSourceName == other.fullSourceName &&
                shortSourceName == other.shortSourceName &&
                sourceDescription == other.sourceDescription &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dtxsid,
            reportedChemicalName,
            reportedCasrn,
            reportedMedium,
            reportedSpecies,
            harmonizedMedium,
            detectionCount,
            measurementCount,
            fullSourceName,
            shortSourceName,
            sourceDescription,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "SampleSummaryDetailResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, reportedChemicalName=$reportedChemicalName, reportedCasrn=$reportedCasrn, reportedMedium=$reportedMedium, reportedSpecies=$reportedSpecies, harmonizedMedium=$harmonizedMedium, detectionCount=$detectionCount, measurementCount=$measurementCount, fullSourceName=$fullSourceName, shortSourceName=$shortSourceName, sourceDescription=$sourceDescription, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SampleSummaryDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
