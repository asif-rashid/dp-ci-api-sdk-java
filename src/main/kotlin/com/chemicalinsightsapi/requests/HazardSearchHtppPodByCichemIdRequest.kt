package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.HtppPodProjection
import java.util.Objects

class HazardSearchHtppPodByCichemIdRequest
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection: detail (default) or cipher-pod. The uppercase enum name
     * CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HtppPodProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: HtppPodProjection?): FinalStage

        fun build(): HazardSearchHtppPodByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: HtppPodProjection? = null

        constructor()

        constructor(from: HazardSearchHtppPodByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: HtppPodProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchHtppPodByCichemIdRequest =
            HazardSearchHtppPodByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchHtppPodByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchHtppPodByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
