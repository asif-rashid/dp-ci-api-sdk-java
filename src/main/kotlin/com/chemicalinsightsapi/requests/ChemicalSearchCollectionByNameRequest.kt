package com.chemicalinsightsapi.requests

import java.util.Objects

class ChemicalSearchCollectionByNameRequest
private constructor(
    /** Collection name */
    @get:JvmName("name") val name: String
) {

    interface NameStage {
        fun name(name: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun build(): ChemicalSearchCollectionByNameRequest
    }

    private class Builder : NameStage, FinalStage {
        private var name: String? = null

        constructor()

        constructor(from: ChemicalSearchCollectionByNameRequest) {
            name = from.name
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun build(): ChemicalSearchCollectionByNameRequest =
            ChemicalSearchCollectionByNameRequest(name = checkNotNull(name) { "name is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalSearchCollectionByNameRequest && name == other.name)

    override fun hashCode(): Int = Objects.hash(name)

    override fun toString(): String = "ChemicalSearchCollectionByNameRequest{name=$name}"

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
