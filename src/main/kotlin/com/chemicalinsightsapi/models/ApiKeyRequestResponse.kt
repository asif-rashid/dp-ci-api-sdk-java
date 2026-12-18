package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Confirmation that an API key request was recorded. The key itself is never returned. */
@Serializable(with = ApiKeyRequestResponse.Serializer::class)
@KeepGeneratedSerializer
class ApiKeyRequestResponse
private constructor(
    /** Status of the request. */
    @SerialName("status") @get:JvmName("status") val status: String? = null,
    /** Human-readable next step. */
    @SerialName("message") @get:JvmName("message") val message: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun status(status: String?): FinalStage

        fun message(message: String?): FinalStage

        fun build(): ApiKeyRequestResponse
    }

    private class Builder : FinalStage {
        private var status: String? = null
        private var message: String? = null

        constructor()

        constructor(from: ApiKeyRequestResponse) {
            status = from.status
            message = from.message
        }

        override fun status(status: String?): Builder = apply { this.status = status }

        override fun message(message: String?): Builder = apply { this.message = message }

        override fun build(): ApiKeyRequestResponse =
            ApiKeyRequestResponse(status = status, message = message)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApiKeyRequestResponse && status == other.status && message == other.message)

    override fun hashCode(): Int = Objects.hash(status, message)

    override fun toString(): String = "ApiKeyRequestResponse{status=$status, message=$message}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApiKeyRequestResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
