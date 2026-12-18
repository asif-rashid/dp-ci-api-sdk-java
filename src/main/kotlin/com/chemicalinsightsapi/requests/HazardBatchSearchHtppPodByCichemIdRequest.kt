package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HtppPodBatchRequest
import com.chemicalinsightsapi.models.enums.HtppPodProjection
import java.util.Objects

class HazardBatchSearchHtppPodByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default) or cipher-pod. The uppercase enum name
     * CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HtppPodProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HtppPodBatchRequest,
) {

    interface BodyStage {
        fun body(body: HtppPodBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: HtppPodProjection?): FinalStage

        fun body(body: HtppPodBatchRequest): FinalStage

        fun build(): HazardBatchSearchHtppPodByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: HtppPodProjection? = null
        private var body: HtppPodBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchHtppPodByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: HtppPodProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: HtppPodBatchRequest): Builder = apply { this.body = body }

        override fun build(): HazardBatchSearchHtppPodByCichemIdRequest =
            HazardBatchSearchHtppPodByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchHtppPodByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchHtppPodByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
