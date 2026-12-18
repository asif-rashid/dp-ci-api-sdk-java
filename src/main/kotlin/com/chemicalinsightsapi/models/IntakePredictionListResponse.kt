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

/** Keyset page of exposure predictions */
@Serializable(with = IntakePredictionListResponse.Serializer::class)
@KeepGeneratedSerializer
class IntakePredictionListResponse
private constructor(
    @SerialName("data") @get:JvmName("data") val data: List<IntakePredictionDetailResponse>? = null,
    /** Number of records in this page */
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
    /** Effective page limit */
    @SerialName("limit") @get:JvmName("limit") val limit: Int? = null,
    /** Next cursor, or null on the last page */
    @SerialName("nextCursor") @get:JvmName("nextCursor") val nextCursor: String? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "full"

    interface FinalStage {
        fun data(data: List<IntakePredictionDetailResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun limit(limit: Int?): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): IntakePredictionListResponse
    }

    private class Builder : FinalStage {
        private var data: List<IntakePredictionDetailResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null
        private var limit: Int? = null
        private var nextCursor: String? = null

        constructor()

        constructor(from: IntakePredictionListResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun data(data: List<IntakePredictionDetailResponse>?): Builder = apply {
            this.data = data
        }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun limit(limit: Int?): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): IntakePredictionListResponse =
            IntakePredictionListResponse(
                data = data?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                total = total,
                suggestions =
                    suggestions?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                limit = limit,
                nextCursor = nextCursor,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IntakePredictionListResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions &&
                limit == other.limit &&
                nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions, limit, nextCursor)

    override fun toString(): String =
        "IntakePredictionListResponse{data=$data, total=$total, suggestions=$suggestions, limit=$limit, nextCursor=$nextCursor, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<IntakePredictionListResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
