package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Executive summary row indicating whether hazard model data is present for a chemical */
@Serializable(with = ModelsExecSummaryResponse.Serializer::class)
@KeepGeneratedSerializer
class ModelsExecSummaryResponse
private constructor(
    /** Type of model */
    @SerialName("modelType") @get:JvmName("modelType") val modelType: String? = null,
    /** Model name */
    @SerialName("model") @get:JvmName("model") val model: String? = null,
    /** Presence flag: 1 when model data is present and positive/reliable, 0 otherwise */
    @SerialName("present") @get:JvmName("present") val present: Int? = null,
) : JsonSerializable {

    interface FinalStage {
        fun modelType(modelType: String?): FinalStage

        fun model(model: String?): FinalStage

        fun present(present: Int?): FinalStage

        fun build(): ModelsExecSummaryResponse
    }

    private class Builder : FinalStage {
        private var modelType: String? = null
        private var model: String? = null
        private var present: Int? = null

        constructor()

        constructor(from: ModelsExecSummaryResponse) {
            modelType = from.modelType
            model = from.model
            present = from.present
        }

        override fun modelType(modelType: String?): Builder = apply { this.modelType = modelType }

        override fun model(model: String?): Builder = apply { this.model = model }

        override fun present(present: Int?): Builder = apply { this.present = present }

        override fun build(): ModelsExecSummaryResponse =
            ModelsExecSummaryResponse(modelType = modelType, model = model, present = present)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ModelsExecSummaryResponse &&
                modelType == other.modelType &&
                model == other.model &&
                present == other.present)

    override fun hashCode(): Int = Objects.hash(modelType, model, present)

    override fun toString(): String =
        "ModelsExecSummaryResponse{modelType=$modelType, model=$model, present=$present}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ModelsExecSummaryResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
