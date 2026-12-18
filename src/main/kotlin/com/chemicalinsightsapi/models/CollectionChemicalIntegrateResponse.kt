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

/**
 * Chemical summary row for integrating a collection's chemicals, drawn from the chemical details
 * data
 */
@Serializable(with = CollectionChemicalIntegrateResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalIntegrateResponse
private constructor(
    /** Database ID for chemical (internal) */
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Int? = null,
    /** PubChem compound identifier (CID) */
    @SerialName("pubchemCid") @get:JvmName("pubchemCid") val pubchemCid: Int? = null,
    /** Formatted checksum string ID for chemical */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier (DTXSID) */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Primary name of the chemical */
    @SerialName("primaryName") @get:JvmName("primaryName") val primaryName: String? = null,
    /** CAS Registry Number of the chemical */
    @SerialName("casrn") @get:JvmName("casrn") val casrn: String,
    /** Systematic name of the compound (nullable) */
    @SerialName("systematicName") @get:JvmName("systematicName") val systematicName: String? = null,
    /** InChIKey of the compound (nullable) */
    @SerialName("inchikey") @get:JvmName("inchikey") val inchikey: String? = null,
    /** SMILES representation of the compound (nullable) */
    @SerialName("smiles") @get:JvmName("smiles") val smiles: String? = null,
    /** QC level name for the chemical */
    @SerialName("qcLevelName") @get:JvmName("qcLevelName") val qcLevelName: String? = null,
    /** QC level description for the chemical */
    @SerialName("qcLevelDescription")
    @get:JvmName("qcLevelDescription")
    val qcLevelDescription: String? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): CasrnStage
    }

    interface CasrnStage {
        fun casrn(casrn: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun chemicalId(chemicalId: Int?): FinalStage

        fun pubchemCid(pubchemCid: Int?): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun primaryName(primaryName: String?): FinalStage

        fun casrn(casrn: String): FinalStage

        fun systematicName(systematicName: String?): FinalStage

        fun inchikey(inchikey: String?): FinalStage

        fun smiles(smiles: String?): FinalStage

        fun qcLevelName(qcLevelName: String?): FinalStage

        fun qcLevelDescription(qcLevelDescription: String?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): CollectionChemicalIntegrateResponse
    }

    private class Builder :
        CichemIdStage, DtxsidStage, CasrnStage, ExportDateStage, DataVersionStage, FinalStage {
        private var chemicalId: Int? = null
        private var pubchemCid: Int? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var primaryName: String? = null
        private var casrn: String? = null
        private var systematicName: String? = null
        private var inchikey: String? = null
        private var smiles: String? = null
        private var qcLevelName: String? = null
        private var qcLevelDescription: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: CollectionChemicalIntegrateResponse) {
            chemicalId = from.chemicalId
            pubchemCid = from.pubchemCid
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            primaryName = from.primaryName
            casrn = from.casrn
            systematicName = from.systematicName
            inchikey = from.inchikey
            smiles = from.smiles
            qcLevelName = from.qcLevelName
            qcLevelDescription = from.qcLevelDescription
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun chemicalId(chemicalId: Int?): Builder = apply { this.chemicalId = chemicalId }

        override fun pubchemCid(pubchemCid: Int?): Builder = apply { this.pubchemCid = pubchemCid }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun primaryName(primaryName: String?): Builder = apply {
            this.primaryName = primaryName
        }

        override fun casrn(casrn: String): Builder = apply { this.casrn = casrn }

        override fun systematicName(systematicName: String?): Builder = apply {
            this.systematicName = systematicName
        }

        override fun inchikey(inchikey: String?): Builder = apply { this.inchikey = inchikey }

        override fun smiles(smiles: String?): Builder = apply { this.smiles = smiles }

        override fun qcLevelName(qcLevelName: String?): Builder = apply {
            this.qcLevelName = qcLevelName
        }

        override fun qcLevelDescription(qcLevelDescription: String?): Builder = apply {
            this.qcLevelDescription = qcLevelDescription
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): CollectionChemicalIntegrateResponse =
            CollectionChemicalIntegrateResponse(
                chemicalId = chemicalId,
                pubchemCid = pubchemCid,
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                primaryName = primaryName,
                casrn = checkNotNull(casrn) { "casrn is required" },
                systematicName = systematicName,
                inchikey = inchikey,
                smiles = smiles,
                qcLevelName = qcLevelName,
                qcLevelDescription = qcLevelDescription,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalIntegrateResponse &&
                chemicalId == other.chemicalId &&
                pubchemCid == other.pubchemCid &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                primaryName == other.primaryName &&
                casrn == other.casrn &&
                systematicName == other.systematicName &&
                inchikey == other.inchikey &&
                smiles == other.smiles &&
                qcLevelName == other.qcLevelName &&
                qcLevelDescription == other.qcLevelDescription &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            chemicalId,
            pubchemCid,
            cichemId,
            dtxsid,
            primaryName,
            casrn,
            systematicName,
            inchikey,
            smiles,
            qcLevelName,
            qcLevelDescription,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "CollectionChemicalIntegrateResponse{chemicalId=$chemicalId, pubchemCid=$pubchemCid, cichemId=$cichemId, dtxsid=$dtxsid, primaryName=$primaryName, casrn=$casrn, systematicName=$systematicName, inchikey=$inchikey, smiles=$smiles, qcLevelName=$qcLevelName, qcLevelDescription=$qcLevelDescription, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalIntegrateResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
