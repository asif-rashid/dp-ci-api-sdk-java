package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchAssayAnnotationByNcbiTaxonIdRequest
private constructor(
    /** NCBI taxonomy id of the assay organism */
    @get:JvmName("ncbiTaxonId") val ncbiTaxonId: Int
) {

    interface NcbiTaxonIdStage {
        fun ncbiTaxonId(ncbiTaxonId: Int): FinalStage
    }

    interface FinalStage {
        fun ncbiTaxonId(ncbiTaxonId: Int): FinalStage

        fun build(): HazardSearchAssayAnnotationByNcbiTaxonIdRequest
    }

    private class Builder : NcbiTaxonIdStage, FinalStage {
        private var ncbiTaxonId: Int? = null

        constructor()

        constructor(from: HazardSearchAssayAnnotationByNcbiTaxonIdRequest) {
            ncbiTaxonId = from.ncbiTaxonId
        }

        override fun ncbiTaxonId(ncbiTaxonId: Int): Builder = apply {
            this.ncbiTaxonId = ncbiTaxonId
        }

        override fun build(): HazardSearchAssayAnnotationByNcbiTaxonIdRequest =
            HazardSearchAssayAnnotationByNcbiTaxonIdRequest(
                ncbiTaxonId = checkNotNull(ncbiTaxonId) { "ncbiTaxonId is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchAssayAnnotationByNcbiTaxonIdRequest &&
                ncbiTaxonId == other.ncbiTaxonId)

    override fun hashCode(): Int = Objects.hash(ncbiTaxonId)

    override fun toString(): String =
        "HazardSearchAssayAnnotationByNcbiTaxonIdRequest{ncbiTaxonId=$ncbiTaxonId}"

    companion object {
        @JvmStatic fun builder(): NcbiTaxonIdStage = Builder()
    }
}
