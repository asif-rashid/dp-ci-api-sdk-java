package com.chemicalinsightsapi.requests

import java.util.Objects

class ChemicalSearchChemicalByEqualRequest
private constructor(
    /** Search word */
    @get:JvmName("word") val word: String
) {

    interface WordStage {
        fun word(word: String): FinalStage
    }

    interface FinalStage {
        fun word(word: String): FinalStage

        fun build(): ChemicalSearchChemicalByEqualRequest
    }

    private class Builder : WordStage, FinalStage {
        private var word: String? = null

        constructor()

        constructor(from: ChemicalSearchChemicalByEqualRequest) {
            word = from.word
        }

        override fun word(word: String): Builder = apply { this.word = word }

        override fun build(): ChemicalSearchChemicalByEqualRequest =
            ChemicalSearchChemicalByEqualRequest(word = checkNotNull(word) { "word is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalSearchChemicalByEqualRequest && word == other.word)

    override fun hashCode(): Int = Objects.hash(word)

    override fun toString(): String = "ChemicalSearchChemicalByEqualRequest{word=$word}"

    companion object {
        @JvmStatic fun builder(): WordStage = Builder()
    }
}
