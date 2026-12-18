package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.CollectionChemicalByCichemProjection
import java.util.Objects

class ChemicalSearchCollectionChemicalByCichemIdRequest
private constructor(
    /** Chemical cichem id */
    @get:JvmName("cichemId") val cichemId: String,
    /**
     * Case-insensitive response projection. Allowed values: full, chemicaldetails, cipher-chm-cols,
     * cipher-chm-cols-histo, cipher-exp-cols, cipher-exp-cols-histo, cipher-hzd-cols,
     * cipher-hzd-cols-histo, cipher-tk-cols, cipher-tk-cols-histo.
     */
    @get:JvmName("projection") val projection: CollectionChemicalByCichemProjection?,
) {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun projection(projection: CollectionChemicalByCichemProjection?): FinalStage

        fun build(): ChemicalSearchCollectionChemicalByCichemIdRequest
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var projection: CollectionChemicalByCichemProjection? = null

        constructor()

        constructor(from: ChemicalSearchCollectionChemicalByCichemIdRequest) {
            cichemId = from.cichemId
            projection = from.projection
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun projection(projection: CollectionChemicalByCichemProjection?): Builder =
            apply {
                this.projection = projection
            }

        override fun build(): ChemicalSearchCollectionChemicalByCichemIdRequest =
            ChemicalSearchCollectionChemicalByCichemIdRequest(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                projection = projection,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchCollectionChemicalByCichemIdRequest &&
                cichemId == other.cichemId &&
                projection == other.projection)

    override fun hashCode(): Int = Objects.hash(cichemId, projection)

    override fun toString(): String =
        "ChemicalSearchCollectionChemicalByCichemIdRequest{cichemId=$cichemId, projection=$projection}"

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
