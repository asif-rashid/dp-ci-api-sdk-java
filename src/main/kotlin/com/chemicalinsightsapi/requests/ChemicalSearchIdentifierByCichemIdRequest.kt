package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.ChemicalIdentifierProjection
import java.util.Objects

class ChemicalSearchIdentifierByCichemIdRequest
private constructor(
    /** Chemical cichem id */
    @get:JvmName("cichemId") val cichemId: String,
    /** Case-insensitive response projection. Allowed values: full, header, synonyms. */
    @get:JvmName("projection") val projection: ChemicalIdentifierProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: ChemicalIdentifierProjection?): FinalStage

        fun build(): ChemicalSearchIdentifierByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: ChemicalIdentifierProjection? = null

        constructor()

        constructor(from: ChemicalSearchIdentifierByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: ChemicalIdentifierProjection?): Builder = apply {
            this.projection = projection
        }

        override fun build(): ChemicalSearchIdentifierByCichemIdRequest =
            ChemicalSearchIdentifierByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchIdentifierByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ChemicalSearchIdentifierByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
