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

/** Per-substance x assay-list combined mc + sc summary (full outer join). */
@Serializable(with = BioactivitySummaryAssayListResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryAssayListResponse
private constructor(
    /** Surrogate bigint row key for this materialized view (ROW_NUMBER) */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** invitrodb assay list (collection) id */
    @SerialName("assayListId") @get:JvmName("assayListId") val assayListId: Int? = null,
    /** Assay collection (list) name */
    @SerialName("assayListName") @get:JvmName("assayListName") val assayListName: String? = null,
    /** Count of mc endpoints active for the chemical (in the collection) */
    @SerialName("nAssayEndpointsActive")
    @get:JvmName("nAssayEndpointsActive")
    val nAssayEndpointsActive: Long? = null,
    /** Count of mc endpoints tested for the chemical (in the collection) */
    @SerialName("nAssayEndpointsTested")
    @get:JvmName("nAssayEndpointsTested")
    val nAssayEndpointsTested: Long? = null,
    /** Number of assay endpoints defined in the collection */
    @SerialName("nAssayEndpointsInList")
    @get:JvmName("nAssayEndpointsInList")
    val nAssayEndpointsInList: Long? = null,
    /** Percent of tested mc endpoints active: active/tested x 100 */
    @SerialName("pctAssayEndpointsActive")
    @get:JvmName("pctAssayEndpointsActive")
    val pctAssayEndpointsActive: Double? = null,
    /** Percent of collection endpoints screened (mc): tested/in_list x 100 */
    @SerialName("pctScreened") @get:JvmName("pctScreened") val pctScreened: Double? = null,
    /** Minimum AC50 among active mc endpoints (uM) */
    @SerialName("minAc50Active") @get:JvmName("minAc50Active") val minAc50Active: Double? = null,
    /** Maximum AC50 among active mc endpoints (uM) */
    @SerialName("maxAc50Active") @get:JvmName("maxAc50Active") val maxAc50Active: Double? = null,
    /** AC50 range as text min - max at 2 significant figures (uM) */
    @SerialName("rangeAc50") @get:JvmName("rangeAc50") val rangeAc50: String? = null,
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
    /** Percent of collection endpoints screened (sc): tested/in_list x 100 */
    @SerialName("pctScreenedSc") @get:JvmName("pctScreenedSc") val pctScreenedSc: Double? = null,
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

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun assayListId(assayListId: Int?): FinalStage

        fun assayListName(assayListName: String?): FinalStage

        fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): FinalStage

        fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): FinalStage

        fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): FinalStage

        fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): FinalStage

        fun pctScreened(pctScreened: Double?): FinalStage

        fun minAc50Active(minAc50Active: Double?): FinalStage

        fun maxAc50Active(maxAc50Active: Double?): FinalStage

        fun rangeAc50(rangeAc50: String?): FinalStage

        fun medianAc50(medianAc50: Double?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun pctScreenedSc(pctScreenedSc: Double?): FinalStage

        fun representativeQuality(representativeQuality: String?): FinalStage

        fun t0(t0: String?): FinalStage

        fun t4(t4: String?): FinalStage

        fun stabilityOverTime(stabilityOverTime: String?): FinalStage

        fun annotation(annotation: String?): FinalStage

        fun flags(flags: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivitySummaryAssayListResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayListId: Int? = null
        private var assayListName: String? = null
        private var nAssayEndpointsActive: Long? = null
        private var nAssayEndpointsTested: Long? = null
        private var nAssayEndpointsInList: Long? = null
        private var pctAssayEndpointsActive: Double? = null
        private var pctScreened: Double? = null
        private var minAc50Active: Double? = null
        private var maxAc50Active: Double? = null
        private var rangeAc50: String? = null
        private var medianAc50: Double? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var pctScreenedSc: Double? = null
        private var representativeQuality: String? = null
        private var t0: String? = null
        private var t4: String? = null
        private var stabilityOverTime: String? = null
        private var annotation: String? = null
        private var flags: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryAssayListResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayListId = from.assayListId
            assayListName = from.assayListName
            nAssayEndpointsActive = from.nAssayEndpointsActive
            nAssayEndpointsTested = from.nAssayEndpointsTested
            nAssayEndpointsInList = from.nAssayEndpointsInList
            pctAssayEndpointsActive = from.pctAssayEndpointsActive
            pctScreened = from.pctScreened
            minAc50Active = from.minAc50Active
            maxAc50Active = from.maxAc50Active
            rangeAc50 = from.rangeAc50
            medianAc50 = from.medianAc50
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            pctScreenedSc = from.pctScreenedSc
            representativeQuality = from.representativeQuality
            t0 = from.t0
            t4 = from.t4
            stabilityOverTime = from.stabilityOverTime
            annotation = from.annotation
            flags = from.flags
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun assayListId(assayListId: Int?): Builder = apply {
            this.assayListId = assayListId
        }

        override fun assayListName(assayListName: String?): Builder = apply {
            this.assayListName = assayListName
        }

        override fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): Builder = apply {
            this.nAssayEndpointsActive = nAssayEndpointsActive
        }

        override fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): Builder = apply {
            this.nAssayEndpointsTested = nAssayEndpointsTested
        }

        override fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): Builder = apply {
            this.nAssayEndpointsInList = nAssayEndpointsInList
        }

        override fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): Builder = apply {
            this.pctAssayEndpointsActive = pctAssayEndpointsActive
        }

        override fun pctScreened(pctScreened: Double?): Builder = apply {
            this.pctScreened = pctScreened
        }

        override fun minAc50Active(minAc50Active: Double?): Builder = apply {
            this.minAc50Active = minAc50Active
        }

        override fun maxAc50Active(maxAc50Active: Double?): Builder = apply {
            this.maxAc50Active = maxAc50Active
        }

        override fun rangeAc50(rangeAc50: String?): Builder = apply { this.rangeAc50 = rangeAc50 }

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

        override fun pctScreenedSc(pctScreenedSc: Double?): Builder = apply {
            this.pctScreenedSc = pctScreenedSc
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

        override fun build(): BioactivitySummaryAssayListResponse =
            BioactivitySummaryAssayListResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayListId = assayListId,
                assayListName = assayListName,
                nAssayEndpointsActive = nAssayEndpointsActive,
                nAssayEndpointsTested = nAssayEndpointsTested,
                nAssayEndpointsInList = nAssayEndpointsInList,
                pctAssayEndpointsActive = pctAssayEndpointsActive,
                pctScreened = pctScreened,
                minAc50Active = minAc50Active,
                maxAc50Active = maxAc50Active,
                rangeAc50 = rangeAc50,
                medianAc50 = medianAc50,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                pctScreenedSc = pctScreenedSc,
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
            (other is BioactivitySummaryAssayListResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayListId == other.assayListId &&
                assayListName == other.assayListName &&
                nAssayEndpointsActive == other.nAssayEndpointsActive &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                nAssayEndpointsInList == other.nAssayEndpointsInList &&
                pctAssayEndpointsActive == other.pctAssayEndpointsActive &&
                pctScreened == other.pctScreened &&
                minAc50Active == other.minAc50Active &&
                maxAc50Active == other.maxAc50Active &&
                rangeAc50 == other.rangeAc50 &&
                medianAc50 == other.medianAc50 &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                pctScreenedSc == other.pctScreenedSc &&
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
            id,
            cichemId,
            dsstoxSubstanceId,
            assayListId,
            assayListName,
            nAssayEndpointsActive,
            nAssayEndpointsTested,
            nAssayEndpointsInList,
            pctAssayEndpointsActive,
            pctScreened,
            minAc50Active,
            maxAc50Active,
            rangeAc50,
            medianAc50,
            nAssayEndpointsActiveSc,
            nAssayEndpointsTestedSc,
            pctAssayEndpointsActiveSc,
            pctScreenedSc,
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
        "BioactivitySummaryAssayListResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayListId=$assayListId, assayListName=$assayListName, nAssayEndpointsActive=$nAssayEndpointsActive, nAssayEndpointsTested=$nAssayEndpointsTested, nAssayEndpointsInList=$nAssayEndpointsInList, pctAssayEndpointsActive=$pctAssayEndpointsActive, pctScreened=$pctScreened, minAc50Active=$minAc50Active, maxAc50Active=$maxAc50Active, rangeAc50=$rangeAc50, medianAc50=$medianAc50, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, pctScreenedSc=$pctScreenedSc, representativeQuality=$representativeQuality, t0=$t0, t4=$t4, stabilityOverTime=$stabilityOverTime, annotation=$annotation, flags=$flags, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryAssayListResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
