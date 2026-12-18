package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.OperaCerappComparaEndpointDetailResponse
import com.chemicalinsightsapi.models.OperaCerappComparaEndpointNavigatorResponse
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
 * OperaCerappComparaEndpoint row returned by the by-cichem-id endpoints; the projection property
 * selects the variant.
 */
@Serializable(with = OperaCerappComparaEndpointProjectionResponse.Serializer::class)
sealed class OperaCerappComparaEndpointProjectionResponse private constructor() : JsonSerializable {

    /**
     * Detail projection of OPERA CERAPP/CoMPARA endpoint predictions (all fields including arrays)
     */
    class OperaCerappComparaEndpointDetailResponseArm
    internal constructor(
        @get:JvmName("value") val value: OperaCerappComparaEndpointDetailResponse
    ) : OperaCerappComparaEndpointProjectionResponse()

    /**
     * Cipher projection of OPERA CERAPP/CoMPARA endpoint predictions (optimized for Navigator UI)
     */
    class OperaCerappComparaEndpointNavigatorResponseArm
    internal constructor(
        @get:JvmName("value") val value: OperaCerappComparaEndpointNavigatorResponse
    ) : OperaCerappComparaEndpointProjectionResponse()

    interface Visitor<R> {
        fun visitOperaCerappComparaEndpointDetailResponse(
            operaCerappComparaEndpointDetailResponse: OperaCerappComparaEndpointDetailResponse
        ): R

        fun visitOperaCerappComparaEndpointNavigatorResponse(
            operaCerappComparaEndpointNavigatorResponse: OperaCerappComparaEndpointNavigatorResponse
        ): R
    }

    fun isOperaCerappComparaEndpointDetailResponse(): Boolean =
        this is OperaCerappComparaEndpointDetailResponseArm

    fun isOperaCerappComparaEndpointNavigatorResponse(): Boolean =
        this is OperaCerappComparaEndpointNavigatorResponseArm

    fun operaCerappComparaEndpointDetailResponse():
        Optional<OperaCerappComparaEndpointDetailResponse> =
        if (this is OperaCerappComparaEndpointDetailResponseArm) Optional.of(value)
        else Optional.empty()

    fun operaCerappComparaEndpointNavigatorResponse():
        Optional<OperaCerappComparaEndpointNavigatorResponse> =
        if (this is OperaCerappComparaEndpointNavigatorResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is OperaCerappComparaEndpointDetailResponseArm ->
                visitor.visitOperaCerappComparaEndpointDetailResponse(value)
            is OperaCerappComparaEndpointNavigatorResponseArm ->
                visitor.visitOperaCerappComparaEndpointNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is OperaCerappComparaEndpointDetailResponseArm -> value
            is OperaCerappComparaEndpointNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OperaCerappComparaEndpointProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is OperaCerappComparaEndpointDetailResponseArm ->
                "OperaCerappComparaEndpointProjectionResponse{operaCerappComparaEndpointDetailResponse=$value}"
            is OperaCerappComparaEndpointNavigatorResponseArm ->
                "OperaCerappComparaEndpointProjectionResponse{operaCerappComparaEndpointNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<OperaCerappComparaEndpointProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): OperaCerappComparaEndpointProjectionResponse {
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
                    OperaCerappComparaEndpointDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            OperaCerappComparaEndpointDetailResponse
                        >(
                            root
                        )
                    )
                "cipher-compara" ->
                    OperaCerappComparaEndpointNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            OperaCerappComparaEndpointNavigatorResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match OperaCerappComparaEndpointDetailResponse or OperaCerappComparaEndpointNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(
            encoder: Encoder,
            value: OperaCerappComparaEndpointProjectionResponse,
        ) {
            when (value) {
                is OperaCerappComparaEndpointDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        OperaCerappComparaEndpointDetailResponse.serializer(),
                        value.value,
                    )
                is OperaCerappComparaEndpointNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        OperaCerappComparaEndpointNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofOperaCerappComparaEndpointDetailResponse(
            operaCerappComparaEndpointDetailResponse: OperaCerappComparaEndpointDetailResponse
        ): OperaCerappComparaEndpointProjectionResponse =
            OperaCerappComparaEndpointDetailResponseArm(operaCerappComparaEndpointDetailResponse)

        @JvmStatic
        fun ofOperaCerappComparaEndpointNavigatorResponse(
            operaCerappComparaEndpointNavigatorResponse: OperaCerappComparaEndpointNavigatorResponse
        ): OperaCerappComparaEndpointProjectionResponse =
            OperaCerappComparaEndpointNavigatorResponseArm(
                operaCerappComparaEndpointNavigatorResponse
            )
    }
}
