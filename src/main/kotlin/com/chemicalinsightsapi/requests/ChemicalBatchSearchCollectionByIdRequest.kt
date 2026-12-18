package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ChemicalCollectionByIdRequest
import java.util.Objects

class ChemicalBatchSearchCollectionByIdRequest
private constructor(
    /** By-id search request using the public collection_id value. */
    @get:JvmName("body") val body: ChemicalCollectionByIdRequest
) {

    interface BodyStage {
        fun body(body: ChemicalCollectionByIdRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ChemicalCollectionByIdRequest): FinalStage

        fun build(): ChemicalBatchSearchCollectionByIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ChemicalCollectionByIdRequest? = null

        constructor()

        constructor(from: ChemicalBatchSearchCollectionByIdRequest) {
            body = from.body
        }

        override fun body(body: ChemicalCollectionByIdRequest): Builder = apply { this.body = body }

        override fun build(): ChemicalBatchSearchCollectionByIdRequest =
            ChemicalBatchSearchCollectionByIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalBatchSearchCollectionByIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ChemicalBatchSearchCollectionByIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
