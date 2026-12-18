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

/** Predicted exposure pathway probabilities from the SEEM framework for chemicals */
@Serializable(with = IntakePathwayFullResponse.Serializer::class)
@KeepGeneratedSerializer
class IntakePathwayFullResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** EPA DSSTox Substance Identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Probability of dietary pathway from SEEM framework */
    @SerialName("probabilityDietary")
    @get:JvmName("probabilityDietary")
    val probabilityDietary: String? = null,
    /** Probability of residential/consumer pathway from SEEM framework */
    @SerialName("probabilityResidential")
    @get:JvmName("probabilityResidential")
    val probabilityResidential: String? = null,
    /** Probability of far field pesticide pathway from SEEM framework */
    @SerialName("probabilityFfpesticide")
    @get:JvmName("probabilityFfpesticide")
    val probabilityFfpesticide: String? = null,
    /** Probability of industrial pathway from SEEM framework */
    @SerialName("probabilityIndustrial")
    @get:JvmName("probabilityIndustrial")
    val probabilityIndustrial: String? = null,
    /** Publication associated with prediction */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** DOI of publication */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Date exported from database */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): CichemIdStage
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

        fun dtxsid(dtxsid: String): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun probabilityDietary(probabilityDietary: String?): FinalStage

        fun probabilityResidential(probabilityResidential: String?): FinalStage

        fun probabilityFfpesticide(probabilityFfpesticide: String?): FinalStage

        fun probabilityIndustrial(probabilityIndustrial: String?): FinalStage

        fun reference(reference: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): IntakePathwayFullResponse
    }

    private class Builder :
        IdStage, DtxsidStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var dtxsid: String? = null
        private var cichemId: String? = null
        private var probabilityDietary: String? = null
        private var probabilityResidential: String? = null
        private var probabilityFfpesticide: String? = null
        private var probabilityIndustrial: String? = null
        private var reference: String? = null
        private var doi: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: IntakePathwayFullResponse) {
            id = from.id
            dtxsid = from.dtxsid
            cichemId = from.cichemId
            probabilityDietary = from.probabilityDietary
            probabilityResidential = from.probabilityResidential
            probabilityFfpesticide = from.probabilityFfpesticide
            probabilityIndustrial = from.probabilityIndustrial
            reference = from.reference
            doi = from.doi
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun probabilityDietary(probabilityDietary: String?): Builder = apply {
            this.probabilityDietary = probabilityDietary
        }

        override fun probabilityResidential(probabilityResidential: String?): Builder = apply {
            this.probabilityResidential = probabilityResidential
        }

        override fun probabilityFfpesticide(probabilityFfpesticide: String?): Builder = apply {
            this.probabilityFfpesticide = probabilityFfpesticide
        }

        override fun probabilityIndustrial(probabilityIndustrial: String?): Builder = apply {
            this.probabilityIndustrial = probabilityIndustrial
        }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): IntakePathwayFullResponse =
            IntakePathwayFullResponse(
                id = checkNotNull(id) { "id is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                probabilityDietary = probabilityDietary,
                probabilityResidential = probabilityResidential,
                probabilityFfpesticide = probabilityFfpesticide,
                probabilityIndustrial = probabilityIndustrial,
                reference = reference,
                doi = doi,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePathwayFullResponse &&
                id == other.id &&
                dtxsid == other.dtxsid &&
                cichemId == other.cichemId &&
                probabilityDietary == other.probabilityDietary &&
                probabilityResidential == other.probabilityResidential &&
                probabilityFfpesticide == other.probabilityFfpesticide &&
                probabilityIndustrial == other.probabilityIndustrial &&
                reference == other.reference &&
                doi == other.doi &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            dtxsid,
            cichemId,
            probabilityDietary,
            probabilityResidential,
            probabilityFfpesticide,
            probabilityIndustrial,
            reference,
            doi,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "IntakePathwayFullResponse{id=$id, dtxsid=$dtxsid, cichemId=$cichemId, probabilityDietary=$probabilityDietary, probabilityResidential=$probabilityResidential, probabilityFfpesticide=$probabilityFfpesticide, probabilityIndustrial=$probabilityIndustrial, reference=$reference, doi=$doi, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IntakePathwayFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
