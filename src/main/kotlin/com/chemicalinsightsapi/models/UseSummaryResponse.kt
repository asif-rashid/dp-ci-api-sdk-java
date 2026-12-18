package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = UseSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class UseSummaryResponse
private constructor(
    /** Category label describing the type of data being counted */
    @SerialName("label") @get:JvmName("label") val label: String? = null,
    /** Total count of distinct records in this category for the given chemical */
    @SerialName("totalCount") @get:JvmName("totalCount") val totalCount: Long? = null,
    /** Display order for UI presentation */
    @SerialName("displayOrder") @get:JvmName("displayOrder") val displayOrder: Int? = null,
) : JsonSerializable {

    interface FinalStage {
        fun label(label: String?): FinalStage

        fun totalCount(totalCount: Long?): FinalStage

        fun displayOrder(displayOrder: Int?): FinalStage

        fun build(): UseSummaryResponse
    }

    private class Builder : FinalStage {
        private var label: String? = null
        private var totalCount: Long? = null
        private var displayOrder: Int? = null

        constructor()

        constructor(from: UseSummaryResponse) {
            label = from.label
            totalCount = from.totalCount
            displayOrder = from.displayOrder
        }

        override fun label(label: String?): Builder = apply { this.label = label }

        override fun totalCount(totalCount: Long?): Builder = apply { this.totalCount = totalCount }

        override fun displayOrder(displayOrder: Int?): Builder = apply {
            this.displayOrder = displayOrder
        }

        override fun build(): UseSummaryResponse =
            UseSummaryResponse(label = label, totalCount = totalCount, displayOrder = displayOrder)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is UseSummaryResponse &&
                label == other.label &&
                totalCount == other.totalCount &&
                displayOrder == other.displayOrder)

    override fun hashCode(): Int = Objects.hash(label, totalCount, displayOrder)

    override fun toString(): String =
        "UseSummaryResponse{label=$label, totalCount=$totalCount, displayOrder=$displayOrder}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<UseSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
