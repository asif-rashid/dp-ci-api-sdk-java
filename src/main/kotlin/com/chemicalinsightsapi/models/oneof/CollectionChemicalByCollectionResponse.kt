package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.CollectionChemicalDetailsResponse
import com.chemicalinsightsapi.models.CollectionChemicalFullResponse
import java.util.Optional
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement

/**
 * Collection-chemical row looked up by collection id; the projection property selects the variant
 */
@Serializable(with = CollectionChemicalByCollectionResponse.Serializer::class)
sealed class CollectionChemicalByCollectionResponse private constructor() : JsonSerializable {

    /**
     * Collection-chemical link from cichem_views.mv_collection_chemicals (full projection).
     * Junction table for collection-chemical relationships from CIIW Chemistry
     */
    class CollectionChemicalFullResponseArm
    internal constructor(@get:JvmName("value") val value: CollectionChemicalFullResponse) :
        CollectionChemicalByCollectionResponse()

    /**
     * Collection-chemical link from cichem_views.mv_collection_chemicals enriched with chemical
     * details (chemicaldetails projection). Junction table for collection-chemical relationships
     * from CIIW Chemistry
     */
    class CollectionChemicalDetailsResponseArm
    internal constructor(@get:JvmName("value") val value: CollectionChemicalDetailsResponse) :
        CollectionChemicalByCollectionResponse()

    interface Visitor<R> {
        fun visitCollectionChemicalFullResponse(
            collectionChemicalFullResponse: CollectionChemicalFullResponse
        ): R

        fun visitCollectionChemicalDetailsResponse(
            collectionChemicalDetailsResponse: CollectionChemicalDetailsResponse
        ): R
    }

    fun isCollectionChemicalFullResponse(): Boolean = this is CollectionChemicalFullResponseArm

    fun isCollectionChemicalDetailsResponse(): Boolean =
        this is CollectionChemicalDetailsResponseArm

    fun collectionChemicalFullResponse(): Optional<CollectionChemicalFullResponse> =
        if (this is CollectionChemicalFullResponseArm) Optional.of(value) else Optional.empty()

    fun collectionChemicalDetailsResponse(): Optional<CollectionChemicalDetailsResponse> =
        if (this is CollectionChemicalDetailsResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is CollectionChemicalFullResponseArm ->
                visitor.visitCollectionChemicalFullResponse(value)
            is CollectionChemicalDetailsResponseArm ->
                visitor.visitCollectionChemicalDetailsResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is CollectionChemicalFullResponseArm -> value
            is CollectionChemicalDetailsResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalByCollectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is CollectionChemicalFullResponseArm ->
                "CollectionChemicalByCollectionResponse{collectionChemicalFullResponse=$value}"
            is CollectionChemicalDetailsResponseArm ->
                "CollectionChemicalByCollectionResponse{collectionChemicalDetailsResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<CollectionChemicalByCollectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): CollectionChemicalByCollectionResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "full" ->
                    CollectionChemicalFullResponseArm(
                        SdkJson.instance.decodeFromJsonElement<CollectionChemicalFullResponse>(root)
                    )
                "chemicaldetails" ->
                    CollectionChemicalDetailsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<CollectionChemicalDetailsResponse>(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match CollectionChemicalFullResponse or CollectionChemicalDetailsResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: CollectionChemicalByCollectionResponse) {
            when (value) {
                is CollectionChemicalFullResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalFullResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalDetailsResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalDetailsResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofCollectionChemicalFullResponse(
            collectionChemicalFullResponse: CollectionChemicalFullResponse
        ): CollectionChemicalByCollectionResponse =
            CollectionChemicalFullResponseArm(collectionChemicalFullResponse)

        @JvmStatic
        fun ofCollectionChemicalDetailsResponse(
            collectionChemicalDetailsResponse: CollectionChemicalDetailsResponse
        ): CollectionChemicalByCollectionResponse =
            CollectionChemicalDetailsResponseArm(collectionChemicalDetailsResponse)
    }
}
