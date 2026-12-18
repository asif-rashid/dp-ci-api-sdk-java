package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IntakePredictionBatchRequest
import com.chemicalinsightsapi.models.enums.IntakePredictionLookupProjection
import java.util.Objects

class ExposureBatchSearchIntakePredictionByCichemIdRequest
private constructor(
    /**
     * Response projection. seem3-consensus-path-tiles returns cichemId, probabilityDietary,
     * probabilityResidential, probabilityFfpesticide, probabilityIndustrial, and inSeemAd for every
     * requested CiChem ID. Uppercase enum names DETAIL and SEEM3_CONSENSUS_PATH_TILES are also
     * accepted. A whitespace-only projection defaults to detail.
     */
    @get:JvmName("projection") val projection: IntakePredictionLookupProjection?,
    /** Batch lookup request body containing one or more CiChem IDs */
    @get:JvmName("body") val body: IntakePredictionBatchRequest,
) {

    interface BodyStage {
        fun body(body: IntakePredictionBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: IntakePredictionLookupProjection?): FinalStage

        fun body(body: IntakePredictionBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIntakePredictionByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: IntakePredictionLookupProjection? = null
        private var body: IntakePredictionBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIntakePredictionByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: IntakePredictionLookupProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: IntakePredictionBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIntakePredictionByCichemIdRequest =
            ExposureBatchSearchIntakePredictionByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchIntakePredictionByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchIntakePredictionByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
