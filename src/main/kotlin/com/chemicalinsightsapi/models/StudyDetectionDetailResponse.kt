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

/**
 * Study detection detailed response with all available fields including location, detection limits,
 * and references
 */
@Serializable(with = StudyDetectionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class StudyDetectionDetailResponse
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
    /** Reported population */
    @SerialName("reportedPopulation")
    @get:JvmName("reportedPopulation")
    val reportedPopulation: String? = null,
    /** Reported subpopulation */
    @SerialName("reportedSubpopulation")
    @get:JvmName("reportedSubpopulation")
    val reportedSubpopulation: String? = null,
    /** Harmonized medium classification */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null,
    /** Chemical study group identifier */
    @SerialName("chemicalStudygroupId")
    @get:JvmName("chemicalStudygroupId")
    val chemicalStudygroupId: String? = null,
    /** Reported statistic type */
    @SerialName("reportedStatistic")
    @get:JvmName("reportedStatistic")
    val reportedStatistic: String? = null,
    /** Reported result value */
    @SerialName("reportedResult") @get:JvmName("reportedResult") val reportedResult: String? = null,
    /** Reported units */
    @SerialName("reportedUnits") @get:JvmName("reportedUnits") val reportedUnits: String? = null,
    /** Reported dates */
    @SerialName("reportedDates") @get:JvmName("reportedDates") val reportedDates: String? = null,
    /** Study years */
    @SerialName("years") @get:JvmName("years") val years: String? = null,
    /** Cleaned/standardized units */
    @SerialName("cleanedUnits") @get:JvmName("cleanedUnits") val cleanedUnits: String? = null,
    /** Limit of quantification */
    @SerialName("loq") @get:JvmName("loq") val loq: String? = null,
    /** Limit of detection */
    @SerialName("lod") @get:JvmName("lod") val lod: String? = null,
    /** Sample size */
    @SerialName("reportedN") @get:JvmName("reportedN") val reportedN: Int? = null,
    /** Number of detections */
    @SerialName("reportedNumDetects")
    @get:JvmName("reportedNumDetects")
    val reportedNumDetects: Int? = null,
    /** Detection rate */
    @SerialName("reportedDetectRate")
    @get:JvmName("reportedDetectRate")
    val reportedDetectRate: String? = null,
    /** Detection note */
    @SerialName("detectNote") @get:JvmName("detectNote") val detectNote: String? = null,
    /** Detection flag (0=not detected, 1=detected) */
    @SerialName("detected") @get:JvmName("detected") val detected: Int? = null,
    /** Reported location */
    @SerialName("reportedLocation")
    @get:JvmName("reportedLocation")
    val reportedLocation: String? = null,
    /** Country */
    @SerialName("country") @get:JvmName("country") val country: String? = null,
    /** State or province */
    @SerialName("stateOrProvince")
    @get:JvmName("stateOrProvince")
    val stateOrProvince: String? = null,
    /** Reported reference */
    @SerialName("reportedReference")
    @get:JvmName("reportedReference")
    val reportedReference: String? = null,
    /** Reported link/URL */
    @SerialName("reportedLink") @get:JvmName("reportedLink") val reportedLink: String? = null,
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

        fun reportedPopulation(reportedPopulation: String?): FinalStage

        fun reportedSubpopulation(reportedSubpopulation: String?): FinalStage

        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun chemicalStudygroupId(chemicalStudygroupId: String?): FinalStage

        fun reportedStatistic(reportedStatistic: String?): FinalStage

        fun reportedResult(reportedResult: String?): FinalStage

        fun reportedUnits(reportedUnits: String?): FinalStage

        fun reportedDates(reportedDates: String?): FinalStage

        fun years(years: String?): FinalStage

        fun cleanedUnits(cleanedUnits: String?): FinalStage

        fun loq(loq: String?): FinalStage

        fun lod(lod: String?): FinalStage

        fun reportedN(reportedN: Int?): FinalStage

        fun reportedNumDetects(reportedNumDetects: Int?): FinalStage

        fun reportedDetectRate(reportedDetectRate: String?): FinalStage

        fun detectNote(detectNote: String?): FinalStage

        fun detected(detected: Int?): FinalStage

        fun reportedLocation(reportedLocation: String?): FinalStage

        fun country(country: String?): FinalStage

        fun stateOrProvince(stateOrProvince: String?): FinalStage

        fun reportedReference(reportedReference: String?): FinalStage

        fun reportedLink(reportedLink: String?): FinalStage

        fun fullSourceName(fullSourceName: String?): FinalStage

        fun shortSourceName(shortSourceName: String?): FinalStage

        fun sourceDescription(sourceDescription: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): StudyDetectionDetailResponse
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
        private var reportedPopulation: String? = null
        private var reportedSubpopulation: String? = null
        private var harmonizedMedium: String? = null
        private var chemicalStudygroupId: String? = null
        private var reportedStatistic: String? = null
        private var reportedResult: String? = null
        private var reportedUnits: String? = null
        private var reportedDates: String? = null
        private var years: String? = null
        private var cleanedUnits: String? = null
        private var loq: String? = null
        private var lod: String? = null
        private var reportedN: Int? = null
        private var reportedNumDetects: Int? = null
        private var reportedDetectRate: String? = null
        private var detectNote: String? = null
        private var detected: Int? = null
        private var reportedLocation: String? = null
        private var country: String? = null
        private var stateOrProvince: String? = null
        private var reportedReference: String? = null
        private var reportedLink: String? = null
        private var fullSourceName: String? = null
        private var shortSourceName: String? = null
        private var sourceDescription: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: StudyDetectionDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            reportedChemicalName = from.reportedChemicalName
            reportedCasrn = from.reportedCasrn
            reportedMedium = from.reportedMedium
            reportedSpecies = from.reportedSpecies
            reportedPopulation = from.reportedPopulation
            reportedSubpopulation = from.reportedSubpopulation
            harmonizedMedium = from.harmonizedMedium
            chemicalStudygroupId = from.chemicalStudygroupId
            reportedStatistic = from.reportedStatistic
            reportedResult = from.reportedResult
            reportedUnits = from.reportedUnits
            reportedDates = from.reportedDates
            years = from.years
            cleanedUnits = from.cleanedUnits
            loq = from.loq
            lod = from.lod
            reportedN = from.reportedN
            reportedNumDetects = from.reportedNumDetects
            reportedDetectRate = from.reportedDetectRate
            detectNote = from.detectNote
            detected = from.detected
            reportedLocation = from.reportedLocation
            country = from.country
            stateOrProvince = from.stateOrProvince
            reportedReference = from.reportedReference
            reportedLink = from.reportedLink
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

        override fun reportedPopulation(reportedPopulation: String?): Builder = apply {
            this.reportedPopulation = reportedPopulation
        }

        override fun reportedSubpopulation(reportedSubpopulation: String?): Builder = apply {
            this.reportedSubpopulation = reportedSubpopulation
        }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun chemicalStudygroupId(chemicalStudygroupId: String?): Builder = apply {
            this.chemicalStudygroupId = chemicalStudygroupId
        }

        override fun reportedStatistic(reportedStatistic: String?): Builder = apply {
            this.reportedStatistic = reportedStatistic
        }

        override fun reportedResult(reportedResult: String?): Builder = apply {
            this.reportedResult = reportedResult
        }

        override fun reportedUnits(reportedUnits: String?): Builder = apply {
            this.reportedUnits = reportedUnits
        }

        override fun reportedDates(reportedDates: String?): Builder = apply {
            this.reportedDates = reportedDates
        }

        override fun years(years: String?): Builder = apply { this.years = years }

        override fun cleanedUnits(cleanedUnits: String?): Builder = apply {
            this.cleanedUnits = cleanedUnits
        }

        override fun loq(loq: String?): Builder = apply { this.loq = loq }

        override fun lod(lod: String?): Builder = apply { this.lod = lod }

        override fun reportedN(reportedN: Int?): Builder = apply { this.reportedN = reportedN }

        override fun reportedNumDetects(reportedNumDetects: Int?): Builder = apply {
            this.reportedNumDetects = reportedNumDetects
        }

        override fun reportedDetectRate(reportedDetectRate: String?): Builder = apply {
            this.reportedDetectRate = reportedDetectRate
        }

        override fun detectNote(detectNote: String?): Builder = apply {
            this.detectNote = detectNote
        }

        override fun detected(detected: Int?): Builder = apply { this.detected = detected }

        override fun reportedLocation(reportedLocation: String?): Builder = apply {
            this.reportedLocation = reportedLocation
        }

        override fun country(country: String?): Builder = apply { this.country = country }

        override fun stateOrProvince(stateOrProvince: String?): Builder = apply {
            this.stateOrProvince = stateOrProvince
        }

        override fun reportedReference(reportedReference: String?): Builder = apply {
            this.reportedReference = reportedReference
        }

        override fun reportedLink(reportedLink: String?): Builder = apply {
            this.reportedLink = reportedLink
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

        override fun build(): StudyDetectionDetailResponse =
            StudyDetectionDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                reportedChemicalName = reportedChemicalName,
                reportedCasrn = reportedCasrn,
                reportedMedium = reportedMedium,
                reportedSpecies = reportedSpecies,
                reportedPopulation = reportedPopulation,
                reportedSubpopulation = reportedSubpopulation,
                harmonizedMedium = harmonizedMedium,
                chemicalStudygroupId = chemicalStudygroupId,
                reportedStatistic = reportedStatistic,
                reportedResult = reportedResult,
                reportedUnits = reportedUnits,
                reportedDates = reportedDates,
                years = years,
                cleanedUnits = cleanedUnits,
                loq = loq,
                lod = lod,
                reportedN = reportedN,
                reportedNumDetects = reportedNumDetects,
                reportedDetectRate = reportedDetectRate,
                detectNote = detectNote,
                detected = detected,
                reportedLocation = reportedLocation,
                country = country,
                stateOrProvince = stateOrProvince,
                reportedReference = reportedReference,
                reportedLink = reportedLink,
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
            (other is StudyDetectionDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                reportedChemicalName == other.reportedChemicalName &&
                reportedCasrn == other.reportedCasrn &&
                reportedMedium == other.reportedMedium &&
                reportedSpecies == other.reportedSpecies &&
                reportedPopulation == other.reportedPopulation &&
                reportedSubpopulation == other.reportedSubpopulation &&
                harmonizedMedium == other.harmonizedMedium &&
                chemicalStudygroupId == other.chemicalStudygroupId &&
                reportedStatistic == other.reportedStatistic &&
                reportedResult == other.reportedResult &&
                reportedUnits == other.reportedUnits &&
                reportedDates == other.reportedDates &&
                years == other.years &&
                cleanedUnits == other.cleanedUnits &&
                loq == other.loq &&
                lod == other.lod &&
                reportedN == other.reportedN &&
                reportedNumDetects == other.reportedNumDetects &&
                reportedDetectRate == other.reportedDetectRate &&
                detectNote == other.detectNote &&
                detected == other.detected &&
                reportedLocation == other.reportedLocation &&
                country == other.country &&
                stateOrProvince == other.stateOrProvince &&
                reportedReference == other.reportedReference &&
                reportedLink == other.reportedLink &&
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
            reportedPopulation,
            reportedSubpopulation,
            harmonizedMedium,
            chemicalStudygroupId,
            reportedStatistic,
            reportedResult,
            reportedUnits,
            reportedDates,
            years,
            cleanedUnits,
            loq,
            lod,
            reportedN,
            reportedNumDetects,
            reportedDetectRate,
            detectNote,
            detected,
            reportedLocation,
            country,
            stateOrProvince,
            reportedReference,
            reportedLink,
            fullSourceName,
            shortSourceName,
            sourceDescription,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "StudyDetectionDetailResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, reportedChemicalName=$reportedChemicalName, reportedCasrn=$reportedCasrn, reportedMedium=$reportedMedium, reportedSpecies=$reportedSpecies, reportedPopulation=$reportedPopulation, reportedSubpopulation=$reportedSubpopulation, harmonizedMedium=$harmonizedMedium, chemicalStudygroupId=$chemicalStudygroupId, reportedStatistic=$reportedStatistic, reportedResult=$reportedResult, reportedUnits=$reportedUnits, reportedDates=$reportedDates, years=$years, cleanedUnits=$cleanedUnits, loq=$loq, lod=$lod, reportedN=$reportedN, reportedNumDetects=$reportedNumDetects, reportedDetectRate=$reportedDetectRate, detectNote=$detectNote, detected=$detected, reportedLocation=$reportedLocation, country=$country, stateOrProvince=$stateOrProvince, reportedReference=$reportedReference, reportedLink=$reportedLink, fullSourceName=$fullSourceName, shortSourceName=$shortSourceName, sourceDescription=$sourceDescription, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<StudyDetectionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
