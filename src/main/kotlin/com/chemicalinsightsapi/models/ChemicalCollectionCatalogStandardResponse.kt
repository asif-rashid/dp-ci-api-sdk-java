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

/** Chemical collections data from CIIW Chemistry (cichem_views.mv_collections) */
@Serializable(with = ChemicalCollectionCatalogStandardResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionCatalogStandardResponse
private constructor(
    /** Database primary key for the collection */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Short name for collection */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Collection description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Number of chemicals in collection */
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Long? = null,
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
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "standard"

    interface IdStage {
        fun id(id: Long): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun chemicalCount(chemicalCount: Long?): FinalStage

        fun referenceUrl(referenceUrl: String?): FinalStage

        fun updatedAt(updatedAt: LocalDate?): FinalStage

        fun createdAt(createdAt: LocalDate?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun collectionId(collectionId: Long?): FinalStage

        fun build(): ChemicalCollectionCatalogStandardResponse
    }

    private class Builder : IdStage, FinalStage {
        private var id: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var chemicalCount: Long? = null
        private var referenceUrl: String? = null
        private var updatedAt: LocalDate? = null
        private var createdAt: LocalDate? = null
        private var weight: Double? = null
        private var collectionId: Long? = null

        constructor()

        constructor(from: ChemicalCollectionCatalogStandardResponse) {
            id = from.id
            name = from.name
            description = from.description
            chemicalCount = from.chemicalCount
            referenceUrl = from.referenceUrl
            updatedAt = from.updatedAt
            createdAt = from.createdAt
            weight = from.weight
            collectionId = from.collectionId
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun chemicalCount(chemicalCount: Long?): Builder = apply {
            this.chemicalCount = chemicalCount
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

        override fun build(): ChemicalCollectionCatalogStandardResponse =
            ChemicalCollectionCatalogStandardResponse(
                id = checkNotNull(id) { "id is required" },
                name = name,
                description = description,
                chemicalCount = chemicalCount,
                referenceUrl = referenceUrl,
                updatedAt = updatedAt,
                createdAt = createdAt,
                weight = weight,
                collectionId = collectionId,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionCatalogStandardResponse &&
                id == other.id &&
                name == other.name &&
                description == other.description &&
                chemicalCount == other.chemicalCount &&
                referenceUrl == other.referenceUrl &&
                updatedAt == other.updatedAt &&
                createdAt == other.createdAt &&
                weight == other.weight &&
                collectionId == other.collectionId)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            name,
            description,
            chemicalCount,
            referenceUrl,
            updatedAt,
            createdAt,
            weight,
            collectionId,
        )

    override fun toString(): String =
        "ChemicalCollectionCatalogStandardResponse{id=$id, name=$name, description=$description, chemicalCount=$chemicalCount, referenceUrl=$referenceUrl, updatedAt=$updatedAt, createdAt=$createdAt, weight=$weight, collectionId=$collectionId, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionCatalogStandardResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
