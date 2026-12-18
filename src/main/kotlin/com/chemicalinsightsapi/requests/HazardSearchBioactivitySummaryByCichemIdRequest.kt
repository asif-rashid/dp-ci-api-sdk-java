package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.BioactivitySummaryProjection
import java.util.Objects

class HazardSearchBioactivitySummaryByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default, all columns), cipher-ta-exec-sum
     * (compact executive summary), cipher-assay-summary (chemistry-enriched summary). The uppercase
     * enum names CIPHER_PROJECTION and CIPHER are also accepted for this query parameter, including
     * surrounding whitespace.
     */
    @get:JvmName("projection") val projection: BioactivitySummaryProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: BioactivitySummaryProjection?): FinalStage

        fun build(): HazardSearchBioactivitySummaryByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: BioactivitySummaryProjection? = null

        constructor()

        constructor(from: HazardSearchBioactivitySummaryByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: BioactivitySummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchBioactivitySummaryByCichemIdRequest =
            HazardSearchBioactivitySummaryByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchBioactivitySummaryByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchBioactivitySummaryByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
