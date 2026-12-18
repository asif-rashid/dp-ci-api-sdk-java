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

/** Search response wrapper for assessment detail projection */
@Serializable(with = AssessmentDetailSearchResponse.Serializer::class)
@KeepGeneratedSerializer
class AssessmentDetailSearchResponse
private constructor(
    /** Assessment search results */
    @SerialName("data") @get:JvmName("data") val data: List<AssessmentDetail>? = null,
    /** Total number of results */
    @SerialName("total") @get:JvmName("total") val total: Int? = null,
    /** Optional suggestions for related search values */
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "detail"

    interface FinalStage {
        fun data(data: List<AssessmentDetail>?): FinalStage

        fun total(total: Int?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun build(): AssessmentDetailSearchResponse
    }

    private class Builder : FinalStage {
        private var data: List<AssessmentDetail>? = null
        private var total: Int? = null
        private var suggestions: List<String>? = null

        constructor()

        constructor(from: AssessmentDetailSearchResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
        }

        override fun data(data: List<AssessmentDetail>?): Builder = apply { this.data = data }

        override fun total(total: Int?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun build(): AssessmentDetailSearchResponse =
            AssessmentDetailSearchResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentDetailSearchResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions)

    override fun toString(): String =
        "AssessmentDetailSearchResponse{data=$data, total=$total, suggestions=$suggestions, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<AssessmentDetailSearchResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
