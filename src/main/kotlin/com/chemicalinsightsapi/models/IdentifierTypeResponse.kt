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

/** Identifier type metadata from CIIW Chemistry (cichem_views.mv_identifier_types) */
@Serializable(with = IdentifierTypeResponse.Serializer::class)
@KeepGeneratedSerializer
class IdentifierTypeResponse
private constructor(
    /** Data Platform surrogate key */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Name of identifier type */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Description of identifier type */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** F-string URL template for identifier hyperlinks */
    @SerialName("urlTemplate") @get:JvmName("urlTemplate") val urlTemplate: String? = null,
    /** Sort order for identifier types (ascending, lower first) */
    @SerialName("sortOrder") @get:JvmName("sortOrder") val sortOrder: Int? = null,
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

        fun urlTemplate(urlTemplate: String?): FinalStage

        fun sortOrder(sortOrder: Int?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): IdentifierTypeResponse
    }

    private class Builder : IdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var name: String? = null
        private var description: String? = null
        private var urlTemplate: String? = null
        private var sortOrder: Int? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: IdentifierTypeResponse) {
            id = from.id
            name = from.name
            description = from.description
            urlTemplate = from.urlTemplate
            sortOrder = from.sortOrder
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun urlTemplate(urlTemplate: String?): Builder = apply {
            this.urlTemplate = urlTemplate
        }

        override fun sortOrder(sortOrder: Int?): Builder = apply { this.sortOrder = sortOrder }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): IdentifierTypeResponse =
            IdentifierTypeResponse(
                id = checkNotNull(id) { "id is required" },
                name = name,
                description = description,
                urlTemplate = urlTemplate,
                sortOrder = sortOrder,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IdentifierTypeResponse &&
                id == other.id &&
                name == other.name &&
                description == other.description &&
                urlTemplate == other.urlTemplate &&
                sortOrder == other.sortOrder &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(id, name, description, urlTemplate, sortOrder, exportDate, dataVersion)

    override fun toString(): String =
        "IdentifierTypeResponse{id=$id, name=$name, description=$description, urlTemplate=$urlTemplate, sortOrder=$sortOrder, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IdentifierTypeResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
