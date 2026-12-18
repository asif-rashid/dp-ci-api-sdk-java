package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ToxcastErPathwayModelProjection
import java.util.Objects

class HazardSearchToxcastErPathwayModelByCichemIdRequest
private constructor(
    /** CIChem chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default), cipher-toxcast-er. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: ToxcastErPathwayModelProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ToxcastErPathwayModelProjection?): FinalStage

        fun build(): HazardSearchToxcastErPathwayModelByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ToxcastErPathwayModelProjection? = null

        constructor()

        constructor(from: HazardSearchToxcastErPathwayModelByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ToxcastErPathwayModelProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchToxcastErPathwayModelByCichemIdRequest =
            HazardSearchToxcastErPathwayModelByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchToxcastErPathwayModelByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchToxcastErPathwayModelByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
