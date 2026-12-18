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

/** Collection containing the chemical, for the chemistry navigator (cipher-chm-cols projection) */
@Serializable(with = CollectionChemicalNavigatorChmColsResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalNavigatorChmColsResponse
private constructor(
    /** Database ID for collection */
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
    /** Collection reference URL */
    @SerialName("referenceUrl") @get:JvmName("referenceUrl") val referenceUrl: String? = null,
    /** Date of last sync to source (either manual or programmatic) */
    @SerialName("lastSyncedAt")
    @get:JvmName("lastSyncedAt")
    val lastSyncedAt: @Contextual OffsetDateTime? = null,
    /** Collection display weight (higher weight = higher importance) */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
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

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun collectionId(collectionId: Long?): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun chemicalCount(chemicalCount: Long?): FinalStage

        fun collectionTypes(collectionTypes: String?): FinalStage

        fun updatedAt(updatedAt: LocalDate?): FinalStage

        fun referenceUrl(referenceUrl: String?): FinalStage

        fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): CollectionChemicalNavigatorChmColsResponse
    }

    private class Builder : ExportDateStage, DataVersionStage, FinalStage {
        private var collectionId: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var chemicalCount: Long? = null
        private var collectionTypes: String? = null
        private var updatedAt: LocalDate? = null
        private var referenceUrl: String? = null
        private var lastSyncedAt: OffsetDateTime? = null
        private var weight: Double? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: CollectionChemicalNavigatorChmColsResponse) {
            collectionId = from.collectionId
            name = from.name
            description = from.description
            chemicalCount = from.chemicalCount
            collectionTypes = from.collectionTypes
            updatedAt = from.updatedAt
            referenceUrl = from.referenceUrl
            lastSyncedAt = from.lastSyncedAt
            weight = from.weight
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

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

        override fun referenceUrl(referenceUrl: String?): Builder = apply {
            this.referenceUrl = referenceUrl
        }

        override fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): Builder = apply {
            this.lastSyncedAt = lastSyncedAt
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): CollectionChemicalNavigatorChmColsResponse =
            CollectionChemicalNavigatorChmColsResponse(
                collectionId = collectionId,
                name = name,
                description = description,
                chemicalCount = chemicalCount,
                collectionTypes = collectionTypes,
                updatedAt = updatedAt,
                referenceUrl = referenceUrl,
                lastSyncedAt = lastSyncedAt,
                weight = weight,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalNavigatorChmColsResponse &&
                collectionId == other.collectionId &&
                name == other.name &&
                description == other.description &&
                chemicalCount == other.chemicalCount &&
                collectionTypes == other.collectionTypes &&
                updatedAt == other.updatedAt &&
                referenceUrl == other.referenceUrl &&
                lastSyncedAt == other.lastSyncedAt &&
                weight == other.weight &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            collectionId,
            name,
            description,
            chemicalCount,
            collectionTypes,
            updatedAt,
            referenceUrl,
            lastSyncedAt,
            weight,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "CollectionChemicalNavigatorChmColsResponse{collectionId=$collectionId, name=$name, description=$description, chemicalCount=$chemicalCount, collectionTypes=$collectionTypes, updatedAt=$updatedAt, referenceUrl=$referenceUrl, lastSyncedAt=$lastSyncedAt, weight=$weight, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalNavigatorChmColsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
