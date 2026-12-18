package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Core chemical and compound data from CIIW chemistry (dp.dp_chemical_details) */
@Serializable(with = ChemicalDetailFullResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalDetailFullResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Database ID for chemical (internal) */
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Int? = null,
    /** PubChem compound identifier (CID) */
    @SerialName("pubchemCid") @get:JvmName("pubchemCid") val pubchemCid: Int? = null,
    /** Formatted checksum string ID for chemical */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Formatted checksum string ID for compound (nullable) */
    @SerialName("cicompId") @get:JvmName("cicompId") val cicompId: String? = null,
    /** CAS Registry Number of the chemical */
    @SerialName("casrn") @get:JvmName("casrn") val casrn: String,
    /** DSSTox compound identifier (DTXCID) */
    @SerialName("dtxcid") @get:JvmName("dtxcid") val dtxcid: String? = null,
    /** DSSTox substance identifier (DTXSID) */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** ChEMBL identifier */
    @SerialName("chemblId") @get:JvmName("chemblId") val chemblId: String? = null,
    /** Primary name of the chemical */
    @SerialName("primaryName") @get:JvmName("primaryName") val primaryName: String? = null,
    /** Systematic name of the compound (nullable) */
    @SerialName("systematicName") @get:JvmName("systematicName") val systematicName: String? = null,
    /** Molecular formula of the compound (nullable) */
    @SerialName("molFormula") @get:JvmName("molFormula") val molFormula: String? = null,
    /** Monoisotopic mass of the compound (nullable) */
    @SerialName("monoisotopicMass")
    @get:JvmName("monoisotopicMass")
    val monoisotopicMass: Double? = null,
    /** Average mass of the compound (nullable) */
    @SerialName("averageMass") @get:JvmName("averageMass") val averageMass: Double? = null,
    /** SMILES representation of the compound (nullable) */
    @SerialName("smiles") @get:JvmName("smiles") val smiles: String? = null,
    /** InChIKey of the compound (nullable) */
    @SerialName("inchikey") @get:JvmName("inchikey") val inchikey: String? = null,
    /** InChI string of the compound (nullable) */
    @SerialName("inchi") @get:JvmName("inchi") val inchi: String? = null,
    /** Molfile (V3000) of the compound (nullable) */
    @SerialName("molfile") @get:JvmName("molfile") val molfile: String? = null,
    /** QC level name for the chemical */
    @SerialName("qcLevelName") @get:JvmName("qcLevelName") val qcLevelName: String? = null,
    /** QC level description for the chemical */
    @SerialName("qcLevelDescription")
    @get:JvmName("qcLevelDescription")
    val qcLevelDescription: String? = null,
    /** QC level weight for the chemical */
    @SerialName("qcLevelWeight") @get:JvmName("qcLevelWeight") val qcLevelWeight: Double? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): CasrnStage
    }

    interface CasrnStage {
        fun casrn(casrn: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun chemicalId(chemicalId: Int?): FinalStage

        fun pubchemCid(pubchemCid: Int?): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun cicompId(cicompId: String?): FinalStage

        fun casrn(casrn: String): FinalStage

        fun dtxcid(dtxcid: String?): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun chemblId(chemblId: String?): FinalStage

        fun primaryName(primaryName: String?): FinalStage

        fun systematicName(systematicName: String?): FinalStage

        fun molFormula(molFormula: String?): FinalStage

        fun monoisotopicMass(monoisotopicMass: Double?): FinalStage

        fun averageMass(averageMass: Double?): FinalStage

        fun smiles(smiles: String?): FinalStage

        fun inchikey(inchikey: String?): FinalStage

        fun inchi(inchi: String?): FinalStage

        fun molfile(molfile: String?): FinalStage

        fun qcLevelName(qcLevelName: String?): FinalStage

        fun qcLevelDescription(qcLevelDescription: String?): FinalStage

        fun qcLevelWeight(qcLevelWeight: Double?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ChemicalDetailFullResponse
    }

    private class Builder :
        IdStage,
        CichemIdStage,
        CasrnStage,
        DtxsidStage,
        ExportDateStage,
        DataVersionStage,
        FinalStage {
        private var id: Long? = null
        private var chemicalId: Int? = null
        private var pubchemCid: Int? = null
        private var cichemId: String? = null
        private var cicompId: String? = null
        private var casrn: String? = null
        private var dtxcid: String? = null
        private var dtxsid: String? = null
        private var chemblId: String? = null
        private var primaryName: String? = null
        private var systematicName: String? = null
        private var molFormula: String? = null
        private var monoisotopicMass: Double? = null
        private var averageMass: Double? = null
        private var smiles: String? = null
        private var inchikey: String? = null
        private var inchi: String? = null
        private var molfile: String? = null
        private var qcLevelName: String? = null
        private var qcLevelDescription: String? = null
        private var qcLevelWeight: Double? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ChemicalDetailFullResponse) {
            id = from.id
            chemicalId = from.chemicalId
            pubchemCid = from.pubchemCid
            cichemId = from.cichemId
            cicompId = from.cicompId
            casrn = from.casrn
            dtxcid = from.dtxcid
            dtxsid = from.dtxsid
            chemblId = from.chemblId
            primaryName = from.primaryName
            systematicName = from.systematicName
            molFormula = from.molFormula
            monoisotopicMass = from.monoisotopicMass
            averageMass = from.averageMass
            smiles = from.smiles
            inchikey = from.inchikey
            inchi = from.inchi
            molfile = from.molfile
            qcLevelName = from.qcLevelName
            qcLevelDescription = from.qcLevelDescription
            qcLevelWeight = from.qcLevelWeight
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun chemicalId(chemicalId: Int?): Builder = apply { this.chemicalId = chemicalId }

        override fun pubchemCid(pubchemCid: Int?): Builder = apply { this.pubchemCid = pubchemCid }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun cicompId(cicompId: String?): Builder = apply { this.cicompId = cicompId }

        override fun casrn(casrn: String): Builder = apply { this.casrn = casrn }

        override fun dtxcid(dtxcid: String?): Builder = apply { this.dtxcid = dtxcid }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun chemblId(chemblId: String?): Builder = apply { this.chemblId = chemblId }

        override fun primaryName(primaryName: String?): Builder = apply {
            this.primaryName = primaryName
        }

        override fun systematicName(systematicName: String?): Builder = apply {
            this.systematicName = systematicName
        }

        override fun molFormula(molFormula: String?): Builder = apply {
            this.molFormula = molFormula
        }

        override fun monoisotopicMass(monoisotopicMass: Double?): Builder = apply {
            this.monoisotopicMass = monoisotopicMass
        }

        override fun averageMass(averageMass: Double?): Builder = apply {
            this.averageMass = averageMass
        }

        override fun smiles(smiles: String?): Builder = apply { this.smiles = smiles }

        override fun inchikey(inchikey: String?): Builder = apply { this.inchikey = inchikey }

        override fun inchi(inchi: String?): Builder = apply { this.inchi = inchi }

        override fun molfile(molfile: String?): Builder = apply { this.molfile = molfile }

        override fun qcLevelName(qcLevelName: String?): Builder = apply {
            this.qcLevelName = qcLevelName
        }

        override fun qcLevelDescription(qcLevelDescription: String?): Builder = apply {
            this.qcLevelDescription = qcLevelDescription
        }

        override fun qcLevelWeight(qcLevelWeight: Double?): Builder = apply {
            this.qcLevelWeight = qcLevelWeight
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ChemicalDetailFullResponse =
            ChemicalDetailFullResponse(
                id = checkNotNull(id) { "id is required" },
                chemicalId = chemicalId,
                pubchemCid = pubchemCid,
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                cicompId = cicompId,
                casrn = checkNotNull(casrn) { "casrn is required" },
                dtxcid = dtxcid,
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                chemblId = chemblId,
                primaryName = primaryName,
                systematicName = systematicName,
                molFormula = molFormula,
                monoisotopicMass = monoisotopicMass,
                averageMass = averageMass,
                smiles = smiles,
                inchikey = inchikey,
                inchi = inchi,
                molfile = molfile,
                qcLevelName = qcLevelName,
                qcLevelDescription = qcLevelDescription,
                qcLevelWeight = qcLevelWeight,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalDetailFullResponse &&
                id == other.id &&
                chemicalId == other.chemicalId &&
                pubchemCid == other.pubchemCid &&
                cichemId == other.cichemId &&
                cicompId == other.cicompId &&
                casrn == other.casrn &&
                dtxcid == other.dtxcid &&
                dtxsid == other.dtxsid &&
                chemblId == other.chemblId &&
                primaryName == other.primaryName &&
                systematicName == other.systematicName &&
                molFormula == other.molFormula &&
                monoisotopicMass == other.monoisotopicMass &&
                averageMass == other.averageMass &&
                smiles == other.smiles &&
                inchikey == other.inchikey &&
                inchi == other.inchi &&
                molfile == other.molfile &&
                qcLevelName == other.qcLevelName &&
                qcLevelDescription == other.qcLevelDescription &&
                qcLevelWeight == other.qcLevelWeight &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            chemicalId,
            pubchemCid,
            cichemId,
            cicompId,
            casrn,
            dtxcid,
            dtxsid,
            chemblId,
            primaryName,
            systematicName,
            molFormula,
            monoisotopicMass,
            averageMass,
            smiles,
            inchikey,
            inchi,
            molfile,
            qcLevelName,
            qcLevelDescription,
            qcLevelWeight,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ChemicalDetailFullResponse{id=$id, chemicalId=$chemicalId, pubchemCid=$pubchemCid, cichemId=$cichemId, cicompId=$cicompId, casrn=$casrn, dtxcid=$dtxcid, dtxsid=$dtxsid, chemblId=$chemblId, primaryName=$primaryName, systematicName=$systematicName, molFormula=$molFormula, monoisotopicMass=$monoisotopicMass, averageMass=$averageMass, smiles=$smiles, inchikey=$inchikey, inchi=$inchi, molfile=$molfile, qcLevelName=$qcLevelName, qcLevelDescription=$qcLevelDescription, qcLevelWeight=$qcLevelWeight, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalDetailFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
