package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IntakePathwayBatchRequest
import java.util.Objects

class ExposureBatchSearchIntakePathwayByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: IntakePathwayBatchRequest
) {

    interface BodyStage {
        fun body(body: IntakePathwayBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: IntakePathwayBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIntakePathwayByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: IntakePathwayBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIntakePathwayByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: IntakePathwayBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIntakePathwayByCichemIdRequest =
            ExposureBatchSearchIntakePathwayByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchIntakePathwayByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchIntakePathwayByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
