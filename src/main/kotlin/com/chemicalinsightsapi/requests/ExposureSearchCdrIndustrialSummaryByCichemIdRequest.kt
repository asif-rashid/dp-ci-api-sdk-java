package com.chemicalinsightsapi.requests

import java.util.Objects

class ExposureSearchCdrIndustrialSummaryByCichemIdRequest
private constructor(
    /** Chemical Insights Registry of Chemicals Identifier */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): ExposureSearchCdrIndustrialSummaryByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: ExposureSearchCdrIndustrialSummaryByCichemIdRequest) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): ExposureSearchCdrIndustrialSummaryByCichemIdRequest =
            ExposureSearchCdrIndustrialSummaryByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchCdrIndustrialSummaryByCichemIdRequest &&
                cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String =
        "ExposureSearchCdrIndustrialSummaryByCichemIdRequest{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
