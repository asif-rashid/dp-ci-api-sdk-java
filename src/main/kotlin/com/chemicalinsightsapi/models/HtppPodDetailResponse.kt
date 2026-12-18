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

/** HTPP POD detail response */
@Serializable(with = HtppPodDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class HtppPodDetailResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long,
    @SerialName("profileSeriesId") @get:JvmName("profileSeriesId") val profileSeriesId: Int? = null,
    @SerialName("profileMetricId") @get:JvmName("profileMetricId") val profileMetricId: Int? = null,
    @SerialName("profileStudyId") @get:JvmName("profileStudyId") val profileStudyId: Int? = null,
    @SerialName("profileChemSampleId")
    @get:JvmName("profileChemSampleId")
    val profileChemSampleId: Int? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("studyType") @get:JvmName("studyType") val studyType: String? = null,
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    @SerialName("cellType") @get:JvmName("cellType") val cellType: String? = null,
    @SerialName("isDisplayed") @get:JvmName("isDisplayed") val isDisplayed: Boolean? = null,
    @SerialName("pod") @get:JvmName("pod") val pod: Double? = null,
    @SerialName("isActive") @get:JvmName("isActive") val isActive: Boolean? = null,
    @SerialName("metricName") @get:JvmName("metricName") val metricName: String? = null,
    @SerialName("metricTitle") @get:JvmName("metricTitle") val metricTitle: String? = null,
    @SerialName("seriesName") @get:JvmName("seriesName") val seriesName: String? = null,
    @SerialName("profileSeriesName")
    @get:JvmName("profileSeriesName")
    val profileSeriesName: String? = null,
    @SerialName("trtCond") @get:JvmName("trtCond") val trtCond: String? = null,
    @SerialName("expLower") @get:JvmName("expLower") val expLower: Double? = null,
    @SerialName("expUpper") @get:JvmName("expUpper") val expUpper: Double? = null,
    @SerialName("expUnit") @get:JvmName("expUnit") val expUnit: String? = null,
    @SerialName("expN") @get:JvmName("expN") val expN: Int? = null,
    /** Exposure values as JSON; structure varies by source */
    @SerialName("expAll") @get:JvmName("expAll") val expAll: JsonElement? = null,
    @SerialName("ctrlType") @get:JvmName("ctrlType") val ctrlType: String? = null,
    @SerialName("isRef") @get:JvmName("isRef") val isRef: Boolean? = null,
    @SerialName("pgId") @get:JvmName("pgId") val pgId: String? = null,
    @SerialName("blockId") @get:JvmName("blockId") val blockId: String? = null,
    @SerialName("isEnvSample") @get:JvmName("isEnvSample") val isEnvSample: Boolean? = null,
    @SerialName("isMixture") @get:JvmName("isMixture") val isMixture: Boolean? = null,
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    @SerialName("solvent") @get:JvmName("solvent") val solvent: String? = null,
    @SerialName("studyName") @get:JvmName("studyName") val studyName: String? = null,
    @SerialName("studyTitle") @get:JvmName("studyTitle") val studyTitle: String? = null,
    @SerialName("studySource") @get:JvmName("studySource") val studySource: String? = null,
    @SerialName("minCategoryName")
    @get:JvmName("minCategoryName")
    val minCategoryName: String? = null,
    /** Extended point-of-departure data as JSON; structure varies by source */
    @SerialName("podExt") @get:JvmName("podExt") val podExt: JsonElement? = null,
    /** Data dictionary for the extra fields in podExt */
    @SerialName("metricDict") @get:JvmName("metricDict") val metricDict: JsonElement? = null,
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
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
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun profileSeriesId(profileSeriesId: Int?): FinalStage

        fun profileMetricId(profileMetricId: Int?): FinalStage

        fun profileStudyId(profileStudyId: Int?): FinalStage

        fun profileChemSampleId(profileChemSampleId: Int?): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun studyType(studyType: String?): FinalStage

        fun species(species: String?): FinalStage

        fun cellType(cellType: String?): FinalStage

        fun isDisplayed(isDisplayed: Boolean?): FinalStage

        fun pod(pod: Double?): FinalStage

        fun isActive(isActive: Boolean?): FinalStage

        fun metricName(metricName: String?): FinalStage

        fun metricTitle(metricTitle: String?): FinalStage

        fun seriesName(seriesName: String?): FinalStage

        fun profileSeriesName(profileSeriesName: String?): FinalStage

        fun trtCond(trtCond: String?): FinalStage

        fun expLower(expLower: Double?): FinalStage

        fun expUpper(expUpper: Double?): FinalStage

        fun expUnit(expUnit: String?): FinalStage

        fun expN(expN: Int?): FinalStage

        fun expAll(expAll: JsonElement?): FinalStage

        fun ctrlType(ctrlType: String?): FinalStage

        fun isRef(isRef: Boolean?): FinalStage

        fun pgId(pgId: String?): FinalStage

        fun blockId(blockId: String?): FinalStage

        fun isEnvSample(isEnvSample: Boolean?): FinalStage

        fun isMixture(isMixture: Boolean?): FinalStage

        fun spid(spid: String?): FinalStage

        fun solvent(solvent: String?): FinalStage

        fun studyName(studyName: String?): FinalStage

        fun studyTitle(studyTitle: String?): FinalStage

        fun studySource(studySource: String?): FinalStage

        fun minCategoryName(minCategoryName: String?): FinalStage

        fun podExt(podExt: JsonElement?): FinalStage

        fun metricDict(metricDict: JsonElement?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): HtppPodDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var profileSeriesId: Int? = null
        private var profileMetricId: Int? = null
        private var profileStudyId: Int? = null
        private var profileChemSampleId: Int? = null
        private var cichemId: String? = null
        private var studyType: String? = null
        private var species: String? = null
        private var cellType: String? = null
        private var isDisplayed: Boolean? = null
        private var pod: Double? = null
        private var isActive: Boolean? = null
        private var metricName: String? = null
        private var metricTitle: String? = null
        private var seriesName: String? = null
        private var profileSeriesName: String? = null
        private var trtCond: String? = null
        private var expLower: Double? = null
        private var expUpper: Double? = null
        private var expUnit: String? = null
        private var expN: Int? = null
        private var expAll: JsonElement? = null
        private var ctrlType: String? = null
        private var isRef: Boolean? = null
        private var pgId: String? = null
        private var blockId: String? = null
        private var isEnvSample: Boolean? = null
        private var isMixture: Boolean? = null
        private var spid: String? = null
        private var solvent: String? = null
        private var studyName: String? = null
        private var studyTitle: String? = null
        private var studySource: String? = null
        private var minCategoryName: String? = null
        private var podExt: JsonElement? = null
        private var metricDict: JsonElement? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: HtppPodDetailResponse) {
            id = from.id
            profileSeriesId = from.profileSeriesId
            profileMetricId = from.profileMetricId
            profileStudyId = from.profileStudyId
            profileChemSampleId = from.profileChemSampleId
            cichemId = from.cichemId
            studyType = from.studyType
            species = from.species
            cellType = from.cellType
            isDisplayed = from.isDisplayed
            pod = from.pod
            isActive = from.isActive
            metricName = from.metricName
            metricTitle = from.metricTitle
            seriesName = from.seriesName
            profileSeriesName = from.profileSeriesName
            trtCond = from.trtCond
            expLower = from.expLower
            expUpper = from.expUpper
            expUnit = from.expUnit
            expN = from.expN
            expAll = from.expAll
            ctrlType = from.ctrlType
            isRef = from.isRef
            pgId = from.pgId
            blockId = from.blockId
            isEnvSample = from.isEnvSample
            isMixture = from.isMixture
            spid = from.spid
            solvent = from.solvent
            studyName = from.studyName
            studyTitle = from.studyTitle
            studySource = from.studySource
            minCategoryName = from.minCategoryName
            podExt = from.podExt
            metricDict = from.metricDict
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun profileSeriesId(profileSeriesId: Int?): Builder = apply {
            this.profileSeriesId = profileSeriesId
        }

        override fun profileMetricId(profileMetricId: Int?): Builder = apply {
            this.profileMetricId = profileMetricId
        }

        override fun profileStudyId(profileStudyId: Int?): Builder = apply {
            this.profileStudyId = profileStudyId
        }

        override fun profileChemSampleId(profileChemSampleId: Int?): Builder = apply {
            this.profileChemSampleId = profileChemSampleId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun studyType(studyType: String?): Builder = apply { this.studyType = studyType }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun cellType(cellType: String?): Builder = apply { this.cellType = cellType }

        override fun isDisplayed(isDisplayed: Boolean?): Builder = apply {
            this.isDisplayed = isDisplayed
        }

        override fun pod(pod: Double?): Builder = apply { this.pod = pod }

        override fun isActive(isActive: Boolean?): Builder = apply { this.isActive = isActive }

        override fun metricName(metricName: String?): Builder = apply {
            this.metricName = metricName
        }

        override fun metricTitle(metricTitle: String?): Builder = apply {
            this.metricTitle = metricTitle
        }

        override fun seriesName(seriesName: String?): Builder = apply {
            this.seriesName = seriesName
        }

        override fun profileSeriesName(profileSeriesName: String?): Builder = apply {
            this.profileSeriesName = profileSeriesName
        }

        override fun trtCond(trtCond: String?): Builder = apply { this.trtCond = trtCond }

        override fun expLower(expLower: Double?): Builder = apply { this.expLower = expLower }

        override fun expUpper(expUpper: Double?): Builder = apply { this.expUpper = expUpper }

        override fun expUnit(expUnit: String?): Builder = apply { this.expUnit = expUnit }

        override fun expN(expN: Int?): Builder = apply { this.expN = expN }

        override fun expAll(expAll: JsonElement?): Builder = apply { this.expAll = expAll }

        override fun ctrlType(ctrlType: String?): Builder = apply { this.ctrlType = ctrlType }

        override fun isRef(isRef: Boolean?): Builder = apply { this.isRef = isRef }

        override fun pgId(pgId: String?): Builder = apply { this.pgId = pgId }

        override fun blockId(blockId: String?): Builder = apply { this.blockId = blockId }

        override fun isEnvSample(isEnvSample: Boolean?): Builder = apply {
            this.isEnvSample = isEnvSample
        }

        override fun isMixture(isMixture: Boolean?): Builder = apply { this.isMixture = isMixture }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun solvent(solvent: String?): Builder = apply { this.solvent = solvent }

        override fun studyName(studyName: String?): Builder = apply { this.studyName = studyName }

        override fun studyTitle(studyTitle: String?): Builder = apply {
            this.studyTitle = studyTitle
        }

        override fun studySource(studySource: String?): Builder = apply {
            this.studySource = studySource
        }

        override fun minCategoryName(minCategoryName: String?): Builder = apply {
            this.minCategoryName = minCategoryName
        }

        override fun podExt(podExt: JsonElement?): Builder = apply { this.podExt = podExt }

        override fun metricDict(metricDict: JsonElement?): Builder = apply {
            this.metricDict = metricDict
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): HtppPodDetailResponse =
            HtppPodDetailResponse(
                id = checkNotNull(id) { "id is required" },
                profileSeriesId = profileSeriesId,
                profileMetricId = profileMetricId,
                profileStudyId = profileStudyId,
                profileChemSampleId = profileChemSampleId,
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                studyType = studyType,
                species = species,
                cellType = cellType,
                isDisplayed = isDisplayed,
                pod = pod,
                isActive = isActive,
                metricName = metricName,
                metricTitle = metricTitle,
                seriesName = seriesName,
                profileSeriesName = profileSeriesName,
                trtCond = trtCond,
                expLower = expLower,
                expUpper = expUpper,
                expUnit = expUnit,
                expN = expN,
                expAll = expAll,
                ctrlType = ctrlType,
                isRef = isRef,
                pgId = pgId,
                blockId = blockId,
                isEnvSample = isEnvSample,
                isMixture = isMixture,
                spid = spid,
                solvent = solvent,
                studyName = studyName,
                studyTitle = studyTitle,
                studySource = studySource,
                minCategoryName = minCategoryName,
                podExt = podExt,
                metricDict = metricDict,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppPodDetailResponse &&
                id == other.id &&
                profileSeriesId == other.profileSeriesId &&
                profileMetricId == other.profileMetricId &&
                profileStudyId == other.profileStudyId &&
                profileChemSampleId == other.profileChemSampleId &&
                cichemId == other.cichemId &&
                studyType == other.studyType &&
                species == other.species &&
                cellType == other.cellType &&
                isDisplayed == other.isDisplayed &&
                pod == other.pod &&
                isActive == other.isActive &&
                metricName == other.metricName &&
                metricTitle == other.metricTitle &&
                seriesName == other.seriesName &&
                profileSeriesName == other.profileSeriesName &&
                trtCond == other.trtCond &&
                expLower == other.expLower &&
                expUpper == other.expUpper &&
                expUnit == other.expUnit &&
                expN == other.expN &&
                expAll == other.expAll &&
                ctrlType == other.ctrlType &&
                isRef == other.isRef &&
                pgId == other.pgId &&
                blockId == other.blockId &&
                isEnvSample == other.isEnvSample &&
                isMixture == other.isMixture &&
                spid == other.spid &&
                solvent == other.solvent &&
                studyName == other.studyName &&
                studyTitle == other.studyTitle &&
                studySource == other.studySource &&
                minCategoryName == other.minCategoryName &&
                podExt == other.podExt &&
                metricDict == other.metricDict &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            profileSeriesId,
            profileMetricId,
            profileStudyId,
            profileChemSampleId,
            cichemId,
            studyType,
            species,
            cellType,
            isDisplayed,
            pod,
            isActive,
            metricName,
            metricTitle,
            seriesName,
            profileSeriesName,
            trtCond,
            expLower,
            expUpper,
            expUnit,
            expN,
            expAll,
            ctrlType,
            isRef,
            pgId,
            blockId,
            isEnvSample,
            isMixture,
            spid,
            solvent,
            studyName,
            studyTitle,
            studySource,
            minCategoryName,
            podExt,
            metricDict,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "HtppPodDetailResponse{id=$id, profileSeriesId=$profileSeriesId, profileMetricId=$profileMetricId, profileStudyId=$profileStudyId, profileChemSampleId=$profileChemSampleId, cichemId=$cichemId, studyType=$studyType, species=$species, cellType=$cellType, isDisplayed=$isDisplayed, pod=$pod, isActive=$isActive, metricName=$metricName, metricTitle=$metricTitle, seriesName=$seriesName, profileSeriesName=$profileSeriesName, trtCond=$trtCond, expLower=$expLower, expUpper=$expUpper, expUnit=$expUnit, expN=$expN, expAll=$expAll, ctrlType=$ctrlType, isRef=$isRef, pgId=$pgId, blockId=$blockId, isEnvSample=$isEnvSample, isMixture=$isMixture, spid=$spid, solvent=$solvent, studyName=$studyName, studyTitle=$studyTitle, studySource=$studySource, minCategoryName=$minCategoryName, podExt=$podExt, metricDict=$metricDict, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HtppPodDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
