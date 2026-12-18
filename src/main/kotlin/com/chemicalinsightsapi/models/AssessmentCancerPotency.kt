package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Cancer potency assessment record with its derived in vivo summary records for the cancer potency
 * projection
 */
@Serializable(with = AssessmentCancerPotency.Serializer::class)
@KeepGeneratedSerializer
class AssessmentCancerPotency
private constructor(
    /** Autoincrement unique record identifier column */
    @SerialName("id") @get:JvmName("id") val id: Int,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox generic substance ID */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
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
    /** Study category based on exposure duration */
    @SerialName("studyType") @get:JvmName("studyType") val studyType: String? = null,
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
    /** Report year */
    @SerialName("reportYear") @get:JvmName("reportYear") val reportYear: String? = null,
    /** Autoincremented database identifier for the cancer potency assessment record */
    @SerialName("tamdbId") @get:JvmName("tamdbId") val tamdbId: Int? = null,
    /** URL for the source */
    @SerialName("sourceUrl") @get:JvmName("sourceUrl") val sourceUrl: String? = null,
    /** URL for the subsource */
    @SerialName("subsourceUrl") @get:JvmName("subsourceUrl") val subsourceUrl: String? = null,
    /** Clowder document link */
    @SerialName("storedSourceRecord")
    @get:JvmName("storedSourceRecord")
    val storedSourceRecord: String? = null,
    /** Population */
    @SerialName("population") @get:JvmName("population") val population: String? = null,
    /** Total uncertainty factor */
    @SerialName("totalUncertaintyFactor")
    @get:JvmName("totalUncertaintyFactor")
    val totalUncertaintyFactor: String? = null,
    /** Related tamdb_id from cancer assessment used to derive in vivo records */
    @SerialName("tamdbIdC") @get:JvmName("tamdbIdC") val tamdbIdC: Int? = null,
    /**
     * Derived in vivo summary records. Empty when no related in vivo records exist (tamdb_id_c is
     * null).
     */
    @SerialName("inVivo")
    @get:JvmName("inVivo")
    val inVivo: List<AssessmentCancerPotencyInVivo>? = null,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Int): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Int): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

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

        fun studyType(studyType: String?): FinalStage

        fun durationValue(durationValue: Double?): FinalStage

        fun durationUnits(durationUnits: String?): FinalStage

        fun durationDays(durationDays: Double?): FinalStage

        fun exposureRoute(exposureRoute: String?): FinalStage

        fun media(media: String?): FinalStage

        fun studyGroup(studyGroup: String?): FinalStage

        fun citation(citation: String?): FinalStage

        fun reportYear(reportYear: String?): FinalStage

        fun tamdbId(tamdbId: Int?): FinalStage

        fun sourceUrl(sourceUrl: String?): FinalStage

        fun subsourceUrl(subsourceUrl: String?): FinalStage

        fun storedSourceRecord(storedSourceRecord: String?): FinalStage

        fun population(population: String?): FinalStage

        fun totalUncertaintyFactor(totalUncertaintyFactor: String?): FinalStage

        fun tamdbIdC(tamdbIdC: Int?): FinalStage

        fun inVivo(inVivo: List<AssessmentCancerPotencyInVivo>?): FinalStage

        fun build(): AssessmentCancerPotency
    }

    private class Builder : IdStage, DataVersionStage, CichemIdStage, DtxsidStage, FinalStage {
        private var id: Int? = null
        private var dataVersion: String? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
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
        private var studyType: String? = null
        private var durationValue: Double? = null
        private var durationUnits: String? = null
        private var durationDays: Double? = null
        private var exposureRoute: String? = null
        private var media: String? = null
        private var studyGroup: String? = null
        private var citation: String? = null
        private var reportYear: String? = null
        private var tamdbId: Int? = null
        private var sourceUrl: String? = null
        private var subsourceUrl: String? = null
        private var storedSourceRecord: String? = null
        private var population: String? = null
        private var totalUncertaintyFactor: String? = null
        private var tamdbIdC: Int? = null
        private var inVivo: List<AssessmentCancerPotencyInVivo>? = null

        constructor()

        constructor(from: AssessmentCancerPotency) {
            id = from.id
            dataVersion = from.dataVersion
            cichemId = from.cichemId
            dtxsid = from.dtxsid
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
            studyType = from.studyType
            durationValue = from.durationValue
            durationUnits = from.durationUnits
            durationDays = from.durationDays
            exposureRoute = from.exposureRoute
            media = from.media
            studyGroup = from.studyGroup
            citation = from.citation
            reportYear = from.reportYear
            tamdbId = from.tamdbId
            sourceUrl = from.sourceUrl
            subsourceUrl = from.subsourceUrl
            storedSourceRecord = from.storedSourceRecord
            population = from.population
            totalUncertaintyFactor = from.totalUncertaintyFactor
            tamdbIdC = from.tamdbIdC
            inVivo = from.inVivo
        }

        override fun id(id: Int): Builder = apply { this.id = id }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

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

        override fun studyType(studyType: String?): Builder = apply { this.studyType = studyType }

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

        override fun reportYear(reportYear: String?): Builder = apply {
            this.reportYear = reportYear
        }

        override fun tamdbId(tamdbId: Int?): Builder = apply { this.tamdbId = tamdbId }

        override fun sourceUrl(sourceUrl: String?): Builder = apply { this.sourceUrl = sourceUrl }

        override fun subsourceUrl(subsourceUrl: String?): Builder = apply {
            this.subsourceUrl = subsourceUrl
        }

        override fun storedSourceRecord(storedSourceRecord: String?): Builder = apply {
            this.storedSourceRecord = storedSourceRecord
        }

        override fun population(population: String?): Builder = apply {
            this.population = population
        }

        override fun totalUncertaintyFactor(totalUncertaintyFactor: String?): Builder = apply {
            this.totalUncertaintyFactor = totalUncertaintyFactor
        }

        override fun tamdbIdC(tamdbIdC: Int?): Builder = apply { this.tamdbIdC = tamdbIdC }

        override fun inVivo(inVivo: List<AssessmentCancerPotencyInVivo>?): Builder = apply {
            this.inVivo = inVivo
        }

        override fun build(): AssessmentCancerPotency =
            AssessmentCancerPotency(
                id = checkNotNull(id) { "id is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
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
                studyType = studyType,
                durationValue = durationValue,
                durationUnits = durationUnits,
                durationDays = durationDays,
                exposureRoute = exposureRoute,
                media = media,
                studyGroup = studyGroup,
                citation = citation,
                reportYear = reportYear,
                tamdbId = tamdbId,
                sourceUrl = sourceUrl,
                subsourceUrl = subsourceUrl,
                storedSourceRecord = storedSourceRecord,
                population = population,
                totalUncertaintyFactor = totalUncertaintyFactor,
                tamdbIdC = tamdbIdC,
                inVivo = inVivo?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentCancerPotency &&
                id == other.id &&
                dataVersion == other.dataVersion &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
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
                studyType == other.studyType &&
                durationValue == other.durationValue &&
                durationUnits == other.durationUnits &&
                durationDays == other.durationDays &&
                exposureRoute == other.exposureRoute &&
                media == other.media &&
                studyGroup == other.studyGroup &&
                citation == other.citation &&
                reportYear == other.reportYear &&
                tamdbId == other.tamdbId &&
                sourceUrl == other.sourceUrl &&
                subsourceUrl == other.subsourceUrl &&
                storedSourceRecord == other.storedSourceRecord &&
                population == other.population &&
                totalUncertaintyFactor == other.totalUncertaintyFactor &&
                tamdbIdC == other.tamdbIdC &&
                inVivo == other.inVivo)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            dataVersion,
            cichemId,
            dtxsid,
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
            studyType,
            durationValue,
            durationUnits,
            durationDays,
            exposureRoute,
            media,
            studyGroup,
            citation,
            reportYear,
            tamdbId,
            sourceUrl,
            subsourceUrl,
            storedSourceRecord,
            population,
            totalUncertaintyFactor,
            tamdbIdC,
            inVivo,
        )

    override fun toString(): String =
        "AssessmentCancerPotency{id=$id, dataVersion=$dataVersion, cichemId=$cichemId, dtxsid=$dtxsid, source=$source, subSource=$subSource, assessmentValueNameFull=$assessmentValueNameFull, assessmentValueNameAbbreviated=$assessmentValueNameAbbreviated, assessmentValueDetails=$assessmentValueDetails, assessmentValueNameAdjustment=$assessmentValueNameAdjustment, assessmentValueNameCategory=$assessmentValueNameCategory, assessmentValueType=$assessmentValueType, assessmentValue=$assessmentValue, assessmentUnits=$assessmentUnits, studyType=$studyType, durationValue=$durationValue, durationUnits=$durationUnits, durationDays=$durationDays, exposureRoute=$exposureRoute, media=$media, studyGroup=$studyGroup, citation=$citation, reportYear=$reportYear, tamdbId=$tamdbId, sourceUrl=$sourceUrl, subsourceUrl=$subsourceUrl, storedSourceRecord=$storedSourceRecord, population=$population, totalUncertaintyFactor=$totalUncertaintyFactor, tamdbIdC=$tamdbIdC, inVivo=$inVivo}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<AssessmentCancerPotency>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
