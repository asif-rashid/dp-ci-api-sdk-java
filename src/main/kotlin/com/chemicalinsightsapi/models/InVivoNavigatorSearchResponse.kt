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

/** Search response wrapper for in vivo navigator executive summary */
@Serializable(with = InVivoNavigatorSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class InVivoNavigatorSearchResponse
private constructor(
    /** Hierarchical summary nodes */
    @SerialName("data") @get:JvmName("data") val data: List<InVivoNavigatorNode>? = null,
    /** Total number of nodes in hierarchy */
    @SerialName("total") @get:JvmName("total") val total: Int? = null,
    /** Suggestions for alternative queries (empty for valid results) */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-exec-summary"

    interface FinalStage {
        fun data(data: List<InVivoNavigatorNode>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): InVivoNavigatorSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<InVivoNavigatorNode>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: InVivoNavigatorSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<InVivoNavigatorNode>?): Builder = apply { this.data = data }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): InVivoNavigatorSearchResponse =
            InVivoNavigatorSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InVivoNavigatorSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "InVivoNavigatorSearchResponse{data=$data, total=$total, suggestions=$suggestions, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<InVivoNavigatorSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
