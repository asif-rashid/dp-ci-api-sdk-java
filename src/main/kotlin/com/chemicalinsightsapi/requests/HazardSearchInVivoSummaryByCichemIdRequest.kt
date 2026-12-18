package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.InVivoSummaryProjection
import java.util.Objects

class HazardSearchInVivoSummaryByCichemIdRequest
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Allowed values: detail (default), cipher-exec-summary,
     * in-vivo-human, in-vivo-dose-response, in-vivo-endocrine-screening,
     * in-vivo-mortality-response. The uppercase enum names CIPHER_EXEC_SUMMARY, IN_VIVO_HUMAN,
     * IN_VIVO_DOSE_RESPONSE, IN_VIVO_ENDOCRINE_SCREENING, and IN_VIVO_MORTALITY_RESPONSE are also
     * accepted for this query parameter, including surrounding whitespace.
     */
    @get:JvmName("projection") val projection: InVivoSummaryProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: InVivoSummaryProjection?): FinalStage

        fun build(): HazardSearchInVivoSummaryByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: InVivoSummaryProjection? = null

        constructor()

        constructor(from: HazardSearchInVivoSummaryByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: InVivoSummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): HazardSearchInVivoSummaryByCichemIdRequest =
            HazardSearchInVivoSummaryByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchInVivoSummaryByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "HazardSearchInVivoSummaryByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
