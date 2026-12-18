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
 * Compact potency-details navigator view of mv_bioactivity for a single CIChem: curve-fit potency,
 * cytotoxicity, and assay annotation columns.
 */
@Serializable(with = BioactivityNavigatorPotencyDetailsResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivityNavigatorPotencyDetailsResponse
private constructor(
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** invitrodb assay endpoint id (aeid) */
    @SerialName("aeid") @get:JvmName("aeid") val aeid: Long? = null,
    /** Name of the assay component endpoint (aeid) */
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    /** Assay collections (lists) containing this endpoint (semicolon list) */
    @SerialName("assayListNames") @get:JvmName("assayListNames") val assayListNames: String? = null,
    /** invitrodb level-4 series id (m4id) for the multi-conc concentration-response series */
    @SerialName("m4id") @get:JvmName("m4Id") val m4Id: Long? = null,
    /** Continuous hitcall (0-1 probability the mc series is active) from tcpl mc5 */
    @SerialName("hitc") @get:JvmName("hitc") val hitc: Double? = null,
    /** Efficacy cutoff in response units used to call activity (mc) */
    @SerialName("coff") @get:JvmName("coff") val coff: Double? = null,
    /** Maximum median response observed across tested concentrations (mc) */
    @SerialName("maxMed") @get:JvmName("maxMed") val maxMed: Double? = null,
    /** Efficacy scaled to cutoff, abs(max_med/coff) when active (dimensionless) */
    @SerialName("scaledTop") @get:JvmName("scaledTop") val scaledTop: Double? = null,
    /** Half-maximal activity concentration, AC50 (uM) */
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
    /** Activity concentration at cutoff, ACC: where the curve crosses the cutoff (uM) */
    @SerialName("acc") @get:JvmName("acc") val acc: Double? = null,
    /** Benchmark dose concentration producing the benchmark response BMR (uM) */
    @SerialName("bmd") @get:JvmName("bmd") val bmd: Double? = null,
    /** Benchmark response level used to derive the BMD (response units) */
    @SerialName("bmr") @get:JvmName("bmr") val bmr: Double? = null,
    /** invitrodb single-conc level-2 (hitcall) series id (s2id) */
    @SerialName("s2id") @get:JvmName("s2Id") val s2Id: Long? = null,
    /** Single-conc hitcall (active/inactive) for the sc representative point */
    @SerialName("hitcSc") @get:JvmName("hitcSc") val hitcSc: Double? = null,
    /** Single-conc efficacy cutoff in response units */
    @SerialName("coffSc") @get:JvmName("coffSc") val coffSc: Double? = null,
    /** Maximum median response in the single-conc data */
    @SerialName("maxMedSc") @get:JvmName("maxMedSc") val maxMedSc: Double? = null,
    /** Single-conc test concentration for the sc representative point (uM) */
    @SerialName("concSc") @get:JvmName("concSc") val concSc: Double? = null,
    /** invitrodb mc6 flag method ids raised on the fit (comma-separated list) */
    @SerialName("flag") @get:JvmName("flag") val flag: String? = null,
    /** Count of mc6 fit flags raised for the mc series */
    @SerialName("nflg") @get:JvmName("nflg") val nflg: Long? = null,
    /** tcpl fit category code describing the curve-fit outcome and shape */
    @SerialName("fitc") @get:JvmName("fitc") val fitc: Int? = null,
    /** True when this row is the representative mc sample for the aeid/substance */
    @SerialName("representativeSample")
    @get:JvmName("representativeSample")
    val representativeSample: Boolean? = null,
    /** High-confidence active: hitc>=0.9 and few mc6 flags (nflg<4 or null) and fitc<>36 */
    @SerialName("highConfActive")
    @get:JvmName("highConfActive")
    val highConfActive: Boolean? = null,
    /** Cytotoxicity burst median concentration (uM) */
    @SerialName("cytotoxMedianUm")
    @get:JvmName("cytotoxMedianUm")
    val cytotoxMedianUm: Double? = null,
    /** Lower bound of the cytotoxicity burst concentration (uM) */
    @SerialName("cytotoxLowerBoundUm")
    @get:JvmName("cytotoxLowerBoundUm")
    val cytotoxLowerBoundUm: Double? = null,
    /** Source organism of the assay biological system */
    @SerialName("organism") @get:JvmName("organism") val organism: String? = null,
    /** Tissue of origin for the assay system */
    @SerialName("tissue") @get:JvmName("tissue") val tissue: String? = null,
    /** Cell format of the assay (e.g. cell line, primary cells, cell-free) */
    @SerialName("cellFormat") @get:JvmName("cellFormat") val cellFormat: String? = null,
    /** Short name of the cell line or cell type used */
    @SerialName("cellShortName") @get:JvmName("cellShortName") val cellShortName: String? = null,
    /** Intended target family of the assay (e.g. nuclear receptor) */
    @SerialName("intendedTargetFamily")
    @get:JvmName("intendedTargetFamily")
    val intendedTargetFamily: String? = null,
    /** Official gene symbols for the assay targets (semicolon list) */
    @SerialName("officialSymbolCollapsed")
    @get:JvmName("officialSymbolCollapsed")
    val officialSymbolCollapsed: String? = null,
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

        fun aeid(aeid: Long?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun assayListNames(assayListNames: String?): FinalStage

        fun m4Id(m4Id: Long?): FinalStage

        fun hitc(hitc: Double?): FinalStage

        fun coff(coff: Double?): FinalStage

        fun maxMed(maxMed: Double?): FinalStage

        fun scaledTop(scaledTop: Double?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun acc(acc: Double?): FinalStage

        fun bmd(bmd: Double?): FinalStage

        fun bmr(bmr: Double?): FinalStage

        fun s2Id(s2Id: Long?): FinalStage

        fun hitcSc(hitcSc: Double?): FinalStage

        fun coffSc(coffSc: Double?): FinalStage

        fun maxMedSc(maxMedSc: Double?): FinalStage

        fun concSc(concSc: Double?): FinalStage

        fun flag(flag: String?): FinalStage

        fun nflg(nflg: Long?): FinalStage

        fun fitc(fitc: Int?): FinalStage

        fun representativeSample(representativeSample: Boolean?): FinalStage

        fun highConfActive(highConfActive: Boolean?): FinalStage

        fun cytotoxMedianUm(cytotoxMedianUm: Double?): FinalStage

        fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): FinalStage

        fun organism(organism: String?): FinalStage

        fun tissue(tissue: String?): FinalStage

        fun cellFormat(cellFormat: String?): FinalStage

        fun cellShortName(cellShortName: String?): FinalStage

        fun intendedTargetFamily(intendedTargetFamily: String?): FinalStage

        fun officialSymbolCollapsed(officialSymbolCollapsed: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivityNavigatorPotencyDetailsResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var aeid: Long? = null
        private var assayComponentEndpointName: String? = null
        private var assayListNames: String? = null
        private var m4Id: Long? = null
        private var hitc: Double? = null
        private var coff: Double? = null
        private var maxMed: Double? = null
        private var scaledTop: Double? = null
        private var ac50: Double? = null
        private var acc: Double? = null
        private var bmd: Double? = null
        private var bmr: Double? = null
        private var s2Id: Long? = null
        private var hitcSc: Double? = null
        private var coffSc: Double? = null
        private var maxMedSc: Double? = null
        private var concSc: Double? = null
        private var flag: String? = null
        private var nflg: Long? = null
        private var fitc: Int? = null
        private var representativeSample: Boolean? = null
        private var highConfActive: Boolean? = null
        private var cytotoxMedianUm: Double? = null
        private var cytotoxLowerBoundUm: Double? = null
        private var organism: String? = null
        private var tissue: String? = null
        private var cellFormat: String? = null
        private var cellShortName: String? = null
        private var intendedTargetFamily: String? = null
        private var officialSymbolCollapsed: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivityNavigatorPotencyDetailsResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            aeid = from.aeid
            assayComponentEndpointName = from.assayComponentEndpointName
            assayListNames = from.assayListNames
            m4Id = from.m4Id
            hitc = from.hitc
            coff = from.coff
            maxMed = from.maxMed
            scaledTop = from.scaledTop
            ac50 = from.ac50
            acc = from.acc
            bmd = from.bmd
            bmr = from.bmr
            s2Id = from.s2Id
            hitcSc = from.hitcSc
            coffSc = from.coffSc
            maxMedSc = from.maxMedSc
            concSc = from.concSc
            flag = from.flag
            nflg = from.nflg
            fitc = from.fitc
            representativeSample = from.representativeSample
            highConfActive = from.highConfActive
            cytotoxMedianUm = from.cytotoxMedianUm
            cytotoxLowerBoundUm = from.cytotoxLowerBoundUm
            organism = from.organism
            tissue = from.tissue
            cellFormat = from.cellFormat
            cellShortName = from.cellShortName
            intendedTargetFamily = from.intendedTargetFamily
            officialSymbolCollapsed = from.officialSymbolCollapsed
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun aeid(aeid: Long?): Builder = apply { this.aeid = aeid }

        override fun assayComponentEndpointName(assayComponentEndpointName: String?): Builder =
            apply {
                this.assayComponentEndpointName = assayComponentEndpointName
            }

        override fun assayListNames(assayListNames: String?): Builder = apply {
            this.assayListNames = assayListNames
        }

        override fun m4Id(m4Id: Long?): Builder = apply { this.m4Id = m4Id }

        override fun hitc(hitc: Double?): Builder = apply { this.hitc = hitc }

        override fun coff(coff: Double?): Builder = apply { this.coff = coff }

        override fun maxMed(maxMed: Double?): Builder = apply { this.maxMed = maxMed }

        override fun scaledTop(scaledTop: Double?): Builder = apply { this.scaledTop = scaledTop }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

        override fun acc(acc: Double?): Builder = apply { this.acc = acc }

        override fun bmd(bmd: Double?): Builder = apply { this.bmd = bmd }

        override fun bmr(bmr: Double?): Builder = apply { this.bmr = bmr }

        override fun s2Id(s2Id: Long?): Builder = apply { this.s2Id = s2Id }

        override fun hitcSc(hitcSc: Double?): Builder = apply { this.hitcSc = hitcSc }

        override fun coffSc(coffSc: Double?): Builder = apply { this.coffSc = coffSc }

        override fun maxMedSc(maxMedSc: Double?): Builder = apply { this.maxMedSc = maxMedSc }

        override fun concSc(concSc: Double?): Builder = apply { this.concSc = concSc }

        override fun flag(flag: String?): Builder = apply { this.flag = flag }

        override fun nflg(nflg: Long?): Builder = apply { this.nflg = nflg }

        override fun fitc(fitc: Int?): Builder = apply { this.fitc = fitc }

        override fun representativeSample(representativeSample: Boolean?): Builder = apply {
            this.representativeSample = representativeSample
        }

        override fun highConfActive(highConfActive: Boolean?): Builder = apply {
            this.highConfActive = highConfActive
        }

        override fun cytotoxMedianUm(cytotoxMedianUm: Double?): Builder = apply {
            this.cytotoxMedianUm = cytotoxMedianUm
        }

        override fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): Builder = apply {
            this.cytotoxLowerBoundUm = cytotoxLowerBoundUm
        }

        override fun organism(organism: String?): Builder = apply { this.organism = organism }

        override fun tissue(tissue: String?): Builder = apply { this.tissue = tissue }

        override fun cellFormat(cellFormat: String?): Builder = apply {
            this.cellFormat = cellFormat
        }

        override fun cellShortName(cellShortName: String?): Builder = apply {
            this.cellShortName = cellShortName
        }

        override fun intendedTargetFamily(intendedTargetFamily: String?): Builder = apply {
            this.intendedTargetFamily = intendedTargetFamily
        }

        override fun officialSymbolCollapsed(officialSymbolCollapsed: String?): Builder = apply {
            this.officialSymbolCollapsed = officialSymbolCollapsed
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivityNavigatorPotencyDetailsResponse =
            BioactivityNavigatorPotencyDetailsResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                aeid = aeid,
                assayComponentEndpointName = assayComponentEndpointName,
                assayListNames = assayListNames,
                m4Id = m4Id,
                hitc = hitc,
                coff = coff,
                maxMed = maxMed,
                scaledTop = scaledTop,
                ac50 = ac50,
                acc = acc,
                bmd = bmd,
                bmr = bmr,
                s2Id = s2Id,
                hitcSc = hitcSc,
                coffSc = coffSc,
                maxMedSc = maxMedSc,
                concSc = concSc,
                flag = flag,
                nflg = nflg,
                fitc = fitc,
                representativeSample = representativeSample,
                highConfActive = highConfActive,
                cytotoxMedianUm = cytotoxMedianUm,
                cytotoxLowerBoundUm = cytotoxLowerBoundUm,
                organism = organism,
                tissue = tissue,
                cellFormat = cellFormat,
                cellShortName = cellShortName,
                intendedTargetFamily = intendedTargetFamily,
                officialSymbolCollapsed = officialSymbolCollapsed,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivityNavigatorPotencyDetailsResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                aeid == other.aeid &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                assayListNames == other.assayListNames &&
                m4Id == other.m4Id &&
                hitc == other.hitc &&
                coff == other.coff &&
                maxMed == other.maxMed &&
                scaledTop == other.scaledTop &&
                ac50 == other.ac50 &&
                acc == other.acc &&
                bmd == other.bmd &&
                bmr == other.bmr &&
                s2Id == other.s2Id &&
                hitcSc == other.hitcSc &&
                coffSc == other.coffSc &&
                maxMedSc == other.maxMedSc &&
                concSc == other.concSc &&
                flag == other.flag &&
                nflg == other.nflg &&
                fitc == other.fitc &&
                representativeSample == other.representativeSample &&
                highConfActive == other.highConfActive &&
                cytotoxMedianUm == other.cytotoxMedianUm &&
                cytotoxLowerBoundUm == other.cytotoxLowerBoundUm &&
                organism == other.organism &&
                tissue == other.tissue &&
                cellFormat == other.cellFormat &&
                cellShortName == other.cellShortName &&
                intendedTargetFamily == other.intendedTargetFamily &&
                officialSymbolCollapsed == other.officialSymbolCollapsed &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            dsstoxSubstanceId,
            aeid,
            assayComponentEndpointName,
            assayListNames,
            m4Id,
            hitc,
            coff,
            maxMed,
            scaledTop,
            ac50,
            acc,
            bmd,
            bmr,
            s2Id,
            hitcSc,
            coffSc,
            maxMedSc,
            concSc,
            flag,
            nflg,
            fitc,
            representativeSample,
            highConfActive,
            cytotoxMedianUm,
            cytotoxLowerBoundUm,
            organism,
            tissue,
            cellFormat,
            cellShortName,
            intendedTargetFamily,
            officialSymbolCollapsed,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivityNavigatorPotencyDetailsResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, aeid=$aeid, assayComponentEndpointName=$assayComponentEndpointName, assayListNames=$assayListNames, m4Id=$m4Id, hitc=$hitc, coff=$coff, maxMed=$maxMed, scaledTop=$scaledTop, ac50=$ac50, acc=$acc, bmd=$bmd, bmr=$bmr, s2Id=$s2Id, hitcSc=$hitcSc, coffSc=$coffSc, maxMedSc=$maxMedSc, concSc=$concSc, flag=$flag, nflg=$nflg, fitc=$fitc, representativeSample=$representativeSample, highConfActive=$highConfActive, cytotoxMedianUm=$cytotoxMedianUm, cytotoxLowerBoundUm=$cytotoxLowerBoundUm, organism=$organism, tissue=$tissue, cellFormat=$cellFormat, cellShortName=$cellShortName, intendedTargetFamily=$intendedTargetFamily, officialSymbolCollapsed=$officialSymbolCollapsed, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivityNavigatorPotencyDetailsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
