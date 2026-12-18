package com.chemicalinsightsapi.requests

import com.chemicalinsightsapi.models.ApiKeyRequest
import java.util.Objects

class RequestApiKeyRequest
private constructor(
    /** Requester details. */
    @get:JvmName("body") val body: ApiKeyRequest
) {

    interface BodyStage {
        fun body(body: ApiKeyRequest): FinalStage
    }

    interface FinalStage {
        fun body(body: ApiKeyRequest): FinalStage

        fun build(): RequestApiKeyRequest
    }

    private class Builder : BodyStage, FinalStage {
        private var body: ApiKeyRequest? = null

        constructor()

        constructor(from: RequestApiKeyRequest) {
            body = from.body
        }

        override fun body(body: ApiKeyRequest): Builder = apply { this.body = body }

        override fun build(): RequestApiKeyRequest =
            RequestApiKeyRequest(body = checkNotNull(body) { "body is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is RequestApiKeyRequest && body == other.body)

    override fun hashCode(): Int = Objects.hash(body)

    override fun toString(): String = "RequestApiKeyRequest{body=$body}"

    companion object {
        @JvmStatic fun builder(): BodyStage = Builder()
    }
}
