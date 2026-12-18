package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchScSummaryAssayListByNameRequest
private constructor(
    /** Assay collection (list) name search term (case-insensitive partial match) */
    @get:JvmName("assayListName") val assayListName: String
) {

    interface AssayListNameStage {
        fun assayListName(assayListName: String): FinalStage
    }

    interface FinalStage {
        fun assayListName(assayListName: String): FinalStage

        fun build(): HazardSearchScSummaryAssayListByNameRequest
    }

    private class Builder : AssayListNameStage, FinalStage {
        private var assayListName: String? = null

        constructor()

        constructor(from: HazardSearchScSummaryAssayListByNameRequest) {
            assayListName = from.assayListName
        }

        override fun assayListName(assayListName: String): Builder = apply {
            this.assayListName = assayListName
        }

        override fun build(): HazardSearchScSummaryAssayListByNameRequest =
            HazardSearchScSummaryAssayListByNameRequest(
                assayListName = checkNotNull(assayListName) { "assayListName is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchScSummaryAssayListByNameRequest &&
                assayListName == other.assayListName)

    override fun hashCode(): Int = Objects.hash(assayListName)

    override fun toString(): String =
        "HazardSearchScSummaryAssayListByNameRequest{assayListName=$assayListName}"

    companion object {
        @JvmStatic fun builder(): AssayListNameStage = Builder()
    }
}
