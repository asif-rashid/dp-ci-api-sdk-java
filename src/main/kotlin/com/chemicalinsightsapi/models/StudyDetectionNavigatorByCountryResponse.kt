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

/** Study detections aggregated by country and medium for Navigator group population analysis */
@Serializable(with = StudyDetectionNavigatorByCountryResponse.Serializer::class)
@KeepGeneratedSerializer
class StudyDetectionNavigatorByCountryResponse
private constructor(
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Harmonized medium classification */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null,
    /** Country name for grouping */
    @SerialName("country") @get:JvmName("country") val country: String? = null,
    /** Count of distinct studies */
    @SerialName("nStudies") @get:JvmName("nStudies") val nStudies: Long? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-grp-pop-by-country"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun country(country: String?): FinalStage

        fun nStudies(nStudies: Long?): FinalStage

        fun build(): StudyDetectionNavigatorByCountryResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var harmonizedMedium: String? = null
        private var country: String? = null
        private var nStudies: Long? = null

        constructor()

        constructor(from: StudyDetectionNavigatorByCountryResponse) {
            cichemId = from.cichemId
            harmonizedMedium = from.harmonizedMedium
            country = from.country
            nStudies = from.nStudies
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun country(country: String?): Builder = apply { this.country = country }

        override fun nStudies(nStudies: Long?): Builder = apply { this.nStudies = nStudies }

        override fun build(): StudyDetectionNavigatorByCountryResponse =
            StudyDetectionNavigatorByCountryResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                harmonizedMedium = harmonizedMedium,
                country = country,
                nStudies = nStudies,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is StudyDetectionNavigatorByCountryResponse &&
                cichemId == other.cichemId &&
                harmonizedMedium == other.harmonizedMedium &&
                country == other.country &&
                nStudies == other.nStudies)

    override fun hashCode(): Int = Objects.hash(cichemId, harmonizedMedium, country, nStudies)

    override fun toString(): String =
        "StudyDetectionNavigatorByCountryResponse{cichemId=$cichemId, harmonizedMedium=$harmonizedMedium, country=$country, nStudies=$nStudies, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<StudyDetectionNavigatorByCountryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
