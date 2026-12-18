package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Request body for asking for an API key. */
@Serializable(with = ApiKeyRequest.Serializer::class)
@KeepGeneratedSerializer
class ApiKeyRequest
private constructor(
    /**
     * Contact email address. Only one request is accepted per email address. Maximum 100
     * characters.
     */
    @SerialName("email") @get:JvmName("email") val email: String? = null,
    /** Requester name. Maximum 100 characters. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** Requester organization. Maximum 100 characters. */
    @SerialName("organization") @get:JvmName("organization") val organization: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun email(email: String?): FinalStage

        fun name(name: String?): FinalStage

        fun organization(organization: String?): FinalStage

        fun build(): ApiKeyRequest
    }

    private class Builder : FinalStage {
        private var email: String? = null
        private var name: String? = null
        private var organization: String? = null

        constructor()

        constructor(from: ApiKeyRequest) {
            email = from.email
            name = from.name
            organization = from.organization
        }

        override fun email(email: String?): Builder = apply { this.email = email }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun organization(organization: String?): Builder = apply {
            this.organization = organization
        }

        override fun build(): ApiKeyRequest =
            ApiKeyRequest(email = email, name = name, organization = organization)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ApiKeyRequest &&
                email == other.email &&
                name == other.name &&
                organization == other.organization)

    override fun hashCode(): Int = Objects.hash(email, name, organization)

    override fun toString(): String =
        "ApiKeyRequest{email=$email, name=$name, organization=$organization}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ApiKeyRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
