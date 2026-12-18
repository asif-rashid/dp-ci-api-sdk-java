package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.McSummaryListResponse
import com.chemicalinsightsapi.models.McSummaryNavigatorMcSumMedAc50SearchResponse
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
 * Response for the mc bioactivity summary endpoint; the projection property selects the variant.
 */
@Serializable(with = McSummaryProjectionResponse.Serializer::class)
sealed class McSummaryProjectionResponse private constructor() : JsonSerializable {

    /** Keyset page of McSummary records */
    class McSummaryListResponseArm
    internal constructor(@get:JvmName("value") val value: McSummaryListResponse) :
        McSummaryProjectionResponse()

    /**
     * Search response wrapper for the cipher-mc-sum-med-ac50 projection of mc bioactivity summary
     */
    class McSummaryNavigatorMcSumMedAc50SearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: McSummaryNavigatorMcSumMedAc50SearchResponse
    ) : McSummaryProjectionResponse()

    interface Visitor<R> {
        fun visitMcSummaryListResponse(mcSummaryListResponse: McSummaryListResponse): R

        fun visitMcSummaryNavigatorMcSumMedAc50SearchResponse(
            mcSummaryNavigatorMcSumMedAc50SearchResponse:
                McSummaryNavigatorMcSumMedAc50SearchResponse
        ): R
    }

    fun isMcSummaryListResponse(): Boolean = this is McSummaryListResponseArm

    fun isMcSummaryNavigatorMcSumMedAc50SearchResponse(): Boolean =
        this is McSummaryNavigatorMcSumMedAc50SearchResponseArm

    fun mcSummaryListResponse(): Optional<McSummaryListResponse> =
        if (this is McSummaryListResponseArm) Optional.of(value) else Optional.empty()

    fun mcSummaryNavigatorMcSumMedAc50SearchResponse():
        Optional<McSummaryNavigatorMcSumMedAc50SearchResponse> =
        if (this is McSummaryNavigatorMcSumMedAc50SearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is McSummaryListResponseArm -> visitor.visitMcSummaryListResponse(value)
            is McSummaryNavigatorMcSumMedAc50SearchResponseArm ->
                visitor.visitMcSummaryNavigatorMcSumMedAc50SearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is McSummaryListResponseArm -> value
            is McSummaryNavigatorMcSumMedAc50SearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is McSummaryProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is McSummaryListResponseArm ->
                "McSummaryProjectionResponse{mcSummaryListResponse=$value}"
            is McSummaryNavigatorMcSumMedAc50SearchResponseArm ->
                "McSummaryProjectionResponse{mcSummaryNavigatorMcSumMedAc50SearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<McSummaryProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): McSummaryProjectionResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "list" ->
                    McSummaryListResponseArm(
                        SdkJson.instance.decodeFromJsonElement<McSummaryListResponse>(root)
                    )
                "cipher-mc-sum-med-ac50" ->
                    McSummaryNavigatorMcSumMedAc50SearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            McSummaryNavigatorMcSumMedAc50SearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match McSummaryListResponse or McSummaryNavigatorMcSumMedAc50SearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: McSummaryProjectionResponse) {
            when (value) {
                is McSummaryListResponseArm ->
                    encoder.encodeSerializableValue(McSummaryListResponse.serializer(), value.value)
                is McSummaryNavigatorMcSumMedAc50SearchResponseArm ->
                    encoder.encodeSerializableValue(
                        McSummaryNavigatorMcSumMedAc50SearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofMcSummaryListResponse(
            mcSummaryListResponse: McSummaryListResponse
        ): McSummaryProjectionResponse = McSummaryListResponseArm(mcSummaryListResponse)

        @JvmStatic
        fun ofMcSummaryNavigatorMcSumMedAc50SearchResponse(
            mcSummaryNavigatorMcSumMedAc50SearchResponse:
                McSummaryNavigatorMcSumMedAc50SearchResponse
        ): McSummaryProjectionResponse =
            McSummaryNavigatorMcSumMedAc50SearchResponseArm(
                mcSummaryNavigatorMcSumMedAc50SearchResponse
            )
    }
}
