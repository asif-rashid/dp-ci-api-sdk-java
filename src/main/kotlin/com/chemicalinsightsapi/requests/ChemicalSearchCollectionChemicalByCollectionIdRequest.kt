package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.CollectionChemicalByCollectionProjection
import java.util.Objects

class ChemicalSearchCollectionChemicalByCollectionIdRequest
private constructor(
    /** Collection id */
    @get:JvmName("collectionId") val collectionId: Long,
    /** Case-insensitive response projection. Allowed values: full, chemicaldetails. */
    @get:JvmName("projection") val projection: CollectionChemicalByCollectionProjection?,
) {

    interface CollectionIdStage {
        fun collectionId(collectionId: Long): FinalStage
    }

    interface FinalStage {
        fun collectionId(collectionId: Long): FinalStage

        fun projection(projection: CollectionChemicalByCollectionProjection?): FinalStage

        fun build(): ChemicalSearchCollectionChemicalByCollectionIdRequest
    }

    private class Builder : CollectionIdStage, FinalStage {
        private var collectionId: Long? = null
        private var projection: CollectionChemicalByCollectionProjection? = null

        constructor()

        constructor(from: ChemicalSearchCollectionChemicalByCollectionIdRequest) {
            collectionId = from.collectionId
            projection = from.projection
        }

        override fun collectionId(collectionId: Long): Builder = apply {
            this.collectionId = collectionId
        }

        override fun projection(projection: CollectionChemicalByCollectionProjection?): Builder =
            apply {
                this.projection = projection
            }

        override fun build(): ChemicalSearchCollectionChemicalByCollectionIdRequest =
            ChemicalSearchCollectionChemicalByCollectionIdRequest(
                collectionId = checkNotNull(collectionId) { "collectionId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchCollectionChemicalByCollectionIdRequest &&
                collectionId == other.collectionId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(collectionId, projection)

    override fun toString(): String =
        "ChemicalSearchCollectionChemicalByCollectionIdRequest{collectionId=$collectionId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CollectionIdStage = Builder()
    }
}
