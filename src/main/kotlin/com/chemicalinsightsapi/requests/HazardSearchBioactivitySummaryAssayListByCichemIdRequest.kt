package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.BioactivitySummaryAssayListProjection
import java.util.Objects

class HazardSearchBioactivitySummaryAssayListByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. The uppercase enum names COVERAGE and ACTIVE are also accepted for this
     * query parameter, including surrounding whitespace. A whitespace-only projection defaults to
     * detail.
     */
    @get:JvmName("projection") val projection: BioactivitySummaryAssayListProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: BioactivitySummaryAssayListProjection?): FinalStage

        fun build(): HazardSearchBioactivitySummaryAssayListByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: BioactivitySummaryAssayListProjection? = null

        constructor()

        constructor(from: HazardSearchBioactivitySummaryAssayListByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: BioactivitySummaryAssayListProjection?): Builder =
            apply {
                this.projection = projection
            }

        override fun build(): HazardSearchBioactivitySummaryAssayListByCichemIdRequest =
            HazardSearchBioactivitySummaryAssayListByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchBioactivitySummaryAssayListByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchBioactivitySummaryAssayListByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
