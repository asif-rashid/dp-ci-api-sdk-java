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

/** Cipher production volume response with formatted display fields */
@Serializable(with = NavigatorProdVolResponse.Serializer::class)
@KeepGeneratedSerializer
class NavigatorProdVolResponse
private constructor(
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Reported chemical identifier */
    @SerialName("reportedChemicalId")
    @get:JvmName("reportedChemicalId")
    val reportedChemicalId: String? = null,
    /** Country/region type with formatted line breaks */
    @SerialName("countryRegionType")
    @get:JvmName("countryRegionType")
    val countryRegionType: String? = null,
    /** Year as integer */
    @SerialName("year") @get:JvmName("year") val year: Int? = null,
    /** Central amount normalized to kilograms */
    @SerialName("kgCentral") @get:JvmName("kgCentral") val kgCentral: Double? = null,
    /** Minimum amount normalized to kilograms */
    @SerialName("kgMin") @get:JvmName("kgMin") val kgMin: Double? = null,
    /** Maximum amount normalized to kilograms */
    @SerialName("kgMax") @get:JvmName("kgMax") val kgMax: Double? = null,
    /** Formatted hover text with region, year, and volume details */
    @SerialName("hoverText") @get:JvmName("hoverText") val hoverText: String? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-prod-vol"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun reportedChemicalId(reportedChemicalId: String?): FinalStage

        fun countryRegionType(countryRegionType: String?): FinalStage

        fun year(year: Int?): FinalStage

        fun kgCentral(kgCentral: Double?): FinalStage

        fun kgMin(kgMin: Double?): FinalStage

        fun kgMax(kgMax: Double?): FinalStage

        fun hoverText(hoverText: String?): FinalStage

        fun build(): NavigatorProdVolResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var reportedChemicalId: String? = null
        private var countryRegionType: String? = null
        private var year: Int? = null
        private var kgCentral: Double? = null
        private var kgMin: Double? = null
        private var kgMax: Double? = null
        private var hoverText: String? = null

        constructor()

        constructor(from: NavigatorProdVolResponse) {
            cichemId = from.cichemId
            reportedChemicalId = from.reportedChemicalId
            countryRegionType = from.countryRegionType
            year = from.year
            kgCentral = from.kgCentral
            kgMin = from.kgMin
            kgMax = from.kgMax
            hoverText = from.hoverText
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun reportedChemicalId(reportedChemicalId: String?): Builder = apply {
            this.reportedChemicalId = reportedChemicalId
        }

        override fun countryRegionType(countryRegionType: String?): Builder = apply {
            this.countryRegionType = countryRegionType
        }

        override fun year(year: Int?): Builder = apply { this.year = year }

        override fun kgCentral(kgCentral: Double?): Builder = apply { this.kgCentral = kgCentral }

        override fun kgMin(kgMin: Double?): Builder = apply { this.kgMin = kgMin }

        override fun kgMax(kgMax: Double?): Builder = apply { this.kgMax = kgMax }

        override fun hoverText(hoverText: String?): Builder = apply { this.hoverText = hoverText }

        override fun build(): NavigatorProdVolResponse =
            NavigatorProdVolResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                reportedChemicalId = reportedChemicalId,
                countryRegionType = countryRegionType,
                year = year,
                kgCentral = kgCentral,
                kgMin = kgMin,
                kgMax = kgMax,
                hoverText = hoverText,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NavigatorProdVolResponse &&
                cichemId == other.cichemId &&
                reportedChemicalId == other.reportedChemicalId &&
                countryRegionType == other.countryRegionType &&
                year == other.year &&
                kgCentral == other.kgCentral &&
                kgMin == other.kgMin &&
                kgMax == other.kgMax &&
                hoverText == other.hoverText)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            reportedChemicalId,
            countryRegionType,
            year,
            kgCentral,
            kgMin,
            kgMax,
            hoverText,
        )

    override fun toString(): String =
        "NavigatorProdVolResponse{cichemId=$cichemId, reportedChemicalId=$reportedChemicalId, countryRegionType=$countryRegionType, year=$year, kgCentral=$kgCentral, kgMin=$kgMin, kgMax=$kgMax, hoverText=$hoverText, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NavigatorProdVolResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
