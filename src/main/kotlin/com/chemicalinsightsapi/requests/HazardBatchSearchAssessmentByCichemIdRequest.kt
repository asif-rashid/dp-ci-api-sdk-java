package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.AssessmentBatchByCichemIdRequest
import com.chemicalinsightsapi.models.enums.AssessmentProjection
import java.util.Objects

class HazardBatchSearchAssessmentByCichemIdRequest
private constructor(
    /**
     * Case-insensitive response projection. Allowed values: detail (default), cipher-exec-summary,
     * noncancer-assessments, assessments-cancer-potency. The uppercase enum names are also
     * accepted, including surrounding whitespace.
     */
    @get:JvmName("projection") val projection: AssessmentProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: AssessmentBatchByCichemIdRequest,
) {

    interface BodyStage {
        fun body(body: AssessmentBatchByCichemIdRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: AssessmentProjection?): FinalStage

        fun body(body: AssessmentBatchByCichemIdRequest): FinalStage

        fun build(): HazardBatchSearchAssessmentByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: AssessmentProjection? = null
        private var body: AssessmentBatchByCichemIdRequest? = null

        constructor()

        constructor(from: HazardBatchSearchAssessmentByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: AssessmentProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: AssessmentBatchByCichemIdRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchAssessmentByCichemIdRequest =
            HazardBatchSearchAssessmentByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchAssessmentByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchAssessmentByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
