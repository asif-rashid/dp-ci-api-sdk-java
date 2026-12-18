package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Lookup response wrapper for chemical details */
@Serializable(with = ChemicalDetailLookupResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalDetailLookupResponse
private constructor(
    /** Chemical details records */
    @SerialName("data") @get:JvmName("data") val data: List<ChemicalDetailFullResponse>? = null,
    /** Total number of records returned */
    @SerialName("total") @get:JvmName("total") val total: Int? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<ChemicalDetailFullResponse>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): ChemicalDetailLookupResponse
    }

    private class Builder : FinalStage {
        private var data: List<ChemicalDetailFullResponse>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: ChemicalDetailLookupResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<ChemicalDetailFullResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): ChemicalDetailLookupResponse =
            ChemicalDetailLookupResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalDetailLookupResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "ChemicalDetailLookupResponse{data=$data, total=$total, suggestions=$suggestions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ChemicalDetailLookupResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
