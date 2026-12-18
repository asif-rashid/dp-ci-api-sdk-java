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

/**
 * Collection-chemical link from cichem_views.mv_collection_chemicals (full projection). Junction
 * table for collection-chemical relationships from CIIW Chemistry
 */
@Serializable(with = CollectionChemicalFullResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalFullResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Database ID for collection (FK to mv_collections.id) */
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: Long? = null,
    /** Database ID for chemical (FK to mv_chemical_compounds.id) */
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Long? = null,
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

        fun collectionId(collectionId: Long?): FinalStage

        fun chemicalId(chemicalId: Long?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): CollectionChemicalFullResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var collectionId: Long? = null
        private var chemicalId: Long? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: CollectionChemicalFullResponse) {
            id = from.id
            collectionId = from.collectionId
            chemicalId = from.chemicalId
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun collectionId(collectionId: Long?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun chemicalId(chemicalId: Long?): Builder = apply { this.chemicalId = chemicalId }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): CollectionChemicalFullResponse =
            CollectionChemicalFullResponse(
                id = checkNotNull(id) { "id is required" },
                collectionId = collectionId,
                chemicalId = chemicalId,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalFullResponse &&
                id == other.id &&
                collectionId == other.collectionId &&
                chemicalId == other.chemicalId &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, collectionId, chemicalId, exportDate, dataVersion)

    override fun toString(): String =
        "CollectionChemicalFullResponse{id=$id, collectionId=$collectionId, chemicalId=$chemicalId, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
