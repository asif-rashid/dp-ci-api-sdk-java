package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.ToxcastArPathwayModelDetailResponse
import com.chemicalinsightsapi.models.ToxcastArPathwayModelNavigatorResponse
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
 * ToxcastArPathwayModel row returned by the by-cichem-id endpoints; the projection property selects
 * the variant.
 */
@Serializable(with = ToxcastArPathwayModelProjectionResponse.Serializer::class)
sealed class ToxcastArPathwayModelProjectionResponse private constructor() : JsonSerializable {

    /**
     * Detail projection of ToxCast AR pathway model (all fields including confidence intervals,
     * cytotoxicity, and pseudo AC metrics)
     */
    class ToxcastArPathwayModelDetailResponseArm
    internal constructor(@get:JvmName("value") val value: ToxcastArPathwayModelDetailResponse) :
        ToxcastArPathwayModelProjectionResponse()

    /**
     * Cipher projection of ToxCast AR pathway model, combining agonist and antagonist rows (via
     * UNION) into a unified mode/auc shape for UI presentation
     */
    class ToxcastArPathwayModelNavigatorResponseArm
    internal constructor(@get:JvmName("value") val value: ToxcastArPathwayModelNavigatorResponse) :
        ToxcastArPathwayModelProjectionResponse()

    interface Visitor<R> {
        fun visitToxcastArPathwayModelDetailResponse(
            toxcastArPathwayModelDetailResponse: ToxcastArPathwayModelDetailResponse
        ): R

        fun visitToxcastArPathwayModelNavigatorResponse(
            toxcastArPathwayModelNavigatorResponse: ToxcastArPathwayModelNavigatorResponse
        ): R
    }

    fun isToxcastArPathwayModelDetailResponse(): Boolean =
        this is ToxcastArPathwayModelDetailResponseArm

    fun isToxcastArPathwayModelNavigatorResponse(): Boolean =
        this is ToxcastArPathwayModelNavigatorResponseArm

    fun toxcastArPathwayModelDetailResponse(): Optional<ToxcastArPathwayModelDetailResponse> =
        if (this is ToxcastArPathwayModelDetailResponseArm) Optional.of(value) else Optional.empty()

    fun toxcastArPathwayModelNavigatorResponse(): Optional<ToxcastArPathwayModelNavigatorResponse> =
        if (this is ToxcastArPathwayModelNavigatorResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ToxcastArPathwayModelDetailResponseArm ->
                visitor.visitToxcastArPathwayModelDetailResponse(value)
            is ToxcastArPathwayModelNavigatorResponseArm ->
                visitor.visitToxcastArPathwayModelNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ToxcastArPathwayModelDetailResponseArm -> value
            is ToxcastArPathwayModelNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ToxcastArPathwayModelProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ToxcastArPathwayModelDetailResponseArm ->
                "ToxcastArPathwayModelProjectionResponse{toxcastArPathwayModelDetailResponse=$value}"
            is ToxcastArPathwayModelNavigatorResponseArm ->
                "ToxcastArPathwayModelProjectionResponse{toxcastArPathwayModelNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ToxcastArPathwayModelProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ToxcastArPathwayModelProjectionResponse {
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
                    ToxcastArPathwayModelDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ToxcastArPathwayModelDetailResponse>(
                            root
                        )
                    )
                "cipher-toxcast-ar" ->
                    ToxcastArPathwayModelNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            ToxcastArPathwayModelNavigatorResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ToxcastArPathwayModelDetailResponse or ToxcastArPathwayModelNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ToxcastArPathwayModelProjectionResponse) {
            when (value) {
                is ToxcastArPathwayModelDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        ToxcastArPathwayModelDetailResponse.serializer(),
                        value.value,
                    )
                is ToxcastArPathwayModelNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        ToxcastArPathwayModelNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofToxcastArPathwayModelDetailResponse(
            toxcastArPathwayModelDetailResponse: ToxcastArPathwayModelDetailResponse
        ): ToxcastArPathwayModelProjectionResponse =
            ToxcastArPathwayModelDetailResponseArm(toxcastArPathwayModelDetailResponse)

        @JvmStatic
        fun ofToxcastArPathwayModelNavigatorResponse(
            toxcastArPathwayModelNavigatorResponse: ToxcastArPathwayModelNavigatorResponse
        ): ToxcastArPathwayModelProjectionResponse =
            ToxcastArPathwayModelNavigatorResponseArm(toxcastArPathwayModelNavigatorResponse)
    }
}
