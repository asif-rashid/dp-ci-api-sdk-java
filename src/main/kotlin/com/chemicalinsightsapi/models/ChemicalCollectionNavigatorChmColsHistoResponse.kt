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
 * Chemistry navigator collection-type histogram bucket (cipher-chm-cols-histo projection): number
 * of collections per collection tag (type)
 */
@Serializable(with = ChemicalCollectionNavigatorChmColsHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionNavigatorChmColsHistoResponse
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

        fun build(): ChemicalCollectionNavigatorChmColsHistoResponse
    }

    private class Builder : FinalStage {
        private var collectionType: String? = null
        private var collectionTypeDescription: String? = null
        private var weight: Double? = null
        private var collectionCount: Long? = null

        constructor()

        constructor(from: ChemicalCollectionNavigatorChmColsHistoResponse) {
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

        override fun build(): ChemicalCollectionNavigatorChmColsHistoResponse =
            ChemicalCollectionNavigatorChmColsHistoResponse(
                collectionType = collectionType,
                collectionTypeDescription = collectionTypeDescription,
                weight = weight,
                collectionCount = collectionCount,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionNavigatorChmColsHistoResponse &&
                collectionType == other.collectionType &&
                collectionTypeDescription == other.collectionTypeDescription &&
                weight == other.weight &&
                collectionCount == other.collectionCount)

    override fun hashCode(): Int =
        Objects.hash(collectionType, collectionTypeDescription, weight, collectionCount)

    override fun toString(): String =
        "ChemicalCollectionNavigatorChmColsHistoResponse{collectionType=$collectionType, collectionTypeDescription=$collectionTypeDescription, weight=$weight, collectionCount=$collectionCount, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionNavigatorChmColsHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
