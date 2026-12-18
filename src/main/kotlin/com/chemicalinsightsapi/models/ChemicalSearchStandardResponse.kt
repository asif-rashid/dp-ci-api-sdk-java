package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Chemical search row from dp.dp_chemical_search (standard projection) */
@Serializable(with = ChemicalSearchStandardResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalSearchStandardResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Formatted checksum string ID for chemical */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** CAS Registry Number of the chemical */
    @SerialName("casrn") @get:JvmName("casrn") val casrn: String,
    /** SMILES representation of the compound (nullable) */
    @SerialName("smiles") @get:JvmName("smiles") val smiles: String? = null,
    /** Preferred name of the chemical */
    @SerialName("preferredName") @get:JvmName("preferredName") val preferredName: String,
    /** Category of the searchable name or identifier the value belongs to (search_name) */
    @SerialName("searchName") @get:JvmName("searchName") val searchName: String? = null,
    /** Searchable name or identifier value (search_value) that matched the input */
    @SerialName("searchValue") @get:JvmName("searchValue") val searchValue: String? = null,
    /** Match ranking of the search value (lower ranks first) */
    @SerialName("rank") @get:JvmName("rank") val rank: Long? = null,
    /** Whether a structure image is available for the chemical */
    @SerialName("hasStructureImage")
    @get:JvmName("hasStructureImage")
    val hasStructureImage: Boolean? = null,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): CasrnStage
    }

    interface CasrnStage {
        fun casrn(casrn: String): PreferredNameStage
    }

    interface PreferredNameStage {
        fun preferredName(preferredName: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun casrn(casrn: String): FinalStage

        fun smiles(smiles: String?): FinalStage

        fun preferredName(preferredName: String): FinalStage

        fun searchName(searchName: String?): FinalStage

        fun searchValue(searchValue: String?): FinalStage

        fun rank(rank: Long?): FinalStage

        fun hasStructureImage(hasStructureImage: Boolean?): FinalStage

        fun build(): ChemicalSearchStandardResponse
    }

    private class Builder : IdStage, CichemIdStage, CasrnStage, PreferredNameStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var casrn: String? = null
        private var smiles: String? = null
        private var preferredName: String? = null
        private var searchName: String? = null
        private var searchValue: String? = null
        private var rank: Long? = null
        private var hasStructureImage: Boolean? = null

        constructor()

        constructor(from: ChemicalSearchStandardResponse) {
            id = from.id
            cichemId = from.cichemId
            casrn = from.casrn
            smiles = from.smiles
            preferredName = from.preferredName
            searchName = from.searchName
            searchValue = from.searchValue
            rank = from.rank
            hasStructureImage = from.hasStructureImage
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun casrn(casrn: String): Builder = apply { this.casrn = casrn }

        override fun smiles(smiles: String?): Builder = apply { this.smiles = smiles }

        override fun preferredName(preferredName: String): Builder = apply {
            this.preferredName = preferredName
        }

        override fun searchName(searchName: String?): Builder = apply {
            this.searchName = searchName
        }

        override fun searchValue(searchValue: String?): Builder = apply {
            this.searchValue = searchValue
        }

        override fun rank(rank: Long?): Builder = apply { this.rank = rank }

        override fun hasStructureImage(hasStructureImage: Boolean?): Builder = apply {
            this.hasStructureImage = hasStructureImage
        }

        override fun build(): ChemicalSearchStandardResponse =
            ChemicalSearchStandardResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                casrn = checkNotNull(casrn) { "casrn is required" },
                smiles = smiles,
                preferredName = checkNotNull(preferredName) { "preferredName is required" },
                searchName = searchName,
                searchValue = searchValue,
                rank = rank,
                hasStructureImage = hasStructureImage,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchStandardResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                casrn == other.casrn &&
                smiles == other.smiles &&
                preferredName == other.preferredName &&
                searchName == other.searchName &&
                searchValue == other.searchValue &&
                rank == other.rank &&
                hasStructureImage == other.hasStructureImage)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            casrn,
            smiles,
            preferredName,
            searchName,
            searchValue,
            rank,
            hasStructureImage,
        )

    override fun toString(): String =
        "ChemicalSearchStandardResponse{id=$id, cichemId=$cichemId, casrn=$casrn, smiles=$smiles, preferredName=$preferredName, searchName=$searchName, searchValue=$searchValue, rank=$rank, hasStructureImage=$hasStructureImage}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalSearchStandardResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
