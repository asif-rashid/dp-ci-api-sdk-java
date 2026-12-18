package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.StudyDetectionProjection
import java.util.Objects

class ExposureGetStudyDetectionByCichemIdRequest
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Allowed values:
     * - detail (default): full projection with all available fields
     * - cipher-grp-pop-by-source: aggregated study counts by source and medium
     * - cipher-grp-pop-by-country: aggregated study counts by country and medium
     */
    @get:JvmName("projection") val projection: StudyDetectionProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: StudyDetectionProjection?): FinalStage

        fun build(): ExposureGetStudyDetectionByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: StudyDetectionProjection? = null

        constructor()

        constructor(from: ExposureGetStudyDetectionByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: StudyDetectionProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ExposureGetStudyDetectionByCichemIdRequest =
            ExposureGetStudyDetectionByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureGetStudyDetectionByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ExposureGetStudyDetectionByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
