package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Aggregated chemical property values by property name for a cichem_id */
@Serializable(with = ChemicalPropertyCipherChemPropsResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalPropertyCipherChemPropsResponse
private constructor(
    /** Chemical identifier (cichem_id) */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Property name */
    @SerialName("propertyName") @get:JvmName("propertyName") val propertyName: String? = null,
    /** Median property value for the property set */
    @SerialName("propertyValue") @get:JvmName("propertyValue") val propertyValue: Double? = null,
    /** Units for the aggregated property value */
    @SerialName("unitsStd") @get:JvmName("unitsStd") val unitsStd: String? = null,
    /** Total number of matching records in the grouped set */
    @SerialName("numRecords") @get:JvmName("numRecords") val numRecords: Long? = null,
    /** Property description */
    @SerialName("description") @get:JvmName("description") val description: String? = null,
    /** Whether the source values are empirical or predicted */
    @SerialName("propertyType") @get:JvmName("propertyType") val propertyType: String? = null,
    /** Original source records aggregated into one property bucket as a JSON array */
    @SerialName("originalRecords")
    @get:JvmName("originalRecords")
    val originalRecords: JsonElement? = null,
) : JsonSerializable {

    /** Projection discriminator identifying this response variant */
    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-chem-props"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun propertyName(propertyName: String?): FinalStage

        fun propertyValue(propertyValue: Double?): FinalStage

        fun unitsStd(unitsStd: String?): FinalStage

        fun numRecords(numRecords: Long?): FinalStage

        fun description(description: String?): FinalStage

        fun propertyType(propertyType: String?): FinalStage

        fun originalRecords(originalRecords: JsonElement?): FinalStage

        fun build(): ChemicalPropertyCipherChemPropsResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var propertyName: String? = null
        private var propertyValue: Double? = null
        private var unitsStd: String? = null
        private var numRecords: Long? = null
        private var description: String? = null
        private var propertyType: String? = null
        private var originalRecords: JsonElement? = null

        constructor()

        constructor(from: ChemicalPropertyCipherChemPropsResponse) {
            cichemId = from.cichemId
            propertyName = from.propertyName
            propertyValue = from.propertyValue
            unitsStd = from.unitsStd
            numRecords = from.numRecords
            description = from.description
            propertyType = from.propertyType
            originalRecords = from.originalRecords
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun propertyName(propertyName: String?): Builder = apply {
            this.propertyName = propertyName
        }

        override fun propertyValue(propertyValue: Double?): Builder = apply {
            this.propertyValue = propertyValue
        }

        override fun unitsStd(unitsStd: String?): Builder = apply { this.unitsStd = unitsStd }

        override fun numRecords(numRecords: Long?): Builder = apply { this.numRecords = numRecords }

        override fun description(description: String?): Builder = apply {
            this.description = description
        }

        override fun propertyType(propertyType: String?): Builder = apply {
            this.propertyType = propertyType
        }

        override fun originalRecords(originalRecords: JsonElement?): Builder = apply {
            this.originalRecords = originalRecords
        }

        override fun build(): ChemicalPropertyCipherChemPropsResponse =
            ChemicalPropertyCipherChemPropsResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                propertyName = propertyName,
                propertyValue = propertyValue,
                unitsStd = unitsStd,
                numRecords = numRecords,
                description = description,
                propertyType = propertyType,
                originalRecords = originalRecords,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalPropertyCipherChemPropsResponse &&
                cichemId == other.cichemId &&
                propertyName == other.propertyName &&
                propertyValue == other.propertyValue &&
                unitsStd == other.unitsStd &&
                numRecords == other.numRecords &&
                description == other.description &&
                propertyType == other.propertyType &&
                originalRecords == other.originalRecords)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            propertyName,
            propertyValue,
            unitsStd,
            numRecords,
            description,
            propertyType,
            originalRecords,
        )

    override fun toString(): String =
        "ChemicalPropertyCipherChemPropsResponse{cichemId=$cichemId, propertyName=$propertyName, propertyValue=$propertyValue, unitsStd=$unitsStd, numRecords=$numRecords, description=$description, propertyType=$propertyType, originalRecords=$originalRecords, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalPropertyCipherChemPropsResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
