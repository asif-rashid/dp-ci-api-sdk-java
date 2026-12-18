package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ProductCompositionBatchRequest
import java.util.Objects

class ExposureBatchSearchProductCompositionByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ProductCompositionBatchRequest
) {

    interface BodyStage {
        fun body(body: ProductCompositionBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ProductCompositionBatchRequest): FinalStage

        fun build(): ExposureBatchSearchProductCompositionByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ProductCompositionBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchProductCompositionByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ProductCompositionBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ExposureBatchSearchProductCompositionByCichemIdRequest =
            ExposureBatchSearchProductCompositionByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchProductCompositionByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchProductCompositionByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
