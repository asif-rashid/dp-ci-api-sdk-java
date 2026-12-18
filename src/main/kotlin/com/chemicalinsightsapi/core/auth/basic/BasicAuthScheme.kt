package com.chemicalinsightsapi.core.auth.basic

import com.chemicalinsightsapi.core.auth.AuthOutcome
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.auth.UnconfiguredAuthScheme
import com.chemicalinsightsapi.core.http.HttpRequest
import java.util.Base64
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

internal class BasicAuthScheme
private constructor(
    private val name: String,
    private val provider: Supplier<BasicAuthCredentials?>,
) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val credentials = provider.get() ?: return AuthOutcome.Unsatisfied(name)
        val encoded =
            Base64.getEncoder()
                .encodeToString(
                    "${credentials.username}:${credentials.password}".toByteArray(Charsets.UTF_8)
                )
        request.setHeader("Authorization", "Basic $encoded")
        return AuthOutcome.Applied
    }

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }

    companion object {
        fun create(
            name: String,
            provider: Supplier<BasicAuthCredentials?>?,
            value: BasicAuthCredentials?,
        ): AuthScheme =
            when {
                provider != null -> BasicAuthScheme(name, provider)
                value != null -> BasicAuthScheme(name) { value }
                else -> UnconfiguredAuthScheme(name)
            }
    }
}
