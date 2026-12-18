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

/** Cipher projection of ToxCast ER pathway model, flattened for UI presentation */
@Serializable(with = ToxcastErPathwayModelNavigatorResponse.Serializer::class)
@KeepGeneratedSerializer
class ToxcastErPathwayModelNavigatorResponse
private constructor(
    /** Type of model used */
    @SerialName("modelType") @get:JvmName("modelType") val modelType: String? = null,
    /** Model name or identifier */
    @SerialName("model") @get:JvmName("model") val model: String? = null,
    /** Biological endpoint measured */
    @SerialName("endpoint") @get:JvmName("endpoint") val endpoint: String? = null,
    /** Mode of action */
    @SerialName("mode") @get:JvmName("mode") val mode: String? = null,
    /** Area under the curve for agonist activity */
    @SerialName("auc") @get:JvmName("auc") val auc: Double? = null,
    /** Minimum bound of the 95% confidence interval for AUC */
    @SerialName("aucMin95ci") @get:JvmName("aucMin95Ci") val aucMin95Ci: Double? = null,
    /** Maximum bound of the 95% confidence interval for AUC */
    @SerialName("aucMax95ci") @get:JvmName("aucMax95Ci") val aucMax95Ci: Double? = null,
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
    val projection: String = "cipher-toxcast-er"

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun modelType(modelType: String?): FinalStage

        fun model(model: String?): FinalStage

        fun endpoint(endpoint: String?): FinalStage

        fun mode(mode: String?): FinalStage

        fun auc(auc: Double?): FinalStage

        fun aucMin95Ci(aucMin95Ci: Double?): FinalStage

        fun aucMax95Ci(aucMax95Ci: Double?): FinalStage

        fun doi(doi: String?): FinalStage

        fun pmid(pmid: Int?): FinalStage

        fun refName(refName: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ToxcastErPathwayModelNavigatorResponse
    }

    private class Builder : ExportDateStage, DataVersionStage, FinalStage {
        private var modelType: String? = null
        private var model: String? = null
        private var endpoint: String? = null
        private var mode: String? = null
        private var auc: Double? = null
        private var aucMin95Ci: Double? = null
        private var aucMax95Ci: Double? = null
        private var doi: String? = null
        private var pmid: Int? = null
        private var refName: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ToxcastErPathwayModelNavigatorResponse) {
            modelType = from.modelType
            model = from.model
            endpoint = from.endpoint
            mode = from.mode
            auc = from.auc
            aucMin95Ci = from.aucMin95Ci
            aucMax95Ci = from.aucMax95Ci
            doi = from.doi
            pmid = from.pmid
            refName = from.refName
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun modelType(modelType: String?): Builder = apply { this.modelType = modelType }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun endpoint(endpoint: String?): Builder = apply { this.endpoint = endpoint }

        override fun mode(mode: String?): Builder = apply { this.mode = mode }

        override fun auc(auc: Double?): Builder = apply { this.auc = auc }

        override fun aucMin95Ci(aucMin95Ci: Double?): Builder = apply {
            this.aucMin95Ci = aucMin95Ci
        }

        override fun aucMax95Ci(aucMax95Ci: Double?): Builder = apply {
            this.aucMax95Ci = aucMax95Ci
        }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun pmid(pmid: Int?): Builder = apply { this.pmid = pmid }

        override fun refName(refName: String?): Builder = apply { this.refName = refName }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ToxcastErPathwayModelNavigatorResponse =
            ToxcastErPathwayModelNavigatorResponse(
                modelType = modelType,
                model = model,
                endpoint = endpoint,
                mode = mode,
                auc = auc,
                aucMin95Ci = aucMin95Ci,
                aucMax95Ci = aucMax95Ci,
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
            (other is ToxcastErPathwayModelNavigatorResponse &&
                modelType == other.modelType &&
                model == other.model &&
                endpoint == other.endpoint &&
                mode == other.mode &&
                auc == other.auc &&
                aucMin95Ci == other.aucMin95Ci &&
                aucMax95Ci == other.aucMax95Ci &&
                doi == other.doi &&
                pmid == other.pmid &&
                refName == other.refName &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            modelType,
            model,
            endpoint,
            mode,
            auc,
            aucMin95Ci,
            aucMax95Ci,
            doi,
            pmid,
            refName,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ToxcastErPathwayModelNavigatorResponse{modelType=$modelType, model=$model, endpoint=$endpoint, mode=$mode, auc=$auc, aucMin95Ci=$aucMin95Ci, aucMax95Ci=$aucMax95Ci, doi=$doi, pmid=$pmid, refName=$refName, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ToxcastErPathwayModelNavigatorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
