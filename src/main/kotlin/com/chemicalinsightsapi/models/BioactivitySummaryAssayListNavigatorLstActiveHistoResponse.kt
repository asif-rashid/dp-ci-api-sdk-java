package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Cipher assay-list active endpoint histogram projection: per-substance x assay-list tested/active
 * counts and percent active (mc + sc).
 */
@Serializable(with = BioactivitySummaryAssayListNavigatorLstActiveHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryAssayListNavigatorLstActiveHistoResponse
private constructor(
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("assayListName") @get:JvmName("assayListName") val assayListName: String? = null,
    @SerialName("nAssayEndpointsTested")
    @get:JvmName("nAssayEndpointsTested")
    val nAssayEndpointsTested: Long? = null,
    @SerialName("nAssayEndpointsActive")
    @get:JvmName("nAssayEndpointsActive")
    val nAssayEndpointsActive: Long? = null,
    @SerialName("pctAssayEndpointsActive")
    @get:JvmName("pctAssayEndpointsActive")
    val pctAssayEndpointsActive: Double? = null,
    @SerialName("nAssayEndpointsTestedSc")
    @get:JvmName("nAssayEndpointsTestedSc")
    val nAssayEndpointsTestedSc: Long? = null,
    @SerialName("nAssayEndpointsActiveSc")
    @get:JvmName("nAssayEndpointsActiveSc")
    val nAssayEndpointsActiveSc: Long? = null,
    @SerialName("pctAssayEndpointsActiveSc")
    @get:JvmName("pctAssayEndpointsActiveSc")
    val pctAssayEndpointsActiveSc: Double? = null,
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface CichemIdStage {
        fun cichemId(cichemId: String): ExportDateStage
    }

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): FinalStage
    }

    interface FinalStage {
        fun cichemId(cichemId: String): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun assayListName(assayListName: String?): FinalStage

        fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): FinalStage

        fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): FinalStage

        fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivitySummaryAssayListNavigatorLstActiveHistoResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayListName: String? = null
        private var nAssayEndpointsTested: Long? = null
        private var nAssayEndpointsActive: Long? = null
        private var pctAssayEndpointsActive: Double? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryAssayListNavigatorLstActiveHistoResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayListName = from.assayListName
            nAssayEndpointsTested = from.nAssayEndpointsTested
            nAssayEndpointsActive = from.nAssayEndpointsActive
            pctAssayEndpointsActive = from.pctAssayEndpointsActive
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun assayListName(assayListName: String?): Builder = apply {
            this.assayListName = assayListName
        }

        override fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): Builder = apply {
            this.nAssayEndpointsTested = nAssayEndpointsTested
        }

        override fun nAssayEndpointsActive(nAssayEndpointsActive: Long?): Builder = apply {
            this.nAssayEndpointsActive = nAssayEndpointsActive
        }

        override fun pctAssayEndpointsActive(pctAssayEndpointsActive: Double?): Builder = apply {
            this.pctAssayEndpointsActive = pctAssayEndpointsActive
        }

        override fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): Builder = apply {
            this.nAssayEndpointsTestedSc = nAssayEndpointsTestedSc
        }

        override fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): Builder = apply {
            this.nAssayEndpointsActiveSc = nAssayEndpointsActiveSc
        }

        override fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): Builder =
            apply {
                this.pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc
            }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivitySummaryAssayListNavigatorLstActiveHistoResponse =
            BioactivitySummaryAssayListNavigatorLstActiveHistoResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayListName = assayListName,
                nAssayEndpointsTested = nAssayEndpointsTested,
                nAssayEndpointsActive = nAssayEndpointsActive,
                pctAssayEndpointsActive = pctAssayEndpointsActive,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryAssayListNavigatorLstActiveHistoResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayListName == other.assayListName &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                nAssayEndpointsActive == other.nAssayEndpointsActive &&
                pctAssayEndpointsActive == other.pctAssayEndpointsActive &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            dsstoxSubstanceId,
            assayListName,
            nAssayEndpointsTested,
            nAssayEndpointsActive,
            pctAssayEndpointsActive,
            nAssayEndpointsTestedSc,
            nAssayEndpointsActiveSc,
            pctAssayEndpointsActiveSc,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivitySummaryAssayListNavigatorLstActiveHistoResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayListName=$assayListName, nAssayEndpointsTested=$nAssayEndpointsTested, nAssayEndpointsActive=$nAssayEndpointsActive, pctAssayEndpointsActive=$pctAssayEndpointsActive, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryAssayListNavigatorLstActiveHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
