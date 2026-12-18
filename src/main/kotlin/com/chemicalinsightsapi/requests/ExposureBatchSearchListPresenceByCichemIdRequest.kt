package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ListPresenceBatchRequest
import java.util.Objects

class ExposureBatchSearchListPresenceByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: ListPresenceBatchRequest
) {

    interface BodyStage {
        fun body(body: ListPresenceBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ListPresenceBatchRequest): FinalStage

        fun build(): ExposureBatchSearchListPresenceByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ListPresenceBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchListPresenceByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: ListPresenceBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchListPresenceByCichemIdRequest =
            ExposureBatchSearchListPresenceByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchListPresenceByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "ExposureBatchSearchListPresenceByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
