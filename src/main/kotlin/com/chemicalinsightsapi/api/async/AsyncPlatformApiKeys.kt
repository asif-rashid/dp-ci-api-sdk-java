package com.chemicalinsightsapi.api.async

import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.request.JsonRequest
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.RequestApiKeyError
import com.chemicalinsightsapi.models.ApiKeyRequestResponse
import com.chemicalinsightsapi.requests.RequestApiKeyRequest
import java.util.concurrent.CompletableFuture

/**
 * Request an API key. Approved keys are sent in the x-api-key header; requests are reviewed by an
 * administrator.
 */
class AsyncPlatformApiKeys
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Request an API key
     *
     * Records a request in ci_api.api_keys with status submitted. An administrator reviews the
     * request and approves it. The key is never returned by this endpoint. Only one request is
     * accepted per email address. This endpoint does not require an API key.
     */
    fun requestApiKey(request: RequestApiKeyRequest): CompletableFuture<ApiKeyRequestResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/apikey/request"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ApiKeyRequestResponse>(),
            errorType = RequestApiKeyError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Request an API key
     *
     * Records a request in ci_api.api_keys with status submitted. An administrator reviews the
     * request and approves it. The key is never returned by this endpoint. Only one request is
     * accepted per email address. This endpoint does not require an API key.
     */
    fun requestApiKeyAsResult(
        request: RequestApiKeyRequest
    ): CompletableFuture<ApiResult<ApiKeyRequestResponse, RequestApiKeyError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/apikey/request"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ApiKeyRequestResponse>(),
            errorType = RequestApiKeyError.errorType,
            auth = AuthScheme.none(),
        )
}
