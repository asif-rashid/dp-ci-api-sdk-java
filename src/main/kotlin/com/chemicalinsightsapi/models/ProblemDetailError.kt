package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.enums.ErrorCode
import java.net.URI
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * RFC 9457 problem details returned for every error response, with media type
 * application/problem+json. Additional members may be added in the future.
 */
@Serializable(with = ProblemDetailError.Serializer::class)
@KeepGeneratedSerializer
class ProblemDetailError
private constructor(
    /** URI reference identifying the problem type. */
    @SerialName("type") @get:JvmName("type") val type: @Contextual URI? = null,
    /** Short, human-readable summary of the problem type. */
    @SerialName("title") @get:JvmName("title") val title: String? = null,
    /** HTTP status code of the response. */
    @SerialName("status") @get:JvmName("status") val status: Int? = null,
    /** Human-readable explanation specific to this occurrence of the problem. */
    @SerialName("detail") @get:JvmName("detail") val detail: String? = null,
    /** URI reference identifying the request that caused the problem. */
    @SerialName("instance") @get:JvmName("instance") val instance: @Contextual URI? = null,
    /** Stable machine-readable error code. */
    @SerialName("errorCode") @get:JvmName("errorCode") val errorCode: ErrorCode? = null,
    /** Rejected input value; present on projection errors. */
    @SerialName("invalidValue") @get:JvmName("invalidValue") val invalidValue: String? = null,
    /** Accepted values for the rejected input; present on projection errors. */
    @SerialName("allowedValues")
    @get:JvmName("allowedValues")
    val allowedValues: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun type(type: URI?): FinalStage

        fun title(title: String?): FinalStage

        fun status(status: Int?): FinalStage

        fun detail(detail: String?): FinalStage

        fun instance(instance: URI?): FinalStage

        fun errorCode(errorCode: ErrorCode?): FinalStage

        fun invalidValue(invalidValue: String?): FinalStage

        fun allowedValues(allowedValues: List<String>?): FinalStage

        fun build(): ProblemDetailError
    }

    private class Builder : FinalStage {
        private var type: URI? = null
        private var title: String? = null
        private var status: Int? = null
        private var detail: String? = null
        private var instance: URI? = null
        private var errorCode: ErrorCode? = null
        private var invalidValue: String? = null
        private var allowedValues: List<String>? = null

        constructor()

        constructor(from: ProblemDetailError) {
            type = from.type
            title = from.title
            status = from.status
            detail = from.detail
            instance = from.instance
            errorCode = from.errorCode
            invalidValue = from.invalidValue
            allowedValues = from.allowedValues
        }

        override fun type(type: URI?): Builder = apply { this.type = type }

        override fun title(title: String?): Builder = apply { this.title = title }

        override fun status(status: Int?): Builder = apply { this.status = status }

        override fun detail(detail: String?): Builder = apply { this.detail = detail }

        override fun instance(instance: URI?): Builder = apply { this.instance = instance }

        override fun errorCode(errorCode: ErrorCode?): Builder = apply {
            this.errorCode = errorCode
        }

        override fun invalidValue(invalidValue: String?): Builder = apply {
            this.invalidValue = invalidValue
        }

        override fun allowedValues(allowedValues: List<String>?): Builder = apply {
            this.allowedValues = allowedValues
        }

        override fun build(): ProblemDetailError =
            ProblemDetailError(
                type = type,
                title = title,
                status = status,
                detail = detail,
                instance = instance,
                errorCode = errorCode,
                invalidValue = invalidValue,
                allowedValues =
                    allowedValues?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProblemDetailError &&
                type == other.type &&
                title == other.title &&
                status == other.status &&
                detail == other.detail &&
                instance == other.instance &&
                errorCode == other.errorCode &&
                invalidValue == other.invalidValue &&
                allowedValues == other.allowedValues)

    override fun hashCode(): Int =
        Objects.hash(type, title, status, detail, instance, errorCode, invalidValue, allowedValues)

    override fun toString(): String =
        "ProblemDetailError{type=$type, title=$title, status=$status, detail=$detail, instance=$instance, errorCode=$errorCode, invalidValue=$invalidValue, allowedValues=$allowedValues}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ProblemDetailError>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
