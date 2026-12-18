package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Detailed response for production and use volume data with all available fields */
@Serializable(with = ProductionUseDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class ProductionUseDetailResponse
private constructor(
    /** Production/use record ID */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Reported chemical name */
    @SerialName("reportedChemicalName")
    @get:JvmName("reportedChemicalName")
    val reportedChemicalName: String? = null,
    /** Reported chemical identifier from source */
    @SerialName("reportedChemicalId")
    @get:JvmName("reportedChemicalId")
    val reportedChemicalId: String? = null,
    /** Volume type (e.g., production, use) */
    @SerialName("volumeType") @get:JvmName("volumeType") val volumeType: String? = null,
    /** Reported minimum amount */
    @SerialName("reportedMinAmount")
    @get:JvmName("reportedMinAmount")
    val reportedMinAmount: Double? = null,
    /** Reported central (typical) amount */
    @SerialName("reportedCentralAmount")
    @get:JvmName("reportedCentralAmount")
    val reportedCentralAmount: Double? = null,
    /** Reported maximum amount */
    @SerialName("reportedMaxAmount")
    @get:JvmName("reportedMaxAmount")
    val reportedMaxAmount: Double? = null,
    /** Units of measurement */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Country or region */
    @SerialName("countryRegion") @get:JvmName("countryRegion") val countryRegion: String? = null,
    /** Reporting year */
    @SerialName("year") @get:JvmName("year") val year: String? = null,
    /** Indicates if central value represents bin geometric mean (1=yes, 0=no) */
    @SerialName("centralIsBinGm") @get:JvmName("centralIsBinGm") val centralIsBinGm: Int? = null,
    /** Maximum amount normalized to kilograms */
    @SerialName("kgMax") @get:JvmName("kgMax") val kgMax: Double? = null,
    /** Minimum amount normalized to kilograms */
    @SerialName("kgMin") @get:JvmName("kgMin") val kgMin: Double? = null,
    /** Central amount normalized to kilograms */
    @SerialName("kgCentral") @get:JvmName("kgCentral") val kgCentral: Double? = null,
    /** Country/region type classification */
    @SerialName("countryRegionType")
    @get:JvmName("countryRegionType")
    val countryRegionType: String? = null,
    /** Data source name */
    @SerialName("sourceName") @get:JvmName("sourceName") val sourceName: String? = null,
    /** Short source name */
    @SerialName("shortName") @get:JvmName("shortName") val shortName: String? = null,
    /** Source type classification */
    @SerialName("sourceType") @get:JvmName("sourceType") val sourceType: String? = null,
    /** Source description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Source reference link */
    @SerialName("link") @get:JvmName("link") val link: String? = null,
    /** Export date of the data */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "detail"

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): ExportDateStage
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

        fun dtxsid(dtxsid: String): FinalStage

        fun reportedChemicalName(reportedChemicalName: String?): FinalStage

        fun reportedChemicalId(reportedChemicalId: String?): FinalStage

        fun volumeType(volumeType: String?): FinalStage

        fun reportedMinAmount(reportedMinAmount: Double?): FinalStage

        fun reportedCentralAmount(reportedCentralAmount: Double?): FinalStage

        fun reportedMaxAmount(reportedMaxAmount: Double?): FinalStage

        fun units(units: String?): FinalStage

        fun countryRegion(countryRegion: String?): FinalStage

        fun year(year: String?): FinalStage

        fun centralIsBinGm(centralIsBinGm: Int?): FinalStage

        fun kgMax(kgMax: Double?): FinalStage

        fun kgMin(kgMin: Double?): FinalStage

        fun kgCentral(kgCentral: Double?): FinalStage

        fun countryRegionType(countryRegionType: String?): FinalStage

        fun sourceName(sourceName: String?): FinalStage

        fun shortName(shortName: String?): FinalStage

        fun sourceType(sourceType: String?): FinalStage

        fun description(description: String?): FinalStage

        fun link(link: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ProductionUseDetailResponse
    }

    private class Builder :
        IdStage, CichemIdStage, DtxsidStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var reportedChemicalName: String? = null
        private var reportedChemicalId: String? = null
        private var volumeType: String? = null
        private var reportedMinAmount: Double? = null
        private var reportedCentralAmount: Double? = null
        private var reportedMaxAmount: Double? = null
        private var units: String? = null
        private var countryRegion: String? = null
        private var year: String? = null
        private var centralIsBinGm: Int? = null
        private var kgMax: Double? = null
        private var kgMin: Double? = null
        private var kgCentral: Double? = null
        private var countryRegionType: String? = null
        private var sourceName: String? = null
        private var shortName: String? = null
        private var sourceType: String? = null
        private var description: String? = null
        private var link: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ProductionUseDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            reportedChemicalName = from.reportedChemicalName
            reportedChemicalId = from.reportedChemicalId
            volumeType = from.volumeType
            reportedMinAmount = from.reportedMinAmount
            reportedCentralAmount = from.reportedCentralAmount
            reportedMaxAmount = from.reportedMaxAmount
            units = from.units
            countryRegion = from.countryRegion
            year = from.year
            centralIsBinGm = from.centralIsBinGm
            kgMax = from.kgMax
            kgMin = from.kgMin
            kgCentral = from.kgCentral
            countryRegionType = from.countryRegionType
            sourceName = from.sourceName
            shortName = from.shortName
            sourceType = from.sourceType
            description = from.description
            link = from.link
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun reportedChemicalName(reportedChemicalName: String?): Builder = apply {
            this.reportedChemicalName = reportedChemicalName
        }

        override fun reportedChemicalId(reportedChemicalId: String?): Builder = apply {
            this.reportedChemicalId = reportedChemicalId
        }

        override fun volumeType(volumeType: String?): Builder = apply {
            this.volumeType = volumeType
        }

        override fun reportedMinAmount(reportedMinAmount: Double?): Builder = apply {
            this.reportedMinAmount = reportedMinAmount
        }

        override fun reportedCentralAmount(reportedCentralAmount: Double?): Builder = apply {
            this.reportedCentralAmount = reportedCentralAmount
        }

        override fun reportedMaxAmount(reportedMaxAmount: Double?): Builder = apply {
            this.reportedMaxAmount = reportedMaxAmount
        }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun countryRegion(countryRegion: String?): Builder = apply {
            this.countryRegion = countryRegion
        }

        override fun year(year: String?): Builder = apply { this.year = year }

        override fun centralIsBinGm(centralIsBinGm: Int?): Builder = apply {
            this.centralIsBinGm = centralIsBinGm
        }

        override fun kgMax(kgMax: Double?): Builder = apply { this.kgMax = kgMax }

        override fun kgMin(kgMin: Double?): Builder = apply { this.kgMin = kgMin }

        override fun kgCentral(kgCentral: Double?): Builder = apply { this.kgCentral = kgCentral }

        override fun countryRegionType(countryRegionType: String?): Builder = apply {
            this.countryRegionType = countryRegionType
        }

        override fun sourceName(sourceName: String?): Builder = apply {
            this.sourceName = sourceName
        }

        override fun shortName(shortName: String?): Builder = apply { this.shortName = shortName }

        override fun sourceType(sourceType: String?): Builder = apply {
            this.sourceType = sourceType
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun link(link: String?): Builder = apply { this.link = link }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): ProductionUseDetailResponse =
            ProductionUseDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                reportedChemicalName = reportedChemicalName,
                reportedChemicalId = reportedChemicalId,
                volumeType = volumeType,
                reportedMinAmount = reportedMinAmount,
                reportedCentralAmount = reportedCentralAmount,
                reportedMaxAmount = reportedMaxAmount,
                units = units,
                countryRegion = countryRegion,
                year = year,
                centralIsBinGm = centralIsBinGm,
                kgMax = kgMax,
                kgMin = kgMin,
                kgCentral = kgCentral,
                countryRegionType = countryRegionType,
                sourceName = sourceName,
                shortName = shortName,
                sourceType = sourceType,
                description = description,
                link = link,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProductionUseDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                reportedChemicalName == other.reportedChemicalName &&
                reportedChemicalId == other.reportedChemicalId &&
                volumeType == other.volumeType &&
                reportedMinAmount == other.reportedMinAmount &&
                reportedCentralAmount == other.reportedCentralAmount &&
                reportedMaxAmount == other.reportedMaxAmount &&
                units == other.units &&
                countryRegion == other.countryRegion &&
                year == other.year &&
                centralIsBinGm == other.centralIsBinGm &&
                kgMax == other.kgMax &&
                kgMin == other.kgMin &&
                kgCentral == other.kgCentral &&
                countryRegionType == other.countryRegionType &&
                sourceName == other.sourceName &&
                shortName == other.shortName &&
                sourceType == other.sourceType &&
                description == other.description &&
                link == other.link &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dtxsid,
            reportedChemicalName,
            reportedChemicalId,
            volumeType,
            reportedMinAmount,
            reportedCentralAmount,
            reportedMaxAmount,
            units,
            countryRegion,
            year,
            centralIsBinGm,
            kgMax,
            kgMin,
            kgCentral,
            countryRegionType,
            sourceName,
            shortName,
            sourceType,
            description,
            link,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ProductionUseDetailResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, reportedChemicalName=$reportedChemicalName, reportedChemicalId=$reportedChemicalId, volumeType=$volumeType, reportedMinAmount=$reportedMinAmount, reportedCentralAmount=$reportedCentralAmount, reportedMaxAmount=$reportedMaxAmount, units=$units, countryRegion=$countryRegion, year=$year, centralIsBinGm=$centralIsBinGm, kgMax=$kgMax, kgMin=$kgMin, kgCentral=$kgCentral, countryRegionType=$countryRegionType, sourceName=$sourceName, shortName=$shortName, sourceType=$sourceType, description=$description, link=$link, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ProductionUseDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
