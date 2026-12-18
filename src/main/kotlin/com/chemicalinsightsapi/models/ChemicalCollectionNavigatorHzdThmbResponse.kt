package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Hazard thumbnail data-domain summary collection (cipher-hzd-thmb projection). Chemical
 * collections summarizing the chemical coverage in each data domain (i.e. exposure, toxicokinetics,
 * hazard, risk).
 */
@Serializable(with = ChemicalCollectionNavigatorHzdThmbResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionNavigatorHzdThmbResponse
private constructor(
    /** Database primary key for the data-domain summary collection */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Collection identifier stored in the collection_id column */
    @SerialName("collectionId") @get:JvmName("collectionId") val collectionId: Long? = null,
    /** Collection weight (higher weight = higher priority) */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    /** Collection description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Number of chemicals in collection */
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Int? = null,
    /** Short name for collection */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * Subdomain within the larger data domain; same value as subdomain, retained for backward
     * compatibility
     */
    @SerialName("subgroup") @get:JvmName("subgroup") val subgroup: String? = null,
    /**
     * Indicates a subdomain within the larger data domain (e.g. in vivo vs. in vitro hazard
     * information)
     */
    @SerialName("subdomain") @get:JvmName("subdomain") val subdomain: String? = null,
    /** Number of chemicals in the subdomain */
    @SerialName("subdomainCount") @get:JvmName("subdomainCount") val subdomainCount: Int? = null,
    /** Number of chemicals in the full data domain */
    @SerialName("totalCount") @get:JvmName("totalCount") val totalCount: Int? = null,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-hzd-thmb"

    interface IdStage {
        fun id(id: Long): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun collectionId(collectionId: Long?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun description(description: String?): FinalStage

        fun chemicalCount(chemicalCount: Int?): FinalStage

        fun name(name: String?): FinalStage

        fun subgroup(subgroup: String?): FinalStage

        fun subdomain(subdomain: String?): FinalStage

        fun subdomainCount(subdomainCount: Int?): FinalStage

        fun totalCount(totalCount: Int?): FinalStage

        fun build(): ChemicalCollectionNavigatorHzdThmbResponse
    }

    private class Builder : IdStage, FinalStage {
        private var id: Long? = null
        private var collectionId: Long? = null
        private var weight: Double? = null
        private var description: String? = null
        private var chemicalCount: Int? = null
        private var name: String? = null
        private var subgroup: String? = null
        private var subdomain: String? = null
        private var subdomainCount: Int? = null
        private var totalCount: Int? = null

        constructor()

        constructor(from: ChemicalCollectionNavigatorHzdThmbResponse) {
            id = from.id
            collectionId = from.collectionId
            weight = from.weight
            description = from.description
            chemicalCount = from.chemicalCount
            name = from.name
            subgroup = from.subgroup
            subdomain = from.subdomain
            subdomainCount = from.subdomainCount
            totalCount = from.totalCount
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun collectionId(collectionId: Long?): Builder = apply {
            this.collectionId = collectionId
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun chemicalCount(chemicalCount: Int?): Builder = apply {
            this.chemicalCount = chemicalCount
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun subgroup(subgroup: String?): Builder = apply { this.subgroup = subgroup }

        override fun subdomain(subdomain: String?): Builder = apply { this.subdomain = subdomain }

        override fun subdomainCount(subdomainCount: Int?): Builder = apply {
            this.subdomainCount = subdomainCount
        }

        override fun totalCount(totalCount: Int?): Builder = apply { this.totalCount = totalCount }

        override fun build(): ChemicalCollectionNavigatorHzdThmbResponse =
            ChemicalCollectionNavigatorHzdThmbResponse(
                id = checkNotNull(id) { "id is required" },
                collectionId = collectionId,
                weight = weight,
                description = description,
                chemicalCount = chemicalCount,
                name = name,
                subgroup = subgroup,
                subdomain = subdomain,
                subdomainCount = subdomainCount,
                totalCount = totalCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionNavigatorHzdThmbResponse &&
                id == other.id &&
                collectionId == other.collectionId &&
                weight == other.weight &&
                description == other.description &&
                chemicalCount == other.chemicalCount &&
                name == other.name &&
                subgroup == other.subgroup &&
                subdomain == other.subdomain &&
                subdomainCount == other.subdomainCount &&
                totalCount == other.totalCount)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            collectionId,
            weight,
            description,
            chemicalCount,
            name,
            subgroup,
            subdomain,
            subdomainCount,
            totalCount,
        )

    override fun toString(): String =
        "ChemicalCollectionNavigatorHzdThmbResponse{id=$id, collectionId=$collectionId, weight=$weight, description=$description, chemicalCount=$chemicalCount, name=$name, subgroup=$subgroup, subdomain=$subdomain, subdomainCount=$subdomainCount, totalCount=$totalCount, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionNavigatorHzdThmbResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
