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

/** Predicted exposures from the SEEM framework for chemicals (detail projection) */
@Serializable(with = IntakePredictionDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class IntakePredictionDetailResponse
private constructor(
    /** Table primary key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** EPA DSSTox Substance Identifier */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Chemical within SEEM domain */
    @SerialName("inSeemAd") @get:JvmName("inSeemAd") val inSeemAd: Boolean? = null,
    /** Lower (2.5 percentile) credible interval on median exposure prediction */
    @SerialName("p2_5") @get:JvmName("p25") val p25: Double? = null,
    /** Median exposure prediction */
    @SerialName("p50") @get:JvmName("p50") val p50: Double? = null,
    /** Upper (97.5 percentile) credible interval on median exposure prediction */
    @SerialName("p97_5") @get:JvmName("p975") val p975: Double? = null,
    /** Cohort associated with prediction */
    @SerialName("demographic") @get:JvmName("demographic") val demographic: String? = null,
    /** Exposure prediction method */
    @SerialName("method") @get:JvmName("method") val method: String? = null,
    /** Full name of exposure prediction method */
    @SerialName("fullName") @get:JvmName("fullName") val fullName: String? = null,
    /** Year of publication */
    @SerialName("year") @get:JvmName("year") val year: String? = null,
    /** Publication associated with prediction */
    @SerialName("reference") @get:JvmName("reference") val reference: String? = null,
    /** DOI of publication */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Metric units */
    @SerialName("units") @get:JvmName("units") val units: String? = null,
    /** Type of exposure prediction */
    @SerialName("type") @get:JvmName("type") val type: String? = null,
    /** Percentile of prediction for chemical within method and demographic */
    @SerialName("methodDemographicPercentile")
    @get:JvmName("methodDemographicPercentile")
    val methodDemographicPercentile: Double? = null,
    /** Rank of the exposure for the chemical within method and demographic */
    @SerialName("methodDemographicRank")
    @get:JvmName("methodDemographicRank")
    val methodDemographicRank: Int? = null,
    /** Flag for a chemical with SEEM p97_5 > 0.1 */
    @SerialName("highSeem") @get:JvmName("highSeem") val highSeem: Boolean? = null,
    /** Date exported from database */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "detail"

    interface IdStage {
        fun id(id: Long): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): CichemIdStage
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

        fun dtxsid(dtxsid: String): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun inSeemAd(inSeemAd: Boolean?): FinalStage

        fun p25(p25: Double?): FinalStage

        fun p50(p50: Double?): FinalStage

        fun p975(p975: Double?): FinalStage

        fun demographic(demographic: String?): FinalStage

        fun method(method: String?): FinalStage

        fun fullName(fullName: String?): FinalStage

        fun year(year: String?): FinalStage

        fun reference(reference: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun units(units: String?): FinalStage

        fun type(type: String?): FinalStage

        fun methodDemographicPercentile(methodDemographicPercentile: Double?): FinalStage

        fun methodDemographicRank(methodDemographicRank: Int?): FinalStage

        fun highSeem(highSeem: Boolean?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): IntakePredictionDetailResponse
    }

    private class Builder :
        IdStage, DtxsidStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var dtxsid: String? = null
        private var cichemId: String? = null
        private var inSeemAd: Boolean? = null
        private var p25: Double? = null
        private var p50: Double? = null
        private var p975: Double? = null
        private var demographic: String? = null
        private var method: String? = null
        private var fullName: String? = null
        private var year: String? = null
        private var reference: String? = null
        private var doi: String? = null
        private var units: String? = null
        private var type: String? = null
        private var methodDemographicPercentile: Double? = null
        private var methodDemographicRank: Int? = null
        private var highSeem: Boolean? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: IntakePredictionDetailResponse) {
            id = from.id
            dtxsid = from.dtxsid
            cichemId = from.cichemId
            inSeemAd = from.inSeemAd
            p25 = from.p25
            p50 = from.p50
            p975 = from.p975
            demographic = from.demographic
            method = from.method
            fullName = from.fullName
            year = from.year
            reference = from.reference
            doi = from.doi
            units = from.units
            type = from.type
            methodDemographicPercentile = from.methodDemographicPercentile
            methodDemographicRank = from.methodDemographicRank
            highSeem = from.highSeem
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun inSeemAd(inSeemAd: Boolean?): Builder = apply { this.inSeemAd = inSeemAd }

        override fun p25(p25: Double?): Builder = apply { this.p25 = p25 }

        override fun p50(p50: Double?): Builder = apply { this.p50 = p50 }

        override fun p975(p975: Double?): Builder = apply { this.p975 = p975 }

        override fun demographic(demographic: String?): Builder = apply {
            this.demographic = demographic
        }

        override fun method(method: String?): Builder = apply { this.method = method }

        override fun fullName(fullName: String?): Builder = apply { this.fullName = fullName }

        override fun year(year: String?): Builder = apply { this.year = year }

        override fun reference(reference: String?): Builder = apply { this.reference = reference }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun units(units: String?): Builder = apply { this.units = units }

        override fun type(type: String?): Builder = apply { this.type = type }

        override fun methodDemographicPercentile(methodDemographicPercentile: Double?): Builder =
            apply {
                this.methodDemographicPercentile = methodDemographicPercentile
            }

        override fun methodDemographicRank(methodDemographicRank: Int?): Builder = apply {
            this.methodDemographicRank = methodDemographicRank
        }

        override fun highSeem(highSeem: Boolean?): Builder = apply { this.highSeem = highSeem }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): IntakePredictionDetailResponse =
            IntakePredictionDetailResponse(
                id = checkNotNull(id) { "id is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                inSeemAd = inSeemAd,
                p25 = p25,
                p50 = p50,
                p975 = p975,
                demographic = demographic,
                method = method,
                fullName = fullName,
                year = year,
                reference = reference,
                doi = doi,
                units = units,
                type = type,
                methodDemographicPercentile = methodDemographicPercentile,
                methodDemographicRank = methodDemographicRank,
                highSeem = highSeem,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePredictionDetailResponse &&
                id == other.id &&
                dtxsid == other.dtxsid &&
                cichemId == other.cichemId &&
                inSeemAd == other.inSeemAd &&
                p25 == other.p25 &&
                p50 == other.p50 &&
                p975 == other.p975 &&
                demographic == other.demographic &&
                method == other.method &&
                fullName == other.fullName &&
                year == other.year &&
                reference == other.reference &&
                doi == other.doi &&
                units == other.units &&
                type == other.type &&
                methodDemographicPercentile == other.methodDemographicPercentile &&
                methodDemographicRank == other.methodDemographicRank &&
                highSeem == other.highSeem &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            dtxsid,
            cichemId,
            inSeemAd,
            p25,
            p50,
            p975,
            demographic,
            method,
            fullName,
            year,
            reference,
            doi,
            units,
            type,
            methodDemographicPercentile,
            methodDemographicRank,
            highSeem,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "IntakePredictionDetailResponse{id=$id, dtxsid=$dtxsid, cichemId=$cichemId, inSeemAd=$inSeemAd, p25=$p25, p50=$p50, p975=$p975, demographic=$demographic, method=$method, fullName=$fullName, year=$year, reference=$reference, doi=$doi, units=$units, type=$type, methodDemographicPercentile=$methodDemographicPercentile, methodDemographicRank=$methodDemographicRank, highSeem=$highSeem, exportDate=$exportDate, dataVersion=$dataVersion, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IntakePredictionDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
