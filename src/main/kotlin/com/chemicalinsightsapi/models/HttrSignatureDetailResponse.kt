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

/** HTTR signature detail response */
@Serializable(with = HttrSignatureDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class HttrSignatureDetailResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long,
    @SerialName("httrSignatureId") @get:JvmName("httrSignatureId") val httrSignatureId: Int? = null,
    @SerialName("profileSeriesId") @get:JvmName("profileSeriesId") val profileSeriesId: Int? = null,
    @SerialName("profileStudyId") @get:JvmName("profileStudyId") val profileStudyId: Int? = null,
    @SerialName("profileChemSampleId")
    @get:JvmName("profileChemSampleId")
    val profileChemSampleId: Int? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("spid") @get:JvmName("spid") val spid: String? = null,
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    @SerialName("cellType") @get:JvmName("cellType") val cellType: String? = null,
    @SerialName("isDisplayed") @get:JvmName("isDisplayed") val isDisplayed: Boolean? = null,
    @SerialName("sigName") @get:JvmName("sigName") val sigName: String? = null,
    @SerialName("target") @get:JvmName("target") val target: String? = null,
    @SerialName("hitcall") @get:JvmName("hitcall") val hitcall: Double? = null,
    @SerialName("fitMethod") @get:JvmName("fitMethod") val fitMethod: String? = null,
    @SerialName("topOverCutoff") @get:JvmName("topOverCutoff") val topOverCutoff: Double? = null,
    @SerialName("bmd") @get:JvmName("bmd") val bmd: Double? = null,
    @SerialName("bmdl") @get:JvmName("bmdl") val bmdl: Double? = null,
    @SerialName("bmdu") @get:JvmName("bmdu") val bmdu: Double? = null,
    @SerialName("bmr") @get:JvmName("bmr") val bmr: Double? = null,
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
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
    @SerialName("sigDesc") @get:JvmName("sigDesc") val sigDesc: String? = null,
    @SerialName("sigSource") @get:JvmName("sigSource") val sigSource: String? = null,
    @SerialName("subSource") @get:JvmName("subSource") val subSource: String? = null,
    @SerialName("isDirected") @get:JvmName("isDirected") val isDirected: Boolean? = null,
    @SerialName("isRef") @get:JvmName("isRef") val isRef: Boolean? = null,
    @SerialName("pgId") @get:JvmName("pgId") val pgId: String? = null,
    @SerialName("blockId") @get:JvmName("blockId") val blockId: String? = null,
    @SerialName("isEnvSample") @get:JvmName("isEnvSample") val isEnvSample: Boolean? = null,
    @SerialName("isMixture") @get:JvmName("isMixture") val isMixture: Boolean? = null,
    @SerialName("solvent") @get:JvmName("solvent") val solvent: String? = null,
    @SerialName("studyName") @get:JvmName("studyName") val studyName: String? = null,
    @SerialName("studyTitle") @get:JvmName("studyTitle") val studyTitle: String? = null,
    @SerialName("studySource") @get:JvmName("studySource") val studySource: String? = null,
    @SerialName("isInVitro") @get:JvmName("isInVitro") val isInVitro: Boolean? = null,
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

        fun httrSignatureId(httrSignatureId: Int?): FinalStage

        fun profileSeriesId(profileSeriesId: Int?): FinalStage

        fun profileStudyId(profileStudyId: Int?): FinalStage

        fun profileChemSampleId(profileChemSampleId: Int?): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun spid(spid: String?): FinalStage

        fun species(species: String?): FinalStage

        fun cellType(cellType: String?): FinalStage

        fun isDisplayed(isDisplayed: Boolean?): FinalStage

        fun sigName(sigName: String?): FinalStage

        fun target(target: String?): FinalStage

        fun hitcall(hitcall: Double?): FinalStage

        fun fitMethod(fitMethod: String?): FinalStage

        fun topOverCutoff(topOverCutoff: Double?): FinalStage

        fun bmd(bmd: Double?): FinalStage

        fun bmdl(bmdl: Double?): FinalStage

        fun bmdu(bmdu: Double?): FinalStage

        fun bmr(bmr: Double?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun seriesName(seriesName: String?): FinalStage

        fun profileSeriesName(profileSeriesName: String?): FinalStage

        fun trtCond(trtCond: String?): FinalStage

        fun expLower(expLower: Double?): FinalStage

        fun expUpper(expUpper: Double?): FinalStage

        fun expUnit(expUnit: String?): FinalStage

        fun expN(expN: Int?): FinalStage

        fun expAll(expAll: JsonElement?): FinalStage

        fun ctrlType(ctrlType: String?): FinalStage

        fun sigDesc(sigDesc: String?): FinalStage

        fun sigSource(sigSource: String?): FinalStage

        fun subSource(subSource: String?): FinalStage

        fun isDirected(isDirected: Boolean?): FinalStage

        fun isRef(isRef: Boolean?): FinalStage

        fun pgId(pgId: String?): FinalStage

        fun blockId(blockId: String?): FinalStage

        fun isEnvSample(isEnvSample: Boolean?): FinalStage

        fun isMixture(isMixture: Boolean?): FinalStage

        fun solvent(solvent: String?): FinalStage

        fun studyName(studyName: String?): FinalStage

        fun studyTitle(studyTitle: String?): FinalStage

        fun studySource(studySource: String?): FinalStage

        fun isInVitro(isInVitro: Boolean?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): HttrSignatureDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var httrSignatureId: Int? = null
        private var profileSeriesId: Int? = null
        private var profileStudyId: Int? = null
        private var profileChemSampleId: Int? = null
        private var cichemId: String? = null
        private var spid: String? = null
        private var species: String? = null
        private var cellType: String? = null
        private var isDisplayed: Boolean? = null
        private var sigName: String? = null
        private var target: String? = null
        private var hitcall: Double? = null
        private var fitMethod: String? = null
        private var topOverCutoff: Double? = null
        private var bmd: Double? = null
        private var bmdl: Double? = null
        private var bmdu: Double? = null
        private var bmr: Double? = null
        private var ac50: Double? = null
        private var seriesName: String? = null
        private var profileSeriesName: String? = null
        private var trtCond: String? = null
        private var expLower: Double? = null
        private var expUpper: Double? = null
        private var expUnit: String? = null
        private var expN: Int? = null
        private var expAll: JsonElement? = null
        private var ctrlType: String? = null
        private var sigDesc: String? = null
        private var sigSource: String? = null
        private var subSource: String? = null
        private var isDirected: Boolean? = null
        private var isRef: Boolean? = null
        private var pgId: String? = null
        private var blockId: String? = null
        private var isEnvSample: Boolean? = null
        private var isMixture: Boolean? = null
        private var solvent: String? = null
        private var studyName: String? = null
        private var studyTitle: String? = null
        private var studySource: String? = null
        private var isInVitro: Boolean? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: HttrSignatureDetailResponse) {
            id = from.id
            httrSignatureId = from.httrSignatureId
            profileSeriesId = from.profileSeriesId
            profileStudyId = from.profileStudyId
            profileChemSampleId = from.profileChemSampleId
            cichemId = from.cichemId
            spid = from.spid
            species = from.species
            cellType = from.cellType
            isDisplayed = from.isDisplayed
            sigName = from.sigName
            target = from.target
            hitcall = from.hitcall
            fitMethod = from.fitMethod
            topOverCutoff = from.topOverCutoff
            bmd = from.bmd
            bmdl = from.bmdl
            bmdu = from.bmdu
            bmr = from.bmr
            ac50 = from.ac50
            seriesName = from.seriesName
            profileSeriesName = from.profileSeriesName
            trtCond = from.trtCond
            expLower = from.expLower
            expUpper = from.expUpper
            expUnit = from.expUnit
            expN = from.expN
            expAll = from.expAll
            ctrlType = from.ctrlType
            sigDesc = from.sigDesc
            sigSource = from.sigSource
            subSource = from.subSource
            isDirected = from.isDirected
            isRef = from.isRef
            pgId = from.pgId
            blockId = from.blockId
            isEnvSample = from.isEnvSample
            isMixture = from.isMixture
            solvent = from.solvent
            studyName = from.studyName
            studyTitle = from.studyTitle
            studySource = from.studySource
            isInVitro = from.isInVitro
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun httrSignatureId(httrSignatureId: Int?): Builder = apply {
            this.httrSignatureId = httrSignatureId
        }

        override fun profileSeriesId(profileSeriesId: Int?): Builder = apply {
            this.profileSeriesId = profileSeriesId
        }

        override fun profileStudyId(profileStudyId: Int?): Builder = apply {
            this.profileStudyId = profileStudyId
        }

        override fun profileChemSampleId(profileChemSampleId: Int?): Builder = apply {
            this.profileChemSampleId = profileChemSampleId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun spid(spid: String?): Builder = apply { this.spid = spid }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun cellType(cellType: String?): Builder = apply { this.cellType = cellType }

        override fun isDisplayed(isDisplayed: Boolean?): Builder = apply {
            this.isDisplayed = isDisplayed
        }

        override fun sigName(sigName: String?): Builder = apply { this.sigName = sigName }

        override fun target(target: String?): Builder = apply { this.target = target }

        override fun hitcall(hitcall: Double?): Builder = apply { this.hitcall = hitcall }

        override fun fitMethod(fitMethod: String?): Builder = apply { this.fitMethod = fitMethod }

        override fun topOverCutoff(topOverCutoff: Double?): Builder = apply {
            this.topOverCutoff = topOverCutoff
        }

        override fun bmd(bmd: Double?): Builder = apply { this.bmd = bmd }

        override fun bmdl(bmdl: Double?): Builder = apply { this.bmdl = bmdl }

        override fun bmdu(bmdu: Double?): Builder = apply { this.bmdu = bmdu }

        override fun bmr(bmr: Double?): Builder = apply { this.bmr = bmr }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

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

        override fun sigDesc(sigDesc: String?): Builder = apply { this.sigDesc = sigDesc }

        override fun sigSource(sigSource: String?): Builder = apply { this.sigSource = sigSource }

        override fun subSource(subSource: String?): Builder = apply { this.subSource = subSource }

        override fun isDirected(isDirected: Boolean?): Builder = apply {
            this.isDirected = isDirected
        }

        override fun isRef(isRef: Boolean?): Builder = apply { this.isRef = isRef }

        override fun pgId(pgId: String?): Builder = apply { this.pgId = pgId }

        override fun blockId(blockId: String?): Builder = apply { this.blockId = blockId }

        override fun isEnvSample(isEnvSample: Boolean?): Builder = apply {
            this.isEnvSample = isEnvSample
        }

        override fun isMixture(isMixture: Boolean?): Builder = apply { this.isMixture = isMixture }

        override fun solvent(solvent: String?): Builder = apply { this.solvent = solvent }

        override fun studyName(studyName: String?): Builder = apply { this.studyName = studyName }

        override fun studyTitle(studyTitle: String?): Builder = apply {
            this.studyTitle = studyTitle
        }

        override fun studySource(studySource: String?): Builder = apply {
            this.studySource = studySource
        }

        override fun isInVitro(isInVitro: Boolean?): Builder = apply { this.isInVitro = isInVitro }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): HttrSignatureDetailResponse =
            HttrSignatureDetailResponse(
                id = checkNotNull(id) { "id is required" },
                httrSignatureId = httrSignatureId,
                profileSeriesId = profileSeriesId,
                profileStudyId = profileStudyId,
                profileChemSampleId = profileChemSampleId,
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                spid = spid,
                species = species,
                cellType = cellType,
                isDisplayed = isDisplayed,
                sigName = sigName,
                target = target,
                hitcall = hitcall,
                fitMethod = fitMethod,
                topOverCutoff = topOverCutoff,
                bmd = bmd,
                bmdl = bmdl,
                bmdu = bmdu,
                bmr = bmr,
                ac50 = ac50,
                seriesName = seriesName,
                profileSeriesName = profileSeriesName,
                trtCond = trtCond,
                expLower = expLower,
                expUpper = expUpper,
                expUnit = expUnit,
                expN = expN,
                expAll = expAll,
                ctrlType = ctrlType,
                sigDesc = sigDesc,
                sigSource = sigSource,
                subSource = subSource,
                isDirected = isDirected,
                isRef = isRef,
                pgId = pgId,
                blockId = blockId,
                isEnvSample = isEnvSample,
                isMixture = isMixture,
                solvent = solvent,
                studyName = studyName,
                studyTitle = studyTitle,
                studySource = studySource,
                isInVitro = isInVitro,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttrSignatureDetailResponse &&
                id == other.id &&
                httrSignatureId == other.httrSignatureId &&
                profileSeriesId == other.profileSeriesId &&
                profileStudyId == other.profileStudyId &&
                profileChemSampleId == other.profileChemSampleId &&
                cichemId == other.cichemId &&
                spid == other.spid &&
                species == other.species &&
                cellType == other.cellType &&
                isDisplayed == other.isDisplayed &&
                sigName == other.sigName &&
                target == other.target &&
                hitcall == other.hitcall &&
                fitMethod == other.fitMethod &&
                topOverCutoff == other.topOverCutoff &&
                bmd == other.bmd &&
                bmdl == other.bmdl &&
                bmdu == other.bmdu &&
                bmr == other.bmr &&
                ac50 == other.ac50 &&
                seriesName == other.seriesName &&
                profileSeriesName == other.profileSeriesName &&
                trtCond == other.trtCond &&
                expLower == other.expLower &&
                expUpper == other.expUpper &&
                expUnit == other.expUnit &&
                expN == other.expN &&
                expAll == other.expAll &&
                ctrlType == other.ctrlType &&
                sigDesc == other.sigDesc &&
                sigSource == other.sigSource &&
                subSource == other.subSource &&
                isDirected == other.isDirected &&
                isRef == other.isRef &&
                pgId == other.pgId &&
                blockId == other.blockId &&
                isEnvSample == other.isEnvSample &&
                isMixture == other.isMixture &&
                solvent == other.solvent &&
                studyName == other.studyName &&
                studyTitle == other.studyTitle &&
                studySource == other.studySource &&
                isInVitro == other.isInVitro &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            httrSignatureId,
            profileSeriesId,
            profileStudyId,
            profileChemSampleId,
            cichemId,
            spid,
            species,
            cellType,
            isDisplayed,
            sigName,
            target,
            hitcall,
            fitMethod,
            topOverCutoff,
            bmd,
            bmdl,
            bmdu,
            bmr,
            ac50,
            seriesName,
            profileSeriesName,
            trtCond,
            expLower,
            expUpper,
            expUnit,
            expN,
            expAll,
            ctrlType,
            sigDesc,
            sigSource,
            subSource,
            isDirected,
            isRef,
            pgId,
            blockId,
            isEnvSample,
            isMixture,
            solvent,
            studyName,
            studyTitle,
            studySource,
            isInVitro,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "HttrSignatureDetailResponse{id=$id, httrSignatureId=$httrSignatureId, profileSeriesId=$profileSeriesId, profileStudyId=$profileStudyId, profileChemSampleId=$profileChemSampleId, cichemId=$cichemId, spid=$spid, species=$species, cellType=$cellType, isDisplayed=$isDisplayed, sigName=$sigName, target=$target, hitcall=$hitcall, fitMethod=$fitMethod, topOverCutoff=$topOverCutoff, bmd=$bmd, bmdl=$bmdl, bmdu=$bmdu, bmr=$bmr, ac50=$ac50, seriesName=$seriesName, profileSeriesName=$profileSeriesName, trtCond=$trtCond, expLower=$expLower, expUpper=$expUpper, expUnit=$expUnit, expN=$expN, expAll=$expAll, ctrlType=$ctrlType, sigDesc=$sigDesc, sigSource=$sigSource, subSource=$subSource, isDirected=$isDirected, isRef=$isRef, pgId=$pgId, blockId=$blockId, isEnvSample=$isEnvSample, isMixture=$isMixture, solvent=$solvent, studyName=$studyName, studyTitle=$studyTitle, studySource=$studySource, isInVitro=$isInVitro, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HttrSignatureDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
