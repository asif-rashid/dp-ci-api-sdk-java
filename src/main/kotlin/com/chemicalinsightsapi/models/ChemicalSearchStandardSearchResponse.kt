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

/** Search response wrapper for chemical search standard projection */
@Serializable(with = ChemicalSearchStandardSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class ChemicalSearchStandardSearchResponse
private constructor(
    /** Chemical search records */
    @SerialName("data") @get:JvmName("data") val data: List<ChemicalSearchStandardResponse>? = null,
    /** Total number of records returned */
    @SerialName("total") @get:JvmName("total") val total: Int? = null,
    /** Optional suggestions for related search values (populated only when no records are found) */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
    /**
     * Informational messages explaining why no records matched (populated only when no records are
     * found)
     */
    @SerialName("messages") @get:JvmName("messages") val messages: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<ChemicalSearchStandardResponse>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun messages(messages: List<String>?): FinalStage

        fun build(): ChemicalSearchStandardSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<ChemicalSearchStandardResponse>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null
        private var messages: List<String>? = null

        constructor()

        constructor(from: ChemicalSearchStandardSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
            messages = from.messages
        }

        override fun data(data: List<ChemicalSearchStandardResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun messages(messages: List<String>?): Builder = apply { this.messages = messages }

        override fun build(): ChemicalSearchStandardSearchResponse =
            ChemicalSearchStandardSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                messages =
                    messages?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalSearchStandardSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions &&
                messages == other.messages)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions, messages)

    override fun toString(): String =
        "ChemicalSearchStandardSearchResponse{data=$data, total=$total, suggestions=$suggestions, messages=$messages}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ChemicalSearchStandardSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
