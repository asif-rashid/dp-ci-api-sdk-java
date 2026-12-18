package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchScSummaryAssayListByIdRequest
private constructor(
    /** invitrodb assay list (collection) id */
    @get:JvmName("assayListId") val assayListId: Int
) {

    interface AssayListIdStage {
        fun assayListId(assayListId: Int): FinalStage
    }

    interface FinalStage {
        fun assayListId(assayListId: Int): FinalStage

        fun build(): HazardSearchScSummaryAssayListByIdRequest
    }

    private class Builder : AssayListIdStage, FinalStage {
        private var assayListId: Int? = null

        constructor()

        constructor(from: HazardSearchScSummaryAssayListByIdRequest) {
            assayListId = from.assayListId
        }

        override fun assayListId(assayListId: Int): Builder = apply {
            this.assayListId = assayListId
        }

        override fun build(): HazardSearchScSummaryAssayListByIdRequest =
            HazardSearchScSummaryAssayListByIdRequest(
                assayListId = checkNotNull(assayListId) { "assayListId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchScSummaryAssayListByIdRequest && assayListId == other.assayListId)

    override fun hashCode(): Int = Objects.hash(assayListId)

    override fun toString(): String =
        "HazardSearchScSummaryAssayListByIdRequest{assayListId=$assayListId}"

    companion object {
        @JvmStatic fun builder(): AssayListIdStage = Builder()
    }
}
