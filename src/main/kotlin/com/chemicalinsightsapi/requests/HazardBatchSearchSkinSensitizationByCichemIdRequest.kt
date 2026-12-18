package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.SkinSensitizationByCichemIdBatchRequest
import java.util.Objects

class HazardBatchSearchSkinSensitizationByCichemIdRequest
private constructor(
    /** Batch lookup request by cichem_id values */
    @get:JvmName("body") val body: SkinSensitizationByCichemIdBatchRequest
) {

    interface BodyStage {
        fun body(body: SkinSensitizationByCichemIdBatchRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: SkinSensitizationByCichemIdBatchRequest): FinalStage

        fun build(): HazardBatchSearchSkinSensitizationByCichemIdRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: SkinSensitizationByCichemIdBatchRequest? = null

        constructor()

        constructor(from: HazardBatchSearchSkinSensitizationByCichemIdRequest) {
            body = from.body
        }

        override fun body(body: SkinSensitizationByCichemIdBatchRequest): Builder = apply {
            this.body = body
        }

        override fun build(): HazardBatchSearchSkinSensitizationByCichemIdRequest =
            HazardBatchSearchSkinSensitizationByCichemIdRequest(
                body = checkNotNull(body) { "body is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardBatchSearchSkinSensitizationByCichemIdRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String =
        "HazardBatchSearchSkinSensitizationByCichemIdRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
