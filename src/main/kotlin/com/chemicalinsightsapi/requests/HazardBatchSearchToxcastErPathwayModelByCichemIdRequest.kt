package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ToxcastErPathwayModelBatchRequest
import com.chemicalinsightsapi.models.enums.ToxcastErPathwayModelProjection
import java.util.Objects

class HazardBatchSearchToxcastErPathwayModelByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (default), cipher-toxcast-er. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace.
     */
    @get:JvmName("projection") val projection: ToxcastErPathwayModelProjection?,
    /** Batch request containing CIChem IDs */
    @get:JvmName("body") val body: ToxcastErPathwayModelBatchRequest,
) {

    interface BodyStage {
        fun body(body: ToxcastErPathwayModelBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: ToxcastErPathwayModelProjection?): FinalStage

        fun body(body: ToxcastErPathwayModelBatchRequest): FinalStage

        fun build(): HazardBatchSearchToxcastErPathwayModelByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: ToxcastErPathwayModelProjection? = null
        private var body: ToxcastErPathwayModelBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchToxcastErPathwayModelByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: ToxcastErPathwayModelProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: ToxcastErPathwayModelBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchToxcastErPathwayModelByCichemIdRequest =
            HazardBatchSearchToxcastErPathwayModelByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchToxcastErPathwayModelByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "HazardBatchSearchToxcastErPathwayModelByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
