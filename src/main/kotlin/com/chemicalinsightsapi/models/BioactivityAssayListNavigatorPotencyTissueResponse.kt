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
 * Compact potency-by-tissue navigator view: representative-sample, high-confidence active hits
 * (hitc >= 0.9) with AC50/cytotoxicity potency and their log10 values.
 */
@Serializable(with = BioactivityAssayListNavigatorPotencyTissueResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivityAssayListNavigatorPotencyTissueResponse
private constructor(
    /** CIChem checksum chemical identifier used to join to CIRI chemical records */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Tissue of origin for the assay system */
    @SerialName("tissue") @get:JvmName("tissue") val tissue: String? = null,
    /** Name of the assay component endpoint (aeid) */
    @SerialName("assayComponentEndpointName")
    @get:JvmName("assayComponentEndpointName")
    val assayComponentEndpointName: String? = null,
    /** Half-maximal activity concentration, AC50 (uM) */
    @SerialName("ac50") @get:JvmName("ac50") val ac50: Double? = null,
    /** Log10 of the AC50 concentration */
    @SerialName("log10Ac50") @get:JvmName("log10Ac50") val log10Ac50: Double? = null,
    /** Cytotoxicity burst median concentration (uM) */
    @SerialName("cytotoxMedianUm")
    @get:JvmName("cytotoxMedianUm")
    val cytotoxMedianUm: Double? = null,
    /** Log10 of the median cytotoxicity burst concentration */
    @SerialName("log10CytotoxMedianUm")
    @get:JvmName("log10CytotoxMedianUm")
    val log10CytotoxMedianUm: Double? = null,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun tissue(tissue: String?): FinalStage

        fun assayComponentEndpointName(assayComponentEndpointName: String?): FinalStage

        fun ac50(ac50: Double?): FinalStage

        fun log10Ac50(log10Ac50: Double?): FinalStage

        fun cytotoxMedianUm(cytotoxMedianUm: Double?): FinalStage

        fun log10CytotoxMedianUm(log10CytotoxMedianUm: Double?): FinalStage

        fun build(): BioactivityAssayListNavigatorPotencyTissueResponse
    }

    private class Builder : CichemIdStage, FinalStage {
        private var cichemId: String? = null
        private var tissue: String? = null
        private var assayComponentEndpointName: String? = null
        private var ac50: Double? = null
        private var log10Ac50: Double? = null
        private var cytotoxMedianUm: Double? = null
        private var log10CytotoxMedianUm: Double? = null

        constructor()

        constructor(from: BioactivityAssayListNavigatorPotencyTissueResponse) {
            cichemId = from.cichemId
            tissue = from.tissue
            assayComponentEndpointName = from.assayComponentEndpointName
            ac50 = from.ac50
            log10Ac50 = from.log10Ac50
            cytotoxMedianUm = from.cytotoxMedianUm
            log10CytotoxMedianUm = from.log10CytotoxMedianUm
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun tissue(tissue: String?): Builder = apply { this.tissue = tissue }

        override fun assayComponentEndpointName(assayComponentEndpointName: String?): Builder =
            apply {
                this.assayComponentEndpointName = assayComponentEndpointName
            }

        override fun ac50(ac50: Double?): Builder = apply { this.ac50 = ac50 }

        override fun log10Ac50(log10Ac50: Double?): Builder = apply { this.log10Ac50 = log10Ac50 }

        override fun cytotoxMedianUm(cytotoxMedianUm: Double?): Builder = apply {
            this.cytotoxMedianUm = cytotoxMedianUm
        }

        override fun log10CytotoxMedianUm(log10CytotoxMedianUm: Double?): Builder = apply {
            this.log10CytotoxMedianUm = log10CytotoxMedianUm
        }

        override fun build(): BioactivityAssayListNavigatorPotencyTissueResponse =
            BioactivityAssayListNavigatorPotencyTissueResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                tissue = tissue,
                assayComponentEndpointName = assayComponentEndpointName,
                ac50 = ac50,
                log10Ac50 = log10Ac50,
                cytotoxMedianUm = cytotoxMedianUm,
                log10CytotoxMedianUm = log10CytotoxMedianUm,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivityAssayListNavigatorPotencyTissueResponse &&
                cichemId == other.cichemId &&
                tissue == other.tissue &&
                assayComponentEndpointName == other.assayComponentEndpointName &&
                ac50 == other.ac50 &&
                log10Ac50 == other.log10Ac50 &&
                cytotoxMedianUm == other.cytotoxMedianUm &&
                log10CytotoxMedianUm == other.log10CytotoxMedianUm)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            tissue,
            assayComponentEndpointName,
            ac50,
            log10Ac50,
            cytotoxMedianUm,
            log10CytotoxMedianUm,
        )

    override fun toString(): String =
        "BioactivityAssayListNavigatorPotencyTissueResponse{cichemId=$cichemId, tissue=$tissue, assayComponentEndpointName=$assayComponentEndpointName, ac50=$ac50, log10Ac50=$log10Ac50, cytotoxMedianUm=$cytotoxMedianUm, log10CytotoxMedianUm=$log10CytotoxMedianUm}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivityAssayListNavigatorPotencyTissueResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
