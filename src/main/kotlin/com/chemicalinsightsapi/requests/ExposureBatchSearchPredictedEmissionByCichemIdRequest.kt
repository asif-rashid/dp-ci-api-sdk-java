package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.EmissionCichemIdBatchRequest
import com.chemicalinsightsapi.models.enums.EmissionProjection
import java.util.Objects

class ExposureBatchSearchPredictedEmissionByCichemIdRequest
private constructor(
    /**
     * Case-insensitive response projection. Values: detail (default), cipher-emission-summary. The
     * uppercase enum name CIPHER_EMISSION_SUMMARY is also accepted.
     */
    @get:JvmName("projection") val projection: EmissionProjection?,
    /** Batch request with chemical IDs */
    @get:JvmName("body") val body: EmissionCichemIdBatchRequest,
) {

    interface BodyStage {
        fun body(body: EmissionCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: EmissionProjection?): FinalStage

        fun body(body: EmissionCichemIdBatchRequest): FinalStage

        fun build(): ExposureBatchSearchPredictedEmissionByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: EmissionProjection? = null
        private var body: EmissionCichemIdBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchPredictedEmissionByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: EmissionProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: EmissionCichemIdBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchPredictedEmissionByCichemIdRequest =
            ExposureBatchSearchPredictedEmissionByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchPredictedEmissionByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchPredictedEmissionByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
