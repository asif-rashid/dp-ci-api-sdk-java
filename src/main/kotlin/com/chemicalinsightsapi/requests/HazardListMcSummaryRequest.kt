package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.enums.McSummaryProjection
import java.util.Objects

class HazardListMcSummaryRequest
private constructor(
    /**
     * Response projection. When omitted, the paginated full list is returned. The uppercase enum
     * name CIPHER_PROJECTION is also accepted for this query parameter, including surrounding
     * whitespace. A whitespace-only projection is treated as omitted.
     */
    @get:JvmName("projection") val projection: McSummaryProjection?,
    /**
     * Maximum records per page (1–10000; default 1000). Only applies when projection is not
     * supplied.
     */
    @get:JvmName("limit") val limit: Int,
    /**
     * Opaque cursor returned by the preceding page. Only applies when projection is not supplied.
     */
    @get:JvmName("nextCursor") val nextCursor: String?,
) {

    interface FinalStage {
        fun projection(projection: McSummaryProjection?): FinalStage

        fun limit(limit: Int): FinalStage

        fun nextCursor(nextCursor: String?): FinalStage

        fun build(): HazardListMcSummaryRequest
    }

    private class Builder : FinalStage {
        private var projection: McSummaryProjection? = null
        private var limit: Int = 1000
        private var nextCursor: String? = null

        constructor()

        constructor(from: HazardListMcSummaryRequest) {
            projection = from.projection
            limit = from.limit
            nextCursor = from.nextCursor
        }

        override fun projection(projection: McSummaryProjection?): Builder = apply {
            this.projection = projection
        }

        override fun limit(limit: Int): Builder = apply { this.limit = limit }

        override fun nextCursor(nextCursor: String?): Builder = apply {
            this.nextCursor = nextCursor
        }

        override fun build(): HazardListMcSummaryRequest =
            HazardListMcSummaryRequest(
                projection = projection,
                limit = limit,
                nextCursor = nextCursor,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HazardListMcSummaryRequest &&
                projection == other.projection &&
                limit == other.limit &&
                nextCursor == other.nextCursor)

    override fun hashCode(): Int = Objects.hash(projection, limit, nextCursor)

    override fun toString(): String =
        "HazardListMcSummaryRequest{projection=$projection, limit=$limit, nextCursor=$nextCursor}"

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
