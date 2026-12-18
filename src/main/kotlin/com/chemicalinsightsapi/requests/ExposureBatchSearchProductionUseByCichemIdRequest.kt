package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.EmissionCichemIdBatchRequest
import com.chemicalinsightsapi.models.enums.ProductionUseProjection
import java.util.Objects

class ExposureBatchSearchProductionUseByCichemIdRequest
private constructor(
    /**
     * Case-insensitive response projection. Values: detail (default), cipher-emission-summary,
     * cipher-prod-vol. The uppercase enum names CIPHER_EMISSION_SUMMARY and CIPHER_PROD_VOL are
     * also accepted.
     */
    @get:JvmName("projection") val projection: ProductionUseProjection?,
    /** Batch request with chemical IDs */
    @get:JvmName("body") val body: EmissionCichemIdBatchRequest,
) {

    interface BodyStage {
        fun body(body: EmissionCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: ProductionUseProjection?): FinalStage

        fun body(body: EmissionCichemIdBatchRequest): FinalStage

        fun build(): ExposureBatchSearchProductionUseByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: ProductionUseProjection? = null
        private var body: EmissionCichemIdBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchProductionUseByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: ProductionUseProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: EmissionCichemIdBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchProductionUseByCichemIdRequest =
            ExposureBatchSearchProductionUseByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchProductionUseByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchProductionUseByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
