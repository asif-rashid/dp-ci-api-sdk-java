package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HtppFeatureBatchRequest
import com.chemicalinsightsapi.models.enums.HtppFeatureProjection
import java.util.Objects

class HazardBatchSearchHtppFeatureByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default) or cipher-htpp-feature. The uppercase
     * enum name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HtppFeatureProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HtppFeatureBatchRequest,
) {

    interface BodyStage {
        fun body(body: HtppFeatureBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: HtppFeatureProjection?): FinalStage

        fun body(body: HtppFeatureBatchRequest): FinalStage

        fun build(): HazardBatchSearchHtppFeatureByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: HtppFeatureProjection? = null
        private var body: HtppFeatureBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchHtppFeatureByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: HtppFeatureProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: HtppFeatureBatchRequest): Builder = apply { this.body = body }

        override fun build(): HazardBatchSearchHtppFeatureByCichemIdRequest =
            HazardBatchSearchHtppFeatureByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchHtppFeatureByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchHtppFeatureByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
