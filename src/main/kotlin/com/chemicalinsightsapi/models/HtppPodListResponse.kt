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

/** Keyset page of HTPP POD records */
@Serializable(with = HtppPodListResponse.Serializer::class)
@KeepGeneratedSerializer
class HtppPodListResponse
private constructor(
    @SerialName("data") @get:JvmName("data") val data: List<HtppPodDetailResponse>? = null,
    /** Number of records in this page */
    @SerialName("total") @get:JvmName("total") val total: Long? = null,
    @SerialName("suggestions") @get:JvmName("suggestions") val suggestions: List<String>? = null,
    /** Effective page limit */
    @SerialName("limit") @get:JvmName("limit") val limit: Int? = null,
    /** Next cursor, or null on the last page */
    @SerialName("nextCursor") @get:JvmName("nextCursor") val nextCursor: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun data(data: List<HtppPodDetailResponse>?): FinalStage

        fun total(total: Long?): FinalStage

        fun suggestions(suggestions: List<String>?): FinalStage

        fun limit(limit: Int?): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): HtppPodListResponse
    }

    private class Builder : FinalStage {
        private var data: List<HtppPodDetailResponse>? = null
        private var total: Long? = null
        private var suggestions: List<String>? = null
        private var limit: Int? = null
        private var nextCursor: String? = null

        constructor()

        constructor(from: HtppPodListResponse) {
            data = from.data
            total = from.total
            suggestions = from.suggestions
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun data(data: List<HtppPodDetailResponse>?): Builder = apply { this.data = data }

        override fun total(total: Long?): Builder = apply { this.total = total }

        override fun suggestions(suggestions: List<String>?): Builder = apply {
            this.suggestions = suggestions
        }

        override fun limit(limit: Int?): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): HtppPodListResponse =
            HtppPodListResponse(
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
            (other is HtppPodListResponse &&
                data == other.data &&
                total == other.total &&
                suggestions == other.suggestions &&
                limit == other.limit &&
                nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(data, total, suggestions, limit, nextCursor)

    override fun toString(): String =
        "HtppPodListResponse{data=$data, total=$total, suggestions=$suggestions, limit=$limit, nextCursor=$nextCursor}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<HtppPodListResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
