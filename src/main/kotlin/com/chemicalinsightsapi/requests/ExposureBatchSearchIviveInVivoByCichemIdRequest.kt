package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IviveInVivoBatchRequest
import java.util.Objects

class ExposureBatchSearchIviveInVivoByCichemIdRequest
private constructor(
    /** Batch search request with CiChem IDs */
    @get:JvmName("body") val body: IviveInVivoBatchRequest
) {

    interface BodyStage {
        fun body(body: IviveInVivoBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: IviveInVivoBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIviveInVivoByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: IviveInVivoBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIviveInVivoByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: IviveInVivoBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIviveInVivoByCichemIdRequest =
            ExposureBatchSearchIviveInVivoByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchIviveInVivoByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ExposureBatchSearchIviveInVivoByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
