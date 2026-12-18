package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ChemicalDetailByCichemIdBatchRequest
import java.util.Objects

class ChemicalBatchSearchDetailByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id */
    @get:JvmName("body") val body: ChemicalDetailByCichemIdBatchRequest
) {

    interface BodyStage {
        fun body(body: ChemicalDetailByCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ChemicalDetailByCichemIdBatchRequest): FinalStage

        fun build(): ChemicalBatchSearchDetailByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ChemicalDetailByCichemIdBatchRequest? = null

        constructor()

        constructor(from: ChemicalBatchSearchDetailByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ChemicalDetailByCichemIdBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ChemicalBatchSearchDetailByCichemIdRequest =
            ChemicalBatchSearchDetailByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalBatchSearchDetailByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ChemicalBatchSearchDetailByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
