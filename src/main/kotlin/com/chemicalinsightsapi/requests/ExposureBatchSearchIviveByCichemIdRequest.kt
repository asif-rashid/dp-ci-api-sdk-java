package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IviveBatchRequest
import java.util.Objects

class ExposureBatchSearchIviveByCichemIdRequest
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: IviveBatchRequest
) {

    interface BodyStage {
        fun body(body: IviveBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: IviveBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIviveByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: IviveBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIviveByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: IviveBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIviveByCichemIdRequest =
            ExposureBatchSearchIviveByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ExposureBatchSearchIviveByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ExposureBatchSearchIviveByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
