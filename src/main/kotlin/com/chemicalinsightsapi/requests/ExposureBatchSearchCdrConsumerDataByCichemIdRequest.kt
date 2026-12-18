package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.CdrConsumerDataBatchRequest
import java.util.Objects

class ExposureBatchSearchCdrConsumerDataByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CdrConsumerDataBatchRequest
) {

    interface BodyStage {
        fun body(body: CdrConsumerDataBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CdrConsumerDataBatchRequest): FinalStage

        fun build(): ExposureBatchSearchCdrConsumerDataByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CdrConsumerDataBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchCdrConsumerDataByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CdrConsumerDataBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchCdrConsumerDataByCichemIdRequest =
            ExposureBatchSearchCdrConsumerDataByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchCdrConsumerDataByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchCdrConsumerDataByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
