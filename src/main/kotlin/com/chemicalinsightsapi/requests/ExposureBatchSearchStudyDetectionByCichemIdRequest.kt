package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.StudyDetectionBatchRequest
import com.chemicalinsightsapi.models.enums.StudyDetectionProjection
import java.util.Objects

class ExposureBatchSearchStudyDetectionByCichemIdRequest
private constructor(
    /**
     * Case-insensitive response projection. Allowed values:
     * - detail (default): full projection with all available fields
     * - cipher-grp-pop-by-source: aggregated study counts by source and medium
     * - cipher-grp-pop-by-country: aggregated study counts by country and medium
     */
    @get:JvmName("projection") val projection: StudyDetectionProjection?,
    /** Batch request with chemical IDs */
    @get:JvmName("body") val body: StudyDetectionBatchRequest,
) {

    interface BodyStage {
        fun body(body: StudyDetectionBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: StudyDetectionProjection?): FinalStage

        fun body(body: StudyDetectionBatchRequest): FinalStage

        fun build(): ExposureBatchSearchStudyDetectionByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: StudyDetectionProjection? = null
        private var body: StudyDetectionBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchStudyDetectionByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: StudyDetectionProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: StudyDetectionBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchStudyDetectionByCichemIdRequest =
            ExposureBatchSearchStudyDetectionByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchStudyDetectionByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchStudyDetectionByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
