package com.chemicalinsightsapi.requests

import java.util.Objects

class ExposureSearchIviveInVivoByCichemIdRequest
private constructor(
    /** Internal chemical identifier used by Chemical Insights. */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): ExposureSearchIviveInVivoByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: ExposureSearchIviveInVivoByCichemIdRequest) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): ExposureSearchIviveInVivoByCichemIdRequest =
            ExposureSearchIviveInVivoByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchIviveInVivoByCichemIdRequest && cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String =
        "ExposureSearchIviveInVivoByCichemIdRequest{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
