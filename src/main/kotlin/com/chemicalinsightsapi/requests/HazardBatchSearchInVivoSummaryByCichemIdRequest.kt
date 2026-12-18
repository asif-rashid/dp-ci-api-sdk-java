package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.InVivoSummaryBatchByCichemIdRequest
import com.chemicalinsightsapi.models.enums.InVivoSummaryProjection
import java.util.Objects

class HazardBatchSearchInVivoSummaryByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default), cipher-exec-summary, in-vivo-human,
     * in-vivo-dose-response, in-vivo-endocrine-screening, in-vivo-mortality-response. The uppercase
     * enum names CIPHER_EXEC_SUMMARY, IN_VIVO_HUMAN, IN_VIVO_DOSE_RESPONSE,
     * IN_VIVO_ENDOCRINE_SCREENING, and IN_VIVO_MORTALITY_RESPONSE are also accepted for this query
     * parameter, including surrounding whitespace.
     */
    @get:JvmName("projection") val projection: InVivoSummaryProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: InVivoSummaryBatchByCichemIdRequest,
) {

    interface BodyStage {
        fun body(body: InVivoSummaryBatchByCichemIdRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: InVivoSummaryProjection?): FinalStage

        fun body(body: InVivoSummaryBatchByCichemIdRequest): FinalStage

        fun build(): HazardBatchSearchInVivoSummaryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: InVivoSummaryProjection? = null
        private var body: InVivoSummaryBatchByCichemIdRequest? = null

        constructor()

        constructor(from: HazardBatchSearchInVivoSummaryByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: InVivoSummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: InVivoSummaryBatchByCichemIdRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchInVivoSummaryByCichemIdRequest =
            HazardBatchSearchInVivoSummaryByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchInVivoSummaryByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchInVivoSummaryByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
