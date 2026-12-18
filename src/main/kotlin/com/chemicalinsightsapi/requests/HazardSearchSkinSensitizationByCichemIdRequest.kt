package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchSkinSensitizationByCichemIdRequest
private constructor(
    /** Chemical Insights Unique Chemical ID */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): HazardSearchSkinSensitizationByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: HazardSearchSkinSensitizationByCichemIdRequest) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): HazardSearchSkinSensitizationByCichemIdRequest =
            HazardSearchSkinSensitizationByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchSkinSensitizationByCichemIdRequest && cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String =
        "HazardSearchSkinSensitizationByCichemIdRequest{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
