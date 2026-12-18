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

/** Study detections aggregated by source and medium for Navigator group population analysis */
@Serializable(with = StudyDetectionNavigatorBySourceResponse.Serializer::class)
@KeepGeneratedSerializer
class StudyDetectionNavigatorBySourceResponse
private constructor(
    /** Chemical identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Harmonized medium classification */
    @SerialName("harmonizedMedium")
    @get:JvmName("harmonizedMedium")
    val harmonizedMedium: String? = null,
    /** Short source name for grouping */
    @SerialName("shortSourceName")
    @get:JvmName("shortSourceName")
    val shortSourceName: String? = null,
    /** Count of distinct studies */
    @SerialName("nStudies") @get:JvmName("nStudies") val nStudies: Long? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-grp-pop-by-source"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun harmonizedMedium(harmonizedMedium: String?): FinalStage

        fun shortSourceName(shortSourceName: String?): FinalStage

        fun nStudies(nStudies: Long?): FinalStage

        fun build(): StudyDetectionNavigatorBySourceResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var harmonizedMedium: String? = null
        private var shortSourceName: String? = null
        private var nStudies: Long? = null

        constructor()

        constructor(from: StudyDetectionNavigatorBySourceResponse) {
            cichemId = from.cichemId
            harmonizedMedium = from.harmonizedMedium
            shortSourceName = from.shortSourceName
            nStudies = from.nStudies
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun harmonizedMedium(harmonizedMedium: String?): Builder = apply {
            this.harmonizedMedium = harmonizedMedium
        }

        override fun shortSourceName(shortSourceName: String?): Builder = apply {
            this.shortSourceName = shortSourceName
        }

        override fun nStudies(nStudies: Long?): Builder = apply { this.nStudies = nStudies }

        override fun build(): StudyDetectionNavigatorBySourceResponse =
            StudyDetectionNavigatorBySourceResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                harmonizedMedium = harmonizedMedium,
                shortSourceName = shortSourceName,
                nStudies = nStudies,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is StudyDetectionNavigatorBySourceResponse &&
                cichemId == other.cichemId &&
                harmonizedMedium == other.harmonizedMedium &&
                shortSourceName == other.shortSourceName &&
                nStudies == other.nStudies)

    override fun hashCode(): Int =
        Objects.hash(cichemId, harmonizedMedium, shortSourceName, nStudies)

    override fun toString(): String =
        "StudyDetectionNavigatorBySourceResponse{cichemId=$cichemId, harmonizedMedium=$harmonizedMedium, shortSourceName=$shortSourceName, nStudies=$nStudies, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<StudyDetectionNavigatorBySourceResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
