package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.HtppFeatureProjection
import java.util.Objects

class HazardSearchHtppFeatureByCichemIdRequest
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection: detail (default) or cipher-htpp-feature. The uppercase enum name
     * CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HtppFeatureProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: HtppFeatureProjection?): FinalStage

        fun build(): HazardSearchHtppFeatureByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: HtppFeatureProjection? = null

        constructor()

        constructor(from: HazardSearchHtppFeatureByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: HtppFeatureProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchHtppFeatureByCichemIdRequest =
            HazardSearchHtppFeatureByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchHtppFeatureByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchHtppFeatureByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
