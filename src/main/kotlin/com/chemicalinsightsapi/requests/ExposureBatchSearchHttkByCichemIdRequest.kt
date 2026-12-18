package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HttkBatchRequest
import java.util.Objects

class ExposureBatchSearchHttkByCichemIdRequest
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: HttkBatchRequest
) {

    interface BodyStage {
        fun body(body: HttkBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: HttkBatchRequest): FinalStage

        fun build(): ExposureBatchSearchHttkByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: HttkBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchHttkByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: HttkBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchHttkByCichemIdRequest =
            ExposureBatchSearchHttkByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ExposureBatchSearchHttkByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ExposureBatchSearchHttkByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
