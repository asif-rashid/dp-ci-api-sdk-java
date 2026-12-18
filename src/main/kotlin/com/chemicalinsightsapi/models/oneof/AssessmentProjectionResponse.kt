package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.AssessmentCancerPotencySearchResponse
import com.chemicalinsightsapi.models.AssessmentDetailSearchResponse
import com.chemicalinsightsapi.models.AssessmentNavigatorSearchResponse
import com.chemicalinsightsapi.models.AssessmentNoncancerSearchResponse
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
 * Assessment search wrapper for GET and POST by CiChem ID; the projection property selects the
 * variant.
 */
@Serializable(with = AssessmentProjectionResponse.Serializer::class)
sealed class AssessmentProjectionResponse private constructor() : JsonSerializable {

    /** Search response wrapper for assessment detail projection */
    class AssessmentDetailSearchResponseArm
    internal constructor(@get:JvmName("value") val value: AssessmentDetailSearchResponse) :
        AssessmentProjectionResponse()

    /** Search response wrapper for assessment navigator executive summary */
    class AssessmentNavigatorSearchResponseArm
    internal constructor(@get:JvmName("value") val value: AssessmentNavigatorSearchResponse) :
        AssessmentProjectionResponse()

    /** Search response wrapper for assessment noncancer executive summary projection */
    class AssessmentNoncancerSearchResponseArm
    internal constructor(@get:JvmName("value") val value: AssessmentNoncancerSearchResponse) :
        AssessmentProjectionResponse()

    /** Search response wrapper for assessment cancer potency projection */
    class AssessmentCancerPotencySearchResponseArm
    internal constructor(@get:JvmName("value") val value: AssessmentCancerPotencySearchResponse) :
        AssessmentProjectionResponse()

    interface Visitor<R> {
        fun visitAssessmentDetailSearchResponse(
            assessmentDetailSearchResponse: AssessmentDetailSearchResponse
        ): R

        fun visitAssessmentNavigatorSearchResponse(
            assessmentNavigatorSearchResponse: AssessmentNavigatorSearchResponse
        ): R

        fun visitAssessmentNoncancerSearchResponse(
            assessmentNoncancerSearchResponse: AssessmentNoncancerSearchResponse
        ): R

        fun visitAssessmentCancerPotencySearchResponse(
            assessmentCancerPotencySearchResponse: AssessmentCancerPotencySearchResponse
        ): R
    }

    fun isAssessmentDetailSearchResponse(): Boolean = this is AssessmentDetailSearchResponseArm

    fun isAssessmentNavigatorSearchResponse(): Boolean =
        this is AssessmentNavigatorSearchResponseArm

    fun isAssessmentNoncancerSearchResponse(): Boolean =
        this is AssessmentNoncancerSearchResponseArm

    fun isAssessmentCancerPotencySearchResponse(): Boolean =
        this is AssessmentCancerPotencySearchResponseArm

    fun assessmentDetailSearchResponse(): Optional<AssessmentDetailSearchResponse> =
        if (this is AssessmentDetailSearchResponseArm) Optional.of(value) else Optional.empty()

    fun assessmentNavigatorSearchResponse(): Optional<AssessmentNavigatorSearchResponse> =
        if (this is AssessmentNavigatorSearchResponseArm) Optional.of(value) else Optional.empty()

    fun assessmentNoncancerSearchResponse(): Optional<AssessmentNoncancerSearchResponse> =
        if (this is AssessmentNoncancerSearchResponseArm) Optional.of(value) else Optional.empty()

    fun assessmentCancerPotencySearchResponse(): Optional<AssessmentCancerPotencySearchResponse> =
        if (this is AssessmentCancerPotencySearchResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is AssessmentDetailSearchResponseArm ->
                visitor.visitAssessmentDetailSearchResponse(value)
            is AssessmentNavigatorSearchResponseArm ->
                visitor.visitAssessmentNavigatorSearchResponse(value)
            is AssessmentNoncancerSearchResponseArm ->
                visitor.visitAssessmentNoncancerSearchResponse(value)
            is AssessmentCancerPotencySearchResponseArm ->
                visitor.visitAssessmentCancerPotencySearchResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is AssessmentDetailSearchResponseArm -> value
            is AssessmentNavigatorSearchResponseArm -> value
            is AssessmentNoncancerSearchResponseArm -> value
            is AssessmentCancerPotencySearchResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is AssessmentDetailSearchResponseArm ->
                "AssessmentProjectionResponse{assessmentDetailSearchResponse=$value}"
            is AssessmentNavigatorSearchResponseArm ->
                "AssessmentProjectionResponse{assessmentNavigatorSearchResponse=$value}"
            is AssessmentNoncancerSearchResponseArm ->
                "AssessmentProjectionResponse{assessmentNoncancerSearchResponse=$value}"
            is AssessmentCancerPotencySearchResponseArm ->
                "AssessmentProjectionResponse{assessmentCancerPotencySearchResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<AssessmentProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): AssessmentProjectionResponse {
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
                    AssessmentDetailSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<AssessmentDetailSearchResponse>(root)
                    )
                "cipher-exec-summary" ->
                    AssessmentNavigatorSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<AssessmentNavigatorSearchResponse>(
                            root
                        )
                    )
                "noncancer-assessments" ->
                    AssessmentNoncancerSearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<AssessmentNoncancerSearchResponse>(
                            root
                        )
                    )
                "assessments-cancer-potency" ->
                    AssessmentCancerPotencySearchResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            AssessmentCancerPotencySearchResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match AssessmentDetailSearchResponse, AssessmentNavigatorSearchResponse, AssessmentNoncancerSearchResponse or AssessmentCancerPotencySearchResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: AssessmentProjectionResponse) {
            when (value) {
                is AssessmentDetailSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        AssessmentDetailSearchResponse.serializer(),
                        value.value,
                    )
                is AssessmentNavigatorSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        AssessmentNavigatorSearchResponse.serializer(),
                        value.value,
                    )
                is AssessmentNoncancerSearchResponseArm ->
                    encoder.encodeSerializableValue(
                        AssessmentNoncancerSearchResponse.serializer(),
                        value.value,
                    )
                is AssessmentCancerPotencySearchResponseArm ->
                    encoder.encodeSerializableValue(
                        AssessmentCancerPotencySearchResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofAssessmentDetailSearchResponse(
            assessmentDetailSearchResponse: AssessmentDetailSearchResponse
        ): AssessmentProjectionResponse =
            AssessmentDetailSearchResponseArm(assessmentDetailSearchResponse)

        @JvmStatic
        fun ofAssessmentNavigatorSearchResponse(
            assessmentNavigatorSearchResponse: AssessmentNavigatorSearchResponse
        ): AssessmentProjectionResponse =
            AssessmentNavigatorSearchResponseArm(assessmentNavigatorSearchResponse)

        @JvmStatic
        fun ofAssessmentNoncancerSearchResponse(
            assessmentNoncancerSearchResponse: AssessmentNoncancerSearchResponse
        ): AssessmentProjectionResponse =
            AssessmentNoncancerSearchResponseArm(assessmentNoncancerSearchResponse)

        @JvmStatic
        fun ofAssessmentCancerPotencySearchResponse(
            assessmentCancerPotencySearchResponse: AssessmentCancerPotencySearchResponse
        ): AssessmentProjectionResponse =
            AssessmentCancerPotencySearchResponseArm(assessmentCancerPotencySearchResponse)
    }
}
