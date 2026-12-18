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

/** In vitro measurements of toxicokinetic properties (including metadata). */
@Serializable(with = InVitroTkFullResponse.Serializer::class)
@KeepGeneratedSerializer
class InVitroTkFullResponse
private constructor(
    /** Internal chemical identifier used by Chemical Insights. */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Citation text for the reference for the in vitro data. */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** PubMed ID (PMID) of the reference for the in vitro data, if available. */
    @SerialName("pmid") @get:JvmName("pmid") val pmid: String? = null,
    /** Digital Object Identifier (DOI) of the reference for the in vitro data, if available. */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Description of the parameter (e.g. Clint, fup, Caco-2 permeability). */
    @SerialName("invitrotkParameter")
    @get:JvmName("invitrotkParameter")
    val invitrotkParameter: String? = null,
    /** Whether the value is a measurement or a prediction. */
    @SerialName("invitrotkType") @get:JvmName("invitrotkType") val invitrotkType: String? = null,
    /** Value of the parameter. */
    @SerialName("invitrotkValue") @get:JvmName("invitrotkValue") val invitrotkValue: Double? = null,
    /** Units of the parameter value. */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Species for which the measurement was made. */
    @SerialName("species") @get:JvmName("species") val species: String? = null,
    /** Date this materialized view was refreshed/exported. */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Semantic version of the data contract for this materialized view. */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun reference(reference: String?): FinalStage

        fun pmid(pmid: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun invitrotkParameter(invitrotkParameter: String?): FinalStage

        fun invitrotkType(invitrotkType: String?): FinalStage

        fun invitrotkValue(invitrotkValue: Double?): FinalStage

        fun units(units: String?): FinalStage

        fun species(species: String?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): InVitroTkFullResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var reference: String? = null
        private var pmid: String? = null
        private var doi: String? = null
        private var invitrotkParameter: String? = null
        private var invitrotkType: String? = null
        private var invitrotkValue: Double? = null
        private var units: String? = null
        private var species: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: InVitroTkFullResponse) {
            cichemId = from.cichemId
            reference = from.reference
            pmid = from.pmid
            doi = from.doi
            invitrotkParameter = from.invitrotkParameter
            invitrotkType = from.invitrotkType
            invitrotkValue = from.invitrotkValue
            units = from.units
            species = from.species
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun pmid(pmid: String?): Builder = apply { this.pmid = pmid }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun invitrotkParameter(invitrotkParameter: String?): Builder = apply {
            this.invitrotkParameter = invitrotkParameter
        }

        override fun invitrotkType(invitrotkType: String?): Builder = apply {
            this.invitrotkType = invitrotkType
        }

        override fun invitrotkValue(invitrotkValue: Double?): Builder = apply {
            this.invitrotkValue = invitrotkValue
        }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun species(species: String?): Builder = apply { this.species = species }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): InVitroTkFullResponse =
            InVitroTkFullResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                reference = reference,
                pmid = pmid,
                doi = doi,
                invitrotkParameter = invitrotkParameter,
                invitrotkType = invitrotkType,
                invitrotkValue = invitrotkValue,
                units = units,
                species = species,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InVitroTkFullResponse &&
                cichemId == other.cichemId &&
                reference == other.reference &&
                pmid == other.pmid &&
                doi == other.doi &&
                invitrotkParameter == other.invitrotkParameter &&
                invitrotkType == other.invitrotkType &&
                invitrotkValue == other.invitrotkValue &&
                units == other.units &&
                species == other.species &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            reference,
            pmid,
            doi,
            invitrotkParameter,
            invitrotkType,
            invitrotkValue,
            units,
            species,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "InVitroTkFullResponse{cichemId=$cichemId, reference=$reference, pmid=$pmid, doi=$doi, invitrotkParameter=$invitrotkParameter, invitrotkType=$invitrotkType, invitrotkValue=$invitrotkValue, units=$units, species=$species, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<InVitroTkFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
