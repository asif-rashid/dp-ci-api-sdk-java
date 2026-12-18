package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.CdrIndustrialSummaryBatchRequest
import java.util.Objects

class ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: CdrIndustrialSummaryBatchRequest
) {

    interface BodyStage {
        fun body(body: CdrIndustrialSummaryBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: CdrIndustrialSummaryBatchRequest): FinalStage

        fun build(): ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: CdrIndustrialSummaryBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: CdrIndustrialSummaryBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest =
            ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
