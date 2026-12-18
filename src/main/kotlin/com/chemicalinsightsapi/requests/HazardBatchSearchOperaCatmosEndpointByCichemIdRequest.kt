package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.OperaCatmosEndpointBatchRequest
import com.chemicalinsightsapi.models.enums.OperaCatmosEndpointProjection
import java.util.Objects

class HazardBatchSearchOperaCatmosEndpointByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default), cipher-catmos. The uppercase enum name
     * CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: OperaCatmosEndpointProjection?,
    /** Batch lookup request by cichem_id */
    @get:JvmName("body") val body: OperaCatmosEndpointBatchRequest,
) {

    interface BodyStage {
        fun body(body: OperaCatmosEndpointBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: OperaCatmosEndpointProjection?): FinalStage

        fun body(body: OperaCatmosEndpointBatchRequest): FinalStage

        fun build(): HazardBatchSearchOperaCatmosEndpointByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: OperaCatmosEndpointProjection? = null
        private var body: OperaCatmosEndpointBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchOperaCatmosEndpointByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: OperaCatmosEndpointProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: OperaCatmosEndpointBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchOperaCatmosEndpointByCichemIdRequest =
            HazardBatchSearchOperaCatmosEndpointByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchOperaCatmosEndpointByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchOperaCatmosEndpointByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
