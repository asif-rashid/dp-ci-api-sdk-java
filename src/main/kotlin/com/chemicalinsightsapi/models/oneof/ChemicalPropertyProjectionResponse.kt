package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ChemicalPropertyCipherChemPropsResponse
import com.chemicalinsightsapi.models.ChemicalPropertyDetailResponse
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
 * Chemical properties row; the projection property selects the variant. 'detail' is the default
 * raw-row variant returned when no projection is requested.
 */
@Serializable(with = ChemicalPropertyProjectionResponse.Serializer::class)
sealed class ChemicalPropertyProjectionResponse private constructor() : JsonSerializable {

    /** Detail projection of chemical properties using the current v1 schema */
    class ChemicalPropertyDetailResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalPropertyDetailResponse) :
        ChemicalPropertyProjectionResponse()

    /** Aggregated chemical property values by property name for a cichem_id */
    class ChemicalPropertyCipherChemPropsResponseArm
    internal constructor(@get:JvmName("value") val value: ChemicalPropertyCipherChemPropsResponse) :
        ChemicalPropertyProjectionResponse()

    interface Visitor<R> {
        fun visitChemicalPropertyDetailResponse(
            chemicalPropertyDetailResponse: ChemicalPropertyDetailResponse
        ): R

        fun visitChemicalPropertyCipherChemPropsResponse(
            chemicalPropertyCipherChemPropsResponse: ChemicalPropertyCipherChemPropsResponse
        ): R
    }

    fun isChemicalPropertyDetailResponse(): Boolean = this is ChemicalPropertyDetailResponseArm

    fun isChemicalPropertyCipherChemPropsResponse(): Boolean =
        this is ChemicalPropertyCipherChemPropsResponseArm

    fun chemicalPropertyDetailResponse(): Optional<ChemicalPropertyDetailResponse> =
        if (this is ChemicalPropertyDetailResponseArm) Optional.of(value) else Optional.empty()

    fun chemicalPropertyCipherChemPropsResponse():
        Optional<ChemicalPropertyCipherChemPropsResponse> =
        if (this is ChemicalPropertyCipherChemPropsResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ChemicalPropertyDetailResponseArm ->
                visitor.visitChemicalPropertyDetailResponse(value)
            is ChemicalPropertyCipherChemPropsResponseArm ->
                visitor.visitChemicalPropertyCipherChemPropsResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ChemicalPropertyDetailResponseArm -> value
            is ChemicalPropertyCipherChemPropsResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ChemicalPropertyProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ChemicalPropertyDetailResponseArm ->
                "ChemicalPropertyProjectionResponse{chemicalPropertyDetailResponse=$value}"
            is ChemicalPropertyCipherChemPropsResponseArm ->
                "ChemicalPropertyProjectionResponse{chemicalPropertyCipherChemPropsResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ChemicalPropertyProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ChemicalPropertyProjectionResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "detail" ->
                    ChemicalPropertyDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ChemicalPropertyDetailResponse>(root)
                    )
                "cipher-chem-props" ->
                    ChemicalPropertyCipherChemPropsResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ChemicalPropertyCipherChemPropsResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ChemicalPropertyDetailResponse or ChemicalPropertyCipherChemPropsResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ChemicalPropertyProjectionResponse) {
            when (value) {
                is ChemicalPropertyDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalPropertyDetailResponse.serializer(),
                        value.value,
                    )
                is ChemicalPropertyCipherChemPropsResponseArm ->
                    encoder.encodeSerializableValue(
                        ChemicalPropertyCipherChemPropsResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofChemicalPropertyDetailResponse(
            chemicalPropertyDetailResponse: ChemicalPropertyDetailResponse
        ): ChemicalPropertyProjectionResponse =
            ChemicalPropertyDetailResponseArm(chemicalPropertyDetailResponse)

        @JvmStatic
        fun ofChemicalPropertyCipherChemPropsResponse(
            chemicalPropertyCipherChemPropsResponse: ChemicalPropertyCipherChemPropsResponse
        ): ChemicalPropertyProjectionResponse =
            ChemicalPropertyCipherChemPropsResponseArm(chemicalPropertyCipherChemPropsResponse)
    }
}
