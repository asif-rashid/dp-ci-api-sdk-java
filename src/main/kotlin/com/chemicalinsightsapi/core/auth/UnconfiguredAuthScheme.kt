package com.chemicalinsightsapi.core.auth

import com.chemicalinsightsapi.core.exceptions.AuthException
import com.chemicalinsightsapi.core.http.HttpRequest
import com.chemicalinsightsapi.core.models.CallContext
import java.util.concurrent.CompletableFuture

internal class UnconfiguredAuthScheme(val name: String) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome =
        throw AuthException.unconfigured(CallContext.of(request), missingAlternatives())

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }
}
