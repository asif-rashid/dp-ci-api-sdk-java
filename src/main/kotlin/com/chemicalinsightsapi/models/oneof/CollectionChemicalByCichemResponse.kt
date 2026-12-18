package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.CollectionChemicalDetailsResponse
import com.chemicalinsightsapi.models.CollectionChemicalFullResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorChmColsHistoResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorChmColsResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorExpColsHistoResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorExpColsResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorHzdColsHistoResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorHzdColsResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorTkColsHistoResponse
import com.chemicalinsightsapi.models.CollectionChemicalNavigatorTkColsResponse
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

/** Collection-chemical row looked up by cichem id; the projection property selects the variant */
@Serializable(with = CollectionChemicalByCichemResponse.Serializer::class)
sealed class CollectionChemicalByCichemResponse private constructor() : JsonSerializable {

    /**
     * Collection-chemical link from cichem_views.mv_collection_chemicals (full projection).
     * Junction table for collection-chemical relationships from CIIW Chemistry
     */
    class CollectionChemicalFullResponseArm
    internal constructor(@get:JvmName("value") val value: CollectionChemicalFullResponse) :
        CollectionChemicalByCichemResponse()

    /**
     * Collection-chemical link from cichem_views.mv_collection_chemicals enriched with chemical
     * details (chemicaldetails projection). Junction table for collection-chemical relationships
     * from CIIW Chemistry
     */
    class CollectionChemicalDetailsResponseArm
    internal constructor(@get:JvmName("value") val value: CollectionChemicalDetailsResponse) :
        CollectionChemicalByCichemResponse()

    /**
     * Collection containing the chemical, for the chemistry navigator (cipher-chm-cols projection)
     */
    class CollectionChemicalNavigatorChmColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorChmColsResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection-type histogram bucket for the chemistry navigator (cipher-chm-cols-histo
     * projection): number of the chemical's collections per collection tag (type)
     */
    class CollectionChemicalNavigatorChmColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorChmColsHistoResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection containing the chemical, for the exposure navigator (cipher-exp-cols projection)
     */
    class CollectionChemicalNavigatorExpColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorExpColsResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection-type histogram bucket for the exposure navigator (cipher-exp-cols-histo
     * projection): number of the chemical's collections per collection tag (type)
     */
    class CollectionChemicalNavigatorExpColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorExpColsHistoResponse
    ) : CollectionChemicalByCichemResponse()

    /** Collection containing the chemical, for the hazard navigator (cipher-hzd-cols projection) */
    class CollectionChemicalNavigatorHzdColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorHzdColsResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection-type histogram bucket for the hazard navigator (cipher-hzd-cols-histo projection):
     * number of the chemical's collections per collection tag (type)
     */
    class CollectionChemicalNavigatorHzdColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorHzdColsHistoResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection containing the chemical, for the toxicokinetics navigator (cipher-tk-cols
     * projection)
     */
    class CollectionChemicalNavigatorTkColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorTkColsResponse
    ) : CollectionChemicalByCichemResponse()

    /**
     * Collection-type histogram bucket for the toxicokinetics navigator (cipher-tk-cols-histo
     * projection): number of the chemical's collections per collection tag (type)
     */
    class CollectionChemicalNavigatorTkColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: CollectionChemicalNavigatorTkColsHistoResponse
    ) : CollectionChemicalByCichemResponse()

    interface Visitor<R> {
        fun visitCollectionChemicalFullResponse(
            collectionChemicalFullResponse: CollectionChemicalFullResponse
        ): R

        fun visitCollectionChemicalDetailsResponse(
            collectionChemicalDetailsResponse: CollectionChemicalDetailsResponse
        ): R

        fun visitCollectionChemicalNavigatorChmColsResponse(
            collectionChemicalNavigatorChmColsResponse: CollectionChemicalNavigatorChmColsResponse
        ): R

        fun visitCollectionChemicalNavigatorChmColsHistoResponse(
            collectionChemicalNavigatorChmColsHistoResponse:
                CollectionChemicalNavigatorChmColsHistoResponse
        ): R

        fun visitCollectionChemicalNavigatorExpColsResponse(
            collectionChemicalNavigatorExpColsResponse: CollectionChemicalNavigatorExpColsResponse
        ): R

        fun visitCollectionChemicalNavigatorExpColsHistoResponse(
            collectionChemicalNavigatorExpColsHistoResponse:
                CollectionChemicalNavigatorExpColsHistoResponse
        ): R

        fun visitCollectionChemicalNavigatorHzdColsResponse(
            collectionChemicalNavigatorHzdColsResponse: CollectionChemicalNavigatorHzdColsResponse
        ): R

        fun visitCollectionChemicalNavigatorHzdColsHistoResponse(
            collectionChemicalNavigatorHzdColsHistoResponse:
                CollectionChemicalNavigatorHzdColsHistoResponse
        ): R

        fun visitCollectionChemicalNavigatorTkColsResponse(
            collectionChemicalNavigatorTkColsResponse: CollectionChemicalNavigatorTkColsResponse
        ): R

        fun visitCollectionChemicalNavigatorTkColsHistoResponse(
            collectionChemicalNavigatorTkColsHistoResponse:
                CollectionChemicalNavigatorTkColsHistoResponse
        ): R
    }

    fun isCollectionChemicalFullResponse(): Boolean = this is CollectionChemicalFullResponseArm

    fun isCollectionChemicalDetailsResponse(): Boolean =
        this is CollectionChemicalDetailsResponseArm

    fun isCollectionChemicalNavigatorChmColsResponse(): Boolean =
        this is CollectionChemicalNavigatorChmColsResponseArm

    fun isCollectionChemicalNavigatorChmColsHistoResponse(): Boolean =
        this is CollectionChemicalNavigatorChmColsHistoResponseArm

    fun isCollectionChemicalNavigatorExpColsResponse(): Boolean =
        this is CollectionChemicalNavigatorExpColsResponseArm

    fun isCollectionChemicalNavigatorExpColsHistoResponse(): Boolean =
        this is CollectionChemicalNavigatorExpColsHistoResponseArm

    fun isCollectionChemicalNavigatorHzdColsResponse(): Boolean =
        this is CollectionChemicalNavigatorHzdColsResponseArm

    fun isCollectionChemicalNavigatorHzdColsHistoResponse(): Boolean =
        this is CollectionChemicalNavigatorHzdColsHistoResponseArm

    fun isCollectionChemicalNavigatorTkColsResponse(): Boolean =
        this is CollectionChemicalNavigatorTkColsResponseArm

    fun isCollectionChemicalNavigatorTkColsHistoResponse(): Boolean =
        this is CollectionChemicalNavigatorTkColsHistoResponseArm

    fun collectionChemicalFullResponse(): Optional<CollectionChemicalFullResponse> =
        if (this is CollectionChemicalFullResponseArm) Optional.of(value) else Optional.empty()

    fun collectionChemicalDetailsResponse(): Optional<CollectionChemicalDetailsResponse> =
        if (this is CollectionChemicalDetailsResponseArm) Optional.of(value) else Optional.empty()

    fun collectionChemicalNavigatorChmColsResponse():
        Optional<CollectionChemicalNavigatorChmColsResponse> =
        if (this is CollectionChemicalNavigatorChmColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorChmColsHistoResponse():
        Optional<CollectionChemicalNavigatorChmColsHistoResponse> =
        if (this is CollectionChemicalNavigatorChmColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorExpColsResponse():
        Optional<CollectionChemicalNavigatorExpColsResponse> =
        if (this is CollectionChemicalNavigatorExpColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorExpColsHistoResponse():
        Optional<CollectionChemicalNavigatorExpColsHistoResponse> =
        if (this is CollectionChemicalNavigatorExpColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorHzdColsResponse():
        Optional<CollectionChemicalNavigatorHzdColsResponse> =
        if (this is CollectionChemicalNavigatorHzdColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorHzdColsHistoResponse():
        Optional<CollectionChemicalNavigatorHzdColsHistoResponse> =
        if (this is CollectionChemicalNavigatorHzdColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorTkColsResponse():
        Optional<CollectionChemicalNavigatorTkColsResponse> =
        if (this is CollectionChemicalNavigatorTkColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun collectionChemicalNavigatorTkColsHistoResponse():
        Optional<CollectionChemicalNavigatorTkColsHistoResponse> =
        if (this is CollectionChemicalNavigatorTkColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is CollectionChemicalFullResponseArm ->
                visitor.visitCollectionChemicalFullResponse(value)
            is CollectionChemicalDetailsResponseArm ->
                visitor.visitCollectionChemicalDetailsResponse(value)
            is CollectionChemicalNavigatorChmColsResponseArm ->
                visitor.visitCollectionChemicalNavigatorChmColsResponse(value)
            is CollectionChemicalNavigatorChmColsHistoResponseArm ->
                visitor.visitCollectionChemicalNavigatorChmColsHistoResponse(value)
            is CollectionChemicalNavigatorExpColsResponseArm ->
                visitor.visitCollectionChemicalNavigatorExpColsResponse(value)
            is CollectionChemicalNavigatorExpColsHistoResponseArm ->
                visitor.visitCollectionChemicalNavigatorExpColsHistoResponse(value)
            is CollectionChemicalNavigatorHzdColsResponseArm ->
                visitor.visitCollectionChemicalNavigatorHzdColsResponse(value)
            is CollectionChemicalNavigatorHzdColsHistoResponseArm ->
                visitor.visitCollectionChemicalNavigatorHzdColsHistoResponse(value)
            is CollectionChemicalNavigatorTkColsResponseArm ->
                visitor.visitCollectionChemicalNavigatorTkColsResponse(value)
            is CollectionChemicalNavigatorTkColsHistoResponseArm ->
                visitor.visitCollectionChemicalNavigatorTkColsHistoResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is CollectionChemicalFullResponseArm -> value
            is CollectionChemicalDetailsResponseArm -> value
            is CollectionChemicalNavigatorChmColsResponseArm -> value
            is CollectionChemicalNavigatorChmColsHistoResponseArm -> value
            is CollectionChemicalNavigatorExpColsResponseArm -> value
            is CollectionChemicalNavigatorExpColsHistoResponseArm -> value
            is CollectionChemicalNavigatorHzdColsResponseArm -> value
            is CollectionChemicalNavigatorHzdColsHistoResponseArm -> value
            is CollectionChemicalNavigatorTkColsResponseArm -> value
            is CollectionChemicalNavigatorTkColsHistoResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalByCichemResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is CollectionChemicalFullResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalFullResponse=$value}"
            is CollectionChemicalDetailsResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalDetailsResponse=$value}"
            is CollectionChemicalNavigatorChmColsResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorChmColsResponse=$value}"
            is CollectionChemicalNavigatorChmColsHistoResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorChmColsHistoResponse=$value}"
            is CollectionChemicalNavigatorExpColsResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorExpColsResponse=$value}"
            is CollectionChemicalNavigatorExpColsHistoResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorExpColsHistoResponse=$value}"
            is CollectionChemicalNavigatorHzdColsResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorHzdColsResponse=$value}"
            is CollectionChemicalNavigatorHzdColsHistoResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorHzdColsHistoResponse=$value}"
            is CollectionChemicalNavigatorTkColsResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorTkColsResponse=$value}"
            is CollectionChemicalNavigatorTkColsHistoResponseArm ->
                "CollectionChemicalByCichemResponse{collectionChemicalNavigatorTkColsHistoResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<CollectionChemicalByCichemResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): CollectionChemicalByCichemResponse {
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
                "cipher-chm-cols" ->
                    CollectionChemicalNavigatorChmColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorChmColsResponse
                        >(
                            root
                        )
                    )
                "cipher-chm-cols-histo" ->
                    CollectionChemicalNavigatorChmColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorChmColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-exp-cols" ->
                    CollectionChemicalNavigatorExpColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorExpColsResponse
                        >(
                            root
                        )
                    )
                "cipher-exp-cols-histo" ->
                    CollectionChemicalNavigatorExpColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorExpColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-hzd-cols" ->
                    CollectionChemicalNavigatorHzdColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorHzdColsResponse
                        >(
                            root
                        )
                    )
                "cipher-hzd-cols-histo" ->
                    CollectionChemicalNavigatorHzdColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorHzdColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-tk-cols" ->
                    CollectionChemicalNavigatorTkColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorTkColsResponse
                        >(
                            root
                        )
                    )
                "cipher-tk-cols-histo" ->
                    CollectionChemicalNavigatorTkColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            CollectionChemicalNavigatorTkColsHistoResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match CollectionChemicalFullResponse, CollectionChemicalDetailsResponse, CollectionChemicalNavigatorChmColsResponse, CollectionChemicalNavigatorChmColsHistoResponse, CollectionChemicalNavigatorExpColsResponse, CollectionChemicalNavigatorExpColsHistoResponse, CollectionChemicalNavigatorHzdColsResponse, CollectionChemicalNavigatorHzdColsHistoResponse, CollectionChemicalNavigatorTkColsResponse or CollectionChemicalNavigatorTkColsHistoResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: CollectionChemicalByCichemResponse) {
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
                is CollectionChemicalNavigatorChmColsResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorChmColsResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorChmColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorChmColsHistoResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorExpColsResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorExpColsResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorExpColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorExpColsHistoResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorHzdColsResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorHzdColsResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorHzdColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorHzdColsHistoResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorTkColsResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorTkColsResponse.serializer(),
                        value.value,
                    )
                is CollectionChemicalNavigatorTkColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        CollectionChemicalNavigatorTkColsHistoResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofCollectionChemicalFullResponse(
            collectionChemicalFullResponse: CollectionChemicalFullResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalFullResponseArm(collectionChemicalFullResponse)

        @JvmStatic
        fun ofCollectionChemicalDetailsResponse(
            collectionChemicalDetailsResponse: CollectionChemicalDetailsResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalDetailsResponseArm(collectionChemicalDetailsResponse)

        @JvmStatic
        fun ofCollectionChemicalNavigatorChmColsResponse(
            collectionChemicalNavigatorChmColsResponse: CollectionChemicalNavigatorChmColsResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorChmColsResponseArm(
                collectionChemicalNavigatorChmColsResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorChmColsHistoResponse(
            collectionChemicalNavigatorChmColsHistoResponse:
                CollectionChemicalNavigatorChmColsHistoResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorChmColsHistoResponseArm(
                collectionChemicalNavigatorChmColsHistoResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorExpColsResponse(
            collectionChemicalNavigatorExpColsResponse: CollectionChemicalNavigatorExpColsResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorExpColsResponseArm(
                collectionChemicalNavigatorExpColsResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorExpColsHistoResponse(
            collectionChemicalNavigatorExpColsHistoResponse:
                CollectionChemicalNavigatorExpColsHistoResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorExpColsHistoResponseArm(
                collectionChemicalNavigatorExpColsHistoResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorHzdColsResponse(
            collectionChemicalNavigatorHzdColsResponse: CollectionChemicalNavigatorHzdColsResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorHzdColsResponseArm(
                collectionChemicalNavigatorHzdColsResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorHzdColsHistoResponse(
            collectionChemicalNavigatorHzdColsHistoResponse:
                CollectionChemicalNavigatorHzdColsHistoResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorHzdColsHistoResponseArm(
                collectionChemicalNavigatorHzdColsHistoResponse
            )

        @JvmStatic
        fun ofCollectionChemicalNavigatorTkColsResponse(
            collectionChemicalNavigatorTkColsResponse: CollectionChemicalNavigatorTkColsResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorTkColsResponseArm(collectionChemicalNavigatorTkColsResponse)

        @JvmStatic
        fun ofCollectionChemicalNavigatorTkColsHistoResponse(
            collectionChemicalNavigatorTkColsHistoResponse:
                CollectionChemicalNavigatorTkColsHistoResponse
        ): CollectionChemicalByCichemResponse =
            CollectionChemicalNavigatorTkColsHistoResponseArm(
                collectionChemicalNavigatorTkColsHistoResponse
            )
    }
}
