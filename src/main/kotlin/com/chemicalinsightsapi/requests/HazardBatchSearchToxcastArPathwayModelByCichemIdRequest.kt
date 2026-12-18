package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ToxcastArPathwayModelBatchRequest
import com.chemicalinsightsapi.models.enums.ToxcastArPathwayModelProjection
import java.util.Objects

class HazardBatchSearchToxcastArPathwayModelByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default), cipher-toxcast-ar. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: ToxcastArPathwayModelProjection?,
    /** Batch request containing CIChem IDs */
    @get:JvmName("body") val body: ToxcastArPathwayModelBatchRequest,
) {

    interface BodyStage {
        fun body(body: ToxcastArPathwayModelBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: ToxcastArPathwayModelProjection?): FinalStage

        fun body(body: ToxcastArPathwayModelBatchRequest): FinalStage

        fun build(): HazardBatchSearchToxcastArPathwayModelByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: ToxcastArPathwayModelProjection? = null
        private var body: ToxcastArPathwayModelBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchToxcastArPathwayModelByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: ToxcastArPathwayModelProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: ToxcastArPathwayModelBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchToxcastArPathwayModelByCichemIdRequest =
            HazardBatchSearchToxcastArPathwayModelByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchToxcastArPathwayModelByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchToxcastArPathwayModelByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
