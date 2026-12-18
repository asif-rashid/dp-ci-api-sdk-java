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

/** Detailed response for emission data with all available fields */
@Serializable(with = EmissionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class EmissionDetailResponse
private constructor(
    /** Emission record ID */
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
    /** Compartment and activity type */
    @SerialName("compartmentActivity")
    @get:JvmName("compartmentActivity")
    val compartmentActivity: String? = null,
    /** Reported emission amount */
    @SerialName("reportedAmount") @get:JvmName("reportedAmount") val reportedAmount: Double? = null,
    /** Units of measurement */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Emission amount normalized to kilograms */
    @SerialName("kgAmount") @get:JvmName("kgAmount") val kgAmount: Double? = null,
    /** Country or region */
    @SerialName("countryRegion") @get:JvmName("countryRegion") val countryRegion: String? = null,
    /** Reporting year */
    @SerialName("year") @get:JvmName("year") val year: String? = null,
    /** Data source name */
    @SerialName("sourceName") @get:JvmName("sourceName") val sourceName: String? = null,
    /** State or province associated with the emission record */
    @SerialName("stateProvince") @get:JvmName("stateProvince") val stateProvince: String? = null,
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

        fun compartmentActivity(compartmentActivity: String?): FinalStage

        fun reportedAmount(reportedAmount: Double?): FinalStage

        fun units(units: String?): FinalStage

        fun kgAmount(kgAmount: Double?): FinalStage

        fun countryRegion(countryRegion: String?): FinalStage

        fun year(year: String?): FinalStage

        fun sourceName(sourceName: String?): FinalStage

        fun stateProvince(stateProvince: String?): FinalStage

        fun shortName(shortName: String?): FinalStage

        fun sourceType(sourceType: String?): FinalStage

        fun description(description: String?): FinalStage

        fun link(link: String?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): EmissionDetailResponse
    }

    private class Builder :
        IdStage, CichemIdStage, DtxsidStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var reportedChemicalName: String? = null
        private var reportedChemicalId: String? = null
        private var compartmentActivity: String? = null
        private var reportedAmount: Double? = null
        private var units: String? = null
        private var kgAmount: Double? = null
        private var countryRegion: String? = null
        private var year: String? = null
        private var sourceName: String? = null
        private var stateProvince: String? = null
        private var shortName: String? = null
        private var sourceType: String? = null
        private var description: String? = null
        private var link: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: EmissionDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            reportedChemicalName = from.reportedChemicalName
            reportedChemicalId = from.reportedChemicalId
            compartmentActivity = from.compartmentActivity
            reportedAmount = from.reportedAmount
            units = from.units
            kgAmount = from.kgAmount
            countryRegion = from.countryRegion
            year = from.year
            sourceName = from.sourceName
            stateProvince = from.stateProvince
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

        override fun compartmentActivity(compartmentActivity: String?): Builder = apply {
            this.compartmentActivity = compartmentActivity
        }

        override fun reportedAmount(reportedAmount: Double?): Builder = apply {
            this.reportedAmount = reportedAmount
        }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun kgAmount(kgAmount: Double?): Builder = apply { this.kgAmount = kgAmount }

        override fun countryRegion(countryRegion: String?): Builder = apply {
            this.countryRegion = countryRegion
        }

        override fun year(year: String?): Builder = apply { this.year = year }

        override fun sourceName(sourceName: String?): Builder = apply {
            this.sourceName = sourceName
        }

        override fun stateProvince(stateProvince: String?): Builder = apply {
            this.stateProvince = stateProvince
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

        override fun build(): EmissionDetailResponse =
            EmissionDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                reportedChemicalName = reportedChemicalName,
                reportedChemicalId = reportedChemicalId,
                compartmentActivity = compartmentActivity,
                reportedAmount = reportedAmount,
                units = units,
                kgAmount = kgAmount,
                countryRegion = countryRegion,
                year = year,
                sourceName = sourceName,
                stateProvince = stateProvince,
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
            (other is EmissionDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                reportedChemicalName == other.reportedChemicalName &&
                reportedChemicalId == other.reportedChemicalId &&
                compartmentActivity == other.compartmentActivity &&
                reportedAmount == other.reportedAmount &&
                units == other.units &&
                kgAmount == other.kgAmount &&
                countryRegion == other.countryRegion &&
                year == other.year &&
                sourceName == other.sourceName &&
                stateProvince == other.stateProvince &&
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
            compartmentActivity,
            reportedAmount,
            units,
            kgAmount,
            countryRegion,
            year,
            sourceName,
            stateProvince,
            shortName,
            sourceType,
            description,
            link,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "EmissionDetailResponse{id=$id, cichemId=$cichemId, dtxsid=$dtxsid, reportedChemicalName=$reportedChemicalName, reportedChemicalId=$reportedChemicalId, compartmentActivity=$compartmentActivity, reportedAmount=$reportedAmount, units=$units, kgAmount=$kgAmount, countryRegion=$countryRegion, year=$year, sourceName=$sourceName, stateProvince=$stateProvince, shortName=$shortName, sourceType=$sourceType, description=$description, link=$link, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<EmissionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
