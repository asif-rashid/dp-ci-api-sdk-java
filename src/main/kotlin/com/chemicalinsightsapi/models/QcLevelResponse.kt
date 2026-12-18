package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** QC level metadata from CIIW Chemistry (cichem_views.mv_qc_levels) */
@Serializable(with = QcLevelResponse.Serializer::class)
@KeepGeneratedSerializer
class QcLevelResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Name of QC level */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Description of QC level */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Weight of QC level (higher weight = higher confidence) */
    @SerialName("weight") @get:JvmName("weight") val weight: Double? = null,
    /** Number of chemicals assigned to this QC level */
    @SerialName("chemicalCount") @get:JvmName("chemicalCount") val chemicalCount: Long? = null,
    /** Date of export */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Version of the data */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun name(name: String?): FinalStage

        fun description(description: String?): FinalStage

        fun weight(weight: Double?): FinalStage

        fun chemicalCount(chemicalCount: Long?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): QcLevelResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var weight: Double? = null
        private var chemicalCount: Long? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: QcLevelResponse) {
            id = from.id
            name = from.name
            description = from.description
            weight = from.weight
            chemicalCount = from.chemicalCount
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun weight(weight: Double?): Builder = apply { this.weight = weight }

        override fun chemicalCount(chemicalCount: Long?): Builder = apply {
            this.chemicalCount = chemicalCount
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): QcLevelResponse =
            QcLevelResponse(
                id = checkNotNull(id) { "id is required" },
                name = name,
                description = description,
                weight = weight,
                chemicalCount = chemicalCount,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is QcLevelResponse &&
                id == other.id &&
                name == other.name &&
                description == other.description &&
                weight == other.weight &&
                chemicalCount == other.chemicalCount &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, name, description, weight, chemicalCount, exportDate, dataVersion)

    override fun toString(): String =
        "QcLevelResponse{id=$id, name=$name, description=$description, weight=$weight, chemicalCount=$chemicalCount, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<QcLevelResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
