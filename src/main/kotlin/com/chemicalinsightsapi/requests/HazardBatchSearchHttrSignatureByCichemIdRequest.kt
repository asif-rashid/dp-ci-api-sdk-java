package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.HttrSignatureBatchRequest
import com.chemicalinsightsapi.models.enums.HttrSignatureProjection
import java.util.Objects

class HazardBatchSearchHttrSignatureByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default) or cipher-httr-signature. The uppercase
     * enum name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: HttrSignatureProjection?,
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: HttrSignatureBatchRequest,
) {

    interface BodyStage {
        fun body(body: HttrSignatureBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: HttrSignatureProjection?): FinalStage

        fun body(body: HttrSignatureBatchRequest): FinalStage

        fun build(): HazardBatchSearchHttrSignatureByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: HttrSignatureProjection? = null
        private var body: HttrSignatureBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchHttrSignatureByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: HttrSignatureProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: HttrSignatureBatchRequest): Builder = apply { this.body = body }

        override fun build(): HazardBatchSearchHttrSignatureByCichemIdRequest =
            HazardBatchSearchHttrSignatureByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchHttrSignatureByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchHttrSignatureByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
