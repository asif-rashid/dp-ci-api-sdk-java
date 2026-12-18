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
 * Detail projection of ToxCast ER pathway model (all fields including threshold values and
 * references)
 */
@Serializable(with = ToxcastErPathwayModelDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class ToxcastErPathwayModelDetailResponse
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
    /** Mode of action */
    @SerialName("mode") @get:JvmName("mode") val mode: String? = null,
    /** Area under the curve for agonist activity */
    @SerialName("aucAgonist") @get:JvmName("aucAgonist") val aucAgonist: Double? = null,
    /** Minimum bar threshold */
    @SerialName("minbar") @get:JvmName("minbar") val minbar: Double? = null,
    /** Maximum bar threshold */
    @SerialName("maxbar") @get:JvmName("maxbar") val maxbar: Double? = null,
    /** Digital Object Identifier for reference */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** PubMed ID for reference */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: Int? = null,
    /** Reference name or citation */
    @SerialName("refName") @get:JvmName("refName") val refName: String? = null,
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

        fun mode(mode: String?): FinalStage

        fun aucAgonist(aucAgonist: Double?): FinalStage

        fun minbar(minbar: Double?): FinalStage

        fun maxbar(maxbar: Double?): FinalStage

        fun doi(doi: String?): FinalStage

        fun pmid(pmid: Int?): FinalStage

        fun refName(refName: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ToxcastErPathwayModelDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var modelType: String? = null
        private var model: String? = null
        private var endpoint: String? = null
        private var mode: String? = null
        private var aucAgonist: Double? = null
        private var minbar: Double? = null
        private var maxbar: Double? = null
        private var doi: String? = null
        private var pmid: Int? = null
        private var refName: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ToxcastErPathwayModelDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            modelType = from.modelType
            model = from.model
            endpoint = from.endpoint
            mode = from.mode
            aucAgonist = from.aucAgonist
            minbar = from.minbar
            maxbar = from.maxbar
            doi = from.doi
            pmid = from.pmid
            refName = from.refName
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun modelType(modelType: String?): Builder = apply { this.modelType = modelType }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun endpoint(endpoint: String?): Builder = apply { this.endpoint = endpoint }

        override fun mode(mode: String?): Builder = apply { this.mode = mode }

        override fun aucAgonist(aucAgonist: Double?): Builder = apply {
            this.aucAgonist = aucAgonist
        }

        override fun minbar(minbar: Double?): Builder = apply { this.minbar = minbar }

        override fun maxbar(maxbar: Double?): Builder = apply { this.maxbar = maxbar }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun pmid(pmid: Int?): Builder = apply { this.pmid = pmid }

        override fun refName(refName: String?): Builder = apply { this.refName = refName }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ToxcastErPathwayModelDetailResponse =
            ToxcastErPathwayModelDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                modelType = modelType,
                model = model,
                endpoint = endpoint,
                mode = mode,
                aucAgonist = aucAgonist,
                minbar = minbar,
                maxbar = maxbar,
                doi = doi,
                pmid = pmid,
                refName = refName,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ToxcastErPathwayModelDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                modelType == other.modelType &&
                model == other.model &&
                endpoint == other.endpoint &&
                mode == other.mode &&
                aucAgonist == other.aucAgonist &&
                minbar == other.minbar &&
                maxbar == other.maxbar &&
                doi == other.doi &&
                pmid == other.pmid &&
                refName == other.refName &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            modelType,
            model,
            endpoint,
            mode,
            aucAgonist,
            minbar,
            maxbar,
            doi,
            pmid,
            refName,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ToxcastErPathwayModelDetailResponse{id=$id, cichemId=$cichemId, modelType=$modelType, model=$model, endpoint=$endpoint, mode=$mode, aucAgonist=$aucAgonist, minbar=$minbar, maxbar=$maxbar, doi=$doi, pmid=$pmid, refName=$refName, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ToxcastErPathwayModelDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
