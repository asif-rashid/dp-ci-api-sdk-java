package com.chemicalinsightsapi.api.async

import com.chemicalinsightsapi.AuthSchemes
import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.GetExposureCacheStatusesError
import com.chemicalinsightsapi.errors.GetExposureCardSnapshotError
import com.chemicalinsightsapi.models.CacheStatusResponse
import com.chemicalinsightsapi.models.ExposureCardResponse
import java.util.concurrent.CompletableFuture

/** Exposure card snapshot and cache refresh status. */
class AsyncExposureCache
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Get exposure cache statuses
     *
     * Returns the list of exposure cache names, statuses, and last successful refresh timestamps.
     */
    fun getExposureCacheStatuses(): CompletableFuture<List<CacheStatusResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/caches"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CacheStatusResponse>>(),
            errorType = GetExposureCacheStatusesError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get exposure cache statuses
     *
     * Returns the list of exposure cache names, statuses, and last successful refresh timestamps.
     */
    fun getExposureCacheStatusesAsResult():
        CompletableFuture<ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/caches"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CacheStatusResponse>>(),
            errorType = GetExposureCacheStatusesError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get the exposure card snapshot
     *
     * Returns the current exposure card cache snapshot with per-source cichemCount and global
     * totalCount values. During refresh the endpoint returns an empty array.
     */
    fun getExposureCardSnapshot(): CompletableFuture<List<ExposureCardResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureCardResponse>>(),
            errorType = GetExposureCardSnapshotError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get the exposure card snapshot
     *
     * Returns the current exposure card cache snapshot with per-source cichemCount and global
     * totalCount values. During refresh the endpoint returns an empty array.
     */
    fun getExposureCardSnapshotAsResult():
        CompletableFuture<ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ExposureCardResponse>>(),
            errorType = GetExposureCardSnapshotError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
