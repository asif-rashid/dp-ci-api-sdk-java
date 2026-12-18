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

/** Search response wrapper for in vivo summary endocrine-screening projection */
@Serializable(with = InVivoEndocrineScreeningSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class InVivoEndocrineScreeningSearchResponse
private constructor(
    /** In vivo summary projection records */
    @SerialName("data")
    @get:JvmName("data")
    val data: List<InVivoSummaryProjectionResponse>? = null,
    /** Total number of matching records */
    @SerialName("total") @get:JvmName("total") val total: Int? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "in-vivo-endocrine-screening"

    interface FinalStage {
        fun data(data: List<InVivoSummaryProjectionResponse>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): InVivoEndocrineScreeningSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<InVivoSummaryProjectionResponse>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: InVivoEndocrineScreeningSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<InVivoSummaryProjectionResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): InVivoEndocrineScreeningSearchResponse =
            InVivoEndocrineScreeningSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InVivoEndocrineScreeningSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "InVivoEndocrineScreeningSearchResponse{data=$data, total=$total, suggestions=$suggestions, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<InVivoEndocrineScreeningSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
