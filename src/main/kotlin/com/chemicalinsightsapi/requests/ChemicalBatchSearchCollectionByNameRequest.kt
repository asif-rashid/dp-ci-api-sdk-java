package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ChemicalCollectionByNameRequest
import java.util.Objects

class ChemicalBatchSearchCollectionByNameRequest
private constructor(
    /** By-name search request. */
    @get:JvmName("body") val body: ChemicalCollectionByNameRequest
) {

    interface BodyStage {
        fun body(body: ChemicalCollectionByNameRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ChemicalCollectionByNameRequest): FinalStage

        fun build(): ChemicalBatchSearchCollectionByNameRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ChemicalCollectionByNameRequest? = null

        constructor()

        constructor(from: ChemicalBatchSearchCollectionByNameRequest) {
            body = from.body
        }

        override fun body(body: ChemicalCollectionByNameRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ChemicalBatchSearchCollectionByNameRequest =
            ChemicalBatchSearchCollectionByNameRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalBatchSearchCollectionByNameRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ChemicalBatchSearchCollectionByNameRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
