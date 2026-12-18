package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IntakeInferenceBatchRequest
import java.util.Objects

class ExposureBatchSearchIntakeInferenceByCichemIdRequest
private constructor(
    /** Batch lookup request body containing one or more CiChem IDs */
    @get:JvmName("body") val body: IntakeInferenceBatchRequest
) {

    interface BodyStage {
        fun body(body: IntakeInferenceBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: IntakeInferenceBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIntakeInferenceByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: IntakeInferenceBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIntakeInferenceByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: IntakeInferenceBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIntakeInferenceByCichemIdRequest =
            ExposureBatchSearchIntakeInferenceByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchIntakeInferenceByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "ExposureBatchSearchIntakeInferenceByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
