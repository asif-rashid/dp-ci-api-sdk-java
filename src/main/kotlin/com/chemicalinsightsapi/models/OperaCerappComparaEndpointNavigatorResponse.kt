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

/** Cipher projection of OPERA CERAPP/CoMPARA endpoint predictions (optimized for Navigator UI) */
@Serializable(with = OperaCerappComparaEndpointNavigatorResponse.Serializer::class)
@KeepGeneratedSerializer
class OperaCerappComparaEndpointNavigatorResponse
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
    @SerialName("prediction") @get:JvmName("prediction") val prediction: Int? = null,
    /** Prediction type */
    @SerialName("predictionType") @get:JvmName("predictionType") val predictionType: String? = null,
    /** Applicability domain reliability */
    @SerialName("adReliability") @get:JvmName("adReliability") val adReliability: String? = null,
    /** Applicability domain flag */
    @SerialName("adFlag") @get:JvmName("adFlag") val adFlag: Boolean? = null,
    /** Applicability domain index */
    @SerialName("adIndex") @get:JvmName("adIndex") val adIndex: Double? = null,
    /** Confidence index */
    @SerialName("confIndex") @get:JvmName("confIndex") val confIndex: Double? = null,
    /** OPERA version */
    @SerialName("operaVersion") @get:JvmName("operaVersion") val operaVersion: String? = null,
    /** Array of CAS neighbor identifiers */
    @SerialName("casNeighbors") @get:JvmName("casNeighbors") val casNeighbors: List<String>? = null,
    /** Array of InChI key neighbor identifiers */
    @SerialName("inchiKeyNeighbors")
    @get:JvmName("inchiKeyNeighbors")
    val inchiKeyNeighbors: List<String>? = null,
    /** Array of DTXSID neighbor identifiers */
    @SerialName("dtxsidNeighbors")
    @get:JvmName("dtxsidNeighbors")
    val dtxsidNeighbors: List<String>? = null,
    /** Array of experimental neighbor values */
    @SerialName("expNeighbors") @get:JvmName("expNeighbors") val expNeighbors: List<String>? = null,
    /** Array of prediction neighbor values */
    @SerialName("predNeighbors")
    @get:JvmName("predNeighbors")
    val predNeighbors: List<String>? = null,
    /** Data export date (ISO-8601 timestamp) */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-compara"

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

        fun prediction(prediction: Int?): FinalStage

        fun predictionType(predictionType: String?): FinalStage

        fun adReliability(adReliability: String?): FinalStage

        fun adFlag(adFlag: Boolean?): FinalStage

        fun adIndex(adIndex: Double?): FinalStage

        fun confIndex(confIndex: Double?): FinalStage

        fun operaVersion(operaVersion: String?): FinalStage

        fun casNeighbors(casNeighbors: List<String>?): FinalStage

        fun inchiKeyNeighbors(inchiKeyNeighbors: List<String>?): FinalStage

        fun dtxsidNeighbors(dtxsidNeighbors: List<String>?): FinalStage

        fun expNeighbors(expNeighbors: List<String>?): FinalStage

        fun predNeighbors(predNeighbors: List<String>?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): OperaCerappComparaEndpointNavigatorResponse
    }

    private class Builder : ExportDateStage, DataVersionStage, FinalStage {
        private var modelType: String? = null
        private var model: String? = null
        private var endpoint: String? = null
        private var mode: String? = null
        private var prediction: Int? = null
        private var predictionType: String? = null
        private var adReliability: String? = null
        private var adFlag: Boolean? = null
        private var adIndex: Double? = null
        private var confIndex: Double? = null
        private var operaVersion: String? = null
        private var casNeighbors: List<String>? = null
        private var inchiKeyNeighbors: List<String>? = null
        private var dtxsidNeighbors: List<String>? = null
        private var expNeighbors: List<String>? = null
        private var predNeighbors: List<String>? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: OperaCerappComparaEndpointNavigatorResponse) {
            modelType = from.modelType
            model = from.model
            endpoint = from.endpoint
            mode = from.mode
            prediction = from.prediction
            predictionType = from.predictionType
            adReliability = from.adReliability
            adFlag = from.adFlag
            adIndex = from.adIndex
            confIndex = from.confIndex
            operaVersion = from.operaVersion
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

        override fun prediction(prediction: Int?): Builder = apply { this.prediction = prediction }

        override fun predictionType(predictionType: String?): Builder = apply {
            this.predictionType = predictionType
        }

        override fun adReliability(adReliability: String?): Builder = apply {
            this.adReliability = adReliability
        }

        override fun adFlag(adFlag: Boolean?): Builder = apply { this.adFlag = adFlag }

        override fun adIndex(adIndex: Double?): Builder = apply { this.adIndex = adIndex }

        override fun confIndex(confIndex: Double?): Builder = apply { this.confIndex = confIndex }

        override fun operaVersion(operaVersion: String?): Builder = apply {
            this.operaVersion = operaVersion
        }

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

        override fun predNeighbors(predNeighbors: List<String>?): Builder = apply {
            this.predNeighbors = predNeighbors
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): OperaCerappComparaEndpointNavigatorResponse =
            OperaCerappComparaEndpointNavigatorResponse(
                modelType = modelType,
                model = model,
                endpoint = endpoint,
                mode = mode,
                prediction = prediction,
                predictionType = predictionType,
                adReliability = adReliability,
                adFlag = adFlag,
                adIndex = adIndex,
                confIndex = confIndex,
                operaVersion = operaVersion,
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
            (other is OperaCerappComparaEndpointNavigatorResponse &&
                modelType == other.modelType &&
                model == other.model &&
                endpoint == other.endpoint &&
                mode == other.mode &&
                prediction == other.prediction &&
                predictionType == other.predictionType &&
                adReliability == other.adReliability &&
                adFlag == other.adFlag &&
                adIndex == other.adIndex &&
                confIndex == other.confIndex &&
                operaVersion == other.operaVersion &&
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
            adFlag,
            adIndex,
            confIndex,
            operaVersion,
            casNeighbors,
            inchiKeyNeighbors,
            dtxsidNeighbors,
            expNeighbors,
            predNeighbors,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "OperaCerappComparaEndpointNavigatorResponse{modelType=$modelType, model=$model, endpoint=$endpoint, mode=$mode, prediction=$prediction, predictionType=$predictionType, adReliability=$adReliability, adFlag=$adFlag, adIndex=$adIndex, confIndex=$confIndex, operaVersion=$operaVersion, casNeighbors=$casNeighbors, inchiKeyNeighbors=$inchiKeyNeighbors, dtxsidNeighbors=$dtxsidNeighbors, expNeighbors=$expNeighbors, predNeighbors=$predNeighbors, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OperaCerappComparaEndpointNavigatorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
