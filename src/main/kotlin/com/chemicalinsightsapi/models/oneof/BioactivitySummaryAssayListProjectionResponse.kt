package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
import com.chemicalinsightsapi.models.BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
import com.chemicalinsightsapi.models.BioactivitySummaryAssayListSearchResponse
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
 * Response for the bioactivity summary by assay list endpoint; the projection property selects the
 * variant.
 */
@Serializable(with = BioactivitySummaryAssayListProjectionResponse.Serializer::class)
sealed class BioactivitySummaryAssayListProjectionResponse private constructor() :
    JsonSerializable {

    /** Search response wrapper for bioactivity-summary-by-assay-list */
    class BioactivitySummaryAssayListSearchResponseArm
    internal constructor(
        @get:JvmName("value") val value: BioactivitySummaryAssayListSearchResponse
    ) : BioactivitySummaryAssayListProjectionResponse()

    /**
     * Search response wrapper for the cipher-lst-cov-histo projection of bioactivity summary by
     * assay list
     */
    class BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm
    internal constructor(
        @get:JvmName("value")
        val value: BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
    ) : BioactivitySummaryAssayListProjectionResponse()

    /**
     * Search response wrapper for the cipher-lst-active-histo projection of bioactivity summary by
     * assay list
     */
    class BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm
    internal constructor(
        @get:JvmName("value")
        val value: BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
    ) : BioactivitySummaryAssayListProjectionResponse()

    interface Visitor<R> {
        fun visitBioactivitySummaryAssayListSearchResponse(
            bioactivitySummaryAssayListSearchResponse: BioactivitySummaryAssayListSearchResponse
        ): R

        fun visitBioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse(
            bioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse:
                BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
        ): R

        fun visitBioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse(
            bioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse:
                BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
        ): R
    }

    fun isBioactivitySummaryAssayListSearchResponse(): Boolean =
        this is BioactivitySummaryAssayListSearchResponseArm

    fun isBioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse(): Boolean =
        this is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm

    fun isBioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse(): Boolean =
        this is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm

    fun bioactivitySummaryAssayListSearchResponse():
        Optional<BioactivitySummaryAssayListSearchResponse> =
        if (this is BioactivitySummaryAssayListSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun bioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse():
        Optional<BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse> =
        if (this is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm)
            Optional.of(value)
        else Optional.empty()

    fun bioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse():
        Optional<BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse> =
        if (this is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm)
            Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is BioactivitySummaryAssayListSearchResponseArm ->
                visitor.visitBioactivitySummaryAssayListSearchResponse(value)
            is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm ->
                visitor.visitBioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse(value)
            is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm ->
                visitor.visitBioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is BioactivitySummaryAssayListSearchResponseArm -> value
            is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm -> value
            is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BioactivitySummaryAssayListProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is BioactivitySummaryAssayListSearchResponseArm ->
                "BioactivitySummaryAssayListProjectionResponse{bioactivitySummaryAssayListSearchResponse=$value}"
            is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm ->
                "BioactivitySummaryAssayListProjectionResponse{bioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse=$value}"
            is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm ->
                "BioactivitySummaryAssayListProjectionResponse{bioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<BioactivitySummaryAssayListProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): BioactivitySummaryAssayListProjectionResponse {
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
                    BioactivitySummaryAssayListSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryAssayListSearchResponse
                        >(
                            root
                        )
                    )
                "cipher-lst-cov-histo" ->
                    BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
                        >(
                            root
                        )
                    )
                "cipher-lst-active-histo" ->
                    BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match BioactivitySummaryAssayListSearchResponse, BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse or BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(
            encoder: Encoder,
            value: BioactivitySummaryAssayListProjectionResponse,
        ) {
            when (value) {
                is BioactivitySummaryAssayListSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryAssayListSearchResponse.serializer(),
                        value.value,
                    )
                is BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse.serializer(),
                        value.value,
                    )
                is BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
                            .serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofBioactivitySummaryAssayListSearchResponse(
            bioactivitySummaryAssayListSearchResponse: BioactivitySummaryAssayListSearchResponse
        ): BioactivitySummaryAssayListProjectionResponse =
            BioactivitySummaryAssayListSearchResponseArm(bioactivitySummaryAssayListSearchResponse)

        @JvmStatic
        fun ofBioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse(
            bioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse:
                BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
        ): BioactivitySummaryAssayListProjectionResponse =
            BioactivitySummaryAssayListNavigatorLstCovHistoSearchResponseArm(
                bioactivitySummaryAssayListNavigatorLstCovHistoSearchResponse
            )

        @JvmStatic
        fun ofBioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse(
            bioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse:
                BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
        ): BioactivitySummaryAssayListProjectionResponse =
            BioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponseArm(
                bioactivitySummaryAssayListNavigatorLstActiveHistoSearchResponse
            )
    }
}
