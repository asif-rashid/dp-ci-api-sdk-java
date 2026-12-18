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

@Serializable(with = IntakePredictionSeem3ConsensusHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class IntakePredictionSeem3ConsensusHistoResponse
private constructor(
    /** Chemical Insights Chemical Identifier */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Median exposure prediction */
    @SerialName("p50") @get:JvmName("p50") val p50: Double? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "seem3-consensus-histo"

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun p50(p50: Double?): FinalStage

        fun build(): IntakePredictionSeem3ConsensusHistoResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var p50: Double? = null

        constructor()

        constructor(from: IntakePredictionSeem3ConsensusHistoResponse) {
            cichemId = from.cichemId
            p50 = from.p50
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun p50(p50: Double?): Builder = apply { this.p50 = p50 }

        override fun build(): IntakePredictionSeem3ConsensusHistoResponse =
            IntakePredictionSeem3ConsensusHistoResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                p50 = p50,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePredictionSeem3ConsensusHistoResponse &&
                cichemId == other.cichemId &&
                p50 == other.p50)

    override fun hashCode(): Int = Objects.hash(cichemId, p50)

    override fun toString(): String =
        "IntakePredictionSeem3ConsensusHistoResponse{cichemId=$cichemId, p50=$p50, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IntakePredictionSeem3ConsensusHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
