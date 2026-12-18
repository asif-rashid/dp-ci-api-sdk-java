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
 * Collection-type histogram bucket for the chemistry navigator (cipher-chm-cols-histo projection):
 * number of the chemical's collections per collection tag (type)
 */
@Serializable(with = CollectionChemicalNavigatorChmColsHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalNavigatorChmColsHistoResponse
private constructor(
    /** Name of tag (collection type); Unspecified groups collections with no domain tag */
    @SerialName("collectionType") @get:JvmName("collectionType") val collectionType: String? = null,
    /** Description of tag */
    @SerialName("collectionTypeDescription")
    @get:JvmName("collectionTypeDescription")
    val collectionTypeDescription: String? = null,
    /**
     * Weight of the collection tag (higher weight = higher importance); -1 for the Unspecified
     * bucket
     */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    /** Number of collections with this tag */
    @SerialName("collectionCount")
    @get:JvmName("collectionCount")
    val collectionCount: Long? = null,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-chm-cols-histo"

    interface FinalStage {
        fun collectionType(collectionType: String?): FinalStage

        fun collectionTypeDescription(collectionTypeDescription: String?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun collectionCount(collectionCount: Long?): FinalStage

        fun build(): CollectionChemicalNavigatorChmColsHistoResponse
    }

    private class Builder : FinalStage {
        private var collectionType: String? = null
        private var collectionTypeDescription: String? = null
        private var weight: Double? = null
        private var collectionCount: Long? = null

        constructor()

        constructor(from: CollectionChemicalNavigatorChmColsHistoResponse) {
            collectionType = from.collectionType
            collectionTypeDescription = from.collectionTypeDescription
            weight = from.weight
            collectionCount = from.collectionCount
        }

        override fun collectionType(collectionType: String?): Builder = apply {
            this.collectionType = collectionType
        }

        override fun collectionTypeDescription(collectionTypeDescription: String?): Builder =
            apply {
                this.collectionTypeDescription = collectionTypeDescription
            }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun collectionCount(collectionCount: Long?): Builder = apply {
            this.collectionCount = collectionCount
        }

        override fun build(): CollectionChemicalNavigatorChmColsHistoResponse =
            CollectionChemicalNavigatorChmColsHistoResponse(
                collectionType = collectionType,
                collectionTypeDescription = collectionTypeDescription,
                weight = weight,
                collectionCount = collectionCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalNavigatorChmColsHistoResponse &&
                collectionType == other.collectionType &&
                collectionTypeDescription == other.collectionTypeDescription &&
                weight == other.weight &&
                collectionCount == other.collectionCount)

    override fun hashCode(): Int =
        Objects.hash(collectionType, collectionTypeDescription, weight, collectionCount)

    override fun toString(): String =
        "CollectionChemicalNavigatorChmColsHistoResponse{collectionType=$collectionType, collectionTypeDescription=$collectionTypeDescription, weight=$weight, collectionCount=$collectionCount, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalNavigatorChmColsHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
