package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.AssessmentProjection
import java.util.Objects

class HazardSearchAssessmentByCichemIdRequest
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Allowed values: detail (default), cipher-exec-summary,
     * noncancer-assessments, assessments-cancer-potency. The uppercase enum names
     * CIPHER_EXEC_SUMMARY, NONCANCER_ASSESSMENTS, and ASSESSMENTS_CANCER_POTENCY are also accepted
     * for this query parameter, including surrounding whitespace.
     */
    @get:JvmName("projection") val projection: AssessmentProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: AssessmentProjection?): FinalStage

        fun build(): HazardSearchAssessmentByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: AssessmentProjection? = null

        constructor()

        constructor(from: HazardSearchAssessmentByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: AssessmentProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchAssessmentByCichemIdRequest =
            HazardSearchAssessmentByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchAssessmentByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchAssessmentByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
