package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.IviveChemicalProjection
import java.util.Objects

class ExposureSearchIviveChemicalByCichemIdRequest
private constructor(
    /** Internal chemical identifier used by Chemical Insights. */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Response projection. Allowed values: detail (all columns), cipher-ivive-chemicals (with
     * display-formatted values). Case-insensitive. Default: detail.
     */
    @get:JvmName("projection") val projection: IviveChemicalProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: IviveChemicalProjection?): FinalStage

        fun build(): ExposureSearchIviveChemicalByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: IviveChemicalProjection? = null

        constructor()

        constructor(from: ExposureSearchIviveChemicalByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: IviveChemicalProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ExposureSearchIviveChemicalByCichemIdRequest =
            ExposureSearchIviveChemicalByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchIviveChemicalByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ExposureSearchIviveChemicalByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
