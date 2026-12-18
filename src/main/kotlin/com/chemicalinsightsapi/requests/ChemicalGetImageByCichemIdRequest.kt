package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ImageType
import java.util.Objects

class ChemicalGetImageByCichemIdRequest
private constructor(
    /** Chemical Insights Chemical id */
    @get:JvmName("cichemId") val cichemId: String,
    /** Case-insensitive image type. Allowed values: png, svg. */
    @get:JvmName("type") val type: ImageType?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun type(type: ImageType?): FinalStage

        fun build(): ChemicalGetImageByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var type: ImageType? = null

        constructor()

        constructor(from: ChemicalGetImageByCichemIdRequest) {
            cichemId = from.cichemId
            type = from.type
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun type(type: ImageType?): Builder = apply { this.type = type }

        override fun build(): ChemicalGetImageByCichemIdRequest =
            ChemicalGetImageByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                type = type,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalGetImageByCichemIdRequest &&
                cichemId == other.cichemId &&
                type == other.type)

    override fun hashCode(): Int = Objects.hash(cichemId, type)

    override fun toString(): String =
        "ChemicalGetImageByCichemIdRequest{cichemId=$cichemId, type=$type}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
