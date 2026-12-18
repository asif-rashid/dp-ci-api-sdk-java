package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchScAllDataByCichemIdRequest
private constructor(
    /** CIChem checksum chemical identifier */
    @get:JvmName("cichemId") val cichemId: String
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun build(): HazardSearchScAllDataByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null

        constructor()

        constructor(from: HazardSearchScAllDataByCichemIdRequest) {
            cichemId = from.cichemId
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun build(): HazardSearchScAllDataByCichemIdRequest =
            HazardSearchScAllDataByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchScAllDataByCichemIdRequest && cichemId == other.cichemId)

    override fun hashCode(): Int = Objects.hash(cichemId)

    override fun toString(): String = "HazardSearchScAllDataByCichemIdRequest{cichemId=$cichemId}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
