package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchBioactivityByAeidRequest
private constructor(
    /** invitrodb assay endpoint id (aeid) */
    @get:JvmName("aeid") val aeid: Long
) {

    interface AeidStage {
        fun aeid(aeid: Long): FinalStage
    }

    interface FinalStage {
        fun aeid(aeid: Long): FinalStage

        fun build(): HazardSearchBioactivityByAeidRequest
    }

    private class Builder : AeidStage, FinalStage {
        private var aeid: Long? = null

        constructor()

        constructor(from: HazardSearchBioactivityByAeidRequest) {
            aeid = from.aeid
        }

        override fun aeid(aeid: Long): Builder = apply { this.aeid = aeid }

        override fun build(): HazardSearchBioactivityByAeidRequest =
            HazardSearchBioactivityByAeidRequest(aeid = checkNotNull(aeid) { "aeid is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is HazardSearchBioactivityByAeidRequest && aeid == other.aeid)

    override fun hashCode(): Int = Objects.hash(aeid)

    override fun toString(): String = "HazardSearchBioactivityByAeidRequest{aeid=$aeid}"

    companion object {
        @JvmStatic fun builder(): AeidStage = Builder()
    }
}
