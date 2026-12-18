package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HttrPodBatchRequest
import com.chemicalinsightsapi.models.enums.HttrPodProjection
import java.util.Objects

class HazardBatchSearchHttrPodByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default) or cipher-httr-pod. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HttrPodProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HttrPodBatchRequest,
) {

    interface BodyStage {
        fun body(body: HttrPodBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: HttrPodProjection?): FinalStage

        fun body(body: HttrPodBatchRequest): FinalStage

        fun build(): HazardBatchSearchHttrPodByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: HttrPodProjection? = null
        private var body: HttrPodBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchHttrPodByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: HttrPodProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: HttrPodBatchRequest): Builder = apply { this.body = body }

        override fun build(): HazardBatchSearchHttrPodByCichemIdRequest =
            HazardBatchSearchHttrPodByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchHttrPodByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchHttrPodByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
