package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.FunctionalUseBatchRequest
import java.util.Objects

class ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: FunctionalUseBatchRequest
) {

    interface BodyStage {
        fun body(body: FunctionalUseBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: FunctionalUseBatchRequest): FinalStage

        fun build(): ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: FunctionalUseBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: FunctionalUseBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest =
            ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
