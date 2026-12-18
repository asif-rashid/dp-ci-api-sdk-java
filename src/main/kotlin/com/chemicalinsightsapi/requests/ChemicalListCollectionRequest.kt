package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.CollectionCatalogProjection
import java.util.Objects

class ChemicalListCollectionRequest
private constructor(
    /**
     * Case-insensitive response projection. Allowed values: standard, full, cipher-chm-cols-histo,
     * cipher-chm-cols, cipher-exp-cols, cipher-exp-cols-histo, cipher-exp-thmb,
     * cipher-hzd-cols-histo, cipher-hzd-cols, cipher-hzd-thmb, cipher-tk-cols-histo,
     * cipher-tk-cols, cipher-tk-thmb.
     */
    @get:JvmName("projection") val projection: CollectionCatalogProjection?,
    /** List branch only: maximum records per page (1–10000; default 1000) */
    @get:JvmName("limit") val limit: Int,
    /** List branch only: opaque cursor returned by the preceding page */
    @get:JvmName("nextCursor") val nextCursor: String?,
) {

    interface FinalStage {
        fun projection(projection: CollectionCatalogProjection?): FinalStage

        fun limit(limit: Int): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): ChemicalListCollectionRequest
    }

    private class Builder : FinalStage {
        private var projection: CollectionCatalogProjection? = null
        private var limit: Int = 1000
        private var nextCursor: String? = null

        constructor()

        constructor(from: ChemicalListCollectionRequest) {
            projection = from.projection
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun projection(projection: CollectionCatalogProjection?): Builder = apply {
            this.projection = projection
        }

        override fun limit(limit: Int): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): ChemicalListCollectionRequest =
            ChemicalListCollectionRequest(
                projection = projection,
                limit = limit,
                nextCursor = nextCursor,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalListCollectionRequest &&
                projection == other.projection &&
                limit == other.limit &&
                nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(projection, limit, nextCursor)

    override fun toString(): String =
        "ChemicalListCollectionRequest{projection=$projection, limit=$limit, nextCursor=$nextCursor}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
