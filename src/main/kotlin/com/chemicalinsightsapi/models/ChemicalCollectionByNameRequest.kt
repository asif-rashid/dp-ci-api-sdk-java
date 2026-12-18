package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = ChemicalCollectionByNameRequest.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionByNameRequest
private constructor(@SerialName("name") @get:JvmName("name") val name: String? = null) :
    JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun build(): ChemicalCollectionByNameRequest
    }

    private class Builder : FinalStage {
        private var name: String? = null

        constructor()

        constructor(from: ChemicalCollectionByNameRequest) {
            name = from.name
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun build(): ChemicalCollectionByNameRequest =
            ChemicalCollectionByNameRequest(name = name)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalCollectionByNameRequest && name == other.name)

    override fun hashCode(): Int = Objects.hash(name)

    override fun toString(): String = "ChemicalCollectionByNameRequest{name=$name}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionByNameRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
