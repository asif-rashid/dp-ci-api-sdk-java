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

/** Cipher emission summary with source, country/region grouping, and record count */
@Serializable(with = NavigatorEmissionSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class NavigatorEmissionSummaryResponse
private constructor(
    /** Source identifier */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
    /** Country or region */
    @SerialName("countryRegion") @get:JvmName("countryRegion") val countryRegion: String? = null,
    /** Total number of records */
    @SerialName("totalRecords") @get:JvmName("totalRecords") val totalRecords: Long? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-emission-summary"

    interface FinalStage {
        fun source(source: String?): FinalStage

        fun countryRegion(countryRegion: String?): FinalStage

        fun totalRecords(totalRecords: Long?): FinalStage

        fun build(): NavigatorEmissionSummaryResponse
    }

    private class Builder : FinalStage {
        private var source: String? = null
        private var countryRegion: String? = null
        private var totalRecords: Long? = null

        constructor()

        constructor(from: NavigatorEmissionSummaryResponse) {
            source = from.source
            countryRegion = from.countryRegion
            totalRecords = from.totalRecords
        }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun countryRegion(countryRegion: String?): Builder = apply {
            this.countryRegion = countryRegion
        }

        override fun totalRecords(totalRecords: Long?): Builder = apply {
            this.totalRecords = totalRecords
        }

        override fun build(): NavigatorEmissionSummaryResponse =
            NavigatorEmissionSummaryResponse(
                source = source,
                countryRegion = countryRegion,
                totalRecords = totalRecords,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NavigatorEmissionSummaryResponse &&
                source == other.source &&
                countryRegion == other.countryRegion &&
                totalRecords == other.totalRecords)

    override fun hashCode(): Int = Objects.hash(source, countryRegion, totalRecords)

    override fun toString(): String =
        "NavigatorEmissionSummaryResponse{source=$source, countryRegion=$countryRegion, totalRecords=$totalRecords, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NavigatorEmissionSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
