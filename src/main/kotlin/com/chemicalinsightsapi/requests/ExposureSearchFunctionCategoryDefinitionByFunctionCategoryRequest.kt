package com.chemicalinsightsapi.requests

import java.util.Objects

class ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest
private constructor(
    /** The chemical function category to search for */
    @get:JvmName("functionCategory") val functionCategory: String
) {

    interface FunctionCategoryStage {
        fun functionCategory(functionCategory: String): FinalStage
    }

    interface FinalStage {
        fun functionCategory(functionCategory: String): FinalStage

        fun build(): ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest
    }

    private class Builder : FunctionCategoryStage, FinalStage {
        private var functionCategory: String? = null

        constructor()

        constructor(from: ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest) {
            functionCategory = from.functionCategory
        }

        override fun functionCategory(functionCategory: String): Builder = apply {
            this.functionCategory = functionCategory
        }

        override fun build(): ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest =
            ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest(
                functionCategory = checkNotNull(functionCategory) { "functionCategory is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest &&
                functionCategory == other.functionCategory)

    override fun hashCode(): Int = Objects.hash(functionCategory)

    override fun toString(): String =
        "ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest{functionCategory=$functionCategory}"

    companion object {
        @JvmStatic fun builder(): FunctionCategoryStage = Builder()
    }
}
