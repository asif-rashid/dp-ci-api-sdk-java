package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.BioactivityAssayListNavigatorPotencyAssayListSearchResponse
import com.chemicalinsightsapi.models.BioactivityAssayListNavigatorPotencyTissueSearchResponse
import com.chemicalinsightsapi.models.BioactivityAssayListSearchResponse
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
 * Response for the bioactivity by assay list endpoint; the projection property selects the variant.
 */
@Serializable(with = BioactivityAssayListProjectionResponse.Serializer::class)
sealed class BioactivityAssayListProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for bioactivity-by-assay-list */
    class BioactivityAssayListSearchResponseArm
    internal constructor(@get:JvmName("value") val value: BioactivityAssayListSearchResponse) :
        BioactivityAssayListProjectionResponse()

    /**
     * Search result wrapper for the cipher-potency-assay-list projection of
     * bioactivity-by-assay-list.
     */
    class BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivityAssayListNavigatorPotencyAssayListSearchResponse
    ) : BioactivityAssayListProjectionResponse()

    /**
     * Search result wrapper for the cipher-potency-tissue projection of bioactivity-by-assay-list.
     */
    class BioactivityAssayListNavigatorPotencyTissueSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivityAssayListNavigatorPotencyTissueSearchResponse
    ) : BioactivityAssayListProjectionResponse()

    interface Visitor<R> {
        fun visitBioactivityAssayListSearchResponse(
            bioactivityAssayListSearchResponse: BioactivityAssayListSearchResponse
        ): R

        fun visitBioactivityAssayListNavigatorPotencyAssayListSearchResponse(
            bioactivityAssayListNavigatorPotencyAssayListSearchResponse:
                BioactivityAssayListNavigatorPotencyAssayListSearchResponse
        ): R

        fun visitBioactivityAssayListNavigatorPotencyTissueSearchResponse(
            bioactivityAssayListNavigatorPotencyTissueSearchResponse:
                BioactivityAssayListNavigatorPotencyTissueSearchResponse
        ): R
    }

    fun isBioactivityAssayListSearchResponse(): Boolean =
        this is BioactivityAssayListSearchResponseArm

    fun isBioactivityAssayListNavigatorPotencyAssayListSearchResponse(): Boolean =
        this is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm

    fun isBioactivityAssayListNavigatorPotencyTissueSearchResponse(): Boolean =
        this is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm

    fun bioactivityAssayListSearchResponse(): Optional<BioactivityAssayListSearchResponse> =
        if (this is BioactivityAssayListSearchResponseArm) Optional.of(value) else Optional.empty()

    fun bioactivityAssayListNavigatorPotencyAssayListSearchResponse():
        Optional<BioactivityAssayListNavigatorPotencyAssayListSearchResponse> =
        if (this is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm)
            Optional.of(value)
        else Optional.empty()

    fun bioactivityAssayListNavigatorPotencyTissueSearchResponse():
        Optional<BioactivityAssayListNavigatorPotencyTissueSearchResponse> =
        if (this is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is BioactivityAssayListSearchResponseArm ->
                visitor.visitBioactivityAssayListSearchResponse(value)
            is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm ->
                visitor.visitBioactivityAssayListNavigatorPotencyAssayListSearchResponse(value)
            is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm ->
                visitor.visitBioactivityAssayListNavigatorPotencyTissueSearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is BioactivityAssayListSearchResponseArm -> value
            is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm -> value
            is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivityAssayListProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is BioactivityAssayListSearchResponseArm ->
                "BioactivityAssayListProjectionResponse{bioactivityAssayListSearchResponse=$value}"
            is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm ->
                "BioactivityAssayListProjectionResponse{bioactivityAssayListNavigatorPotencyAssayListSearchResponse=$value}"
            is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm ->
                "BioactivityAssayListProjectionResponse{bioactivityAssayListNavigatorPotencyTissueSearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<BioactivityAssayListProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): BioactivityAssayListProjectionResponse {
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
                    BioactivityAssayListSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<BioactivityAssayListSearchResponse>(
                            root
                        )
                    )
                "cipher-potency-assay-list" ->
                    BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivityAssayListNavigatorPotencyAssayListSearchResponse
                        >(
                            root
                        )
                    )
                "cipher-potency-tissue" ->
                    BioactivityAssayListNavigatorPotencyTissueSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivityAssayListNavigatorPotencyTissueSearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match BioactivityAssayListSearchResponse, BioactivityAssayListNavigatorPotencyAssayListSearchResponse or BioactivityAssayListNavigatorPotencyTissueSearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: BioactivityAssayListProjectionResponse) {
            when (value) {
                is BioactivityAssayListSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivityAssayListSearchResponse.serializer(),
                        value.value,
                    )
                is BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivityAssayListNavigatorPotencyAssayListSearchResponse.serializer(),
                        value.value,
                    )
                is BioactivityAssayListNavigatorPotencyTissueSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivityAssayListNavigatorPotencyTissueSearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofBioactivityAssayListSearchResponse(
            bioactivityAssayListSearchResponse: BioactivityAssayListSearchResponse
        ): BioactivityAssayListProjectionResponse =
            BioactivityAssayListSearchResponseArm(bioactivityAssayListSearchResponse)

        @JvmStatic
        fun ofBioactivityAssayListNavigatorPotencyAssayListSearchResponse(
            bioactivityAssayListNavigatorPotencyAssayListSearchResponse:
                BioactivityAssayListNavigatorPotencyAssayListSearchResponse
        ): BioactivityAssayListProjectionResponse =
            BioactivityAssayListNavigatorPotencyAssayListSearchResponseArm(
                bioactivityAssayListNavigatorPotencyAssayListSearchResponse
            )

        @JvmStatic
        fun ofBioactivityAssayListNavigatorPotencyTissueSearchResponse(
            bioactivityAssayListNavigatorPotencyTissueSearchResponse:
                BioactivityAssayListNavigatorPotencyTissueSearchResponse
        ): BioactivityAssayListProjectionResponse =
            BioactivityAssayListNavigatorPotencyTissueSearchResponseArm(
                bioactivityAssayListNavigatorPotencyTissueSearchResponse
            )
    }
}
