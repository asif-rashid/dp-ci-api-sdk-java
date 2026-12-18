package com.chemicalinsightsapi.requests

import java.util.Objects

class ChemicalSearchChemicalByStartWithRequest
private constructor(
    /**
     * Search word: name, synonym, CASRN, EC number, InChIKey, CI chemical/compound id,
     * DTXSID/DTXCID or a prefix of these. Max 255 characters.
     */
    @get:JvmName("word") val word: String,
    /** Maximum number of records to return. Allowed range: 1..500 (configurable). Default: 100. */
    @get:JvmName("top") val top: Int?,
) {

    interface WordStage {
        fun word(word: String): FinalStage
    }

    interface FinalStage {
        fun word(word: String): FinalStage

        fun top(top: Int?): FinalStage

        fun build(): ChemicalSearchChemicalByStartWithRequest
    }

    private class Builder : WordStage, FinalStage {
        private var word: String? = null
        private var top: Int? = null

        constructor()

        constructor(from: ChemicalSearchChemicalByStartWithRequest) {
            word = from.word
            top = from.top
        }

        override fun word(word: String): Builder = apply { this.word = word }

        override fun top(top: Int?): Builder = apply { this.top = top }

        override fun build(): ChemicalSearchChemicalByStartWithRequest =
            ChemicalSearchChemicalByStartWithRequest(
                word = checkNotNull(word) { "word is required" },
                top = top,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchChemicalByStartWithRequest &&
                word == other.word &&
                top == other.top)

    override fun hashCode(): Int = Objects.hash(word, top)

    override fun toString(): String =
        "ChemicalSearchChemicalByStartWithRequest{word=$word, top=$top}"

    companion object {
        @JvmStatic fun builder(): WordStage = Builder()
    }
}
