package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Search response wrapper for the cipher-lst-cov-histo projection of bioactivity summary by assay
 * list
 */
@Serializable(
    with = BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse.Serializer::class
)
@KeepGeneratedSerializer
class BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
private constructor(
    @SerialName("data")
    @get:JvmName("data")
    val data: List<BioactivitySummaryAssayListNavigatorLstCovHistoResponse>? = null,
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-lst-cov-histo"

    interface FinalStage {
        fun data(data: List<BioactivitySummaryAssayListNavigatorLstCovHistoResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<BioactivitySummaryAssayListNavigatorLstCovHistoResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(
            data: List<BioactivitySummaryAssayListNavigatorLstCovHistoResponse>?
        ): Builder = apply { this.data = data }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse =
            BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse{data=$data, total=$total, suggestions=$suggestions, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
