package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.SampleSummaryProjection
import java.util.Objects

class ExposureGetSampleSummaryByCichemIdRequest
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Allowed values:
     * - detail (default): full dataset with all available fields
     * - cipher-smpl-smry-plot: aggregated plot data with samples and detections counts by source
     *   and medium
     */
    @get:JvmName("projection") val projection: SampleSummaryProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: SampleSummaryProjection?): FinalStage

        fun build(): ExposureGetSampleSummaryByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: SampleSummaryProjection? = null

        constructor()

        constructor(from: ExposureGetSampleSummaryByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: SampleSummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ExposureGetSampleSummaryByCichemIdRequest =
            ExposureGetSampleSummaryByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureGetSampleSummaryByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ExposureGetSampleSummaryByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
