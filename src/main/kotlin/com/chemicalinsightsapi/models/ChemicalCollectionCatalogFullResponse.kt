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

/** Chemical collections data from CIIW Chemistry (cichem_views.mv_collections) */
@Serializable(with = ChemicalCollectionCatalogFullResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionCatalogFullResponse
private constructor(
    /** Database primary key for the collection */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Short name for collection */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Collection description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Number of chemicals in collection */
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Long? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** Collection reference URL */
    @SerialName("referenceUrl") @get:JvmName("referenceUrl") val referenceUrl: String? = null,
    /** Date of last metadata update */
    @SerialName("updatedAt") @get:JvmName("updatedAt") val updatedAt: @Contextual LocalDate? = null,
    /** Date of creation */
    @SerialName("createdAt") @get:JvmName("createdAt") val createdAt: @Contextual LocalDate? = null,
    /** Collection display weight (higher weight = higher importance) */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    /** Collection identifier stored in the collection_id column */
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: Long? = null,
    /** Were chemicals assigned to this collection programmatically? */
    @SerialName("isGenerated") @get:JvmName("isGenerated") val isGenerated: Boolean? = null,
    /** Date of last sync to source (either manual or programmatic) */
    @SerialName("lastSyncedAt")
    @get:JvmName("lastSyncedAt")
    val lastSyncedAt: @Contextual OffsetDateTime? = null,
    /** Display collection in the chemistry module of the CIPHER app */
    @SerialName("displayCipherChemistry")
    @get:JvmName("displayCipherChemistry")
    val displayCipherChemistry: Boolean? = null,
    /** Display collection in the exposure module of the CIPHER app */
    @SerialName("displayCipherExposure")
    @get:JvmName("displayCipherExposure")
    val displayCipherExposure: Boolean? = null,
    /** Display collection in the hazard module of the CIPHER app */
    @SerialName("displayCipherHazard")
    @get:JvmName("displayCipherHazard")
    val displayCipherHazard: Boolean? = null,
    /** Display collection in the toxicokinetics module of the CIPHER app */
    @SerialName("displayCipherTk")
    @get:JvmName("displayCipherTk")
    val displayCipherTk: Boolean? = null,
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

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun chemicalCount(chemicalCount: Long?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun referenceUrl(referenceUrl: String?): FinalStage

        fun updatedAt(updatedAt: LocalDate?): FinalStage

        fun createdAt(createdAt: LocalDate?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun collectionId(collectionId: Long?): FinalStage

        fun isGenerated(isGenerated: Boolean?): FinalStage

        fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): FinalStage

        fun displayCipherChemistry(displayCipherChemistry: Boolean?): FinalStage

        fun displayCipherExposure(displayCipherExposure: Boolean?): FinalStage

        fun displayCipherHazard(displayCipherHazard: Boolean?): FinalStage

        fun displayCipherTk(displayCipherTk: Boolean?): FinalStage

        fun build(): ChemicalCollectionCatalogFullResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var chemicalCount: Long? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null
        private var referenceUrl: String? = null
        private var updatedAt: LocalDate? = null
        private var createdAt: LocalDate? = null
        private var weight: Double? = null
        private var collectionId: Long? = null
        private var isGenerated: Boolean? = null
        private var lastSyncedAt: OffsetDateTime? = null
        private var displayCipherChemistry: Boolean? = null
        private var displayCipherExposure: Boolean? = null
        private var displayCipherHazard: Boolean? = null
        private var displayCipherTk: Boolean? = null

        constructor()

        constructor(from: ChemicalCollectionCatalogFullResponse) {
            id = from.id
            name = from.name
            description = from.description
            chemicalCount = from.chemicalCount
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            referenceUrl = from.referenceUrl
            updatedAt = from.updatedAt
            createdAt = from.createdAt
            weight = from.weight
            collectionId = from.collectionId
            isGenerated = from.isGenerated
            lastSyncedAt = from.lastSyncedAt
            displayCipherChemistry = from.displayCipherChemistry
            displayCipherExposure = from.displayCipherExposure
            displayCipherHazard = from.displayCipherHazard
            displayCipherTk = from.displayCipherTk
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun chemicalCount(chemicalCount: Long?): Builder = apply {
            this.chemicalCount = chemicalCount
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun referenceUrl(referenceUrl: String?): Builder = apply {
            this.referenceUrl = referenceUrl
        }

        override fun updatedAt(updatedAt: LocalDate?): Builder = apply {
            this.updatedAt = updatedAt
        }

        override fun createdAt(createdAt: LocalDate?): Builder = apply {
            this.createdAt = createdAt
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun collectionId(collectionId: Long?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun isGenerated(isGenerated: Boolean?): Builder = apply {
            this.isGenerated = isGenerated
        }

        override fun lastSyncedAt(lastSyncedAt: OffsetDateTime?): Builder = apply {
            this.lastSyncedAt = lastSyncedAt
        }

        override fun displayCipherChemistry(displayCipherChemistry: Boolean?): Builder = apply {
            this.displayCipherChemistry = displayCipherChemistry
        }

        override fun displayCipherExposure(displayCipherExposure: Boolean?): Builder = apply {
            this.displayCipherExposure = displayCipherExposure
        }

        override fun displayCipherHazard(displayCipherHazard: Boolean?): Builder = apply {
            this.displayCipherHazard = displayCipherHazard
        }

        override fun displayCipherTk(displayCipherTk: Boolean?): Builder = apply {
            this.displayCipherTk = displayCipherTk
        }

        override fun build(): ChemicalCollectionCatalogFullResponse =
            ChemicalCollectionCatalogFullResponse(
                id = checkNotNull(id) { "id is required" },
                name = name,
                description = description,
                chemicalCount = chemicalCount,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                referenceUrl = referenceUrl,
                updatedAt = updatedAt,
                createdAt = createdAt,
                weight = weight,
                collectionId = collectionId,
                isGenerated = isGenerated,
                lastSyncedAt = lastSyncedAt,
                displayCipherChemistry = displayCipherChemistry,
                displayCipherExposure = displayCipherExposure,
                displayCipherHazard = displayCipherHazard,
                displayCipherTk = displayCipherTk,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionCatalogFullResponse &&
                id == other.id &&
                name == other.name &&
                description == other.description &&
                chemicalCount == other.chemicalCount &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                referenceUrl == other.referenceUrl &&
                updatedAt == other.updatedAt &&
                createdAt == other.createdAt &&
                weight == other.weight &&
                collectionId == other.collectionId &&
                isGenerated == other.isGenerated &&
                lastSyncedAt == other.lastSyncedAt &&
                displayCipherChemistry == other.displayCipherChemistry &&
                displayCipherExposure == other.displayCipherExposure &&
                displayCipherHazard == other.displayCipherHazard &&
                displayCipherTk == other.displayCipherTk)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            name,
            description,
            chemicalCount,
            exportDate,
            dataVersion,
            referenceUrl,
            updatedAt,
            createdAt,
            weight,
            collectionId,
            isGenerated,
            lastSyncedAt,
            displayCipherChemistry,
            displayCipherExposure,
            displayCipherHazard,
            displayCipherTk,
        )

    override fun toString(): String =
        "ChemicalCollectionCatalogFullResponse{id=$id, name=$name, description=$description, chemicalCount=$chemicalCount, exportDate=$exportDate, dataVersion=$dataVersion, referenceUrl=$referenceUrl, updatedAt=$updatedAt, createdAt=$createdAt, weight=$weight, collectionId=$collectionId, isGenerated=$isGenerated, lastSyncedAt=$lastSyncedAt, displayCipherChemistry=$displayCipherChemistry, displayCipherExposure=$displayCipherExposure, displayCipherHazard=$displayCipherHazard, displayCipherTk=$displayCipherTk, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionCatalogFullResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
