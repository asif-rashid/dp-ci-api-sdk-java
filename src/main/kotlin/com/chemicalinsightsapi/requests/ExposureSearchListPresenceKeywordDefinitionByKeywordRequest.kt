package com.chemicalinsightsapi.requests

import java.util.Objects

class ExposureSearchListPresenceKeywordDefinitionByKeywordRequest
private constructor(
    /** The list presence keyword to search for (exact match) */
    @get:JvmName("keyword") val keyword: String
) {

    interface KeywordStage {
        fun keyword(keyword: String): FinalStage
    }

    interface FinalStage {
        fun keyword(keyword: String): FinalStage

        fun build(): ExposureSearchListPresenceKeywordDefinitionByKeywordRequest
    }

    private class Builder : KeywordStage, FinalStage {
        private var keyword: String? = null

        constructor()

        constructor(from: ExposureSearchListPresenceKeywordDefinitionByKeywordRequest) {
            keyword = from.keyword
        }

        override fun keyword(keyword: String): Builder = apply { this.keyword = keyword }

        override fun build(): ExposureSearchListPresenceKeywordDefinitionByKeywordRequest =
            ExposureSearchListPresenceKeywordDefinitionByKeywordRequest(
                keyword = checkNotNull(keyword) { "keyword is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchListPresenceKeywordDefinitionByKeywordRequest &&
                keyword == other.keyword)

    override fun hashCode(): Int = Objects.hash(keyword)

    override fun toString(): String =
        "ExposureSearchListPresenceKeywordDefinitionByKeywordRequest{keyword=$keyword}"

    companion object {
        @JvmStatic fun builder(): KeywordStage = Builder()
    }
}
