package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.OperaCerappComparaEndpointProjection
import java.util.Objects

class HazardSearchOperaCerappComparaEndpointByCichemIdRequest
private constructor(
    /** Chemical identifier (cichem_id) */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (default), cipher-compara. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: OperaCerappComparaEndpointProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: OperaCerappComparaEndpointProjection?): FinalStage

        fun build(): HazardSearchOperaCerappComparaEndpointByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: OperaCerappComparaEndpointProjection? = null

        constructor()

        constructor(from: HazardSearchOperaCerappComparaEndpointByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: OperaCerappComparaEndpointProjection?): Builder =
            apply {
                this.projection = projection
            }

        override fun build(): HazardSearchOperaCerappComparaEndpointByCichemIdRequest =
            HazardSearchOperaCerappComparaEndpointByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchOperaCerappComparaEndpointByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchOperaCerappComparaEndpointByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
