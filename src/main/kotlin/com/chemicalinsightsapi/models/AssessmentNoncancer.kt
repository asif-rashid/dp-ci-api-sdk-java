package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Noncancer assessment record with its derived in vivo summary records for the executive summary
 * projection
 */
@Serializable(with = AssessmentNoncancer.Serializer::class)
@KeepGeneratedSerializer
class AssessmentNoncancer
private constructor(
    /** Autoincrement unique record identifier column */
    @SerialName("id") @get:JvmName("id") val id: Int,
    /** Date when data was exported from database version */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** DSSTox generic substance ID */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Originator of source data */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
    /** Originator subgroup of source data */
    @SerialName("subSource") @get:JvmName("subSource") val subSource: String? = null,
    /** Assessment value name full */
    @SerialName("assessmentValueNameFull")
    @get:JvmName("assessmentValueNameFull")
    val assessmentValueNameFull: String? = null,
    /** Effect level type */
    @SerialName("assessmentValueNameAbbreviated")
    @get:JvmName("assessmentValueNameAbbreviated")
    val assessmentValueNameAbbreviated: String? = null,
    /** Effect level subtype */
    @SerialName("assessmentValueDetails")
    @get:JvmName("assessmentValueDetails")
    val assessmentValueDetails: String? = null,
    /** Adjustment applied to the assessment value name */
    @SerialName("assessmentValueNameAdjustment")
    @get:JvmName("assessmentValueNameAdjustment")
    val assessmentValueNameAdjustment: String? = null,
    /** Category of the assessment value name */
    @SerialName("assessmentValueNameCategory")
    @get:JvmName("assessmentValueNameCategory")
    val assessmentValueNameCategory: String? = null,
    /** Assessment value type */
    @SerialName("assessmentValueType")
    @get:JvmName("assessmentValueType")
    val assessmentValueType: String? = null,
    /** Numeric value of the record, corresponding to the toxval_type */
    @SerialName("assessmentValue")
    @get:JvmName("assessmentValue")
    val assessmentValue: Double? = null,
    /** Units of the numeric value */
    @SerialName("assessmentUnits")
    @get:JvmName("assessmentUnits")
    val assessmentUnits: String? = null,
    /** Numeric length of exposure duration */
    @SerialName("durationValue") @get:JvmName("durationValue") val durationValue: Double? = null,
    /** Units of the numeric exposure duration */
    @SerialName("durationUnits") @get:JvmName("durationUnits") val durationUnits: String? = null,
    /** Exposure duration expressed in days */
    @SerialName("durationDays") @get:JvmName("durationDays") val durationDays: Double? = null,
    /** Exposure route to the test chemical */
    @SerialName("exposureRoute") @get:JvmName("exposureRoute") val exposureRoute: String? = null,
    /** Test chemical vehicle */
    @SerialName("media") @get:JvmName("media") val media: String? = null,
    /** A group of records within a source that are from the same study */
    @SerialName("studyGroup") @get:JvmName("studyGroup") val studyGroup: String? = null,
    /** Long form of the reference */
    @SerialName("citation") @get:JvmName("citation") val citation: String? = null,
    /** The reference Digital Object Identifier */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Report year */
    @SerialName("reportYear") @get:JvmName("reportYear") val reportYear: String? = null,
    /** Unique identifier for a record based on select record field values */
    @SerialName("sourceHash") @get:JvmName("sourceHash") val sourceHash: String? = null,
    /** URL for the source */
    @SerialName("sourceUrl") @get:JvmName("sourceUrl") val sourceUrl: String? = null,
    /** URL for the subsource */
    @SerialName("subsourceUrl") @get:JvmName("subsourceUrl") val subsourceUrl: String? = null,
    /** Clowder document link */
    @SerialName("storedSourceRecord")
    @get:JvmName("storedSourceRecord")
    val storedSourceRecord: String? = null,
    /**
     * Tag for if the document is where the record was extracted (various) or an additional
     * reference document (origin)
     */
    @SerialName("recordSourceLevel")
    @get:JvmName("recordSourceLevel")
    val recordSourceLevel: String? = null,
    /** The year in which the observation was made */
    @SerialName("studyYear") @get:JvmName("studyYear") val studyYear: String? = null,
    /** Population */
    @SerialName("population") @get:JvmName("population") val population: String? = null,
    /** Total uncertainty factor */
    @SerialName("totalUncertaintyFactor")
    @get:JvmName("totalUncertaintyFactor")
    val totalUncertaintyFactor: String? = null,
    /** PubMed identifier */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: String? = null,
    /** Autoincremented database identifier for the noncancer assessment record */
    @SerialName("tamdbId") @get:JvmName("tamdbId") val tamdbId: Int? = null,
    /** Related tamdb_id from noncancer assessment used to derive in vivo records */
    @SerialName("tamdbIdNc") @get:JvmName("tamdbIdNc") val tamdbIdNc: Int? = null,
    /**
     * Derived in vivo summary records. Empty when no related in vivo records exist (tamdb_id_nc is
     * null).
     */
    @SerialName("inVivo")
    @get:JvmName("inVivo")
    val inVivo: List<AssessmentNoncancerInVivo>? = null,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Int): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Int): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun source(source: String?): FinalStage

        fun subSource(subSource: String?): FinalStage

        fun assessmentValueNameFull(assessmentValueNameFull: String?): FinalStage

        fun assessmentValueNameAbbreviated(assessmentValueNameAbbreviated: String?): FinalStage

        fun assessmentValueDetails(assessmentValueDetails: String?): FinalStage

        fun assessmentValueNameAdjustment(assessmentValueNameAdjustment: String?): FinalStage

        fun assessmentValueNameCategory(assessmentValueNameCategory: String?): FinalStage

        fun assessmentValueType(assessmentValueType: String?): FinalStage

        fun assessmentValue(assessmentValue: Double?): FinalStage

        fun assessmentUnits(assessmentUnits: String?): FinalStage

        fun durationValue(durationValue: Double?): FinalStage

        fun durationUnits(durationUnits: String?): FinalStage

        fun durationDays(durationDays: Double?): FinalStage

        fun exposureRoute(exposureRoute: String?): FinalStage

        fun media(media: String?): FinalStage

        fun studyGroup(studyGroup: String?): FinalStage

        fun citation(citation: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun reportYear(reportYear: String?): FinalStage

        fun sourceHash(sourceHash: String?): FinalStage

        fun sourceUrl(sourceUrl: String?): FinalStage

        fun subsourceUrl(subsourceUrl: String?): FinalStage

        fun storedSourceRecord(storedSourceRecord: String?): FinalStage

        fun recordSourceLevel(recordSourceLevel: String?): FinalStage

        fun studyYear(studyYear: String?): FinalStage

        fun population(population: String?): FinalStage

        fun totalUncertaintyFactor(totalUncertaintyFactor: String?): FinalStage

        fun pmid(pmid: String?): FinalStage

        fun tamdbId(tamdbId: Int?): FinalStage

        fun tamdbIdNc(tamdbIdNc: Int?): FinalStage

        fun inVivo(inVivo: List<AssessmentNoncancerInVivo>?): FinalStage

        fun build(): AssessmentNoncancer
    }

    private class Builder :
        IdStage, ExportDateStage, DataVersionStage, DtxsidStage, CichemIdStage, FinalStage {
        private var id: Int? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var dtxsid: String? = null
        private var cichemId: String? = null
        private var source: String? = null
        private var subSource: String? = null
        private var assessmentValueNameFull: String? = null
        private var assessmentValueNameAbbreviated: String? = null
        private var assessmentValueDetails: String? = null
        private var assessmentValueNameAdjustment: String? = null
        private var assessmentValueNameCategory: String? = null
        private var assessmentValueType: String? = null
        private var assessmentValue: Double? = null
        private var assessmentUnits: String? = null
        private var durationValue: Double? = null
        private var durationUnits: String? = null
        private var durationDays: Double? = null
        private var exposureRoute: String? = null
        private var media: String? = null
        private var studyGroup: String? = null
        private var citation: String? = null
        private var doi: String? = null
        private var reportYear: String? = null
        private var sourceHash: String? = null
        private var sourceUrl: String? = null
        private var subsourceUrl: String? = null
        private var storedSourceRecord: String? = null
        private var recordSourceLevel: String? = null
        private var studyYear: String? = null
        private var population: String? = null
        private var totalUncertaintyFactor: String? = null
        private var pmid: String? = null
        private var tamdbId: Int? = null
        private var tamdbIdNc: Int? = null
        private var inVivo: List<AssessmentNoncancerInVivo>? = null

        constructor()

        constructor(from: AssessmentNoncancer) {
            id = from.id
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            dtxsid = from.dtxsid
            cichemId = from.cichemId
            source = from.source
            subSource = from.subSource
            assessmentValueNameFull = from.assessmentValueNameFull
            assessmentValueNameAbbreviated = from.assessmentValueNameAbbreviated
            assessmentValueDetails = from.assessmentValueDetails
            assessmentValueNameAdjustment = from.assessmentValueNameAdjustment
            assessmentValueNameCategory = from.assessmentValueNameCategory
            assessmentValueType = from.assessmentValueType
            assessmentValue = from.assessmentValue
            assessmentUnits = from.assessmentUnits
            durationValue = from.durationValue
            durationUnits = from.durationUnits
            durationDays = from.durationDays
            exposureRoute = from.exposureRoute
            media = from.media
            studyGroup = from.studyGroup
            citation = from.citation
            doi = from.doi
            reportYear = from.reportYear
            sourceHash = from.sourceHash
            sourceUrl = from.sourceUrl
            subsourceUrl = from.subsourceUrl
            storedSourceRecord = from.storedSourceRecord
            recordSourceLevel = from.recordSourceLevel
            studyYear = from.studyYear
            population = from.population
            totalUncertaintyFactor = from.totalUncertaintyFactor
            pmid = from.pmid
            tamdbId = from.tamdbId
            tamdbIdNc = from.tamdbIdNc
            inVivo = from.inVivo
        }

        override fun id(id: Int): Builder = apply { this.id = id }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun subSource(subSource: String?): Builder = apply { this.subSource = subSource }

        override fun assessmentValueNameFull(assessmentValueNameFull: String?): Builder = apply {
            this.assessmentValueNameFull = assessmentValueNameFull
        }

        override fun assessmentValueNameAbbreviated(
            assessmentValueNameAbbreviated: String?
        ): Builder = apply { this.assessmentValueNameAbbreviated = assessmentValueNameAbbreviated }

        override fun assessmentValueDetails(assessmentValueDetails: String?): Builder = apply {
            this.assessmentValueDetails = assessmentValueDetails
        }

        override fun assessmentValueNameAdjustment(
            assessmentValueNameAdjustment: String?
        ): Builder = apply { this.assessmentValueNameAdjustment = assessmentValueNameAdjustment }

        override fun assessmentValueNameCategory(assessmentValueNameCategory: String?): Builder =
            apply {
                this.assessmentValueNameCategory = assessmentValueNameCategory
            }

        override fun assessmentValueType(assessmentValueType: String?): Builder = apply {
            this.assessmentValueType = assessmentValueType
        }

        override fun assessmentValue(assessmentValue: Double?): Builder = apply {
            this.assessmentValue = assessmentValue
        }

        override fun assessmentUnits(assessmentUnits: String?): Builder = apply {
            this.assessmentUnits = assessmentUnits
        }

        override fun durationValue(durationValue: Double?): Builder = apply {
            this.durationValue = durationValue
        }

        override fun durationUnits(durationUnits: String?): Builder = apply {
            this.durationUnits = durationUnits
        }

        override fun durationDays(durationDays: Double?): Builder = apply {
            this.durationDays = durationDays
        }

        override fun exposureRoute(exposureRoute: String?): Builder = apply {
            this.exposureRoute = exposureRoute
        }

        override fun media(media: String?): Builder = apply { this.media = media }

        override fun studyGroup(studyGroup: String?): Builder = apply {
            this.studyGroup = studyGroup
        }

        override fun citation(citation: String?): Builder = apply { this.citation = citation }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun reportYear(reportYear: String?): Builder = apply {
            this.reportYear = reportYear
        }

        override fun sourceHash(sourceHash: String?): Builder = apply {
            this.sourceHash = sourceHash
        }

        override fun sourceUrl(sourceUrl: String?): Builder = apply { this.sourceUrl = sourceUrl }

        override fun subsourceUrl(subsourceUrl: String?): Builder = apply {
            this.subsourceUrl = subsourceUrl
        }

        override fun storedSourceRecord(storedSourceRecord: String?): Builder = apply {
            this.storedSourceRecord = storedSourceRecord
        }

        override fun recordSourceLevel(recordSourceLevel: String?): Builder = apply {
            this.recordSourceLevel = recordSourceLevel
        }

        override fun studyYear(studyYear: String?): Builder = apply { this.studyYear = studyYear }

        override fun population(population: String?): Builder = apply {
            this.population = population
        }

        override fun totalUncertaintyFactor(totalUncertaintyFactor: String?): Builder = apply {
            this.totalUncertaintyFactor = totalUncertaintyFactor
        }

        override fun pmid(pmid: String?): Builder = apply { this.pmid = pmid }

        override fun tamdbId(tamdbId: Int?): Builder = apply { this.tamdbId = tamdbId }

        override fun tamdbIdNc(tamdbIdNc: Int?): Builder = apply { this.tamdbIdNc = tamdbIdNc }

        override fun inVivo(inVivo: List<AssessmentNoncancerInVivo>?): Builder = apply {
            this.inVivo = inVivo
        }

        override fun build(): AssessmentNoncancer =
            AssessmentNoncancer(
                id = checkNotNull(id) { "id is required" },
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                source = source,
                subSource = subSource,
                assessmentValueNameFull = assessmentValueNameFull,
                assessmentValueNameAbbreviated = assessmentValueNameAbbreviated,
                assessmentValueDetails = assessmentValueDetails,
                assessmentValueNameAdjustment = assessmentValueNameAdjustment,
                assessmentValueNameCategory = assessmentValueNameCategory,
                assessmentValueType = assessmentValueType,
                assessmentValue = assessmentValue,
                assessmentUnits = assessmentUnits,
                durationValue = durationValue,
                durationUnits = durationUnits,
                durationDays = durationDays,
                exposureRoute = exposureRoute,
                media = media,
                studyGroup = studyGroup,
                citation = citation,
                doi = doi,
                reportYear = reportYear,
                sourceHash = sourceHash,
                sourceUrl = sourceUrl,
                subsourceUrl = subsourceUrl,
                storedSourceRecord = storedSourceRecord,
                recordSourceLevel = recordSourceLevel,
                studyYear = studyYear,
                population = population,
                totalUncertaintyFactor = totalUncertaintyFactor,
                pmid = pmid,
                tamdbId = tamdbId,
                tamdbIdNc = tamdbIdNc,
                inVivo = inVivo?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentNoncancer &&
                id == other.id &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                dtxsid == other.dtxsid &&
                cichemId == other.cichemId &&
                source == other.source &&
                subSource == other.subSource &&
                assessmentValueNameFull == other.assessmentValueNameFull &&
                assessmentValueNameAbbreviated == other.assessmentValueNameAbbreviated &&
                assessmentValueDetails == other.assessmentValueDetails &&
                assessmentValueNameAdjustment == other.assessmentValueNameAdjustment &&
                assessmentValueNameCategory == other.assessmentValueNameCategory &&
                assessmentValueType == other.assessmentValueType &&
                assessmentValue == other.assessmentValue &&
                assessmentUnits == other.assessmentUnits &&
                durationValue == other.durationValue &&
                durationUnits == other.durationUnits &&
                durationDays == other.durationDays &&
                exposureRoute == other.exposureRoute &&
                media == other.media &&
                studyGroup == other.studyGroup &&
                citation == other.citation &&
                doi == other.doi &&
                reportYear == other.reportYear &&
                sourceHash == other.sourceHash &&
                sourceUrl == other.sourceUrl &&
                subsourceUrl == other.subsourceUrl &&
                storedSourceRecord == other.storedSourceRecord &&
                recordSourceLevel == other.recordSourceLevel &&
                studyYear == other.studyYear &&
                population == other.population &&
                totalUncertaintyFactor == other.totalUncertaintyFactor &&
                pmid == other.pmid &&
                tamdbId == other.tamdbId &&
                tamdbIdNc == other.tamdbIdNc &&
                inVivo == other.inVivo)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            exportDate,
            dataVersion,
            dtxsid,
            cichemId,
            source,
            subSource,
            assessmentValueNameFull,
            assessmentValueNameAbbreviated,
            assessmentValueDetails,
            assessmentValueNameAdjustment,
            assessmentValueNameCategory,
            assessmentValueType,
            assessmentValue,
            assessmentUnits,
            durationValue,
            durationUnits,
            durationDays,
            exposureRoute,
            media,
            studyGroup,
            citation,
            doi,
            reportYear,
            sourceHash,
            sourceUrl,
            subsourceUrl,
            storedSourceRecord,
            recordSourceLevel,
            studyYear,
            population,
            totalUncertaintyFactor,
            pmid,
            tamdbId,
            tamdbIdNc,
            inVivo,
        )

    override fun toString(): String =
        "AssessmentNoncancer{id=$id, exportDate=$exportDate, dataVersion=$dataVersion, dtxsid=$dtxsid, cichemId=$cichemId, source=$source, subSource=$subSource, assessmentValueNameFull=$assessmentValueNameFull, assessmentValueNameAbbreviated=$assessmentValueNameAbbreviated, assessmentValueDetails=$assessmentValueDetails, assessmentValueNameAdjustment=$assessmentValueNameAdjustment, assessmentValueNameCategory=$assessmentValueNameCategory, assessmentValueType=$assessmentValueType, assessmentValue=$assessmentValue, assessmentUnits=$assessmentUnits, durationValue=$durationValue, durationUnits=$durationUnits, durationDays=$durationDays, exposureRoute=$exposureRoute, media=$media, studyGroup=$studyGroup, citation=$citation, doi=$doi, reportYear=$reportYear, sourceHash=$sourceHash, sourceUrl=$sourceUrl, subsourceUrl=$subsourceUrl, storedSourceRecord=$storedSourceRecord, recordSourceLevel=$recordSourceLevel, studyYear=$studyYear, population=$population, totalUncertaintyFactor=$totalUncertaintyFactor, pmid=$pmid, tamdbId=$tamdbId, tamdbIdNc=$tamdbIdNc, inVivo=$inVivo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<AssessmentNoncancer>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
