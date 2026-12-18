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

/** Detail projection of OPERA CatMOS endpoint predictions (all fields including array columns) */
@Serializable(with = OperaCatmosEndpointDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class OperaCatmosEndpointDetailResponse
private constructor(
    /** Internal record identifier */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical identifier (cichem_id) */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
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
    /** Molecule identifier */
    @SerialName("moleculeId") @get:JvmName("moleculeId") val moleculeId: Long? = null,
    /** InChI key */
    @SerialName("inchikey") @get:JvmName("inchikey") val inchikey: String? = null,
    /** Original SMILES */
    @SerialName("originalSmiles") @get:JvmName("originalSmiles") val originalSmiles: String? = null,
    /** Number of connected components */
    @SerialName("numConnectedComponents")
    @get:JvmName("numConnectedComponents")
    val numConnectedComponents: Int? = null,
    /** Canonical QSAR-ready structure */
    @SerialName("canonicalQsarr") @get:JvmName("canonicalQsarr") val canonicalQsarr: String? = null,
    /** InChI code QSAR-ready */
    @SerialName("inchiCodeQsarr") @get:JvmName("inchiCodeQsarr") val inchiCodeQsarr: String? = null,
    /** InChI key QSAR-ready */
    @SerialName("inchiKeyQsarr") @get:JvmName("inchiKeyQsarr") val inchiKeyQsarr: String? = null,
    /** Salt or solvent */
    @SerialName("saltSolvent") @get:JvmName("saltSolvent") val saltSolvent: String? = null,
    /** Salt or solvent identifier */
    @SerialName("saltSolventId") @get:JvmName("saltSolventId") val saltSolventId: Int? = null,
    /** QSAR-ready flag */
    @SerialName("isQsarReady") @get:JvmName("isQsarReady") val isQsarReady: Boolean? = null,
    /** Discard error message */
    @SerialName("discardError") @get:JvmName("discardError") val discardError: String? = null,
    /** Monoisotopic mass */
    @SerialName("monoisotopicMass")
    @get:JvmName("monoisotopicMass")
    val monoisotopicMass: Double? = null,
    /** Average mass */
    @SerialName("averageMass") @get:JvmName("averageMass") val averageMass: Double? = null,
    /** Data export date (ISO-8601 timestamp) */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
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

        fun moleculeId(moleculeId: Long?): FinalStage

        fun inchikey(inchikey: String?): FinalStage

        fun originalSmiles(originalSmiles: String?): FinalStage

        fun numConnectedComponents(numConnectedComponents: Int?): FinalStage

        fun canonicalQsarr(canonicalQsarr: String?): FinalStage

        fun inchiCodeQsarr(inchiCodeQsarr: String?): FinalStage

        fun inchiKeyQsarr(inchiKeyQsarr: String?): FinalStage

        fun saltSolvent(saltSolvent: String?): FinalStage

        fun saltSolventId(saltSolventId: Int?): FinalStage

        fun isQsarReady(isQsarReady: Boolean?): FinalStage

        fun discardError(discardError: String?): FinalStage

        fun monoisotopicMass(monoisotopicMass: Double?): FinalStage

        fun averageMass(averageMass: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): OperaCatmosEndpointDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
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
        private var moleculeId: Long? = null
        private var inchikey: String? = null
        private var originalSmiles: String? = null
        private var numConnectedComponents: Int? = null
        private var canonicalQsarr: String? = null
        private var inchiCodeQsarr: String? = null
        private var inchiKeyQsarr: String? = null
        private var saltSolvent: String? = null
        private var saltSolventId: Int? = null
        private var isQsarReady: Boolean? = null
        private var discardError: String? = null
        private var monoisotopicMass: Double? = null
        private var averageMass: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: OperaCatmosEndpointDetailResponse) {
            id = from.id
            cichemId = from.cichemId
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
            moleculeId = from.moleculeId
            inchikey = from.inchikey
            originalSmiles = from.originalSmiles
            numConnectedComponents = from.numConnectedComponents
            canonicalQsarr = from.canonicalQsarr
            inchiCodeQsarr = from.inchiCodeQsarr
            inchiKeyQsarr = from.inchiKeyQsarr
            saltSolvent = from.saltSolvent
            saltSolventId = from.saltSolventId
            isQsarReady = from.isQsarReady
            discardError = from.discardError
            monoisotopicMass = from.monoisotopicMass
            averageMass = from.averageMass
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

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

        override fun moleculeId(moleculeId: Long?): Builder = apply { this.moleculeId = moleculeId }

        override fun inchikey(inchikey: String?): Builder = apply { this.inchikey = inchikey }

        override fun originalSmiles(originalSmiles: String?): Builder = apply {
            this.originalSmiles = originalSmiles
        }

        override fun numConnectedComponents(numConnectedComponents: Int?): Builder = apply {
            this.numConnectedComponents = numConnectedComponents
        }

        override fun canonicalQsarr(canonicalQsarr: String?): Builder = apply {
            this.canonicalQsarr = canonicalQsarr
        }

        override fun inchiCodeQsarr(inchiCodeQsarr: String?): Builder = apply {
            this.inchiCodeQsarr = inchiCodeQsarr
        }

        override fun inchiKeyQsarr(inchiKeyQsarr: String?): Builder = apply {
            this.inchiKeyQsarr = inchiKeyQsarr
        }

        override fun saltSolvent(saltSolvent: String?): Builder = apply {
            this.saltSolvent = saltSolvent
        }

        override fun saltSolventId(saltSolventId: Int?): Builder = apply {
            this.saltSolventId = saltSolventId
        }

        override fun isQsarReady(isQsarReady: Boolean?): Builder = apply {
            this.isQsarReady = isQsarReady
        }

        override fun discardError(discardError: String?): Builder = apply {
            this.discardError = discardError
        }

        override fun monoisotopicMass(monoisotopicMass: Double?): Builder = apply {
            this.monoisotopicMass = monoisotopicMass
        }

        override fun averageMass(averageMass: Double?): Builder = apply {
            this.averageMass = averageMass
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): OperaCatmosEndpointDetailResponse =
            OperaCatmosEndpointDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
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
                moleculeId = moleculeId,
                inchikey = inchikey,
                originalSmiles = originalSmiles,
                numConnectedComponents = numConnectedComponents,
                canonicalQsarr = canonicalQsarr,
                inchiCodeQsarr = inchiCodeQsarr,
                inchiKeyQsarr = inchiKeyQsarr,
                saltSolvent = saltSolvent,
                saltSolventId = saltSolventId,
                isQsarReady = isQsarReady,
                discardError = discardError,
                monoisotopicMass = monoisotopicMass,
                averageMass = averageMass,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OperaCatmosEndpointDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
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
                moleculeId == other.moleculeId &&
                inchikey == other.inchikey &&
                originalSmiles == other.originalSmiles &&
                numConnectedComponents == other.numConnectedComponents &&
                canonicalQsarr == other.canonicalQsarr &&
                inchiCodeQsarr == other.inchiCodeQsarr &&
                inchiKeyQsarr == other.inchiKeyQsarr &&
                saltSolvent == other.saltSolvent &&
                saltSolventId == other.saltSolventId &&
                isQsarReady == other.isQsarReady &&
                discardError == other.discardError &&
                monoisotopicMass == other.monoisotopicMass &&
                averageMass == other.averageMass &&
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
            moleculeId,
            inchikey,
            originalSmiles,
            numConnectedComponents,
            canonicalQsarr,
            inchiCodeQsarr,
            inchiKeyQsarr,
            saltSolvent,
            saltSolventId,
            isQsarReady,
            discardError,
            monoisotopicMass,
            averageMass,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "OperaCatmosEndpointDetailResponse{id=$id, cichemId=$cichemId, modelType=$modelType, model=$model, endpoint=$endpoint, mode=$mode, prediction=$prediction, predictionType=$predictionType, adReliability=$adReliability, ld50Range=$ld50Range, ld50Lower=$ld50Lower, ld50Upper=$ld50Upper, adFlag=$adFlag, adIndex=$adIndex, confIndex=$confIndex, operaVersion=$operaVersion, vtPred=$vtPred, ntPred=$ntPred, epaPred=$epaPred, ghsPred=$ghsPred, casNeighbors=$casNeighbors, inchiKeyNeighbors=$inchiKeyNeighbors, dtxsidNeighbors=$dtxsidNeighbors, expNeighbors=$expNeighbors, predNeighbors=$predNeighbors, moleculeId=$moleculeId, inchikey=$inchikey, originalSmiles=$originalSmiles, numConnectedComponents=$numConnectedComponents, canonicalQsarr=$canonicalQsarr, inchiCodeQsarr=$inchiCodeQsarr, inchiKeyQsarr=$inchiKeyQsarr, saltSolvent=$saltSolvent, saltSolventId=$saltSolventId, isQsarReady=$isQsarReady, discardError=$discardError, monoisotopicMass=$monoisotopicMass, averageMass=$averageMass, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OperaCatmosEndpointDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
