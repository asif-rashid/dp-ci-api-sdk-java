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

/** Search response wrapper for assessment navigator executive summary */
@Serializable(with = AssessmentNavigatorSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class AssessmentNavigatorSearchResponse
private constructor(
    /** Hierarchical summary nodes */
    @SerialName("data") @get:JvmName("data") val data: List<AssessmentNavigatorNode>? = null,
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
        fun data(data: List<AssessmentNavigatorNode>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): AssessmentNavigatorSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<AssessmentNavigatorNode>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: AssessmentNavigatorSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<AssessmentNavigatorNode>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): AssessmentNavigatorSearchResponse =
            AssessmentNavigatorSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentNavigatorSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "AssessmentNavigatorSearchResponse{data=$data, total=$total, suggestions=$suggestions, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<AssessmentNavigatorSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
