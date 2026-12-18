package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HtppCategoryBatchRequest
import java.util.Objects

class HazardBatchSearchHtppCategoryByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HtppCategoryBatchRequest
) {

    interface BodyStage {
        fun body(body: HtppCategoryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: HtppCategoryBatchRequest): FinalStage

        fun build(): HazardBatchSearchHtppCategoryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: HtppCategoryBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchHtppCategoryByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: HtppCategoryBatchRequest): Builder = apply { this.body = body }

        override fun build(): HazardBatchSearchHtppCategoryByCichemIdRequest =
            HazardBatchSearchHtppCategoryByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchHtppCategoryByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "HazardBatchSearchHtppCategoryByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
