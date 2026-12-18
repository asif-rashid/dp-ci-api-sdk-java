package com.chemicalinsightsapi.models.anyof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ChemicalCollectionListResponse
import com.chemicalinsightsapi.models.oneof.ChemicalCollectionCatalogArrayResponse
import java.util.Optional
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.decodeFromJsonElement

@Serializable(with = ChemicalCollectionsResponse.Serializer::class)
sealed class ChemicalCollectionsResponse private constructor() : JsonSerializable {

    /** Keyset page of collections */
    class ChemicalCollectionListResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalCollectionListResponse) :
        ChemicalCollectionsResponse()

    class ListOfChemicalCollectionCatalogArrayResponseArm
    internal constructor(
        @get:JvmName("value") val value: List<ChemicalCollectionCatalogArrayResponse>
    ) : ChemicalCollectionsResponse()

    interface Visitor<R> {
        fun visitChemicalCollectionListResponse(
            chemicalCollectionListResponse: ChemicalCollectionListResponse
        ): R

        fun visitListOfChemicalCollectionCatalogArrayResponse(
            listOfChemicalCollectionCatalogArrayResponse:
                List<ChemicalCollectionCatalogArrayResponse>
        ): R
    }

    fun isChemicalCollectionListResponse(): Boolean = this is ChemicalCollectionListResponseArm

    fun isListOfChemicalCollectionCatalogArrayResponse(): Boolean =
        this is ListOfChemicalCollectionCatalogArrayResponseArm

    fun chemicalCollectionListResponse(): Optional<ChemicalCollectionListResponse> =
        if (this is ChemicalCollectionListResponseArm) Optional.of(value) else Optional.empty()

    fun listOfChemicalCollectionCatalogArrayResponse():
        Optional<List<ChemicalCollectionCatalogArrayResponse>> =
        if (this is ListOfChemicalCollectionCatalogArrayResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ChemicalCollectionListResponseArm ->
                visitor.visitChemicalCollectionListResponse(value)
            is ListOfChemicalCollectionCatalogArrayResponseArm ->
                visitor.visitListOfChemicalCollectionCatalogArrayResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ChemicalCollectionListResponseArm -> value
            is ListOfChemicalCollectionCatalogArrayResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionsResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ChemicalCollectionListResponseArm ->
                "ChemicalCollectionsResponse{chemicalCollectionListResponse=$value}"
            is ListOfChemicalCollectionCatalogArrayResponseArm ->
                "ChemicalCollectionsResponse{listOfChemicalCollectionCatalogArrayResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ChemicalCollectionsResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ChemicalCollectionsResponse {
            val root = decoder.decodeSerializableValue(JsonElement.serializer())

            try {
                return ChemicalCollectionListResponseArm(
                    SdkJson.instance.decodeFromJsonElement<ChemicalCollectionListResponse>(root)
                )
            } catch (_: SerializationException) {}
            try {
                return ListOfChemicalCollectionCatalogArrayResponseArm(
                    SdkJson.instance.decodeFromJsonElement(
                        ListSerializer(ChemicalCollectionCatalogArrayResponse.serializer()),
                        root,
                    )
                )
            } catch (_: SerializationException) {}
            throw SerializationException(
                "JSON does not match ChemicalCollectionListResponse or ListOfChemicalCollectionCatalogArrayResponse schemas: $root"
            )
        }

        override fun serialize(encoder: Encoder, value: ChemicalCollectionsResponse) {
            when (value) {
                is ChemicalCollectionListResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionListResponse.serializer(),
                        value.value,
                    )
                is ListOfChemicalCollectionCatalogArrayResponseArm ->
                    encoder.encodeSerializableValue(
                        ListSerializer(ChemicalCollectionCatalogArrayResponse.serializer()),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofChemicalCollectionListResponse(
            chemicalCollectionListResponse: ChemicalCollectionListResponse
        ): ChemicalCollectionsResponse =
            ChemicalCollectionListResponseArm(chemicalCollectionListResponse)

        @JvmStatic
        fun ofListOfChemicalCollectionCatalogArrayResponse(
            listOfChemicalCollectionCatalogArrayResponse:
                List<ChemicalCollectionCatalogArrayResponse>
        ): ChemicalCollectionsResponse =
            ListOfChemicalCollectionCatalogArrayResponseArm(
                listOfChemicalCollectionCatalogArrayResponse
            )
    }
}
