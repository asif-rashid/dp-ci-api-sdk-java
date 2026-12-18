package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.IviveChemicalBatchRequest
import com.chemicalinsightsapi.models.enums.IviveChemicalProjection
import java.util.Objects

class ExposureBatchSearchIviveChemicalByCichemIdRequest
private constructor(
    /**
     * Response projection. Allowed values: detail (all columns), cipher-ivive-chemicals (with
     * display-formatted values). Case-insensitive. Default: detail.
     */
    @get:JvmName("projection") val projection: IviveChemicalProjection?,
    /**
     * Batch search request with cichem_id values. The cipher-ivive-chemicals projection uses
     * property-specific ordering.
     */
    @get:JvmName("body") val body: IviveChemicalBatchRequest,
) {

    interface BodyStage {
        fun body(body: IviveChemicalBatchRequest): FinalStage
    }

    interface FinalStage {
        fun projection(projection: IviveChemicalProjection?): FinalStage

        fun body(body: IviveChemicalBatchRequest): FinalStage

        fun build(): ExposureBatchSearchIviveChemicalByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var projection: IviveChemicalProjection? = null
        private var body: IviveChemicalBatchRequest? = null

        constructor()

        constructor(from: ExposureBatchSearchIviveChemicalByCichemIdRequest) {
            projection = from.projection
            body = from.body
        }

        override fun projection(projection: IviveChemicalProjection?): Builder = apply {
            this.projection = projection
        }

        override fun body(body: IviveChemicalBatchRequest): Builder = apply { this.body = body }

        override fun build(): ExposureBatchSearchIviveChemicalByCichemIdRequest =
            ExposureBatchSearchIviveChemicalByCichemIdRequest(
                projection = projection,
                body = checkNotNull(body) { "body is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureBatchSearchIviveChemicalByCichemIdRequest &&
                projection == other.projection &&
                body == other.body)

    override fun hashCode(): Int = Objects.hash(projection, body)

    override fun toString(): String =
        "ExposureBatchSearchIviveChemicalByCichemIdRequest{projection=$projection, body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
