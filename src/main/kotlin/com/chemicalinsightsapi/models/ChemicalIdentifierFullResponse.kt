package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Extended chemical identifier data from CIIW chemistry (cichem_views.mv_chemical_identifiers) */
@Serializable(with = ChemicalIdentifierFullResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalIdentifierFullResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Database ID for chemical (internal, FK to mv_chemical_compounds.id) */
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Long? = null,
    /** Name of identifier type (e.g., DTXSID, DTXCID, PubChem CID) */
    @SerialName("typeName") @get:JvmName("typeName") val typeName: String? = null,
    /** Description of identifier type */
    @SerialName("typeDescription")
    @get:JvmName("typeDescription")
    val typeDescription: String? = null,
    /** Sort order of identifier type (ascending, lower first) */
    @SerialName("typeSortOrder") @get:JvmName("typeSortOrder") val typeSortOrder: Int? = null,
    /** Display value in header links */
    @SerialName("displayInHeaderLinks")
    @get:JvmName("displayInHeaderLinks")
    val displayInHeaderLinks: Boolean? = null,
    /** Display value in synonyms list */
    @SerialName("displayInSynonymsList")
    @get:JvmName("displayInSynonymsList")
    val displayInSynonymsList: Boolean? = null,
    /** Display value as an individual entry in the identifiers widget */
    @SerialName("displayAsIndividual")
    @get:JvmName("displayAsIndividual")
    val displayAsIndividual: Boolean? = null,
    /** Chemical identifier value */
    @SerialName("value") @get:JvmName("value") val value: String? = null,
    /** The substituted URL for this identifier */
    @SerialName("url") @get:JvmName("url") val url: String? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "full"

    interface IdStage {
        fun id(id: Long): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun chemicalId(chemicalId: Long?): FinalStage

        fun typeName(typeName: String?): FinalStage

        fun typeDescription(typeDescription: String?): FinalStage

        fun typeSortOrder(typeSortOrder: Int?): FinalStage

        fun displayInHeaderLinks(displayInHeaderLinks: Boolean?): FinalStage

        fun displayInSynonymsList(displayInSynonymsList: Boolean?): FinalStage

        fun displayAsIndividual(displayAsIndividual: Boolean?): FinalStage

        fun value(value: String?): FinalStage

        fun url(url: String?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ChemicalIdentifierFullResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var chemicalId: Long? = null
        private var typeName: String? = null
        private var typeDescription: String? = null
        private var typeSortOrder: Int? = null
        private var displayInHeaderLinks: Boolean? = null
        private var displayInSynonymsList: Boolean? = null
        private var displayAsIndividual: Boolean? = null
        private var value: String? = null
        private var url: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ChemicalIdentifierFullResponse) {
            id = from.id
            chemicalId = from.chemicalId
            typeName = from.typeName
            typeDescription = from.typeDescription
            typeSortOrder = from.typeSortOrder
            displayInHeaderLinks = from.displayInHeaderLinks
            displayInSynonymsList = from.displayInSynonymsList
            displayAsIndividual = from.displayAsIndividual
            value = from.value
            url = from.url
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun chemicalId(chemicalId: Long?): Builder = apply { this.chemicalId = chemicalId }

        override fun typeName(typeName: String?): Builder = apply { this.typeName = typeName }

        override fun typeDescription(typeDescription: String?): Builder = apply {
            this.typeDescription = typeDescription
        }

        override fun typeSortOrder(typeSortOrder: Int?): Builder = apply {
            this.typeSortOrder = typeSortOrder
        }

        override fun displayInHeaderLinks(displayInHeaderLinks: Boolean?): Builder = apply {
            this.displayInHeaderLinks = displayInHeaderLinks
        }

        override fun displayInSynonymsList(displayInSynonymsList: Boolean?): Builder = apply {
            this.displayInSynonymsList = displayInSynonymsList
        }

        override fun displayAsIndividual(displayAsIndividual: Boolean?): Builder = apply {
            this.displayAsIndividual = displayAsIndividual
        }

        override fun value(value: String?): Builder = apply { this.value = value }

        override fun url(url: String?): Builder = apply { this.url = url }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ChemicalIdentifierFullResponse =
            ChemicalIdentifierFullResponse(
                id = checkNotNull(id) { "id is required" },
                chemicalId = chemicalId,
                typeName = typeName,
                typeDescription = typeDescription,
                typeSortOrder = typeSortOrder,
                displayInHeaderLinks = displayInHeaderLinks,
                displayInSynonymsList = displayInSynonymsList,
                displayAsIndividual = displayAsIndividual,
                value = value,
                url = url,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalIdentifierFullResponse &&
                id == other.id &&
                chemicalId == other.chemicalId &&
                typeName == other.typeName &&
                typeDescription == other.typeDescription &&
                typeSortOrder == other.typeSortOrder &&
                displayInHeaderLinks == other.displayInHeaderLinks &&
                displayInSynonymsList == other.displayInSynonymsList &&
                displayAsIndividual == other.displayAsIndividual &&
                value == other.value &&
                url == other.url &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            chemicalId,
            typeName,
            typeDescription,
            typeSortOrder,
            displayInHeaderLinks,
            displayInSynonymsList,
            displayAsIndividual,
            value,
            url,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ChemicalIdentifierFullResponse{id=$id, chemicalId=$chemicalId, typeName=$typeName, typeDescription=$typeDescription, typeSortOrder=$typeSortOrder, displayInHeaderLinks=$displayInHeaderLinks, displayInSynonymsList=$displayInSynonymsList, displayAsIndividual=$displayAsIndividual, value=$value, url=$url, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalIdentifierFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
