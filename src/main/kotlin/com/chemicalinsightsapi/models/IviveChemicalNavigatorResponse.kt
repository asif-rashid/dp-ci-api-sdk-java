package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** IVIVE chemicals Cipher projection with display-formatted values for UI consumption */
@Serializable(with = IviveChemicalNavigatorResponse.Serializer::class)
@KeepGeneratedSerializer
class IviveChemicalNavigatorResponse
private constructor(
    /** Surrogate row identifier for the materialized view. */
    @SerialName("id") @get:JvmName("id") val id: Long,
    /** Internal chemical identifier used by Chemical Insights. */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Name of the physico-chemical property (e.g. molecular weight, logP, pKa). */
    @SerialName("chempropProperty")
    @get:JvmName("chempropProperty")
    val chempropProperty: String? = null,
    /** Value of the physico-chemical property. */
    @SerialName("chempropValue") @get:JvmName("chempropValue") val chempropValue: String? = null,
    /** Date this materialized view was refreshed/exported. */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual LocalDate,
    /** Semantic version of the data contract for this materialized view. */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /**
     * Display-formatted value with business logic applied for UI rendering. Format varies by
     * property: logP shows 'logP: {value}', logHenry includes volatility classification,
     * plasmaIonization shows capitalized value with pH suffix, pKa fields show equilibria or
     * absence message, logD74 and logMA have descriptive prefixes. Returns null for unrecognized
     * properties.
     */
    @SerialName("displayValue") @get:JvmName("displayValue") val displayValue: String? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-ivive-chemicals"

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: LocalDate): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun id(id: Long): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun chempropProperty(chempropProperty: String?): FinalStage

        fun chempropValue(chempropValue: String?): FinalStage

        fun exportDate(exportDate: LocalDate): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun displayValue(displayValue: String?): FinalStage

        fun build(): IviveChemicalNavigatorResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var chempropProperty: String? = null
        private var chempropValue: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null
        private var displayValue: String? = null

        constructor()

        constructor(from: IviveChemicalNavigatorResponse) {
            id = from.id
            cichemId = from.cichemId
            chempropProperty = from.chempropProperty
            chempropValue = from.chempropValue
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            displayValue = from.displayValue
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun chempropProperty(chempropProperty: String?): Builder = apply {
            this.chempropProperty = chempropProperty
        }

        override fun chempropValue(chempropValue: String?): Builder = apply {
            this.chempropValue = chempropValue
        }

        override fun exportDate(exportDate: LocalDate): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun displayValue(displayValue: String?): Builder = apply {
            this.displayValue = displayValue
        }

        override fun build(): IviveChemicalNavigatorResponse =
            IviveChemicalNavigatorResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                chempropProperty = chempropProperty,
                chempropValue = chempropValue,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                displayValue = displayValue,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IviveChemicalNavigatorResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                chempropProperty == other.chempropProperty &&
                chempropValue == other.chempropValue &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                displayValue == other.displayValue)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            chempropProperty,
            chempropValue,
            exportDate,
            dataVersion,
            displayValue,
        )

    override fun toString(): String =
        "IviveChemicalNavigatorResponse{id=$id, cichemId=$cichemId, chempropProperty=$chempropProperty, chempropValue=$chempropValue, exportDate=$exportDate, dataVersion=$dataVersion, displayValue=$displayValue, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IviveChemicalNavigatorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
