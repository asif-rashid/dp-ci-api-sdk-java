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
 * Collection-chemical link from cichem_views.mv_collection_chemicals enriched with chemical details
 * (chemicaldetails projection). Junction table for collection-chemical relationships from CIIW
 * Chemistry
 */
@Serializable(with = CollectionChemicalDetailsResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalDetailsResponse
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
    /** Database ID for chemical (internal), from the chemical details */
    @SerialName("chemicalIdentifierId")
    @get:JvmName("chemicalIdentifierId")
    val chemicalIdentifierId: Int? = null,
    /** Primary name of the chemical */
    @SerialName("chemicalPrimaryName")
    @get:JvmName("chemicalPrimaryName")
    val chemicalPrimaryName: String? = null,
    /** CAS Registry Number of the chemical */
    @SerialName("chemicalCasrn") @get:JvmName("chemicalCasrn") val chemicalCasrn: String? = null,
    /** Formatted checksum string ID for chemical */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "chemicaldetails"

    interface IdStage {
        fun id(id: Long): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun collectionId(collectionId: Long?): FinalStage

        fun chemicalId(chemicalId: Long?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun chemicalIdentifierId(chemicalIdentifierId: Int?): FinalStage

        fun chemicalPrimaryName(chemicalPrimaryName: String?): FinalStage

        fun chemicalCasrn(chemicalCasrn: String?): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun build(): CollectionChemicalDetailsResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, CichemIdStage, FinalStage {
        private var id: Long? = null
        private var collectionId: Long? = null
        private var chemicalId: Long? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null
        private var chemicalIdentifierId: Int? = null
        private var chemicalPrimaryName: String? = null
        private var chemicalCasrn: String? = null
        private var cichemId: String? = null

        constructor()

        constructor(from: CollectionChemicalDetailsResponse) {
            id = from.id
            collectionId = from.collectionId
            chemicalId = from.chemicalId
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            chemicalIdentifierId = from.chemicalIdentifierId
            chemicalPrimaryName = from.chemicalPrimaryName
            chemicalCasrn = from.chemicalCasrn
            cichemId = from.cichemId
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

        override fun chemicalIdentifierId(chemicalIdentifierId: Int?): Builder = apply {
            this.chemicalIdentifierId = chemicalIdentifierId
        }

        override fun chemicalPrimaryName(chemicalPrimaryName: String?): Builder = apply {
            this.chemicalPrimaryName = chemicalPrimaryName
        }

        override fun chemicalCasrn(chemicalCasrn: String?): Builder = apply {
            this.chemicalCasrn = chemicalCasrn
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): CollectionChemicalDetailsResponse =
            CollectionChemicalDetailsResponse(
                id = checkNotNull(id) { "id is required" },
                collectionId = collectionId,
                chemicalId = chemicalId,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                chemicalIdentifierId = chemicalIdentifierId,
                chemicalPrimaryName = chemicalPrimaryName,
                chemicalCasrn = chemicalCasrn,
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalDetailsResponse &&
                id == other.id &&
                collectionId == other.collectionId &&
                chemicalId == other.chemicalId &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                chemicalIdentifierId == other.chemicalIdentifierId &&
                chemicalPrimaryName == other.chemicalPrimaryName &&
                chemicalCasrn == other.chemicalCasrn &&
                cichemId == other.cichemId)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            collectionId,
            chemicalId,
            exportDate,
            dataVersion,
            chemicalIdentifierId,
            chemicalPrimaryName,
            chemicalCasrn,
            cichemId,
        )

    override fun toString(): String =
        "CollectionChemicalDetailsResponse{id=$id, collectionId=$collectionId, chemicalId=$chemicalId, exportDate=$exportDate, dataVersion=$dataVersion, chemicalIdentifierId=$chemicalIdentifierId, chemicalPrimaryName=$chemicalPrimaryName, chemicalCasrn=$chemicalCasrn, cichemId=$cichemId, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalDetailsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
