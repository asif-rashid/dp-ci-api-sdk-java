package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.BioactivitySummaryCipherAssaySummarySearchResponse
import com.chemicalinsightsapi.models.BioactivitySummaryEntrySearchResponse
import com.chemicalinsightsapi.models.BioactivitySummaryNavigatorTaExecSumSearchResponse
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

/** Response for the bioactivity summary endpoint; the projection property selects the variant. */
@Serializable(with = BioactivitySummaryProjectionResponse.Serializer::class)
sealed class BioactivitySummaryProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for bioactivity-summary */
    class BioactivitySummaryEntrySearchResponseArm
    internal constructor(@get:JvmName("value") val value: BioactivitySummaryEntrySearchResponse) :
        BioactivitySummaryProjectionResponse()

    /** Search response wrapper for bioactivity-summary cipher-ta-exec-sum projection */
    class BioactivitySummaryNavigatorTaExecSumSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivitySummaryNavigatorTaExecSumSearchResponse
    ) : BioactivitySummaryProjectionResponse()

    /** Search response wrapper for the cipher-assay-summary projection */
    class BioactivitySummaryCipherAssaySummarySearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivitySummaryCipherAssaySummarySearchResponse
    ) : BioactivitySummaryProjectionResponse()

    interface Visitor<R> {
        fun visitBioactivitySummaryEntrySearchResponse(
            bioactivitySummaryEntrySearchResponse: BioactivitySummaryEntrySearchResponse
        ): R

        fun visitBioactivitySummaryNavigatorTaExecSumSearchResponse(
            bioactivitySummaryNavigatorTaExecSumSearchResponse:
                BioactivitySummaryNavigatorTaExecSumSearchResponse
        ): R

        fun visitBioactivitySummaryCipherAssaySummarySearchResponse(
            bioactivitySummaryCipherAssaySummarySearchResponse:
                BioactivitySummaryCipherAssaySummarySearchResponse
        ): R
    }

    fun isBioactivitySummaryEntrySearchResponse(): Boolean =
        this is BioactivitySummaryEntrySearchResponseArm

    fun isBioactivitySummaryNavigatorTaExecSumSearchResponse(): Boolean =
        this is BioactivitySummaryNavigatorTaExecSumSearchResponseArm

    fun isBioactivitySummaryCipherAssaySummarySearchResponse(): Boolean =
        this is BioactivitySummaryCipherAssaySummarySearchResponseArm

    fun bioactivitySummaryEntrySearchResponse(): Optional<BioactivitySummaryEntrySearchResponse> =
        if (this is BioactivitySummaryEntrySearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun bioactivitySummaryNavigatorTaExecSumSearchResponse():
        Optional<BioactivitySummaryNavigatorTaExecSumSearchResponse> =
        if (this is BioactivitySummaryNavigatorTaExecSumSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun bioactivitySummaryCipherAssaySummarySearchResponse():
        Optional<BioactivitySummaryCipherAssaySummarySearchResponse> =
        if (this is BioactivitySummaryCipherAssaySummarySearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is BioactivitySummaryEntrySearchResponseArm ->
                visitor.visitBioactivitySummaryEntrySearchResponse(value)
            is BioactivitySummaryNavigatorTaExecSumSearchResponseArm ->
                visitor.visitBioactivitySummaryNavigatorTaExecSumSearchResponse(value)
            is BioactivitySummaryCipherAssaySummarySearchResponseArm ->
                visitor.visitBioactivitySummaryCipherAssaySummarySearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is BioactivitySummaryEntrySearchResponseArm -> value
            is BioactivitySummaryNavigatorTaExecSumSearchResponseArm -> value
            is BioactivitySummaryCipherAssaySummarySearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is BioactivitySummaryEntrySearchResponseArm ->
                "BioactivitySummaryProjectionResponse{bioactivitySummaryEntrySearchResponse=$value}"
            is BioactivitySummaryNavigatorTaExecSumSearchResponseArm ->
                "BioactivitySummaryProjectionResponse{bioactivitySummaryNavigatorTaExecSumSearchResponse=$value}"
            is BioactivitySummaryCipherAssaySummarySearchResponseArm ->
                "BioactivitySummaryProjectionResponse{bioactivitySummaryCipherAssaySummarySearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<BioactivitySummaryProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): BioactivitySummaryProjectionResponse {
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
                    BioactivitySummaryEntrySearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryEntrySearchResponse
                        >(
                            root
                        )
                    )
                "cipher-ta-exec-sum" ->
                    BioactivitySummaryNavigatorTaExecSumSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryNavigatorTaExecSumSearchResponse
                        >(
                            root
                        )
                    )
                "cipher-assay-summary" ->
                    BioactivitySummaryCipherAssaySummarySearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryCipherAssaySummarySearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match BioactivitySummaryEntrySearchResponse, BioactivitySummaryNavigatorTaExecSumSearchResponse or BioactivitySummaryCipherAssaySummarySearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: BioactivitySummaryProjectionResponse) {
            when (value) {
                is BioactivitySummaryEntrySearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryEntrySearchResponse.serializer(),
                        value.value,
                    )
                is BioactivitySummaryNavigatorTaExecSumSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryNavigatorTaExecSumSearchResponse.serializer(),
                        value.value,
                    )
                is BioactivitySummaryCipherAssaySummarySearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryCipherAssaySummarySearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofBioactivitySummaryEntrySearchResponse(
            bioactivitySummaryEntrySearchResponse: BioactivitySummaryEntrySearchResponse
        ): BioactivitySummaryProjectionResponse =
            BioactivitySummaryEntrySearchResponseArm(bioactivitySummaryEntrySearchResponse)

        @JvmStatic
        fun ofBioactivitySummaryNavigatorTaExecSumSearchResponse(
            bioactivitySummaryNavigatorTaExecSumSearchResponse:
                BioactivitySummaryNavigatorTaExecSumSearchResponse
        ): BioactivitySummaryProjectionResponse =
            BioactivitySummaryNavigatorTaExecSumSearchResponseArm(
                bioactivitySummaryNavigatorTaExecSumSearchResponse
            )

        @JvmStatic
        fun ofBioactivitySummaryCipherAssaySummarySearchResponse(
            bioactivitySummaryCipherAssaySummarySearchResponse:
                BioactivitySummaryCipherAssaySummarySearchResponse
        ): BioactivitySummaryProjectionResponse =
            BioactivitySummaryCipherAssaySummarySearchResponseArm(
                bioactivitySummaryCipherAssaySummarySearchResponse
            )
    }
}
