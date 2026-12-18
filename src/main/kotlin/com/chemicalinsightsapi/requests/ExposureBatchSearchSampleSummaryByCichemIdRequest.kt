package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.SampleSummaryBatchRequest
import com.chemicalinsightsapi.models.enums.SampleSummaryProjection
import java.util.Objects

class ExposureBatchSearchSampleSummaryByCichemIdRequest
private constructor(
    /**
     * Case-insensitive response projection. Allowed values:
     * - detail (default): full dataset with all available fields
     * - cipher-smpl-smry-plot: aggregated plot data with samples and detections counts by source
     *   and medium
     */
    @get:JvmName("projection") val projection: SampleSummaryProjection?,
    /** Batch request with chemical IDs */
    @get:JvmName("body") val body: SampleSummaryBatchRequest,
) {

    interface BodyStage {
        fun body(body: SampleSummaryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: SampleSummaryProjection?): FinalStage

        fun body(body: SampleSummaryBatchRequest): FinalStage

        fun build(): ExposureBatchSearchSampleSummaryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: SampleSummaryProjection? = null
        private var body: SampleSummaryBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchSampleSummaryByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: SampleSummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: SampleSummaryBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchSampleSummaryByCichemIdRequest =
            ExposureBatchSearchSampleSummaryByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchSampleSummaryByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchSampleSummaryByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
