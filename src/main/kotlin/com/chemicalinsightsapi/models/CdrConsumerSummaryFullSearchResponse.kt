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

/** Search response wrapper for CDR consumer summary batch search */
@Serializable(with = CdrConsumerSummaryFullSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class CdrConsumerSummaryFullSearchResponse
private constructor(
    /** CDR consumer summary full records */
    @SerialName("data") @get:JvmName("data") val data: List<CdrConsumerSummaryResponse>? = null,
    /** Total number of matching records */
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<CdrConsumerSummaryResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): CdrConsumerSummaryFullSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<CdrConsumerSummaryResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: CdrConsumerSummaryFullSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<CdrConsumerSummaryResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): CdrConsumerSummaryFullSearchResponse =
            CdrConsumerSummaryFullSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CdrConsumerSummaryFullSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "CdrConsumerSummaryFullSearchResponse{data=$data, total=$total, suggestions=$suggestions}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<CdrConsumerSummaryFullSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
