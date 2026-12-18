package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Summary of industrial use North American Industry Classification System categories in EPA CDR */
@Serializable(with = CdrIndustrialSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class CdrIndustrialSummaryResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** NAICS code associated with chemical use in industrial processing, as reported in EPA CDR */
    @SerialName("naics") @get:JvmName("naics") val naics: String? = null,
    /** Number of CDR facilities reporting category */
    @SerialName("numFacilities") @get:JvmName("numFacilities") val numFacilities: Int? = null,
    /** Date exported from database */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** Short category name */
    @SerialName("shortCategory") @get:JvmName("shortCategory") val shortCategory: String? = null,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun naics(naics: String?): FinalStage

        fun numFacilities(numFacilities: Int?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun shortCategory(shortCategory: String?): FinalStage

        fun build(): CdrIndustrialSummaryResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var naics: String? = null
        private var numFacilities: Int? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var shortCategory: String? = null

        constructor()

        constructor(from: CdrIndustrialSummaryResponse) {
            id = from.id
            cichemId = from.cichemId
            naics = from.naics
            numFacilities = from.numFacilities
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            shortCategory = from.shortCategory
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun naics(naics: String?): Builder = apply { this.naics = naics }

        override fun numFacilities(numFacilities: Int?): Builder = apply {
            this.numFacilities = numFacilities
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun shortCategory(shortCategory: String?): Builder = apply {
            this.shortCategory = shortCategory
        }

        override fun build(): CdrIndustrialSummaryResponse =
            CdrIndustrialSummaryResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                naics = naics,
                numFacilities = numFacilities,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                shortCategory = shortCategory,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CdrIndustrialSummaryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                naics == other.naics &&
                numFacilities == other.numFacilities &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                shortCategory == other.shortCategory)

    override fun hashCode(): Int =
        Objects.hash(id, cichemId, naics, numFacilities, exportDate, dataVersion, shortCategory)

    override fun toString(): String =
        "CdrIndustrialSummaryResponse{id=$id, cichemId=$cichemId, naics=$naics, numFacilities=$numFacilities, exportDate=$exportDate, dataVersion=$dataVersion, shortCategory=$shortCategory}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CdrIndustrialSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
