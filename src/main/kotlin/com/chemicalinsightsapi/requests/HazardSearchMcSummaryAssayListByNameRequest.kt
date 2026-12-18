package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchMcSummaryAssayListByNameRequest
private constructor(
    /** Assay collection (list) name search term (case-insensitive partial match) */
    @get:JvmName("assayListName") val assayListName: String
) {

    interface AssayListNameStage {
        fun assayListName(assayListName: String): FinalStage
    }

    interface FinalStage {
        fun assayListName(assayListName: String): FinalStage

        fun build(): HazardSearchMcSummaryAssayListByNameRequest
    }

    private class Builder : AssayListNameStage, FinalStage {
        private var assayListName: String? = null

        constructor()

        constructor(from: HazardSearchMcSummaryAssayListByNameRequest) {
            assayListName = from.assayListName
        }

        override fun assayListName(assayListName: String): Builder = apply {
            this.assayListName = assayListName
        }

        override fun build(): HazardSearchMcSummaryAssayListByNameRequest =
            HazardSearchMcSummaryAssayListByNameRequest(
                assayListName = checkNotNull(assayListName) { "assayListName is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchMcSummaryAssayListByNameRequest &&
                assayListName == other.assayListName)

    override fun hashCode(): Int = Objects.hash(assayListName)

    override fun toString(): String =
        "HazardSearchMcSummaryAssayListByNameRequest{assayListName=$assayListName}"

    companion object {
        @JvmStatic fun builder(): AssayListNameStage = Builder()
    }
}
