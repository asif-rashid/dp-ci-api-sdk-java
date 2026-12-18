package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.OperaCatmosEndpointProjection
import java.util.Objects

class HazardSearchOperaCatmosEndpointByCichemIdRequest
private constructor(
    /** Chemical identifier (cichem_id) */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default), cipher-catmos. The uppercase enum name
     * CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: OperaCatmosEndpointProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: OperaCatmosEndpointProjection?): FinalStage

        fun build(): HazardSearchOperaCatmosEndpointByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: OperaCatmosEndpointProjection? = null

        constructor()

        constructor(from: HazardSearchOperaCatmosEndpointByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: OperaCatmosEndpointProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchOperaCatmosEndpointByCichemIdRequest =
            HazardSearchOperaCatmosEndpointByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchOperaCatmosEndpointByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchOperaCatmosEndpointByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
