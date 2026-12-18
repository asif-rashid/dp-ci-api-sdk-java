package com.chemicalinsightsapi.requests

import java.util.Objects

class ChemicalGetCollectionByIdRequest
private constructor(
    /** Public collection identifier backed by the collection_id column */
    @get:JvmName("id") val id: Long
) {

    interface IdStage {
        fun id(id: Long): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun build(): ChemicalGetCollectionByIdRequest
    }

    private class Builder : IdStage, FinalStage {
        private var id: Long? = null

        constructor()

        constructor(from: ChemicalGetCollectionByIdRequest) {
            id = from.id
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun build(): ChemicalGetCollectionByIdRequest =
            ChemicalGetCollectionByIdRequest(id = checkNotNull(id) { "id is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalGetCollectionByIdRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "ChemicalGetCollectionByIdRequest{id=$id}"

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
