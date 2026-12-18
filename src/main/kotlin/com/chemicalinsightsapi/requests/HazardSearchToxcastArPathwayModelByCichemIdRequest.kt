package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ToxcastArPathwayModelProjection
import java.util.Objects

class HazardSearchToxcastArPathwayModelByCichemIdRequest
private constructor(
    /** CIChem chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default), cipher-toxcast-ar. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: ToxcastArPathwayModelProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ToxcastArPathwayModelProjection?): FinalStage

        fun build(): HazardSearchToxcastArPathwayModelByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ToxcastArPathwayModelProjection? = null

        constructor()

        constructor(from: HazardSearchToxcastArPathwayModelByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ToxcastArPathwayModelProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchToxcastArPathwayModelByCichemIdRequest =
            HazardSearchToxcastArPathwayModelByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchToxcastArPathwayModelByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchToxcastArPathwayModelByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
