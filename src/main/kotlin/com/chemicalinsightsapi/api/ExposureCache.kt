package com.chemicalinsightsapi.api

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

/** Exposure card snapshot and cache refresh status. */
class ExposureCache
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
    fun getExposureCacheStatuses(): List<CacheStatusResponse> =
        rawClient.execute(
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
        ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> =
        rawClient.executeResult(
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
    fun getExposureCardSnapshot(): List<ExposureCardResponse> =
        rawClient.execute(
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
        ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> =
        rawClient.executeResult(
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
