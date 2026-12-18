package com.chemicalinsightsapi.requests

import java.util.Objects

class HazardSearchAssayAnnotationByAssayNameRequest
private constructor(
    /** Human-readable assay name (case-insensitive) */
    @get:JvmName("assayName") val assayName: String
) {

    interface AssayNameStage {
        fun assayName(assayName: String): FinalStage
    }

    interface FinalStage {
        fun assayName(assayName: String): FinalStage

        fun build(): HazardSearchAssayAnnotationByAssayNameRequest
    }

    private class Builder : AssayNameStage, FinalStage {
        private var assayName: String? = null

        constructor()

        constructor(from: HazardSearchAssayAnnotationByAssayNameRequest) {
            assayName = from.assayName
        }

        override fun assayName(assayName: String): Builder = apply { this.assayName = assayName }

        override fun build(): HazardSearchAssayAnnotationByAssayNameRequest =
            HazardSearchAssayAnnotationByAssayNameRequest(
                assayName = checkNotNull(assayName) { "assayName is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardSearchAssayAnnotationByAssayNameRequest && assayName == other.assayName)

    override fun hashCode(): Int = Objects.hash(assayName)

    override fun toString(): String =
        "HazardSearchAssayAnnotationByAssayNameRequest{assayName=$assayName}"

    companion object {
        @JvmStatic fun builder(): AssayNameStage = Builder()
    }
}
