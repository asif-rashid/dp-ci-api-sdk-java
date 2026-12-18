package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ProductCategoryBatchRequest
import java.util.Objects

class ExposureBatchSearchProductCategoryByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ProductCategoryBatchRequest
) {

    interface BodyStage {
        fun body(body: ProductCategoryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ProductCategoryBatchRequest): FinalStage

        fun build(): ExposureBatchSearchProductCategoryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ProductCategoryBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchProductCategoryByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ProductCategoryBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchProductCategoryByCichemIdRequest =
            ExposureBatchSearchProductCategoryByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchProductCategoryByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchProductCategoryByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
