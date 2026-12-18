package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** HTPP category aggregation response for navigator */
@Serializable(with = HtppCategoryNavigatorResponse.Serializer::class)
@KeepGeneratedSerializer
class HtppCategoryNavigatorResponse
private constructor(
    /** Category name */
    @SerialName("catName") @get:JvmName("catName") val catName: String? = null,
    /** Treatment condition */
    @SerialName("trtCond") @get:JvmName("trtCond") val trtCond: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun catName(catName: String?): FinalStage

        fun trtCond(trtCond: String?): FinalStage

        fun build(): HtppCategoryNavigatorResponse
    }

    private class Builder : FinalStage {
        private var catName: String? = null
        private var trtCond: String? = null

        constructor()

        constructor(from: HtppCategoryNavigatorResponse) {
            catName = from.catName
            trtCond = from.trtCond
        }

        override fun catName(catName: String?): Builder = apply { this.catName = catName }

        override fun trtCond(trtCond: String?): Builder = apply { this.trtCond = trtCond }

        override fun build(): HtppCategoryNavigatorResponse =
            HtppCategoryNavigatorResponse(catName = catName, trtCond = trtCond)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppCategoryNavigatorResponse &&
                catName == other.catName &&
                trtCond == other.trtCond)

    override fun hashCode(): Int = Objects.hash(catName, trtCond)

    override fun toString(): String =
        "HtppCategoryNavigatorResponse{catName=$catName, trtCond=$trtCond}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HtppCategoryNavigatorResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
