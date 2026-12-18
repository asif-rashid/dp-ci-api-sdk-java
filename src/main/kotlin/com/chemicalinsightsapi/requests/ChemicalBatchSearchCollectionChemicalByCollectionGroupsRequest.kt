package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.CollectionChemicalIntegrateRequest
import java.util.Objects

class ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest
private constructor(
    /**
     * Collection groups. Collection ids are unioned within each group and the resulting groups are
     * intersected.
     */
    @get:JvmName("body") val body: CollectionChemicalIntegrateRequest
) {

    interface BodyStage {
        fun body(body: CollectionChemicalIntegrateRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CollectionChemicalIntegrateRequest): FinalStage

        fun build(): ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CollectionChemicalIntegrateRequest? = null

        constructor()

        constructor(from: ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest) {
            body = from.body
        }

        override fun body(body: CollectionChemicalIntegrateRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest =
            ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
