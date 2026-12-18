package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ChemicalPropertiesProjection
import java.util.Objects

class ChemicalSearchPropertyByCichemIdRequest
private constructor(
    /** Chemical identifier (cichem_id) */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive optional projection. Allowed value: cipher-chem-props. If omitted, the raw
     * rows are returned.
     */
    @get:JvmName("projection") val projection: ChemicalPropertiesProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ChemicalPropertiesProjection?): FinalStage

        fun build(): ChemicalSearchPropertyByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ChemicalPropertiesProjection? = null

        constructor()

        constructor(from: ChemicalSearchPropertyByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ChemicalPropertiesProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ChemicalSearchPropertyByCichemIdRequest =
            ChemicalSearchPropertyByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchPropertyByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ChemicalSearchPropertyByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
