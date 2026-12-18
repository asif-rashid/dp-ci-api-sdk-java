package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.IntakePredictionLookupProjection
import java.util.Objects

class ExposureSearchIntakePredictionByCichemIdRequest
private constructor(
    /** Chemical Insights Chemical Identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. seem3-consensus-path-tiles returns cichemId, probabilityDietary,
     * probabilityResidential, probabilityFfpesticide, probabilityIndustrial, and inSeemAd as a
     * plain array; returns [] if no pathways exist. Uppercase enum names DETAIL and
     * SEEM3_CONSENSUS_PATH_TILES are also accepted. A whitespace-only projection defaults to
     * detail.
     */
    @get:JvmName("projection") val projection: IntakePredictionLookupProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: IntakePredictionLookupProjection?): FinalStage

        fun build(): ExposureSearchIntakePredictionByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: IntakePredictionLookupProjection? = null

        constructor()

        constructor(from: ExposureSearchIntakePredictionByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: IntakePredictionLookupProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ExposureSearchIntakePredictionByCichemIdRequest =
            ExposureSearchIntakePredictionByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchIntakePredictionByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ExposureSearchIntakePredictionByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
