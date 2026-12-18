package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchMcSummaryAssayListByIdRequest
private constructor(
    /** invitrodb assay list (collection) id */
    @get:JvmName("assayListId") val assayListId: Int
) {

    interface AssayListIdStage {
        fun assayListId(assayListId: Int): FinalStage
    }

    interface FinalStage {
        fun assayListId(assayListId: Int): FinalStage

        fun build(): HazardSearchMcSummaryAssayListByIdRequest
    }

    private class Builder : AssayListIdStage, FinalStage {
        private var assayListId: Int? = null

        constructor()

        constructor(from: HazardSearchMcSummaryAssayListByIdRequest) {
            assayListId = from.assayListId
        }

        override fun assayListId(assayListId: Int): Builder = apply {
            this.assayListId = assayListId
        }

        override fun build(): HazardSearchMcSummaryAssayListByIdRequest =
            HazardSearchMcSummaryAssayListByIdRequest(
                assayListId = checkNotNull(assayListId) { "assayListId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchMcSummaryAssayListByIdRequest && assayListId == other.assayListId)

    override fun hashCode(): Int = Objects.hash(assayListId)

    override fun toString(): String =
        "HazardSearchMcSummaryAssayListByIdRequest{assayListId=$assayListId}"

    companion object {
        @JvmStatic fun builder(): AssayListIdStage = Builder()
    }
}
