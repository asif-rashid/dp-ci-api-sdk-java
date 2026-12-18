package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.CdrConsumerSummaryBatchRequest
import java.util.Objects

class ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CdrConsumerSummaryBatchRequest
) {

    interface BodyStage {
        fun body(body: CdrConsumerSummaryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CdrConsumerSummaryBatchRequest): FinalStage

        fun build(): ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CdrConsumerSummaryBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CdrConsumerSummaryBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest =
            ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
