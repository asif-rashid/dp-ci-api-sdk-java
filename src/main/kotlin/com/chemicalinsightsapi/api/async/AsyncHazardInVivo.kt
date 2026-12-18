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
import com.chemicalinsightsapi.errors.HazardBatchSearchInVivoSummaryByCichemIdError
import com.chemicalinsightsapi.errors.HazardListInVivoSummaryError
import com.chemicalinsightsapi.errors.HazardSearchInVivoSummaryByCichemIdError
import com.chemicalinsightsapi.models.InVivoSummaryListResponse
import com.chemicalinsightsapi.models.oneof.InVivoSummaryLookupProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchInVivoSummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListInVivoSummaryRequest
import com.chemicalinsightsapi.requests.HazardSearchInVivoSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** In vivo study summaries. */
class AsyncHazardInVivo
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search in vivo summary by cichem_id
     *
     * Returns all matching in vivo records for a batch of Chemical Insights Unique Chemical IDs
     * using the selected projection, without pagination or sorting.
     */
    fun hazardBatchSearchInVivoSummaryByCichemId(
        request: HazardBatchSearchInVivoSummaryByCichemIdRequest
    ): CompletableFuture<InVivoSummaryLookupProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/in-vivo/summaries/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<InVivoSummaryLookupProjectionResponse>(),
            errorType = HazardBatchSearchInVivoSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search in vivo summary by cichem_id
     *
     * Returns all matching in vivo records for a batch of Chemical Insights Unique Chemical IDs
     * using the selected projection, without pagination or sorting.
     */
    fun hazardBatchSearchInVivoSummaryByCichemIdAsResult(
        request: HazardBatchSearchInVivoSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            InVivoSummaryLookupProjectionResponse,
            HazardBatchSearchInVivoSummaryByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/in-vivo/summaries/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<InVivoSummaryLookupProjectionResponse>(),
            errorType = HazardBatchSearchInVivoSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vivo summary records
     *
     * Returns full in vivo summary records ordered by cichem_id and id using keyset pagination.
     * total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions
     * or repeats. page, size and sort are not supported.
     */
    fun hazardListInVivoSummary(
        request: HazardListInVivoSummaryRequest
    ): CompletableFuture<InVivoSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/in-vivo/summaries"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVivoSummaryListResponse>(),
            errorType = HazardListInVivoSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vivo summary records
     *
     * Returns full in vivo summary records ordered by cichem_id and id using keyset pagination.
     * total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions
     * or repeats. page, size and sort are not supported.
     */
    fun hazardListInVivoSummaryAsResult(
        request: HazardListInVivoSummaryRequest
    ): CompletableFuture<ApiResult<InVivoSummaryListResponse, HazardListInVivoSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/in-vivo/summaries"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVivoSummaryListResponse>(),
            errorType = HazardListInVivoSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vivo summary by cichem_id
     *
     * Returns all matching records for one Chemical Insights Unique Chemical ID using the selected
     * projection, without pagination or sorting. The cipher-exec-summary projection returns its
     * existing aggregated hierarchy.
     */
    fun hazardSearchInVivoSummaryByCichemId(
        request: HazardSearchInVivoSummaryByCichemIdRequest
    ): CompletableFuture<InVivoSummaryLookupProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/in-vivo/summaries/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVivoSummaryLookupProjectionResponse>(),
            errorType = HazardSearchInVivoSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vivo summary by cichem_id
     *
     * Returns all matching records for one Chemical Insights Unique Chemical ID using the selected
     * projection, without pagination or sorting. The cipher-exec-summary projection returns its
     * existing aggregated hierarchy.
     */
    fun hazardSearchInVivoSummaryByCichemIdAsResult(
        request: HazardSearchInVivoSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<InVivoSummaryLookupProjectionResponse, HazardSearchInVivoSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/in-vivo/summaries/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVivoSummaryLookupProjectionResponse>(),
            errorType = HazardSearchInVivoSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
