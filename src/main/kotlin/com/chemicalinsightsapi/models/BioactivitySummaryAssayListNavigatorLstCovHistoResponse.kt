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
 * Cipher assay-list coverage histogram projection: per-substance x assay-list screening coverage.
 */
@Serializable(with = BioactivitySummaryAssayListNavigatorLstCovHistoResponse.Serializer::class)
@KeepGeneratedSerializer
class BioactivitySummaryAssayListNavigatorLstCovHistoResponse
private constructor(
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("assayListName") @get:JvmName("assayListName") val assayListName: String? = null,
    @SerialName("nAssayEndpointsInList")
    @get:JvmName("nAssayEndpointsInList")
    val nAssayEndpointsInList: Long? = null,
    @SerialName("nAssayEndpointsTested")
    @get:JvmName("nAssayEndpointsTested")
    val nAssayEndpointsTested: Long? = null,
    @SerialName("pctScreened") @get:JvmName("pctScreened") val pctScreened: Double? = null,
    @SerialName("nAssayEndpointsTestedSc")
    @get:JvmName("nAssayEndpointsTestedSc")
    val nAssayEndpointsTestedSc: Long? = null,
    @SerialName("pctScreenedSc") @get:JvmName("pctScreenedSc") val pctScreenedSc: Double? = null,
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

        fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): FinalStage

        fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): FinalStage

        fun pctScreened(pctScreened: Double?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctScreenedSc(pctScreenedSc: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): BioactivitySummaryAssayListNavigatorLstCovHistoResponse
    }

    private class Builder : CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var assayListName: String? = null
        private var nAssayEndpointsInList: Long? = null
        private var nAssayEndpointsTested: Long? = null
        private var pctScreened: Double? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctScreenedSc: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: BioactivitySummaryAssayListNavigatorLstCovHistoResponse) {
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            assayListName = from.assayListName
            nAssayEndpointsInList = from.nAssayEndpointsInList
            nAssayEndpointsTested = from.nAssayEndpointsTested
            pctScreened = from.pctScreened
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctScreenedSc = from.pctScreenedSc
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

        override fun nAssayEndpointsInList(nAssayEndpointsInList: Long?): Builder = apply {
            this.nAssayEndpointsInList = nAssayEndpointsInList
        }

        override fun nAssayEndpointsTested(nAssayEndpointsTested: Long?): Builder = apply {
            this.nAssayEndpointsTested = nAssayEndpointsTested
        }

        override fun pctScreened(pctScreened: Double?): Builder = apply {
            this.pctScreened = pctScreened
        }

        override fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): Builder = apply {
            this.nAssayEndpointsTestedSc = nAssayEndpointsTestedSc
        }

        override fun pctScreenedSc(pctScreenedSc: Double?): Builder = apply {
            this.pctScreenedSc = pctScreenedSc
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): BioactivitySummaryAssayListNavigatorLstCovHistoResponse =
            BioactivitySummaryAssayListNavigatorLstCovHistoResponse(
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                assayListName = assayListName,
                nAssayEndpointsInList = nAssayEndpointsInList,
                nAssayEndpointsTested = nAssayEndpointsTested,
                pctScreened = pctScreened,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctScreenedSc = pctScreenedSc,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryAssayListNavigatorLstCovHistoResponse &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                assayListName == other.assayListName &&
                nAssayEndpointsInList == other.nAssayEndpointsInList &&
                nAssayEndpointsTested == other.nAssayEndpointsTested &&
                pctScreened == other.pctScreened &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctScreenedSc == other.pctScreenedSc &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            cichemId,
            dsstoxSubstanceId,
            assayListName,
            nAssayEndpointsInList,
            nAssayEndpointsTested,
            pctScreened,
            nAssayEndpointsTestedSc,
            pctScreenedSc,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "BioactivitySummaryAssayListNavigatorLstCovHistoResponse{cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, assayListName=$assayListName, nAssayEndpointsInList=$nAssayEndpointsInList, nAssayEndpointsTested=$nAssayEndpointsTested, pctScreened=$pctScreened, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctScreenedSc=$pctScreenedSc, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryAssayListNavigatorLstCovHistoResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdStage = Builder()
    }
}
