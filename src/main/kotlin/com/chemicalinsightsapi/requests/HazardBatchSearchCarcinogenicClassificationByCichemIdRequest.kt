package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.CarcinogenicClassificationBatchByCichemIdRequest
import java.util.Objects

class HazardBatchSearchCarcinogenicClassificationByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CarcinogenicClassificationBatchByCichemIdRequest
) {

    interface BodyStage {
        fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): FinalStage

        fun build(): HazardBatchSearchCarcinogenicClassificationByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CarcinogenicClassificationBatchByCichemIdRequest? = null

        constructor()

        constructor(from: HazardBatchSearchCarcinogenicClassificationByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CarcinogenicClassificationBatchByCichemIdRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchCarcinogenicClassificationByCichemIdRequest =
            HazardBatchSearchCarcinogenicClassificationByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchCarcinogenicClassificationByCichemIdRequest &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "HazardBatchSearchCarcinogenicClassificationByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
