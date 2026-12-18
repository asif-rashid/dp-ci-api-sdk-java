package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.BioactivityAssayListProjection
import java.util.Objects

class HazardSearchBioactivityAssayListByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. The uppercase enum names POTENCY_ASSAY_LIST and POTENCY_TISSUE are also
     * accepted for this query parameter, including surrounding whitespace. A whitespace-only
     * projection defaults to detail.
     */
    @get:JvmName("projection") val projection: BioactivityAssayListProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: BioactivityAssayListProjection?): FinalStage

        fun build(): HazardSearchBioactivityAssayListByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: BioactivityAssayListProjection? = null

        constructor()

        constructor(from: HazardSearchBioactivityAssayListByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: BioactivityAssayListProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchBioactivityAssayListByCichemIdRequest =
            HazardSearchBioactivityAssayListByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchBioactivityAssayListByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchBioactivityAssayListByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
