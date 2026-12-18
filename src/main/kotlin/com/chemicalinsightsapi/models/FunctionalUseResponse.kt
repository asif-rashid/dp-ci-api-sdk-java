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

/** Functional use data for chemicals in CiExpo-Use */
@Serializable(with = FunctionalUseResponse.Serializer::class)
@KeepGeneratedSerializer
class FunctionalUseResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical Insights Registry of Chemicals Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Functional use as reported in source document */
    @SerialName("reportedFunctionalUse")
    @get:JvmName("reportedFunctionalUse")
    val reportedFunctionalUse: String? = null,
    /** Chemical function category, either OECD harmonized category or custom harmonized category */
    @SerialName("functionCategory")
    @get:JvmName("functionCategory")
    val functionCategory: String? = null,
    /** Title of source document reporting functional use */
    @SerialName("documentTitle") @get:JvmName("documentTitle") val documentTitle: String? = null,
    /** Organization associated with source document */
    @SerialName("organization") @get:JvmName("organization") val organization: String? = null,
    /** Type of source document */
    @SerialName("documentType") @get:JvmName("documentType") val documentType: String? = null,
    /** Date of source document, if available */
    @SerialName("documentDate") @get:JvmName("documentDate") val documentDate: String? = null,
    /** Date exported from database */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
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

        fun reportedFunctionalUse(reportedFunctionalUse: String?): FinalStage

        fun functionCategory(functionCategory: String?): FinalStage

        fun documentTitle(documentTitle: String?): FinalStage

        fun organization(organization: String?): FinalStage

        fun documentType(documentType: String?): FinalStage

        fun documentDate(documentDate: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): FunctionalUseResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var reportedFunctionalUse: String? = null
        private var functionCategory: String? = null
        private var documentTitle: String? = null
        private var organization: String? = null
        private var documentType: String? = null
        private var documentDate: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: FunctionalUseResponse) {
            id = from.id
            cichemId = from.cichemId
            reportedFunctionalUse = from.reportedFunctionalUse
            functionCategory = from.functionCategory
            documentTitle = from.documentTitle
            organization = from.organization
            documentType = from.documentType
            documentDate = from.documentDate
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun reportedFunctionalUse(reportedFunctionalUse: String?): Builder = apply {
            this.reportedFunctionalUse = reportedFunctionalUse
        }

        override fun functionCategory(functionCategory: String?): Builder = apply {
            this.functionCategory = functionCategory
        }

        override fun documentTitle(documentTitle: String?): Builder = apply {
            this.documentTitle = documentTitle
        }

        override fun organization(organization: String?): Builder = apply {
            this.organization = organization
        }

        override fun documentType(documentType: String?): Builder = apply {
            this.documentType = documentType
        }

        override fun documentDate(documentDate: String?): Builder = apply {
            this.documentDate = documentDate
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): FunctionalUseResponse =
            FunctionalUseResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                reportedFunctionalUse = reportedFunctionalUse,
                functionCategory = functionCategory,
                documentTitle = documentTitle,
                organization = organization,
                documentType = documentType,
                documentDate = documentDate,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is FunctionalUseResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                reportedFunctionalUse == other.reportedFunctionalUse &&
                functionCategory == other.functionCategory &&
                documentTitle == other.documentTitle &&
                organization == other.organization &&
                documentType == other.documentType &&
                documentDate == other.documentDate &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            reportedFunctionalUse,
            functionCategory,
            documentTitle,
            organization,
            documentType,
            documentDate,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "FunctionalUseResponse{id=$id, cichemId=$cichemId, reportedFunctionalUse=$reportedFunctionalUse, functionCategory=$functionCategory, documentTitle=$documentTitle, organization=$organization, documentType=$documentType, documentDate=$documentDate, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<FunctionalUseResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
