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

/** Hazard carcinogenic classification record */
@Serializable(with = CarcinogenicClassificationResponse.Serializer::class)
@KeepGeneratedSerializer
class CarcinogenicClassificationResponse
private constructor(
    /** Date when data was exported from database version */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox generic substance ID */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** The institution or group that the observation was taken from to insert into toxval */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
    /** The way in which the study group was exposed to the chemical being studied */
    @SerialName("exposureRoute") @get:JvmName("exposureRoute") val exposureRoute: String? = null,
    /** Web link to the source */
    @SerialName("sourceUrl") @get:JvmName("sourceUrl") val sourceUrl: String? = null,
    /** TBD */
    @SerialName("citation") @get:JvmName("citation") val citation: String? = null,
    /** TBD */
    @SerialName("studyYear") @get:JvmName("studyYear") val studyYear: String? = null,
    /** TBD */
    @SerialName("reportYear") @get:JvmName("reportYear") val reportYear: String? = null,
    /** Autoincrement unique record identifier column */
    @SerialName("id") @get:JvmName("id") val id: Int,
    /** TBD */
    @SerialName("carcinogenicClassification")
    @get:JvmName("carcinogenicClassification")
    val carcinogenicClassification: String? = null,
) : JsonSerializable {

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): IdStage
    }

    interface IdStage {
        fun id(id: Int): FinalStage
    }

    interface FinalStage {
        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun source(source: String?): FinalStage

        fun exposureRoute(exposureRoute: String?): FinalStage

        fun sourceUrl(sourceUrl: String?): FinalStage

        fun citation(citation: String?): FinalStage

        fun studyYear(studyYear: String?): FinalStage

        fun reportYear(reportYear: String?): FinalStage

        fun id(id: Int): FinalStage

        fun carcinogenicClassification(carcinogenicClassification: String?): FinalStage

        fun build(): CarcinogenicClassificationResponse
    }

    private class Builder :
        ExportDateStage, DataVersionStage, CichemIdStage, DtxsidStage, IdStage, FinalStage {
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var source: String? = null
        private var exposureRoute: String? = null
        private var sourceUrl: String? = null
        private var citation: String? = null
        private var studyYear: String? = null
        private var reportYear: String? = null
        private var id: Int? = null
        private var carcinogenicClassification: String? = null

        constructor()

        constructor(from: CarcinogenicClassificationResponse) {
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            source = from.source
            exposureRoute = from.exposureRoute
            sourceUrl = from.sourceUrl
            citation = from.citation
            studyYear = from.studyYear
            reportYear = from.reportYear
            id = from.id
            carcinogenicClassification = from.carcinogenicClassification
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun exposureRoute(exposureRoute: String?): Builder = apply {
            this.exposureRoute = exposureRoute
        }

        override fun sourceUrl(sourceUrl: String?): Builder = apply { this.sourceUrl = sourceUrl }

        override fun citation(citation: String?): Builder = apply { this.citation = citation }

        override fun studyYear(studyYear: String?): Builder = apply { this.studyYear = studyYear }

        override fun reportYear(reportYear: String?): Builder = apply {
            this.reportYear = reportYear
        }

        override fun id(id: Int): Builder = apply { this.id = id }

        override fun carcinogenicClassification(carcinogenicClassification: String?): Builder =
            apply {
                this.carcinogenicClassification = carcinogenicClassification
            }

        override fun build(): CarcinogenicClassificationResponse =
            CarcinogenicClassificationResponse(
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                source = source,
                exposureRoute = exposureRoute,
                sourceUrl = sourceUrl,
                citation = citation,
                studyYear = studyYear,
                reportYear = reportYear,
                id = checkNotNull(id) { "id is required" },
                carcinogenicClassification = carcinogenicClassification,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CarcinogenicClassificationResponse &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                source == other.source &&
                exposureRoute == other.exposureRoute &&
                sourceUrl == other.sourceUrl &&
                citation == other.citation &&
                studyYear == other.studyYear &&
                reportYear == other.reportYear &&
                id == other.id &&
                carcinogenicClassification == other.carcinogenicClassification)

    override fun hashCode(): Int =
        Objects.hash(
            exportDate,
            dataVersion,
            cichemId,
            dtxsid,
            source,
            exposureRoute,
            sourceUrl,
            citation,
            studyYear,
            reportYear,
            id,
            carcinogenicClassification,
        )

    override fun toString(): String =
        "CarcinogenicClassificationResponse{exportDate=$exportDate, dataVersion=$dataVersion, cichemId=$cichemId, dtxsid=$dtxsid, source=$source, exposureRoute=$exposureRoute, sourceUrl=$sourceUrl, citation=$citation, studyYear=$studyYear, reportYear=$reportYear, id=$id, carcinogenicClassification=$carcinogenicClassification}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CarcinogenicClassificationResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
