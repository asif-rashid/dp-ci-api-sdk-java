package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.InVitroTkBatchRequest
import java.util.Objects

class ExposureBatchSearchInVitroTkByCichemIdRequest
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: InVitroTkBatchRequest
) {

    interface BodyStage {
        fun body(body: InVitroTkBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: InVitroTkBatchRequest): FinalStage

        fun build(): ExposureBatchSearchInVitroTkByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: InVitroTkBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchInVitroTkByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: InVitroTkBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchInVitroTkByCichemIdRequest =
            ExposureBatchSearchInVitroTkByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchInVitroTkByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ExposureBatchSearchInVitroTkByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
