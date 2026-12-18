package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.IviveChemicalDetailResponse
import com.chemicalinsightsapi.models.IviveChemicalNavigatorResponse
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

/** IVIVE chemicals row for search by CiChem ID; the projection property selects the variant. */
@Serializable(with = IviveChemicalProjectionResponse.Serializer::class)
sealed class IviveChemicalProjectionResponse private constructor() : JsonSerializable {

    /** IVIVE chemicals detail projection with all columns */
    class IviveChemicalDetailResponseArm
    internal constructor(@get:JvmName("value") val value: IviveChemicalDetailResponse) :
        IviveChemicalProjectionResponse()

    /** IVIVE chemicals Cipher projection with display-formatted values for UI consumption */
    class IviveChemicalNavigatorResponseArm
    internal constructor(@get:JvmName("value") val value: IviveChemicalNavigatorResponse) :
        IviveChemicalProjectionResponse()

    interface Visitor<R> {
        fun visitIviveChemicalDetailResponse(
            iviveChemicalDetailResponse: IviveChemicalDetailResponse
        ): R

        fun visitIviveChemicalNavigatorResponse(
            iviveChemicalNavigatorResponse: IviveChemicalNavigatorResponse
        ): R
    }

    fun isIviveChemicalDetailResponse(): Boolean = this is IviveChemicalDetailResponseArm

    fun isIviveChemicalNavigatorResponse(): Boolean = this is IviveChemicalNavigatorResponseArm

    fun iviveChemicalDetailResponse(): Optional<IviveChemicalDetailResponse> =
        if (this is IviveChemicalDetailResponseArm) Optional.of(value) else Optional.empty()

    fun iviveChemicalNavigatorResponse(): Optional<IviveChemicalNavigatorResponse> =
        if (this is IviveChemicalNavigatorResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is IviveChemicalDetailResponseArm -> visitor.visitIviveChemicalDetailResponse(value)
            is IviveChemicalNavigatorResponseArm ->
                visitor.visitIviveChemicalNavigatorResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is IviveChemicalDetailResponseArm -> value
            is IviveChemicalNavigatorResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IviveChemicalProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is IviveChemicalDetailResponseArm ->
                "IviveChemicalProjectionResponse{iviveChemicalDetailResponse=$value}"
            is IviveChemicalNavigatorResponseArm ->
                "IviveChemicalProjectionResponse{iviveChemicalNavigatorResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<IviveChemicalProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): IviveChemicalProjectionResponse {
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
                    IviveChemicalDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<IviveChemicalDetailResponse>(root)
                    )
                "cipher-ivive-chemicals" ->
                    IviveChemicalNavigatorResponseArm(
                        SdkJson.instance.decodeFromJsonElement<IviveChemicalNavigatorResponse>(root)
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match IviveChemicalDetailResponse or IviveChemicalNavigatorResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: IviveChemicalProjectionResponse) {
            when (value) {
                is IviveChemicalDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        IviveChemicalDetailResponse.serializer(),
                        value.value,
                    )
                is IviveChemicalNavigatorResponseArm ->
                    encoder.encodeSerializableValue(
                        IviveChemicalNavigatorResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofIviveChemicalDetailResponse(
            iviveChemicalDetailResponse: IviveChemicalDetailResponse
        ): IviveChemicalProjectionResponse =
            IviveChemicalDetailResponseArm(iviveChemicalDetailResponse)

        @JvmStatic
        fun ofIviveChemicalNavigatorResponse(
            iviveChemicalNavigatorResponse: IviveChemicalNavigatorResponse
        ): IviveChemicalProjectionResponse =
            IviveChemicalNavigatorResponseArm(iviveChemicalNavigatorResponse)
    }
}
