package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = ChemicalCollectionByIdRequest.Serializer::class)
@KeepGeneratedSerializer
class ChemicalCollectionByIdRequest
private constructor(@SerialName("id") @get:JvmName("id") val id: Long? = null) : JsonSerializable {

    interface FinalStage {
        fun id(id: Long?): FinalStage

        fun build(): ChemicalCollectionByIdRequest
    }

    private class Builder : FinalStage {
        private var id: Long? = null

        constructor()

        constructor(from: ChemicalCollectionByIdRequest) {
            id = from.id
        }

        override fun id(id: Long?): Builder = apply { this.id = id }

        override fun build(): ChemicalCollectionByIdRequest = ChemicalCollectionByIdRequest(id = id)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ChemicalCollectionByIdRequest && id == other.id)

    override fun hashCode(): Int = Objects.hash(id)

    override fun toString(): String = "ChemicalCollectionByIdRequest{id=$id}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ChemicalCollectionByIdRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
