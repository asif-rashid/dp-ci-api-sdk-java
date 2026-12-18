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

/** Detail projection of chemical properties using the current v1 schema */
@Serializable(with = ChemicalPropertyDetailResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalPropertyDetailResponse
private constructor(
    /** Internal record identifier */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Chemical identifier (cichem_id) */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Data export date (ISO-8601 timestamp) */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Data version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** Standardized property value */
    @SerialName("valueStd") @get:JvmName("valueStd") val valueStd: Double? = null,
    /** Standard units for value_std */
    @SerialName("unitsStd") @get:JvmName("unitsStd") val unitsStd: String? = null,
    /** Numeric property value before unit standardization */
    @SerialName("originalValue") @get:JvmName("originalValue") val originalValue: Double? = null,
    /** Units reported by the source */
    @SerialName("originalUnits") @get:JvmName("originalUnits") val originalUnits: String? = null,
    /** Record-level metadata as JSON; structure varies by source */
    @SerialName("details") @get:JvmName("details") val details: JsonElement? = null,
    /** Source name for the record */
    @SerialName("sourceName") @get:JvmName("sourceName") val sourceName: String? = null,
    /** Full citation or reference text for the source */
    @SerialName("sourceText") @get:JvmName("sourceText") val sourceText: String? = null,
    /** URL associated with the source */
    @SerialName("url") @get:JvmName("url") val url: String? = null,
    /** Whether the record is empirical/measured */
    @SerialName("empirical") @get:JvmName("empirical") val empirical: Boolean? = null,
    /** Name of the property */
    @SerialName("propertyName") @get:JvmName("propertyName") val propertyName: String? = null,
    /** Description of the property */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** QC level for the record */
    @SerialName("qcLevel") @get:JvmName("qcLevel") val qcLevel: String? = null,
    /** QC level description */
    @SerialName("qcDescription") @get:JvmName("qcDescription") val qcDescription: String? = null,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "detail"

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

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun valueStd(valueStd: Double?): FinalStage

        fun unitsStd(unitsStd: String?): FinalStage

        fun originalValue(originalValue: Double?): FinalStage

        fun originalUnits(originalUnits: String?): FinalStage

        fun details(details: JsonElement?): FinalStage

        fun sourceName(sourceName: String?): FinalStage

        fun sourceText(sourceText: String?): FinalStage

        fun url(url: String?): FinalStage

        fun empirical(empirical: Boolean?): FinalStage

        fun propertyName(propertyName: String?): FinalStage

        fun description(description: String?): FinalStage

        fun qcLevel(qcLevel: String?): FinalStage

        fun qcDescription(qcDescription: String?): FinalStage

        fun build(): ChemicalPropertyDetailResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var valueStd: Double? = null
        private var unitsStd: String? = null
        private var originalValue: Double? = null
        private var originalUnits: String? = null
        private var details: JsonElement? = null
        private var sourceName: String? = null
        private var sourceText: String? = null
        private var url: String? = null
        private var empirical: Boolean? = null
        private var propertyName: String? = null
        private var description: String? = null
        private var qcLevel: String? = null
        private var qcDescription: String? = null

        constructor()

        constructor(from: ChemicalPropertyDetailResponse) {
            id = from.id
            cichemId = from.cichemId
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            valueStd = from.valueStd
            unitsStd = from.unitsStd
            originalValue = from.originalValue
            originalUnits = from.originalUnits
            details = from.details
            sourceName = from.sourceName
            sourceText = from.sourceText
            url = from.url
            empirical = from.empirical
            propertyName = from.propertyName
            description = from.description
            qcLevel = from.qcLevel
            qcDescription = from.qcDescription
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun valueStd(valueStd: Double?): Builder = apply { this.valueStd = valueStd }

        override fun unitsStd(unitsStd: String?): Builder = apply { this.unitsStd = unitsStd }

        override fun originalValue(originalValue: Double?): Builder = apply {
            this.originalValue = originalValue
        }

        override fun originalUnits(originalUnits: String?): Builder = apply {
            this.originalUnits = originalUnits
        }

        override fun details(details: JsonElement?): Builder = apply { this.details = details }

        override fun sourceName(sourceName: String?): Builder = apply {
            this.sourceName = sourceName
        }

        override fun sourceText(sourceText: String?): Builder = apply {
            this.sourceText = sourceText
        }

        override fun url(url: String?): Builder = apply { this.url = url }

        override fun empirical(empirical: Boolean?): Builder = apply { this.empirical = empirical }

        override fun propertyName(propertyName: String?): Builder = apply {
            this.propertyName = propertyName
        }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun qcLevel(qcLevel: String?): Builder = apply { this.qcLevel = qcLevel }

        override fun qcDescription(qcDescription: String?): Builder = apply {
            this.qcDescription = qcDescription
        }

        override fun build(): ChemicalPropertyDetailResponse =
            ChemicalPropertyDetailResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                valueStd = valueStd,
                unitsStd = unitsStd,
                originalValue = originalValue,
                originalUnits = originalUnits,
                details = details,
                sourceName = sourceName,
                sourceText = sourceText,
                url = url,
                empirical = empirical,
                propertyName = propertyName,
                description = description,
                qcLevel = qcLevel,
                qcDescription = qcDescription,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalPropertyDetailResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                valueStd == other.valueStd &&
                unitsStd == other.unitsStd &&
                originalValue == other.originalValue &&
                originalUnits == other.originalUnits &&
                details == other.details &&
                sourceName == other.sourceName &&
                sourceText == other.sourceText &&
                url == other.url &&
                empirical == other.empirical &&
                propertyName == other.propertyName &&
                description == other.description &&
                qcLevel == other.qcLevel &&
                qcDescription == other.qcDescription)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            exportDate,
            dataVersion,
            valueStd,
            unitsStd,
            originalValue,
            originalUnits,
            details,
            sourceName,
            sourceText,
            url,
            empirical,
            propertyName,
            description,
            qcLevel,
            qcDescription,
        )

    override fun toString(): String =
        "ChemicalPropertyDetailResponse{id=$id, cichemId=$cichemId, exportDate=$exportDate, dataVersion=$dataVersion, valueStd=$valueStd, unitsStd=$unitsStd, originalValue=$originalValue, originalUnits=$originalUnits, details=$details, sourceName=$sourceName, sourceText=$sourceText, url=$url, empirical=$empirical, propertyName=$propertyName, description=$description, qcLevel=$qcLevel, qcDescription=$qcDescription, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalPropertyDetailResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
