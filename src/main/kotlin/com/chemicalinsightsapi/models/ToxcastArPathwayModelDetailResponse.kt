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
 * Detail projection of ToxCast AR pathway model (all fields including confidence intervals,
 * cytotoxicity, and pseudo AC metrics)
 */
@Serializable(with = ToxcastArPathwayModelDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class ToxcastArPathwayModelDetailResponse
private constructor(
    /** Unique identifier for the model record */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** CIChem chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Type of model used */
    @SerialName("modelType") @get:JvmName("modelType") val modelType: String? = null,
    /** Model name or identifier */
    @SerialName("model") @get:JvmName("model") val model: String? = null,
    /** Biological endpoint measured */
    @SerialName("endpoint") @get:JvmName("endpoint") val endpoint: String? = null,
    /** Mode of agonist activity */
    @SerialName("agonistMode") @get:JvmName("agonistMode") val agonistMode: String? = null,
    /** Area under the curve for agonist activity */
    @SerialName("aucAgonist") @get:JvmName("aucAgonist") val aucAgonist: Double? = null,
    /** Minimum 95% confidence interval for agonist AUC */
    @SerialName("aucAgonistMin95ci")
    @get:JvmName("aucAgonistMin95Ci")
    val aucAgonistMin95Ci: Double? = null,
    /** Maximum 95% confidence interval for agonist AUC */
    @SerialName("aucAgonistMax95ci")
    @get:JvmName("aucAgonistMax95Ci")
    val aucAgonistMax95Ci: Double? = null,
    /** Mode of antagonist activity */
    @SerialName("antagonistMode") @get:JvmName("antagonistMode") val antagonistMode: String? = null,
    /** Area under the curve for antagonist activity */
    @SerialName("aucAntagonist") @get:JvmName("aucAntagonist") val aucAntagonist: Double? = null,
    /** Minimum 95% confidence interval for antagonist AUC */
    @SerialName("aucAntagonistMin95ci")
    @get:JvmName("aucAntagonistMin95Ci")
    val aucAntagonistMin95Ci: Double? = null,
    /** Maximum 95% confidence interval for antagonist AUC */
    @SerialName("aucAntagonistMax95ci")
    @get:JvmName("aucAntagonistMax95Ci")
    val aucAntagonistMax95Ci: Double? = null,
    /** Antagonist confirmation data flag */
    @SerialName("antConfirmationDataFlag")
    @get:JvmName("antConfirmationDataFlag")
    val antConfirmationDataFlag: String? = null,
    /** Confidence score */
    @SerialName("confScore") @get:JvmName("confScore") val confScore: Int? = null,
    /** Digital Object Identifier for reference */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** PubMed ID for reference */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: Int? = null,
    /** Reference name or citation */
    @SerialName("refName") @get:JvmName("refName") val refName: String? = null,
    /** Average Z-score */
    @SerialName("avgZcore") @get:JvmName("avgZcore") val avgZcore: Double? = null,
    /** Median cytotoxicity in micromolar */
    @SerialName("cytotoxMedianUm")
    @get:JvmName("cytotoxMedianUm")
    val cytotoxMedianUm: Double? = null,
    /** Lower bound cytotoxicity in micromolar */
    @SerialName("cytotoxLowerBoundUm")
    @get:JvmName("cytotoxLowerBoundUm")
    val cytotoxLowerBoundUm: Double? = null,
    /** Number of cytotoxicity assays hit */
    @SerialName("cytotoxAssaysHit")
    @get:JvmName("cytotoxAssaysHit")
    val cytotoxAssaysHit: Int? = null,
    /** Median pseudo AC50 value */
    @SerialName("pseudoAc50Median")
    @get:JvmName("pseudoAc50Median")
    val pseudoAc50Median: Double? = null,
    /** Minimum pseudo AC50 value */
    @SerialName("pseudoAc50Min") @get:JvmName("pseudoAc50Min") val pseudoAc50Min: Double? = null,
    /** Median pseudo AC10 value */
    @SerialName("pseudoAc10Median")
    @get:JvmName("pseudoAc10Median")
    val pseudoAc10Median: Double? = null,
    /** Minimum pseudo AC10 value */
    @SerialName("pseudoAc10Min") @get:JvmName("pseudoAc10Min") val pseudoAc10Min: Double? = null,
    /** Median pseudo ACC value */
    @SerialName("pseudoAccMedian")
    @get:JvmName("pseudoAccMedian")
    val pseudoAccMedian: Double? = null,
    /** Minimum pseudo ACC value */
    @SerialName("pseudoAccMin") @get:JvmName("pseudoAccMin") val pseudoAccMin: Double? = null,
    /** Median pseudo ACB value */
    @SerialName("pseudoAcbMedian")
    @get:JvmName("pseudoAcbMedian")
    val pseudoAcbMedian: Double? = null,
    /** Minimum pseudo ACB value */
    @SerialName("pseudoAcbMin") @get:JvmName("pseudoAcbMin") val pseudoAcbMin: Double? = null,
    /** Maximum receptor type */
    @SerialName("maximumReceptor")
    @get:JvmName("maximumReceptor")
    val maximumReceptor: String? = null,
    /** Number of assays tested */
    @SerialName("nAssaysTested") @get:JvmName("nAssaysTested") val nAssaysTested: Int? = null,
    /** Number of assays hit */
    @SerialName("nAssaysHit") @get:JvmName("nAssaysHit") val nAssaysHit: Int? = null,
    /** Number of assays hit with high Z-score */
    @SerialName("nAssaysHitHiZ") @get:JvmName("nAssaysHitHiZ") val nAssaysHitHiZ: Int? = null,
    /** Number of assays hit with low Z-score */
    @SerialName("nAssaysHitLoZ") @get:JvmName("nAssaysHitLoZ") val nAssaysHitLoZ: Int? = null,
    /** Date when data was exported */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Version of the data */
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

        fun cichemId(cichemId: String): FinalStage

        fun modelType(modelType: String?): FinalStage

        fun model(model: String?): FinalStage

        fun endpoint(endpoint: String?): FinalStage

        fun agonistMode(agonistMode: String?): FinalStage

        fun aucAgonist(aucAgonist: Double?): FinalStage

        fun aucAgonistMin95Ci(aucAgonistMin95Ci: Double?): FinalStage

        fun aucAgonistMax95Ci(aucAgonistMax95Ci: Double?): FinalStage

        fun antagonistMode(antagonistMode: String?): FinalStage

        fun aucAntagonist(aucAntagonist: Double?): FinalStage

        fun aucAntagonistMin95Ci(aucAntagonistMin95Ci: Double?): FinalStage

        fun aucAntagonistMax95Ci(aucAntagonistMax95Ci: Double?): FinalStage

        fun antConfirmationDataFlag(antConfirmationDataFlag: String?): FinalStage

        fun confScore(confScore: Int?): FinalStage

        fun doi(doi: String?): FinalStage

        fun pmid(pmid: Int?): FinalStage

        fun refName(refName: String?): FinalStage

        fun avgZcore(avgZcore: Double?): FinalStage

        fun cytotoxMedianUm(cytotoxMedianUm: Double?): FinalStage

        fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): FinalStage

        fun cytotoxAssaysHit(cytotoxAssaysHit: Int?): FinalStage

        fun pseudoAc50Median(pseudoAc50Median: Double?): FinalStage

        fun pseudoAc50Min(pseudoAc50Min: Double?): FinalStage

        fun pseudoAc10Median(pseudoAc10Median: Double?): FinalStage

        fun pseudoAc10Min(pseudoAc10Min: Double?): FinalStage

        fun pseudoAccMedian(pseudoAccMedian: Double?): FinalStage

        fun pseudoAccMin(pseudoAccMin: Double?): FinalStage

        fun pseudoAcbMedian(pseudoAcbMedian: Double?): FinalStage

        fun pseudoAcbMin(pseudoAcbMin: Double?): FinalStage

        fun maximumReceptor(maximumReceptor: String?): FinalStage

        fun nAssaysTested(nAssaysTested: Int?): FinalStage

        fun nAssaysHit(nAssaysHit: Int?): FinalStage

        fun nAssaysHitHiZ(nAssaysHitHiZ: Int?): FinalStage

        fun nAssaysHitLoZ(nAssaysHitLoZ: Int?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ToxcastArPathwayModelDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var modelType: String? = null
        private var model: String? = null
        private var endpoint: String? = null
        private var agonistMode: String? = null
        private var aucAgonist: Double? = null
        private var aucAgonistMin95Ci: Double? = null
        private var aucAgonistMax95Ci: Double? = null
        private var antagonistMode: String? = null
        private var aucAntagonist: Double? = null
        private var aucAntagonistMin95Ci: Double? = null
        private var aucAntagonistMax95Ci: Double? = null
        private var antConfirmationDataFlag: String? = null
        private var confScore: Int? = null
        private var doi: String? = null
        private var pmid: Int? = null
        private var refName: String? = null
        private var avgZcore: Double? = null
        private var cytotoxMedianUm: Double? = null
        private var cytotoxLowerBoundUm: Double? = null
        private var cytotoxAssaysHit: Int? = null
        private var pseudoAc50Median: Double? = null
        private var pseudoAc50Min: Double? = null
        private var pseudoAc10Median: Double? = null
        private var pseudoAc10Min: Double? = null
        private var pseudoAccMedian: Double? = null
        private var pseudoAccMin: Double? = null
        private var pseudoAcbMedian: Double? = null
        private var pseudoAcbMin: Double? = null
        private var maximumReceptor: String? = null
        private var nAssaysTested: Int? = null
        private var nAssaysHit: Int? = null
        private var nAssaysHitHiZ: Int? = null
        private var nAssaysHitLoZ: Int? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ToxcastArPathwayModelDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            modelType = from.modelType
            model = from.model
            endpoint = from.endpoint
            agonistMode = from.agonistMode
            aucAgonist = from.aucAgonist
            aucAgonistMin95Ci = from.aucAgonistMin95Ci
            aucAgonistMax95Ci = from.aucAgonistMax95Ci
            antagonistMode = from.antagonistMode
            aucAntagonist = from.aucAntagonist
            aucAntagonistMin95Ci = from.aucAntagonistMin95Ci
            aucAntagonistMax95Ci = from.aucAntagonistMax95Ci
            antConfirmationDataFlag = from.antConfirmationDataFlag
            confScore = from.confScore
            doi = from.doi
            pmid = from.pmid
            refName = from.refName
            avgZcore = from.avgZcore
            cytotoxMedianUm = from.cytotoxMedianUm
            cytotoxLowerBoundUm = from.cytotoxLowerBoundUm
            cytotoxAssaysHit = from.cytotoxAssaysHit
            pseudoAc50Median = from.pseudoAc50Median
            pseudoAc50Min = from.pseudoAc50Min
            pseudoAc10Median = from.pseudoAc10Median
            pseudoAc10Min = from.pseudoAc10Min
            pseudoAccMedian = from.pseudoAccMedian
            pseudoAccMin = from.pseudoAccMin
            pseudoAcbMedian = from.pseudoAcbMedian
            pseudoAcbMin = from.pseudoAcbMin
            maximumReceptor = from.maximumReceptor
            nAssaysTested = from.nAssaysTested
            nAssaysHit = from.nAssaysHit
            nAssaysHitHiZ = from.nAssaysHitHiZ
            nAssaysHitLoZ = from.nAssaysHitLoZ
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun modelType(modelType: String?): Builder = apply { this.modelType = modelType }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun endpoint(endpoint: String?): Builder = apply { this.endpoint = endpoint }

        override fun agonistMode(agonistMode: String?): Builder = apply {
            this.agonistMode = agonistMode
        }

        override fun aucAgonist(aucAgonist: Double?): Builder = apply {
            this.aucAgonist = aucAgonist
        }

        override fun aucAgonistMin95Ci(aucAgonistMin95Ci: Double?): Builder = apply {
            this.aucAgonistMin95Ci = aucAgonistMin95Ci
        }

        override fun aucAgonistMax95Ci(aucAgonistMax95Ci: Double?): Builder = apply {
            this.aucAgonistMax95Ci = aucAgonistMax95Ci
        }

        override fun antagonistMode(antagonistMode: String?): Builder = apply {
            this.antagonistMode = antagonistMode
        }

        override fun aucAntagonist(aucAntagonist: Double?): Builder = apply {
            this.aucAntagonist = aucAntagonist
        }

        override fun aucAntagonistMin95Ci(aucAntagonistMin95Ci: Double?): Builder = apply {
            this.aucAntagonistMin95Ci = aucAntagonistMin95Ci
        }

        override fun aucAntagonistMax95Ci(aucAntagonistMax95Ci: Double?): Builder = apply {
            this.aucAntagonistMax95Ci = aucAntagonistMax95Ci
        }

        override fun antConfirmationDataFlag(antConfirmationDataFlag: String?): Builder = apply {
            this.antConfirmationDataFlag = antConfirmationDataFlag
        }

        override fun confScore(confScore: Int?): Builder = apply { this.confScore = confScore }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun pmid(pmid: Int?): Builder = apply { this.pmid = pmid }

        override fun refName(refName: String?): Builder = apply { this.refName = refName }

        override fun avgZcore(avgZcore: Double?): Builder = apply { this.avgZcore = avgZcore }

        override fun cytotoxMedianUm(cytotoxMedianUm: Double?): Builder = apply {
            this.cytotoxMedianUm = cytotoxMedianUm
        }

        override fun cytotoxLowerBoundUm(cytotoxLowerBoundUm: Double?): Builder = apply {
            this.cytotoxLowerBoundUm = cytotoxLowerBoundUm
        }

        override fun cytotoxAssaysHit(cytotoxAssaysHit: Int?): Builder = apply {
            this.cytotoxAssaysHit = cytotoxAssaysHit
        }

        override fun pseudoAc50Median(pseudoAc50Median: Double?): Builder = apply {
            this.pseudoAc50Median = pseudoAc50Median
        }

        override fun pseudoAc50Min(pseudoAc50Min: Double?): Builder = apply {
            this.pseudoAc50Min = pseudoAc50Min
        }

        override fun pseudoAc10Median(pseudoAc10Median: Double?): Builder = apply {
            this.pseudoAc10Median = pseudoAc10Median
        }

        override fun pseudoAc10Min(pseudoAc10Min: Double?): Builder = apply {
            this.pseudoAc10Min = pseudoAc10Min
        }

        override fun pseudoAccMedian(pseudoAccMedian: Double?): Builder = apply {
            this.pseudoAccMedian = pseudoAccMedian
        }

        override fun pseudoAccMin(pseudoAccMin: Double?): Builder = apply {
            this.pseudoAccMin = pseudoAccMin
        }

        override fun pseudoAcbMedian(pseudoAcbMedian: Double?): Builder = apply {
            this.pseudoAcbMedian = pseudoAcbMedian
        }

        override fun pseudoAcbMin(pseudoAcbMin: Double?): Builder = apply {
            this.pseudoAcbMin = pseudoAcbMin
        }

        override fun maximumReceptor(maximumReceptor: String?): Builder = apply {
            this.maximumReceptor = maximumReceptor
        }

        override fun nAssaysTested(nAssaysTested: Int?): Builder = apply {
            this.nAssaysTested = nAssaysTested
        }

        override fun nAssaysHit(nAssaysHit: Int?): Builder = apply { this.nAssaysHit = nAssaysHit }

        override fun nAssaysHitHiZ(nAssaysHitHiZ: Int?): Builder = apply {
            this.nAssaysHitHiZ = nAssaysHitHiZ
        }

        override fun nAssaysHitLoZ(nAssaysHitLoZ: Int?): Builder = apply {
            this.nAssaysHitLoZ = nAssaysHitLoZ
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ToxcastArPathwayModelDetailResponse =
            ToxcastArPathwayModelDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                modelType = modelType,
                model = model,
                endpoint = endpoint,
                agonistMode = agonistMode,
                aucAgonist = aucAgonist,
                aucAgonistMin95Ci = aucAgonistMin95Ci,
                aucAgonistMax95Ci = aucAgonistMax95Ci,
                antagonistMode = antagonistMode,
                aucAntagonist = aucAntagonist,
                aucAntagonistMin95Ci = aucAntagonistMin95Ci,
                aucAntagonistMax95Ci = aucAntagonistMax95Ci,
                antConfirmationDataFlag = antConfirmationDataFlag,
                confScore = confScore,
                doi = doi,
                pmid = pmid,
                refName = refName,
                avgZcore = avgZcore,
                cytotoxMedianUm = cytotoxMedianUm,
                cytotoxLowerBoundUm = cytotoxLowerBoundUm,
                cytotoxAssaysHit = cytotoxAssaysHit,
                pseudoAc50Median = pseudoAc50Median,
                pseudoAc50Min = pseudoAc50Min,
                pseudoAc10Median = pseudoAc10Median,
                pseudoAc10Min = pseudoAc10Min,
                pseudoAccMedian = pseudoAccMedian,
                pseudoAccMin = pseudoAccMin,
                pseudoAcbMedian = pseudoAcbMedian,
                pseudoAcbMin = pseudoAcbMin,
                maximumReceptor = maximumReceptor,
                nAssaysTested = nAssaysTested,
                nAssaysHit = nAssaysHit,
                nAssaysHitHiZ = nAssaysHitHiZ,
                nAssaysHitLoZ = nAssaysHitLoZ,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ToxcastArPathwayModelDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                modelType == other.modelType &&
                model == other.model &&
                endpoint == other.endpoint &&
                agonistMode == other.agonistMode &&
                aucAgonist == other.aucAgonist &&
                aucAgonistMin95Ci == other.aucAgonistMin95Ci &&
                aucAgonistMax95Ci == other.aucAgonistMax95Ci &&
                antagonistMode == other.antagonistMode &&
                aucAntagonist == other.aucAntagonist &&
                aucAntagonistMin95Ci == other.aucAntagonistMin95Ci &&
                aucAntagonistMax95Ci == other.aucAntagonistMax95Ci &&
                antConfirmationDataFlag == other.antConfirmationDataFlag &&
                confScore == other.confScore &&
                doi == other.doi &&
                pmid == other.pmid &&
                refName == other.refName &&
                avgZcore == other.avgZcore &&
                cytotoxMedianUm == other.cytotoxMedianUm &&
                cytotoxLowerBoundUm == other.cytotoxLowerBoundUm &&
                cytotoxAssaysHit == other.cytotoxAssaysHit &&
                pseudoAc50Median == other.pseudoAc50Median &&
                pseudoAc50Min == other.pseudoAc50Min &&
                pseudoAc10Median == other.pseudoAc10Median &&
                pseudoAc10Min == other.pseudoAc10Min &&
                pseudoAccMedian == other.pseudoAccMedian &&
                pseudoAccMin == other.pseudoAccMin &&
                pseudoAcbMedian == other.pseudoAcbMedian &&
                pseudoAcbMin == other.pseudoAcbMin &&
                maximumReceptor == other.maximumReceptor &&
                nAssaysTested == other.nAssaysTested &&
                nAssaysHit == other.nAssaysHit &&
                nAssaysHitHiZ == other.nAssaysHitHiZ &&
                nAssaysHitLoZ == other.nAssaysHitLoZ &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            modelType,
            model,
            endpoint,
            agonistMode,
            aucAgonist,
            aucAgonistMin95Ci,
            aucAgonistMax95Ci,
            antagonistMode,
            aucAntagonist,
            aucAntagonistMin95Ci,
            aucAntagonistMax95Ci,
            antConfirmationDataFlag,
            confScore,
            doi,
            pmid,
            refName,
            avgZcore,
            cytotoxMedianUm,
            cytotoxLowerBoundUm,
            cytotoxAssaysHit,
            pseudoAc50Median,
            pseudoAc50Min,
            pseudoAc10Median,
            pseudoAc10Min,
            pseudoAccMedian,
            pseudoAccMin,
            pseudoAcbMedian,
            pseudoAcbMin,
            maximumReceptor,
            nAssaysTested,
            nAssaysHit,
            nAssaysHitHiZ,
            nAssaysHitLoZ,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ToxcastArPathwayModelDetailResponse{id=$id, cichemId=$cichemId, modelType=$modelType, model=$model, endpoint=$endpoint, agonistMode=$agonistMode, aucAgonist=$aucAgonist, aucAgonistMin95Ci=$aucAgonistMin95Ci, aucAgonistMax95Ci=$aucAgonistMax95Ci, antagonistMode=$antagonistMode, aucAntagonist=$aucAntagonist, aucAntagonistMin95Ci=$aucAntagonistMin95Ci, aucAntagonistMax95Ci=$aucAntagonistMax95Ci, antConfirmationDataFlag=$antConfirmationDataFlag, confScore=$confScore, doi=$doi, pmid=$pmid, refName=$refName, avgZcore=$avgZcore, cytotoxMedianUm=$cytotoxMedianUm, cytotoxLowerBoundUm=$cytotoxLowerBoundUm, cytotoxAssaysHit=$cytotoxAssaysHit, pseudoAc50Median=$pseudoAc50Median, pseudoAc50Min=$pseudoAc50Min, pseudoAc10Median=$pseudoAc10Median, pseudoAc10Min=$pseudoAc10Min, pseudoAccMedian=$pseudoAccMedian, pseudoAccMin=$pseudoAccMin, pseudoAcbMedian=$pseudoAcbMedian, pseudoAcbMin=$pseudoAcbMin, maximumReceptor=$maximumReceptor, nAssaysTested=$nAssaysTested, nAssaysHit=$nAssaysHit, nAssaysHitHiZ=$nAssaysHitHiZ, nAssaysHitLoZ=$nAssaysHitLoZ, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ToxcastArPathwayModelDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
