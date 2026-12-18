package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** HTTR signature celltype response */
@Serializable(with = HttrSignatureCelltypeResponse.Serializer::class)
@KeepGeneratedSerializer
class HttrSignatureCelltypeResponse
private constructor(
    @SerialName("cellType") @get:JvmName("cellType") val cellType: String? = null,
    @SerialName("trtCond") @get:JvmName("trtCond") val trtCond: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun cellType(cellType: String?): FinalStage

        fun trtCond(trtCond: String?): FinalStage

        fun build(): HttrSignatureCelltypeResponse
    }

    private class Builder : FinalStage {
        private var cellType: String? = null
        private var trtCond: String? = null

        constructor()

        constructor(from: HttrSignatureCelltypeResponse) {
            cellType = from.cellType
            trtCond = from.trtCond
        }

        override fun cellType(cellType: String?): Builder = apply { this.cellType = cellType }

        override fun trtCond(trtCond: String?): Builder = apply { this.trtCond = trtCond }

        override fun build(): HttrSignatureCelltypeResponse =
            HttrSignatureCelltypeResponse(cellType = cellType, trtCond = trtCond)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttrSignatureCelltypeResponse &&
                cellType == other.cellType &&
                trtCond == other.trtCond)

    override fun hashCode(): Int = Objects.hash(cellType, trtCond)

    override fun toString(): String =
        "HttrSignatureCelltypeResponse{cellType=$cellType, trtCond=$trtCond}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<HttrSignatureCelltypeResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
