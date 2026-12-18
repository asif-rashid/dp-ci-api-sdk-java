package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Cipher mBC distribution histogram projection: active-hit assay endpoint name and AC50 potency.
 */
@Serializable(with = McRepresentativeSampleNavigatorMbcDistHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class McRepresentativeSampleNavigatorMbcDistHistoResponse
private constructor(
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** DSSTox substance identifier (DTXSID) for the tested chemical */
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    /** Name of the assay component endpoint (aeid) */
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    /** Half-maximal activity concentration, AC50 (uM) */
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun build(): McRepresentativeSampleNavigatorMbcDistHistoResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayComponentEndpointName: String? = null
        private var ac50: Double? = null

        constructor()

        constructor(from: McRepresentativeSampleNavigatorMbcDistHistoResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayComponentEndpointName = from.assayComponentEndpointName
            ac50 = from.ac50
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun assayComponentEndpointName(assayComponentEndpointName: String?): Builder =
            apply {
                this.assayComponentEndpointName = assayComponentEndpointName
            }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

        override fun build(): McRepresentativeSampleNavigatorMbcDistHistoResponse =
            McRepresentativeSampleNavigatorMbcDistHistoResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayComponentEndpointName = assayComponentEndpointName,
                ac50 = ac50,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McRepresentativeSampleNavigatorMbcDistHistoResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                ac50 == other.ac50)

    override fun hashCode(): Int =
        Objects.hash(cichemId, dsstoxSubstanceId, assayComponentEndpointName, ac50)

    override fun toString(): String =
        "McRepresentativeSampleNavigatorMbcDistHistoResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayComponentEndpointName=$assayComponentEndpointName, ac50=$ac50}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<McRepresentativeSampleNavigatorMbcDistHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
