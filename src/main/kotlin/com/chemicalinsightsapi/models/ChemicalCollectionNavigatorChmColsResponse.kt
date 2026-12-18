package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Chemistry navigator collection (cipher-chm-cols projection) from cichem_views.mv_collections with
 * its collection tags
 */
@Serializable(with = ChemicalCollectionNavigatorChmColsResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionNavigatorChmColsResponse
private constructor(
    /** Database primary key for the collection */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Collection identifier stored in the collection_id column */
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: Long? = null,
    /** Short name for collection */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Collection description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Number of chemicals in collection */
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Long? = null,
    /**
     * Semicolon-separated names of the collection's domain tags (types), ordered by tag weight
     * descending then name; null if the collection has none
     */
    @SerialName("collectionTypes")
    @get:JvmName("collectionTypes")
    val collectionTypes: String? = null,
    /** Date of last metadata update */
    @SerialName("updatedAt") @get:JvmName("updatedAt") val updatedAt: @Contextual LocalDate? = null,
    /** Collection display weight (higher weight = higher importance) */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    /** Date of last sync to source (either manual or programmatic) */
    @SerialName("lastSyncedAt")
    @get:JvmName("lastSyncedAt")
    val lastSyncedAt: @Contextual OffsetDateTime? = null,
    /** Collection reference URL */
    @SerialName("referenceUrl") @get:JvmName("referenceUrl") val referenceUrl: String? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-chm-cols"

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

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun chemicalCount(chemicalCount: Long?): FinalStage

        fun collectionTypes(collectionTypes: String?): FinalStage

        fun updatedAt(updatedAt: LocalDate?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): FinalStage

        fun referenceUrl(referenceUrl: String?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ChemicalCollectionNavigatorChmColsResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var collectionId: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var chemicalCount: Long? = null
        private var collectionTypes: String? = null
        private var updatedAt: LocalDate? = null
        private var weight: Double? = null
        private var lastSyncedAt: OffsetDateTime? = null
        private var referenceUrl: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ChemicalCollectionNavigatorChmColsResponse) {
            id = from.id
            collectionId = from.collectionId
            name = from.name
            description = from.description
            chemicalCount = from.chemicalCount
            collectionTypes = from.collectionTypes
            updatedAt = from.updatedAt
            weight = from.weight
            lastSyncedAt = from.lastSyncedAt
            referenceUrl = from.referenceUrl
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun collectionId(collectionId: Long?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun chemicalCount(chemicalCount: Long?): Builder = apply {
            this.chemicalCount = chemicalCount
        }

        override fun collectionTypes(collectionTypes: String?): Builder = apply {
            this.collectionTypes = collectionTypes
        }

        override fun updatedAt(updatedAt: LocalDate?): Builder = apply {
            this.updatedAt = updatedAt
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): Builder = apply {
            this.lastSyncedAt = lastSyncedAt
        }

        override fun referenceUrl(referenceUrl: String?): Builder = apply {
            this.referenceUrl = referenceUrl
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ChemicalCollectionNavigatorChmColsResponse =
            ChemicalCollectionNavigatorChmColsResponse(
                id = checkNotNull(id) { "id is required" },
                collectionId = collectionId,
                name = name,
                description = description,
                chemicalCount = chemicalCount,
                collectionTypes = collectionTypes,
                updatedAt = updatedAt,
                weight = weight,
                lastSyncedAt = lastSyncedAt,
                referenceUrl = referenceUrl,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionNavigatorChmColsResponse &&
                id == other.id &&
                collectionId == other.collectionId &&
                name == other.name &&
                description == other.description &&
                chemicalCount == other.chemicalCount &&
                collectionTypes == other.collectionTypes &&
                updatedAt == other.updatedAt &&
                weight == other.weight &&
                lastSyncedAt == other.lastSyncedAt &&
                referenceUrl == other.referenceUrl &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            collectionId,
            name,
            description,
            chemicalCount,
            collectionTypes,
            updatedAt,
            weight,
            lastSyncedAt,
            referenceUrl,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ChemicalCollectionNavigatorChmColsResponse{id=$id, collectionId=$collectionId, name=$name, description=$description, chemicalCount=$chemicalCount, collectionTypes=$collectionTypes, updatedAt=$updatedAt, weight=$weight, lastSyncedAt=$lastSyncedAt, referenceUrl=$referenceUrl, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionNavigatorChmColsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
