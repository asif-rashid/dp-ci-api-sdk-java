package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Cipher projection of OPERA CatMOS endpoint predictions (optimized for Navigator UI) */
@Serializable(with = OperaCatmosEndpointNavigatorResponse.Serializer::class)
@KeepGeneratedSerializer
class OperaCatmosEndpointNavigatorResponse
private constructor(
    /** Model type */
    @SerialName("modelType") @get:JvmName("modelType") val modelType: String? = null,
    /** Model name */
    @SerialName("model") @get:JvmName("model") val model: String? = null,
    /** Endpoint name */
    @SerialName("endpoint") @get:JvmName("endpoint") val endpoint: String? = null,
    /** Mode */
    @SerialName("mode") @get:JvmName("mode") val mode: String? = null,
    /** Prediction value */
    @SerialName("prediction") @get:JvmName("prediction") val prediction: Double? = null,
    /** Prediction type */
    @SerialName("predictionType") @get:JvmName("predictionType") val predictionType: String? = null,
    /** Applicability domain reliability */
    @SerialName("adReliability") @get:JvmName("adReliability") val adReliability: String? = null,
    /** LD50 range */
    @SerialName("ld50Range") @get:JvmName("ld50Range") val ld50Range: String? = null,
    /** LD50 lower bound */
    @SerialName("ld50Lower") @get:JvmName("ld50Lower") val ld50Lower: Double? = null,
    /** LD50 upper bound */
    @SerialName("ld50Upper") @get:JvmName("ld50Upper") val ld50Upper: Double? = null,
    /** Applicability domain flag */
    @SerialName("adFlag") @get:JvmName("adFlag") val adFlag: Boolean? = null,
    /** Applicability domain index */
    @SerialName("adIndex") @get:JvmName("adIndex") val adIndex: Double? = null,
    /** Confidence index */
    @SerialName("confIndex") @get:JvmName("confIndex") val confIndex: Double? = null,
    /** OPERA version */
    @SerialName("operaVersion") @get:JvmName("operaVersion") val operaVersion: String? = null,
    /** VT prediction */
    @SerialName("vtPred") @get:JvmName("vtPred") val vtPred: Int? = null,
    /** NT prediction */
    @SerialName("ntPred") @get:JvmName("ntPred") val ntPred: Int? = null,
    /** EPA prediction */
    @SerialName("epaPred") @get:JvmName("epaPred") val epaPred: Int? = null,
    /** GHS prediction */
    @SerialName("ghsPred") @get:JvmName("ghsPred") val ghsPred: Int? = null,
    /** CAS neighbors array */
    @SerialName("casNeighbors") @get:JvmName("casNeighbors") val casNeighbors: List<String>? = null,
    /** InChI key neighbors array */
    @SerialName("inchiKeyNeighbors")
    @get:JvmName("inchiKeyNeighbors")
    val inchiKeyNeighbors: List<String>? = null,
    /** DTXSID neighbors array */
    @SerialName("dtxsidNeighbors")
    @get:JvmName("dtxsidNeighbors")
    val dtxsidNeighbors: List<String>? = null,
    /** Experimental neighbors array */
    @SerialName("expNeighbors") @get:JvmName("expNeighbors") val expNeighbors: List<String>? = null,
    /** Prediction neighbors array */
    @SerialName("predNeighbors")
    @get:JvmName("predNeighbors")
    val predNeighbors: List<Double>? = null,
    /** Data export date (ISO-8601 timestamp) */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-catmos"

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

        fun prediction(prediction: Double?): FinalStage

        fun predictionType(predictionType: String?): FinalStage

        fun adReliability(adReliability: String?): FinalStage

        fun ld50Range(ld50Range: String?): FinalStage

        fun ld50Lower(ld50Lower: Double?): FinalStage

        fun ld50Upper(ld50Upper: Double?): FinalStage

        fun adFlag(adFlag: Boolean?): FinalStage

        fun adIndex(adIndex: Double?): FinalStage

        fun confIndex(confIndex: Double?): FinalStage

        fun operaVersion(operaVersion: String?): FinalStage

        fun vtPred(vtPred: Int?): FinalStage

        fun ntPred(ntPred: Int?): FinalStage

        fun epaPred(epaPred: Int?): FinalStage

        fun ghsPred(ghsPred: Int?): FinalStage

        fun casNeighbors(casNeighbors: List<String>?): FinalStage

        fun inchiKeyNeighbors(inchiKeyNeighbors: List<String>?): FinalStage

        fun dtxsidNeighbors(dtxsidNeighbors: List<String>?): FinalStage

        fun expNeighbors(expNeighbors: List<String>?): FinalStage

        fun predNeighbors(predNeighbors: List<Double>?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): OperaCatmosEndpointNavigatorResponse
    }

    private class Builder : ExportDateStage, DataVersionStage, FinalStage {
        private var modelType: String? = null
        private var model: String? = null
        private var endpoint: String? = null
        private var mode: String? = null
        private var prediction: Double? = null
        private var predictionType: String? = null
        private var adReliability: String? = null
        private var ld50Range: String? = null
        private var ld50Lower: Double? = null
        private var ld50Upper: Double? = null
        private var adFlag: Boolean? = null
        private var adIndex: Double? = null
        private var confIndex: Double? = null
        private var operaVersion: String? = null
        private var vtPred: Int? = null
        private var ntPred: Int? = null
        private var epaPred: Int? = null
        private var ghsPred: Int? = null
        private var casNeighbors: List<String>? = null
        private var inchiKeyNeighbors: List<String>? = null
        private var dtxsidNeighbors: List<String>? = null
        private var expNeighbors: List<String>? = null
        private var predNeighbors: List<Double>? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: OperaCatmosEndpointNavigatorResponse) {
            modelType = from.modelType
            model = from.model
            endpoint = from.endpoint
            mode = from.mode
            prediction = from.prediction
            predictionType = from.predictionType
            adReliability = from.adReliability
            ld50Range = from.ld50Range
            ld50Lower = from.ld50Lower
            ld50Upper = from.ld50Upper
            adFlag = from.adFlag
            adIndex = from.adIndex
            confIndex = from.confIndex
            operaVersion = from.operaVersion
            vtPred = from.vtPred
            ntPred = from.ntPred
            epaPred = from.epaPred
            ghsPred = from.ghsPred
            casNeighbors = from.casNeighbors
            inchiKeyNeighbors = from.inchiKeyNeighbors
            dtxsidNeighbors = from.dtxsidNeighbors
            expNeighbors = from.expNeighbors
            predNeighbors = from.predNeighbors
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun modelType(modelType: String?): Builder = apply { this.modelType = modelType }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun endpoint(endpoint: String?): Builder = apply { this.endpoint = endpoint }

        override fun mode(mode: String?): Builder = apply { this.mode = mode }

        override fun prediction(prediction: Double?): Builder = apply {
            this.prediction = prediction
        }

        override fun predictionType(predictionType: String?): Builder = apply {
            this.predictionType = predictionType
        }

        override fun adReliability(adReliability: String?): Builder = apply {
            this.adReliability = adReliability
        }

        override fun ld50Range(ld50Range: String?): Builder = apply { this.ld50Range = ld50Range }

        override fun ld50Lower(ld50Lower: Double?): Builder = apply { this.ld50Lower = ld50Lower }

        override fun ld50Upper(ld50Upper: Double?): Builder = apply { this.ld50Upper = ld50Upper }

        override fun adFlag(adFlag: Boolean?): Builder = apply { this.adFlag = adFlag }

        override fun adIndex(adIndex: Double?): Builder = apply { this.adIndex = adIndex }

        override fun confIndex(confIndex: Double?): Builder = apply { this.confIndex = confIndex }

        override fun operaVersion(operaVersion: String?): Builder = apply {
            this.operaVersion = operaVersion
        }

        override fun vtPred(vtPred: Int?): Builder = apply { this.vtPred = vtPred }

        override fun ntPred(ntPred: Int?): Builder = apply { this.ntPred = ntPred }

        override fun epaPred(epaPred: Int?): Builder = apply { this.epaPred = epaPred }

        override fun ghsPred(ghsPred: Int?): Builder = apply { this.ghsPred = ghsPred }

        override fun casNeighbors(casNeighbors: List<String>?): Builder = apply {
            this.casNeighbors = casNeighbors
        }

        override fun inchiKeyNeighbors(inchiKeyNeighbors: List<String>?): Builder = apply {
            this.inchiKeyNeighbors = inchiKeyNeighbors
        }

        override fun dtxsidNeighbors(dtxsidNeighbors: List<String>?): Builder = apply {
            this.dtxsidNeighbors = dtxsidNeighbors
        }

        override fun expNeighbors(expNeighbors: List<String>?): Builder = apply {
            this.expNeighbors = expNeighbors
        }

        override fun predNeighbors(predNeighbors: List<Double>?): Builder = apply {
            this.predNeighbors = predNeighbors
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): OperaCatmosEndpointNavigatorResponse =
            OperaCatmosEndpointNavigatorResponse(
                modelType = modelType,
                model = model,
                endpoint = endpoint,
                mode = mode,
                prediction = prediction,
                predictionType = predictionType,
                adReliability = adReliability,
                ld50Range = ld50Range,
                ld50Lower = ld50Lower,
                ld50Upper = ld50Upper,
                adFlag = adFlag,
                adIndex = adIndex,
                confIndex = confIndex,
                operaVersion = operaVersion,
                vtPred = vtPred,
                ntPred = ntPred,
                epaPred = epaPred,
                ghsPred = ghsPred,
                casNeighbors =
                    casNeighbors?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                inchiKeyNeighbors =
                    inchiKeyNeighbors?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                dtxsidNeighbors =
                    dtxsidNeighbors?.let { items ->
                        Collections.unmodifiableList(ArrayList(items))
                    },
                expNeighbors =
                    expNeighbors?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                predNeighbors =
                    predNeighbors?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OperaCatmosEndpointNavigatorResponse &&
                modelType == other.modelType &&
                model == other.model &&
                endpoint == other.endpoint &&
                mode == other.mode &&
                prediction == other.prediction &&
                predictionType == other.predictionType &&
                adReliability == other.adReliability &&
                ld50Range == other.ld50Range &&
                ld50Lower == other.ld50Lower &&
                ld50Upper == other.ld50Upper &&
                adFlag == other.adFlag &&
                adIndex == other.adIndex &&
                confIndex == other.confIndex &&
                operaVersion == other.operaVersion &&
                vtPred == other.vtPred &&
                ntPred == other.ntPred &&
                epaPred == other.epaPred &&
                ghsPred == other.ghsPred &&
                casNeighbors == other.casNeighbors &&
                inchiKeyNeighbors == other.inchiKeyNeighbors &&
                dtxsidNeighbors == other.dtxsidNeighbors &&
                expNeighbors == other.expNeighbors &&
                predNeighbors == other.predNeighbors &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            modelType,
            model,
            endpoint,
            mode,
            prediction,
            predictionType,
            adReliability,
            ld50Range,
            ld50Lower,
            ld50Upper,
            adFlag,
            adIndex,
            confIndex,
            operaVersion,
            vtPred,
            ntPred,
            epaPred,
            ghsPred,
            casNeighbors,
            inchiKeyNeighbors,
            dtxsidNeighbors,
            expNeighbors,
            predNeighbors,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "OperaCatmosEndpointNavigatorResponse{modelType=$modelType, model=$model, endpoint=$endpoint, mode=$mode, prediction=$prediction, predictionType=$predictionType, adReliability=$adReliability, ld50Range=$ld50Range, ld50Lower=$ld50Lower, ld50Upper=$ld50Upper, adFlag=$adFlag, adIndex=$adIndex, confIndex=$confIndex, operaVersion=$operaVersion, vtPred=$vtPred, ntPred=$ntPred, epaPred=$epaPred, ghsPred=$ghsPred, casNeighbors=$casNeighbors, inchiKeyNeighbors=$inchiKeyNeighbors, dtxsidNeighbors=$dtxsidNeighbors, expNeighbors=$expNeighbors, predNeighbors=$predNeighbors, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OperaCatmosEndpointNavigatorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
