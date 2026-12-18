package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ProductionUseProjection
import java.util.Objects

class ExposureSearchProductionUseByCichemIdRequest
private constructor(
    /** Chemical identifier */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Values: detail (default), cipher-emission-summary,
     * cipher-prod-vol. The uppercase enum names CIPHER_EMISSION_SUMMARY and CIPHER_PROD_VOL are
     * also accepted.
     */
    @get:JvmName("projection") val projection: ProductionUseProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ProductionUseProjection?): FinalStage

        fun build(): ExposureSearchProductionUseByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ProductionUseProjection? = null

        constructor()

        constructor(from: ExposureSearchProductionUseByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ProductionUseProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ExposureSearchProductionUseByCichemIdRequest =
            ExposureSearchProductionUseByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchProductionUseByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ExposureSearchProductionUseByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
