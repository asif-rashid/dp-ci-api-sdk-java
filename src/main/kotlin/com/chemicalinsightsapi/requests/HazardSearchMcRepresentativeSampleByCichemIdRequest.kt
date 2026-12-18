package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.McRepresentativeSampleProjection
import java.util.Objects

class HazardSearchMcRepresentativeSampleByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default, all columns), cipher-mbc-dist-histo
     * (active-hit AC50 potency, compact). The uppercase enum name CIPHER_PROJECTION is also
     * accepted for this query parameter, including surrounding whitespace.
     */
    @get:JvmName("projection") val projection: McRepresentativeSampleProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: McRepresentativeSampleProjection?): FinalStage

        fun build(): HazardSearchMcRepresentativeSampleByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: McRepresentativeSampleProjection? = null

        constructor()

        constructor(from: HazardSearchMcRepresentativeSampleByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: McRepresentativeSampleProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchMcRepresentativeSampleByCichemIdRequest =
            HazardSearchMcRepresentativeSampleByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchMcRepresentativeSampleByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchMcRepresentativeSampleByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
