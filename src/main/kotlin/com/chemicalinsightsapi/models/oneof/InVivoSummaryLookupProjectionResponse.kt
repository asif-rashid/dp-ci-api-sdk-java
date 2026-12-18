package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.InVivoDoseResponseSearchResponse
import com.chemicalinsightsapi.models.InVivoEndocrineScreeningSearchResponse
import com.chemicalinsightsapi.models.InVivoHumanSearchResponse
import com.chemicalinsightsapi.models.InVivoMortalityResponseSearchResponse
import com.chemicalinsightsapi.models.InVivoNavigatorSearchResponse
import com.chemicalinsightsapi.models.InVivoSummaryDetailSearchResponse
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
 * In vivo summary search wrapper for GET and POST by CiChem ID; the projection property selects the
 * variant.
 */
@Serializable(with = InVivoSummaryLookupProjectionResponse.Serializer::class)
sealed class InVivoSummaryLookupProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for in vivo summary record - detail projection */
    class InVivoSummaryDetailSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoSummaryDetailSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    /** Search response wrapper for in vivo navigator executive summary */
    class InVivoNavigatorSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoNavigatorSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    /** Search response wrapper for in vivo summary human projection */
    class InVivoHumanSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoHumanSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    /** Search response wrapper for in vivo summary dose-response projection */
    class InVivoDoseResponseSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoDoseResponseSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    /** Search response wrapper for in vivo summary endocrine-screening projection */
    class InVivoEndocrineScreeningSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoEndocrineScreeningSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    /** Search response wrapper for in vivo summary mortality-response projection */
    class InVivoMortalityResponseSearchResponseArm
    internal constructor(@get:JvmName("value") val value: InVivoMortalityResponseSearchResponse) :
        InVivoSummaryLookupProjectionResponse()

    interface Visitor<R> {
        fun visitInVivoSummaryDetailSearchResponse(
            inVivoSummaryDetailSearchResponse: InVivoSummaryDetailSearchResponse
        ): R

        fun visitInVivoNavigatorSearchResponse(
            inVivoNavigatorSearchResponse: InVivoNavigatorSearchResponse
        ): R

        fun visitInVivoHumanSearchResponse(inVivoHumanSearchResponse: InVivoHumanSearchResponse): R

        fun visitInVivoDoseResponseSearchResponse(
            inVivoDoseResponseSearchResponse: InVivoDoseResponseSearchResponse
        ): R

        fun visitInVivoEndocrineScreeningSearchResponse(
            inVivoEndocrineScreeningSearchResponse: InVivoEndocrineScreeningSearchResponse
        ): R

        fun visitInVivoMortalityResponseSearchResponse(
            inVivoMortalityResponseSearchResponse: InVivoMortalityResponseSearchResponse
        ): R
    }

    fun isInVivoSummaryDetailSearchResponse(): Boolean =
        this is InVivoSummaryDetailSearchResponseArm

    fun isInVivoNavigatorSearchResponse(): Boolean = this is InVivoNavigatorSearchResponseArm

    fun isInVivoHumanSearchResponse(): Boolean = this is InVivoHumanSearchResponseArm

    fun isInVivoDoseResponseSearchResponse(): Boolean = this is InVivoDoseResponseSearchResponseArm

    fun isInVivoEndocrineScreeningSearchResponse(): Boolean =
        this is InVivoEndocrineScreeningSearchResponseArm

    fun isInVivoMortalityResponseSearchResponse(): Boolean =
        this is InVivoMortalityResponseSearchResponseArm

    fun inVivoSummaryDetailSearchResponse(): Optional<InVivoSummaryDetailSearchResponse> =
        if (this is InVivoSummaryDetailSearchResponseArm) Optional.of(value) else Optional.empty()

    fun inVivoNavigatorSearchResponse(): Optional<InVivoNavigatorSearchResponse> =
        if (this is InVivoNavigatorSearchResponseArm) Optional.of(value) else Optional.empty()

    fun inVivoHumanSearchResponse(): Optional<InVivoHumanSearchResponse> =
        if (this is InVivoHumanSearchResponseArm) Optional.of(value) else Optional.empty()

    fun inVivoDoseResponseSearchResponse(): Optional<InVivoDoseResponseSearchResponse> =
        if (this is InVivoDoseResponseSearchResponseArm) Optional.of(value) else Optional.empty()

    fun inVivoEndocrineScreeningSearchResponse(): Optional<InVivoEndocrineScreeningSearchResponse> =
        if (this is InVivoEndocrineScreeningSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun inVivoMortalityResponseSearchResponse(): Optional<InVivoMortalityResponseSearchResponse> =
        if (this is InVivoMortalityResponseSearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is InVivoSummaryDetailSearchResponseArm ->
                visitor.visitInVivoSummaryDetailSearchResponse(value)
            is InVivoNavigatorSearchResponseArm -> visitor.visitInVivoNavigatorSearchResponse(value)
            is InVivoHumanSearchResponseArm -> visitor.visitInVivoHumanSearchResponse(value)
            is InVivoDoseResponseSearchResponseArm ->
                visitor.visitInVivoDoseResponseSearchResponse(value)
            is InVivoEndocrineScreeningSearchResponseArm ->
                visitor.visitInVivoEndocrineScreeningSearchResponse(value)
            is InVivoMortalityResponseSearchResponseArm ->
                visitor.visitInVivoMortalityResponseSearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is InVivoSummaryDetailSearchResponseArm -> value
            is InVivoNavigatorSearchResponseArm -> value
            is InVivoHumanSearchResponseArm -> value
            is InVivoDoseResponseSearchResponseArm -> value
            is InVivoEndocrineScreeningSearchResponseArm -> value
            is InVivoMortalityResponseSearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InVivoSummaryLookupProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is InVivoSummaryDetailSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoSummaryDetailSearchResponse=$value}"
            is InVivoNavigatorSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoNavigatorSearchResponse=$value}"
            is InVivoHumanSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoHumanSearchResponse=$value}"
            is InVivoDoseResponseSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoDoseResponseSearchResponse=$value}"
            is InVivoEndocrineScreeningSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoEndocrineScreeningSearchResponse=$value}"
            is InVivoMortalityResponseSearchResponseArm ->
                "InVivoSummaryLookupProjectionResponse{inVivoMortalityResponseSearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<InVivoSummaryLookupProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): InVivoSummaryLookupProjectionResponse {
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
                    InVivoSummaryDetailSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<InVivoSummaryDetailSearchResponse>(
                            root
                        )
                    )
                "cipher-exec-summary" ->
                    InVivoNavigatorSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<InVivoNavigatorSearchResponse>(root)
                    )
                "in-vivo-human" ->
                    InVivoHumanSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<InVivoHumanSearchResponse>(root)
                    )
                "in-vivo-dose-response" ->
                    InVivoDoseResponseSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<InVivoDoseResponseSearchResponse>(
                            root
                        )
                    )
                "in-vivo-endocrine-screening" ->
                    InVivoEndocrineScreeningSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            InVivoEndocrineScreeningSearchResponse
                        >(
                            root
                        )
                    )
                "in-vivo-mortality-response" ->
                    InVivoMortalityResponseSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            InVivoMortalityResponseSearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match InVivoSummaryDetailSearchResponse, InVivoNavigatorSearchResponse, InVivoHumanSearchResponse, InVivoDoseResponseSearchResponse, InVivoEndocrineScreeningSearchResponse or InVivoMortalityResponseSearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: InVivoSummaryLookupProjectionResponse) {
            when (value) {
                is InVivoSummaryDetailSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoSummaryDetailSearchResponse.serializer(),
                        value.value,
                    )
                is InVivoNavigatorSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoNavigatorSearchResponse.serializer(),
                        value.value,
                    )
                is InVivoHumanSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoHumanSearchResponse.serializer(),
                        value.value,
                    )
                is InVivoDoseResponseSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoDoseResponseSearchResponse.serializer(),
                        value.value,
                    )
                is InVivoEndocrineScreeningSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoEndocrineScreeningSearchResponse.serializer(),
                        value.value,
                    )
                is InVivoMortalityResponseSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        InVivoMortalityResponseSearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofInVivoSummaryDetailSearchResponse(
            inVivoSummaryDetailSearchResponse: InVivoSummaryDetailSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoSummaryDetailSearchResponseArm(inVivoSummaryDetailSearchResponse)

        @JvmStatic
        fun ofInVivoNavigatorSearchResponse(
            inVivoNavigatorSearchResponse: InVivoNavigatorSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoNavigatorSearchResponseArm(inVivoNavigatorSearchResponse)

        @JvmStatic
        fun ofInVivoHumanSearchResponse(
            inVivoHumanSearchResponse: InVivoHumanSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoHumanSearchResponseArm(inVivoHumanSearchResponse)

        @JvmStatic
        fun ofInVivoDoseResponseSearchResponse(
            inVivoDoseResponseSearchResponse: InVivoDoseResponseSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoDoseResponseSearchResponseArm(inVivoDoseResponseSearchResponse)

        @JvmStatic
        fun ofInVivoEndocrineScreeningSearchResponse(
            inVivoEndocrineScreeningSearchResponse: InVivoEndocrineScreeningSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoEndocrineScreeningSearchResponseArm(inVivoEndocrineScreeningSearchResponse)

        @JvmStatic
        fun ofInVivoMortalityResponseSearchResponse(
            inVivoMortalityResponseSearchResponse: InVivoMortalityResponseSearchResponse
        ): InVivoSummaryLookupProjectionResponse =
            InVivoMortalityResponseSearchResponseArm(inVivoMortalityResponseSearchResponse)
    }
}
