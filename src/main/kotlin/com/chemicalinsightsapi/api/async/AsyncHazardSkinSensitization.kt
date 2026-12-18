package com.chemicalinsightsapi.api.async

import com.chemicalinsightsapi.AuthSchemes
import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.models.Param
import com.chemicalinsightsapi.core.models.TemplateParam
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.request.JsonRequest
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.HazardBatchSearchSkinSensitizationByCichemIdError
import com.chemicalinsightsapi.errors.HazardListSkinSensitizationError
import com.chemicalinsightsapi.errors.HazardSearchSkinSensitizationByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchSkinSensitizationError
import com.chemicalinsightsapi.models.SkinSensitizationListResponse
import com.chemicalinsightsapi.models.SkinSensitizationSummarySearchResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchSkinSensitizationByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListSkinSensitizationRequest
import com.chemicalinsightsapi.requests.HazardSearchSkinSensitizationByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchSkinSensitizationRequest
import java.util.concurrent.CompletableFuture

/** Skin sensitization data. */
class AsyncHazardSkinSensitization
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs.
     * Results have no guaranteed order.
     */
    fun hazardBatchSearchSkinSensitizationByCichemId(
        request: HazardBatchSearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardBatchSearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs.
     * Results have no guaranteed order.
     */
    fun hazardBatchSearchSkinSensitizationByCichemIdAsResult(
        request: HazardBatchSearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            SkinSensitizationSummarySearchResponse,
            HazardBatchSearchSkinSensitizationByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardBatchSearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List skin sensitization records
     *
     * Returns skin sensitization records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun hazardListSkinSensitization(
        request: HazardListSkinSensitizationRequest
    ): CompletableFuture<SkinSensitizationListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationListResponse>(),
            errorType = HazardListSkinSensitizationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List skin sensitization records
     *
     * Returns skin sensitization records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun hazardListSkinSensitizationAsResult(
        request: HazardListSkinSensitizationRequest
    ): CompletableFuture<
        ApiResult<SkinSensitizationListResponse, HazardListSkinSensitizationError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationListResponse>(),
            errorType = HazardListSkinSensitizationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search skin sensitization by indexed query parameters
     *
     * Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed
     * order.
     */
    fun hazardSearchSkinSensitization(
        request: HazardSearchSkinSensitizationRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search"),
            templateParams = emptyList(),
            queryParams = listOf(Param("cichemId", request.cichemId)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardSearchSkinSensitizationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search skin sensitization by indexed query parameters
     *
     * Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed
     * order.
     */
    fun hazardSearchSkinSensitizationAsResult(
        request: HazardSearchSkinSensitizationRequest
    ): CompletableFuture<
        ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/skin-sensitization/search"),
            templateParams = emptyList(),
            queryParams = listOf(Param("cichemId", request.cichemId)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardSearchSkinSensitizationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results
     * have no guaranteed order. Empty matches return data=[].
     */
    fun hazardSearchSkinSensitizationByCichemId(
        request: HazardSearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<SkinSensitizationSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/skin-sensitization/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardSearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search skin sensitization by cichem_id
     *
     * Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results
     * have no guaranteed order. Empty matches return data=[].
     */
    fun hazardSearchSkinSensitizationByCichemIdAsResult(
        request: HazardSearchSkinSensitizationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            SkinSensitizationSummarySearchResponse,
            HazardSearchSkinSensitizationByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/skin-sensitization/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SkinSensitizationSummarySearchResponse>(),
            errorType = HazardSearchSkinSensitizationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
