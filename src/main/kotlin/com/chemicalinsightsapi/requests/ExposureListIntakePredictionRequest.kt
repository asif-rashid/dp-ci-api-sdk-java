package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.IntakePredictionListProjection
import java.util.Objects

class ExposureListIntakePredictionRequest
private constructor(
    /**
     * Optional response projection. Allowed value: seem3-consensus-histo; Uppercase enum names such
     * as SEEM3_CONSENSUS_HISTO are also accepted. Omit for the paginated full list.
     */
    @get:JvmName("projection") val projection: IntakePredictionListProjection?,
    /** Maximum records per page (1-10000; default 1000). Ignored for seem3-consensus-histo. */
    @get:JvmName("limit") val limit: Int,
    /** Opaque cursor returned by the preceding page. Ignored for seem3-consensus-histo. */
    @get:JvmName("nextCursor") val nextCursor: String?,
) {

    interface FinalStage {
        fun projection(projection: IntakePredictionListProjection?): FinalStage

        fun limit(limit: Int): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): ExposureListIntakePredictionRequest
    }

    private class Builder : FinalStage {
        private var projection: IntakePredictionListProjection? = null
        private var limit: Int = 1000
        private var nextCursor: String? = null

        constructor()

        constructor(from: ExposureListIntakePredictionRequest) {
            projection = from.projection
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun projection(projection: IntakePredictionListProjection?): Builder = apply {
            this.projection = projection
        }

        override fun limit(limit: Int): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): ExposureListIntakePredictionRequest =
            ExposureListIntakePredictionRequest(
                projection = projection,
                limit = limit,
                nextCursor = nextCursor,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureListIntakePredictionRequest &&
                projection == other.projection &&
                limit == other.limit &&
                nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(projection, limit, nextCursor)

    override fun toString(): String =
        "ExposureListIntakePredictionRequest{projection=$projection, limit=$limit, nextCursor=$nextCursor}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
