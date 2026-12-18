package com.chemicalinsightsapi.requests

import java.util.Objects

class ChemicalBatchSearchChemicalByEqualRequest
private constructor(
    /** One complete search term per line; UTF-8 plain text */
    @get:JvmName("body") val body: String
) {

    interface BodyStage {
        fun body(body: String): FinalStage
    }

    interface FinalStage {
        fun body(body: String): FinalStage

        fun build(): ChemicalBatchSearchChemicalByEqualRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: String? = null

        constructor()

        constructor(from: ChemicalBatchSearchChemicalByEqualRequest) {
            body = from.body
        }

        override fun body(body: String): Builder = apply { this.body = body }

        override fun build(): ChemicalBatchSearchChemicalByEqualRequest =
            ChemicalBatchSearchChemicalByEqualRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalBatchSearchChemicalByEqualRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ChemicalBatchSearchChemicalByEqualRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
