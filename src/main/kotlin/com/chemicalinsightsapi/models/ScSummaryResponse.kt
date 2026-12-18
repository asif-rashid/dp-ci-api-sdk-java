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

/** Per-substance sc summary: tested/active endpoint counts and % active. */
@Serializable(with = ScSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class ScSummaryResponse
private constructor(
    @SerialName("id") @get:JvmName("id") val id: Long,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    @SerialName("dsstoxSubstanceId")
    @get:JvmName("dsstoxSubstanceId")
    val dsstoxSubstanceId: String? = null,
    @SerialName("nAssayEndpointsActiveSc")
    @get:JvmName("nAssayEndpointsActiveSc")
    val nAssayEndpointsActiveSc: Long? = null,
    @SerialName("nAssayEndpointsTestedSc")
    @get:JvmName("nAssayEndpointsTestedSc")
    val nAssayEndpointsTestedSc: Long? = null,
    @SerialName("pctAssayEndpointsActiveSc")
    @get:JvmName("pctAssayEndpointsActiveSc")
    val pctAssayEndpointsActiveSc: Double? = null,
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
) : JsonSerializable {

    interface IdStage {
        fun id(id: Long): CichemIdStage
    }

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
        fun id(id: Long): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun dsstoxSubstanceId(dsstoxSubstanceId: String?): FinalStage

        fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): FinalStage

        fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): FinalStage

        fun pctAssayEndpointsActiveSc(pctAssayEndpointsActiveSc: Double?): FinalStage

        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun build(): ScSummaryResponse
    }

    private class Builder : IdStage, CichemIdStage, ExportDateStage, DataVersionStage, FinalStage {
        private var id: Long? = null
        private var cichemId: String? = null
        private var dsstoxSubstanceId: String? = null
        private var nAssayEndpointsActiveSc: Long? = null
        private var nAssayEndpointsTestedSc: Long? = null
        private var pctAssayEndpointsActiveSc: Double? = null
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: ScSummaryResponse) {
            id = from.id
            cichemId = from.cichemId
            dsstoxSubstanceId = from.dsstoxSubstanceId
            nAssayEndpointsActiveSc = from.nAssayEndpointsActiveSc
            nAssayEndpointsTestedSc = from.nAssayEndpointsTestedSc
            pctAssayEndpointsActiveSc = from.pctAssayEndpointsActiveSc
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun id(id: Long): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun dsstoxSubstanceId(dsstoxSubstanceId: String?): Builder = apply {
            this.dsstoxSubstanceId = dsstoxSubstanceId
        }

        override fun nAssayEndpointsActiveSc(nAssayEndpointsActiveSc: Long?): Builder = apply {
            this.nAssayEndpointsActiveSc = nAssayEndpointsActiveSc
        }

        override fun nAssayEndpointsTestedSc(nAssayEndpointsTestedSc: Long?): Builder = apply {
            this.nAssayEndpointsTestedSc = nAssayEndpointsTestedSc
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

        override fun build(): ScSummaryResponse =
            ScSummaryResponse(
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                dsstoxSubstanceId = dsstoxSubstanceId,
                nAssayEndpointsActiveSc = nAssayEndpointsActiveSc,
                nAssayEndpointsTestedSc = nAssayEndpointsTestedSc,
                pctAssayEndpointsActiveSc = pctAssayEndpointsActiveSc,
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ScSummaryResponse &&
                id == other.id &&
                cichemId == other.cichemId &&
                dsstoxSubstanceId == other.dsstoxSubstanceId &&
                nAssayEndpointsActiveSc == other.nAssayEndpointsActiveSc &&
                nAssayEndpointsTestedSc == other.nAssayEndpointsTestedSc &&
                pctAssayEndpointsActiveSc == other.pctAssayEndpointsActiveSc &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            id,
            cichemId,
            dsstoxSubstanceId,
            nAssayEndpointsActiveSc,
            nAssayEndpointsTestedSc,
            pctAssayEndpointsActiveSc,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "ScSummaryResponse{id=$id, cichemId=$cichemId, dsstoxSubstanceId=$dsstoxSubstanceId, nAssayEndpointsActiveSc=$nAssayEndpointsActiveSc, nAssayEndpointsTestedSc=$nAssayEndpointsTestedSc, pctAssayEndpointsActiveSc=$pctAssayEndpointsActiveSc, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ScSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
