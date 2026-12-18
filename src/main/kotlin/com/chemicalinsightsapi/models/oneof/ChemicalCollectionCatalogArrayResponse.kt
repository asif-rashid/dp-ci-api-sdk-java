package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ChemicalCollectionCatalogFullResponse
import com.chemicalinsightsapi.models.ChemicalCollectionCatalogStandardResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorChmColsHistoResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorChmColsResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorExpColsHistoResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorExpColsResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorExpThmbResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorHzdColsHistoResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorHzdColsResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorHzdThmbResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorTkColsHistoResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorTkColsResponse
import com.chemicalinsightsapi.models.ChemicalCollectionNavigatorTkThmbResponse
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

@Serializable(with = ChemicalCollectionCatalogArrayResponse.Serializer::class)
sealed class ChemicalCollectionCatalogArrayResponse private constructor() : JsonSerializable {

    /** Chemical collections data from CIIW Chemistry (cichem_views.mv_collections) */
    class ChemicalCollectionCatalogStandardResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionCatalogStandardResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /** Chemical collections data from CIIW Chemistry (cichem_views.mv_collections) */
    class ChemicalCollectionCatalogFullResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalCollectionCatalogFullResponse) :
        ChemicalCollectionCatalogArrayResponse()

    /**
     * Chemistry navigator collection-type histogram bucket (cipher-chm-cols-histo projection):
     * number of collections per collection tag (type)
     */
    class ChemicalCollectionNavigatorChmColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorChmColsHistoResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Chemistry navigator collection (cipher-chm-cols projection) from cichem_views.mv_collections
     * with its collection tags
     */
    class ChemicalCollectionNavigatorChmColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorChmColsResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Exposure navigator collection (cipher-exp-cols projection) from cichem_views.mv_collections
     * with its collection tags
     */
    class ChemicalCollectionNavigatorExpColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorExpColsResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Exposure navigator collection-type histogram bucket (cipher-exp-cols-histo projection):
     * number of collections per collection tag (type)
     */
    class ChemicalCollectionNavigatorExpColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorExpColsHistoResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Exposure thumbnail data-domain summary collection (cipher-exp-thmb projection). Chemical
     * collections summarizing the chemical coverage in each data domain (i.e. exposure,
     * toxicokinetics, hazard, risk).
     */
    class ChemicalCollectionNavigatorExpThmbResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorExpThmbResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Hazard navigator collection-type histogram bucket (cipher-hzd-cols-histo projection): number
     * of collections per collection tag (type)
     */
    class ChemicalCollectionNavigatorHzdColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorHzdColsHistoResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Hazard navigator collection (cipher-hzd-cols projection) from cichem_views.mv_collections
     * with its collection tags
     */
    class ChemicalCollectionNavigatorHzdColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorHzdColsResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Hazard thumbnail data-domain summary collection (cipher-hzd-thmb projection). Chemical
     * collections summarizing the chemical coverage in each data domain (i.e. exposure,
     * toxicokinetics, hazard, risk).
     */
    class ChemicalCollectionNavigatorHzdThmbResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorHzdThmbResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Toxicokinetics navigator collection-type histogram bucket (cipher-tk-cols-histo projection):
     * number of collections per collection tag (type)
     */
    class ChemicalCollectionNavigatorTkColsHistoResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorTkColsHistoResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Toxicokinetics navigator collection (cipher-tk-cols projection) from
     * cichem_views.mv_collections with its collection tags
     */
    class ChemicalCollectionNavigatorTkColsResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorTkColsResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    /**
     * Toxicokinetics thumbnail data-domain summary collection (cipher-tk-thmb projection). Chemical
     * collections summarizing the chemical coverage in each data domain (i.e. exposure,
     * toxicokinetics, hazard, risk).
     */
    class ChemicalCollectionNavigatorTkThmbResponseArm
    internal constructor(
        @get:JvmName("value") val value: ChemicalCollectionNavigatorTkThmbResponse
    ) : ChemicalCollectionCatalogArrayResponse()

    interface Visitor<R> {
        fun visitChemicalCollectionCatalogStandardResponse(
            chemicalCollectionCatalogStandardResponse: ChemicalCollectionCatalogStandardResponse
        ): R

        fun visitChemicalCollectionCatalogFullResponse(
            chemicalCollectionCatalogFullResponse: ChemicalCollectionCatalogFullResponse
        ): R

        fun visitChemicalCollectionNavigatorChmColsHistoResponse(
            chemicalCollectionNavigatorChmColsHistoResponse:
                ChemicalCollectionNavigatorChmColsHistoResponse
        ): R

        fun visitChemicalCollectionNavigatorChmColsResponse(
            chemicalCollectionNavigatorChmColsResponse: ChemicalCollectionNavigatorChmColsResponse
        ): R

        fun visitChemicalCollectionNavigatorExpColsResponse(
            chemicalCollectionNavigatorExpColsResponse: ChemicalCollectionNavigatorExpColsResponse
        ): R

        fun visitChemicalCollectionNavigatorExpColsHistoResponse(
            chemicalCollectionNavigatorExpColsHistoResponse:
                ChemicalCollectionNavigatorExpColsHistoResponse
        ): R

        fun visitChemicalCollectionNavigatorExpThmbResponse(
            chemicalCollectionNavigatorExpThmbResponse: ChemicalCollectionNavigatorExpThmbResponse
        ): R

        fun visitChemicalCollectionNavigatorHzdColsHistoResponse(
            chemicalCollectionNavigatorHzdColsHistoResponse:
                ChemicalCollectionNavigatorHzdColsHistoResponse
        ): R

        fun visitChemicalCollectionNavigatorHzdColsResponse(
            chemicalCollectionNavigatorHzdColsResponse: ChemicalCollectionNavigatorHzdColsResponse
        ): R

        fun visitChemicalCollectionNavigatorHzdThmbResponse(
            chemicalCollectionNavigatorHzdThmbResponse: ChemicalCollectionNavigatorHzdThmbResponse
        ): R

        fun visitChemicalCollectionNavigatorTkColsHistoResponse(
            chemicalCollectionNavigatorTkColsHistoResponse:
                ChemicalCollectionNavigatorTkColsHistoResponse
        ): R

        fun visitChemicalCollectionNavigatorTkColsResponse(
            chemicalCollectionNavigatorTkColsResponse: ChemicalCollectionNavigatorTkColsResponse
        ): R

        fun visitChemicalCollectionNavigatorTkThmbResponse(
            chemicalCollectionNavigatorTkThmbResponse: ChemicalCollectionNavigatorTkThmbResponse
        ): R
    }

    fun isChemicalCollectionCatalogStandardResponse(): Boolean =
        this is ChemicalCollectionCatalogStandardResponseArm

    fun isChemicalCollectionCatalogFullResponse(): Boolean =
        this is ChemicalCollectionCatalogFullResponseArm

    fun isChemicalCollectionNavigatorChmColsHistoResponse(): Boolean =
        this is ChemicalCollectionNavigatorChmColsHistoResponseArm

    fun isChemicalCollectionNavigatorChmColsResponse(): Boolean =
        this is ChemicalCollectionNavigatorChmColsResponseArm

    fun isChemicalCollectionNavigatorExpColsResponse(): Boolean =
        this is ChemicalCollectionNavigatorExpColsResponseArm

    fun isChemicalCollectionNavigatorExpColsHistoResponse(): Boolean =
        this is ChemicalCollectionNavigatorExpColsHistoResponseArm

    fun isChemicalCollectionNavigatorExpThmbResponse(): Boolean =
        this is ChemicalCollectionNavigatorExpThmbResponseArm

    fun isChemicalCollectionNavigatorHzdColsHistoResponse(): Boolean =
        this is ChemicalCollectionNavigatorHzdColsHistoResponseArm

    fun isChemicalCollectionNavigatorHzdColsResponse(): Boolean =
        this is ChemicalCollectionNavigatorHzdColsResponseArm

    fun isChemicalCollectionNavigatorHzdThmbResponse(): Boolean =
        this is ChemicalCollectionNavigatorHzdThmbResponseArm

    fun isChemicalCollectionNavigatorTkColsHistoResponse(): Boolean =
        this is ChemicalCollectionNavigatorTkColsHistoResponseArm

    fun isChemicalCollectionNavigatorTkColsResponse(): Boolean =
        this is ChemicalCollectionNavigatorTkColsResponseArm

    fun isChemicalCollectionNavigatorTkThmbResponse(): Boolean =
        this is ChemicalCollectionNavigatorTkThmbResponseArm

    fun chemicalCollectionCatalogStandardResponse():
        Optional<ChemicalCollectionCatalogStandardResponse> =
        if (this is ChemicalCollectionCatalogStandardResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionCatalogFullResponse(): Optional<ChemicalCollectionCatalogFullResponse> =
        if (this is ChemicalCollectionCatalogFullResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorChmColsHistoResponse():
        Optional<ChemicalCollectionNavigatorChmColsHistoResponse> =
        if (this is ChemicalCollectionNavigatorChmColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorChmColsResponse():
        Optional<ChemicalCollectionNavigatorChmColsResponse> =
        if (this is ChemicalCollectionNavigatorChmColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorExpColsResponse():
        Optional<ChemicalCollectionNavigatorExpColsResponse> =
        if (this is ChemicalCollectionNavigatorExpColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorExpColsHistoResponse():
        Optional<ChemicalCollectionNavigatorExpColsHistoResponse> =
        if (this is ChemicalCollectionNavigatorExpColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorExpThmbResponse():
        Optional<ChemicalCollectionNavigatorExpThmbResponse> =
        if (this is ChemicalCollectionNavigatorExpThmbResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorHzdColsHistoResponse():
        Optional<ChemicalCollectionNavigatorHzdColsHistoResponse> =
        if (this is ChemicalCollectionNavigatorHzdColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorHzdColsResponse():
        Optional<ChemicalCollectionNavigatorHzdColsResponse> =
        if (this is ChemicalCollectionNavigatorHzdColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorHzdThmbResponse():
        Optional<ChemicalCollectionNavigatorHzdThmbResponse> =
        if (this is ChemicalCollectionNavigatorHzdThmbResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorTkColsHistoResponse():
        Optional<ChemicalCollectionNavigatorTkColsHistoResponse> =
        if (this is ChemicalCollectionNavigatorTkColsHistoResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorTkColsResponse():
        Optional<ChemicalCollectionNavigatorTkColsResponse> =
        if (this is ChemicalCollectionNavigatorTkColsResponseArm) Optional.of(value)
        else Optional.empty()

    fun chemicalCollectionNavigatorTkThmbResponse():
        Optional<ChemicalCollectionNavigatorTkThmbResponse> =
        if (this is ChemicalCollectionNavigatorTkThmbResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ChemicalCollectionCatalogStandardResponseArm ->
                visitor.visitChemicalCollectionCatalogStandardResponse(value)
            is ChemicalCollectionCatalogFullResponseArm ->
                visitor.visitChemicalCollectionCatalogFullResponse(value)
            is ChemicalCollectionNavigatorChmColsHistoResponseArm ->
                visitor.visitChemicalCollectionNavigatorChmColsHistoResponse(value)
            is ChemicalCollectionNavigatorChmColsResponseArm ->
                visitor.visitChemicalCollectionNavigatorChmColsResponse(value)
            is ChemicalCollectionNavigatorExpColsResponseArm ->
                visitor.visitChemicalCollectionNavigatorExpColsResponse(value)
            is ChemicalCollectionNavigatorExpColsHistoResponseArm ->
                visitor.visitChemicalCollectionNavigatorExpColsHistoResponse(value)
            is ChemicalCollectionNavigatorExpThmbResponseArm ->
                visitor.visitChemicalCollectionNavigatorExpThmbResponse(value)
            is ChemicalCollectionNavigatorHzdColsHistoResponseArm ->
                visitor.visitChemicalCollectionNavigatorHzdColsHistoResponse(value)
            is ChemicalCollectionNavigatorHzdColsResponseArm ->
                visitor.visitChemicalCollectionNavigatorHzdColsResponse(value)
            is ChemicalCollectionNavigatorHzdThmbResponseArm ->
                visitor.visitChemicalCollectionNavigatorHzdThmbResponse(value)
            is ChemicalCollectionNavigatorTkColsHistoResponseArm ->
                visitor.visitChemicalCollectionNavigatorTkColsHistoResponse(value)
            is ChemicalCollectionNavigatorTkColsResponseArm ->
                visitor.visitChemicalCollectionNavigatorTkColsResponse(value)
            is ChemicalCollectionNavigatorTkThmbResponseArm ->
                visitor.visitChemicalCollectionNavigatorTkThmbResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ChemicalCollectionCatalogStandardResponseArm -> value
            is ChemicalCollectionCatalogFullResponseArm -> value
            is ChemicalCollectionNavigatorChmColsHistoResponseArm -> value
            is ChemicalCollectionNavigatorChmColsResponseArm -> value
            is ChemicalCollectionNavigatorExpColsResponseArm -> value
            is ChemicalCollectionNavigatorExpColsHistoResponseArm -> value
            is ChemicalCollectionNavigatorExpThmbResponseArm -> value
            is ChemicalCollectionNavigatorHzdColsHistoResponseArm -> value
            is ChemicalCollectionNavigatorHzdColsResponseArm -> value
            is ChemicalCollectionNavigatorHzdThmbResponseArm -> value
            is ChemicalCollectionNavigatorTkColsHistoResponseArm -> value
            is ChemicalCollectionNavigatorTkColsResponseArm -> value
            is ChemicalCollectionNavigatorTkThmbResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalCollectionCatalogArrayResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ChemicalCollectionCatalogStandardResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionCatalogStandardResponse=$value}"
            is ChemicalCollectionCatalogFullResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionCatalogFullResponse=$value}"
            is ChemicalCollectionNavigatorChmColsHistoResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorChmColsHistoResponse=$value}"
            is ChemicalCollectionNavigatorChmColsResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorChmColsResponse=$value}"
            is ChemicalCollectionNavigatorExpColsResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorExpColsResponse=$value}"
            is ChemicalCollectionNavigatorExpColsHistoResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorExpColsHistoResponse=$value}"
            is ChemicalCollectionNavigatorExpThmbResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorExpThmbResponse=$value}"
            is ChemicalCollectionNavigatorHzdColsHistoResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorHzdColsHistoResponse=$value}"
            is ChemicalCollectionNavigatorHzdColsResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorHzdColsResponse=$value}"
            is ChemicalCollectionNavigatorHzdThmbResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorHzdThmbResponse=$value}"
            is ChemicalCollectionNavigatorTkColsHistoResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorTkColsHistoResponse=$value}"
            is ChemicalCollectionNavigatorTkColsResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorTkColsResponse=$value}"
            is ChemicalCollectionNavigatorTkThmbResponseArm ->
                "ChemicalCollectionCatalogArrayResponse{chemicalCollectionNavigatorTkThmbResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ChemicalCollectionCatalogArrayResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ChemicalCollectionCatalogArrayResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "standard" ->
                    ChemicalCollectionCatalogStandardResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionCatalogStandardResponse
                        >(
                            root
                        )
                    )
                "full" ->
                    ChemicalCollectionCatalogFullResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionCatalogFullResponse
                        >(
                            root
                        )
                    )
                "cipher-chm-cols-histo" ->
                    ChemicalCollectionNavigatorChmColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorChmColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-chm-cols" ->
                    ChemicalCollectionNavigatorChmColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorChmColsResponse
                        >(
                            root
                        )
                    )
                "cipher-exp-cols" ->
                    ChemicalCollectionNavigatorExpColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorExpColsResponse
                        >(
                            root
                        )
                    )
                "cipher-exp-cols-histo" ->
                    ChemicalCollectionNavigatorExpColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorExpColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-exp-thmb" ->
                    ChemicalCollectionNavigatorExpThmbResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorExpThmbResponse
                        >(
                            root
                        )
                    )
                "cipher-hzd-cols-histo" ->
                    ChemicalCollectionNavigatorHzdColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorHzdColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-hzd-cols" ->
                    ChemicalCollectionNavigatorHzdColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorHzdColsResponse
                        >(
                            root
                        )
                    )
                "cipher-hzd-thmb" ->
                    ChemicalCollectionNavigatorHzdThmbResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorHzdThmbResponse
                        >(
                            root
                        )
                    )
                "cipher-tk-cols-histo" ->
                    ChemicalCollectionNavigatorTkColsHistoResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorTkColsHistoResponse
                        >(
                            root
                        )
                    )
                "cipher-tk-cols" ->
                    ChemicalCollectionNavigatorTkColsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorTkColsResponse
                        >(
                            root
                        )
                    )
                "cipher-tk-thmb" ->
                    ChemicalCollectionNavigatorTkThmbResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalCollectionNavigatorTkThmbResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ChemicalCollectionCatalogStandardResponse, ChemicalCollectionCatalogFullResponse, ChemicalCollectionNavigatorChmColsHistoResponse, ChemicalCollectionNavigatorChmColsResponse, ChemicalCollectionNavigatorExpColsResponse, ChemicalCollectionNavigatorExpColsHistoResponse, ChemicalCollectionNavigatorExpThmbResponse, ChemicalCollectionNavigatorHzdColsHistoResponse, ChemicalCollectionNavigatorHzdColsResponse, ChemicalCollectionNavigatorHzdThmbResponse, ChemicalCollectionNavigatorTkColsHistoResponse, ChemicalCollectionNavigatorTkColsResponse or ChemicalCollectionNavigatorTkThmbResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ChemicalCollectionCatalogArrayResponse) {
            when (value) {
                is ChemicalCollectionCatalogStandardResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionCatalogStandardResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionCatalogFullResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionCatalogFullResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorChmColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorChmColsHistoResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorChmColsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorChmColsResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorExpColsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorExpColsResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorExpColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorExpColsHistoResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorExpThmbResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorExpThmbResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorHzdColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorHzdColsHistoResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorHzdColsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorHzdColsResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorHzdThmbResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorHzdThmbResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorTkColsHistoResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorTkColsHistoResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorTkColsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorTkColsResponse.serializer(),
                        value.value,
                    )
                is ChemicalCollectionNavigatorTkThmbResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalCollectionNavigatorTkThmbResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofChemicalCollectionCatalogStandardResponse(
            chemicalCollectionCatalogStandardResponse: ChemicalCollectionCatalogStandardResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionCatalogStandardResponseArm(chemicalCollectionCatalogStandardResponse)

        @JvmStatic
        fun ofChemicalCollectionCatalogFullResponse(
            chemicalCollectionCatalogFullResponse: ChemicalCollectionCatalogFullResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionCatalogFullResponseArm(chemicalCollectionCatalogFullResponse)

        @JvmStatic
        fun ofChemicalCollectionNavigatorChmColsHistoResponse(
            chemicalCollectionNavigatorChmColsHistoResponse:
                ChemicalCollectionNavigatorChmColsHistoResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorChmColsHistoResponseArm(
                chemicalCollectionNavigatorChmColsHistoResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorChmColsResponse(
            chemicalCollectionNavigatorChmColsResponse: ChemicalCollectionNavigatorChmColsResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorChmColsResponseArm(
                chemicalCollectionNavigatorChmColsResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorExpColsResponse(
            chemicalCollectionNavigatorExpColsResponse: ChemicalCollectionNavigatorExpColsResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorExpColsResponseArm(
                chemicalCollectionNavigatorExpColsResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorExpColsHistoResponse(
            chemicalCollectionNavigatorExpColsHistoResponse:
                ChemicalCollectionNavigatorExpColsHistoResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorExpColsHistoResponseArm(
                chemicalCollectionNavigatorExpColsHistoResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorExpThmbResponse(
            chemicalCollectionNavigatorExpThmbResponse: ChemicalCollectionNavigatorExpThmbResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorExpThmbResponseArm(
                chemicalCollectionNavigatorExpThmbResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorHzdColsHistoResponse(
            chemicalCollectionNavigatorHzdColsHistoResponse:
                ChemicalCollectionNavigatorHzdColsHistoResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorHzdColsHistoResponseArm(
                chemicalCollectionNavigatorHzdColsHistoResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorHzdColsResponse(
            chemicalCollectionNavigatorHzdColsResponse: ChemicalCollectionNavigatorHzdColsResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorHzdColsResponseArm(
                chemicalCollectionNavigatorHzdColsResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorHzdThmbResponse(
            chemicalCollectionNavigatorHzdThmbResponse: ChemicalCollectionNavigatorHzdThmbResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorHzdThmbResponseArm(
                chemicalCollectionNavigatorHzdThmbResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorTkColsHistoResponse(
            chemicalCollectionNavigatorTkColsHistoResponse:
                ChemicalCollectionNavigatorTkColsHistoResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorTkColsHistoResponseArm(
                chemicalCollectionNavigatorTkColsHistoResponse
            )

        @JvmStatic
        fun ofChemicalCollectionNavigatorTkColsResponse(
            chemicalCollectionNavigatorTkColsResponse: ChemicalCollectionNavigatorTkColsResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorTkColsResponseArm(chemicalCollectionNavigatorTkColsResponse)

        @JvmStatic
        fun ofChemicalCollectionNavigatorTkThmbResponse(
            chemicalCollectionNavigatorTkThmbResponse: ChemicalCollectionNavigatorTkThmbResponse
        ): ChemicalCollectionCatalogArrayResponse =
            ChemicalCollectionNavigatorTkThmbResponseArm(chemicalCollectionNavigatorTkThmbResponse)
    }
}
