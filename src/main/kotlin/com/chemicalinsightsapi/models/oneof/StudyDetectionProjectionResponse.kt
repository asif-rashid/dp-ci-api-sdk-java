package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.StudyDetectionDetailResponse
import com.chemicalinsightsapi.models.StudyDetectionNavigatorByCountryResponse
import com.chemicalinsightsapi.models.StudyDetectionNavigatorBySourceResponse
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

/** Study detections row search by CiChem ID; the projection property selects the variant. */
@Serializable(with = StudyDetectionProjectionResponse.Serializer::class)
sealed class StudyDetectionProjectionResponse private constructor() : JsonSerializable {

    /**
     * Study detection detailed response with all available fields including location, detection
     * limits, and references
     */
    class StudyDetectionDetailResponseArm
    internal constructor(@get:JvmName("value") val value: StudyDetectionDetailResponse) :
        StudyDetectionProjectionResponse()

    /** Study detections aggregated by source and medium for Navigator group population analysis */
    class StudyDetectionNavigatorBySourceResponseArm
    internal constructor(@get:JvmName("value") val value: StudyDetectionNavigatorBySourceResponse) :
        StudyDetectionProjectionResponse()

    /** Study detections aggregated by country and medium for Navigator group population analysis */
    class StudyDetectionNavigatorByCountryResponseArm
    internal constructor(
        @get:JvmName("value") val value: StudyDetectionNavigatorByCountryResponse
    ) : StudyDetectionProjectionResponse()

    interface Visitor<R> {
        fun visitStudyDetectionDetailResponse(
            studyDetectionDetailResponse: StudyDetectionDetailResponse
        ): R

        fun visitStudyDetectionNavigatorBySourceResponse(
            studyDetectionNavigatorBySourceResponse: StudyDetectionNavigatorBySourceResponse
        ): R

        fun visitStudyDetectionNavigatorByCountryResponse(
            studyDetectionNavigatorByCountryResponse: StudyDetectionNavigatorByCountryResponse
        ): R
    }

    fun isStudyDetectionDetailResponse(): Boolean = this is StudyDetectionDetailResponseArm

    fun isStudyDetectionNavigatorBySourceResponse(): Boolean =
        this is StudyDetectionNavigatorBySourceResponseArm

    fun isStudyDetectionNavigatorByCountryResponse(): Boolean =
        this is StudyDetectionNavigatorByCountryResponseArm

    fun studyDetectionDetailResponse(): Optional<StudyDetectionDetailResponse> =
        if (this is StudyDetectionDetailResponseArm) Optional.of(value) else Optional.empty()

    fun studyDetectionNavigatorBySourceResponse():
        Optional<StudyDetectionNavigatorBySourceResponse> =
        if (this is StudyDetectionNavigatorBySourceResponseArm) Optional.of(value)
        else Optional.empty()

    fun studyDetectionNavigatorByCountryResponse():
        Optional<StudyDetectionNavigatorByCountryResponse> =
        if (this is StudyDetectionNavigatorByCountryResponseArm) Optional.of(value)
        else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is StudyDetectionDetailResponseArm -> visitor.visitStudyDetectionDetailResponse(value)
            is StudyDetectionNavigatorBySourceResponseArm ->
                visitor.visitStudyDetectionNavigatorBySourceResponse(value)
            is StudyDetectionNavigatorByCountryResponseArm ->
                visitor.visitStudyDetectionNavigatorByCountryResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is StudyDetectionDetailResponseArm -> value
            is StudyDetectionNavigatorBySourceResponseArm -> value
            is StudyDetectionNavigatorByCountryResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is StudyDetectionProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is StudyDetectionDetailResponseArm ->
                "StudyDetectionProjectionResponse{studyDetectionDetailResponse=$value}"
            is StudyDetectionNavigatorBySourceResponseArm ->
                "StudyDetectionProjectionResponse{studyDetectionNavigatorBySourceResponse=$value}"
            is StudyDetectionNavigatorByCountryResponseArm ->
                "StudyDetectionProjectionResponse{studyDetectionNavigatorByCountryResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<StudyDetectionProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): StudyDetectionProjectionResponse {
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
                    StudyDetectionDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<StudyDetectionDetailResponse>(root)
                    )
                "cipher-grp-pop-by-source" ->
                    StudyDetectionNavigatorBySourceResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            StudyDetectionNavigatorBySourceResponse
                        >(
                            root
                        )
                    )
                "cipher-grp-pop-by-country" ->
                    StudyDetectionNavigatorByCountryResponseArm(
                        SdkJson.instance.decodeFromJsonElement<
                            StudyDetectionNavigatorByCountryResponse
                        >(
                            root
                        )
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match StudyDetectionDetailResponse, StudyDetectionNavigatorBySourceResponse or StudyDetectionNavigatorByCountryResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: StudyDetectionProjectionResponse) {
            when (value) {
                is StudyDetectionDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        StudyDetectionDetailResponse.serializer(),
                        value.value,
                    )
                is StudyDetectionNavigatorBySourceResponseArm ->
                    encoder.encodeSerializableValue(
                        StudyDetectionNavigatorBySourceResponse.serializer(),
                        value.value,
                    )
                is StudyDetectionNavigatorByCountryResponseArm ->
                    encoder.encodeSerializableValue(
                        StudyDetectionNavigatorByCountryResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofStudyDetectionDetailResponse(
            studyDetectionDetailResponse: StudyDetectionDetailResponse
        ): StudyDetectionProjectionResponse =
            StudyDetectionDetailResponseArm(studyDetectionDetailResponse)

        @JvmStatic
        fun ofStudyDetectionNavigatorBySourceResponse(
            studyDetectionNavigatorBySourceResponse: StudyDetectionNavigatorBySourceResponse
        ): StudyDetectionProjectionResponse =
            StudyDetectionNavigatorBySourceResponseArm(studyDetectionNavigatorBySourceResponse)

        @JvmStatic
        fun ofStudyDetectionNavigatorByCountryResponse(
            studyDetectionNavigatorByCountryResponse: StudyDetectionNavigatorByCountryResponse
        ): StudyDetectionProjectionResponse =
            StudyDetectionNavigatorByCountryResponseArm(studyDetectionNavigatorByCountryResponse)
    }
}
