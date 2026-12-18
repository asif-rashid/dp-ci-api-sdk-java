package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.OperaCerappComparaEndpointBatchRequest
import com.chemicalinsightsapi.models.enums.OperaCerappComparaEndpointProjection
import java.util.Objects

class HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default), cipher-compara. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: OperaCerappComparaEndpointProjection?,
    /** Batch lookup request by cichem_id */
    @get:JvmName("body") val body: OperaCerappComparaEndpointBatchRequest,
) {

    interface BodyStage {
        fun body(body: OperaCerappComparaEndpointBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: OperaCerappComparaEndpointProjection?): FinalStage

        fun body(body: OperaCerappComparaEndpointBatchRequest): FinalStage

        fun build(): HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: OperaCerappComparaEndpointProjection? = null
        private var body: OperaCerappComparaEndpointBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: OperaCerappComparaEndpointProjection?): Builder =
            apply {
                this.projection = projection
            }

        override fun body(body: OperaCerappComparaEndpointBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest =
            HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
