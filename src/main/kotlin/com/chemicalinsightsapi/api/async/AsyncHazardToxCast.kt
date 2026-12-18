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
import com.chemicalinsightsapi.errors.HazardBatchSearchToxcastArPathwayModelByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchToxcastErPathwayModelByCichemIdError
import com.chemicalinsightsapi.errors.HazardListToxcastArPathwayModelError
import com.chemicalinsightsapi.errors.HazardListToxcastErPathwayModelError
import com.chemicalinsightsapi.errors.HazardSearchToxcastArPathwayModelByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchToxcastErPathwayModelByCichemIdError
import com.chemicalinsightsapi.models.ToxcastArPathwayModelListResponse
import com.chemicalinsightsapi.models.ToxcastErPathwayModelListResponse
import com.chemicalinsightsapi.models.oneof.ToxcastArPathwayModelProjectionResponse
import com.chemicalinsightsapi.models.oneof.ToxcastErPathwayModelProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchToxcastArPathwayModelByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchToxcastErPathwayModelByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListToxcastArPathwayModelRequest
import com.chemicalinsightsapi.requests.HazardListToxcastErPathwayModelRequest
import com.chemicalinsightsapi.requests.HazardSearchToxcastArPathwayModelByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchToxcastErPathwayModelByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** ToxCast androgen receptor (AR) and estrogen receptor (ER) pathway models. */
class AsyncHazardToxCast
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search ToxCast AR pathway models by CIChem IDs
     *
     * Returns ToxCast androgen receptor pathway model predictions for multiple CIChem identifiers.
     * Supports optional 'projection' query parameter. Allowed projection values: detail (default),
     * cipher-toxcast-ar. Maximum batch size is 1000.
     */
    fun hazardBatchSearchToxcastArPathwayModelByCichemId(
        request: HazardBatchSearchToxcastArPathwayModelByCichemIdRequest
    ): CompletableFuture<List<ToxcastArPathwayModelProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/ar/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ToxcastArPathwayModelProjectionResponse>>(),
            errorType = HazardBatchSearchToxcastArPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search ToxCast AR pathway models by CIChem IDs
     *
     * Returns ToxCast androgen receptor pathway model predictions for multiple CIChem identifiers.
     * Supports optional 'projection' query parameter. Allowed projection values: detail (default),
     * cipher-toxcast-ar. Maximum batch size is 1000.
     */
    fun hazardBatchSearchToxcastArPathwayModelByCichemIdAsResult(
        request: HazardBatchSearchToxcastArPathwayModelByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<ToxcastArPathwayModelProjectionResponse>,
            HazardBatchSearchToxcastArPathwayModelByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/ar/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ToxcastArPathwayModelProjectionResponse>>(),
            errorType = HazardBatchSearchToxcastArPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search ToxCast ER pathway models by CIChem IDs
     *
     * Returns ToxCast estrogen receptor pathway model predictions for multiple CIChem identifiers.
     * Supports optional 'projection' query parameter. Allowed projection values: detail (default),
     * cipher-toxcast-er. Maximum batch size is 1000.
     */
    fun hazardBatchSearchToxcastErPathwayModelByCichemId(
        request: HazardBatchSearchToxcastErPathwayModelByCichemIdRequest
    ): CompletableFuture<List<ToxcastErPathwayModelProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/er/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ToxcastErPathwayModelProjectionResponse>>(),
            errorType = HazardBatchSearchToxcastErPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search ToxCast ER pathway models by CIChem IDs
     *
     * Returns ToxCast estrogen receptor pathway model predictions for multiple CIChem identifiers.
     * Supports optional 'projection' query parameter. Allowed projection values: detail (default),
     * cipher-toxcast-er. Maximum batch size is 1000.
     */
    fun hazardBatchSearchToxcastErPathwayModelByCichemIdAsResult(
        request: HazardBatchSearchToxcastErPathwayModelByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<ToxcastErPathwayModelProjectionResponse>,
            HazardBatchSearchToxcastErPathwayModelByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/er/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ToxcastErPathwayModelProjectionResponse>>(),
            errorType = HazardBatchSearchToxcastErPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List ToxcastArPathwayModel records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListToxcastArPathwayModel(
        request: HazardListToxcastArPathwayModelRequest
    ): CompletableFuture<ToxcastArPathwayModelListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/ar"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ToxcastArPathwayModelListResponse>(),
            errorType = HazardListToxcastArPathwayModelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List ToxcastArPathwayModel records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListToxcastArPathwayModelAsResult(
        request: HazardListToxcastArPathwayModelRequest
    ): CompletableFuture<
        ApiResult<ToxcastArPathwayModelListResponse, HazardListToxcastArPathwayModelError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/ar"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ToxcastArPathwayModelListResponse>(),
            errorType = HazardListToxcastArPathwayModelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List ToxcastErPathwayModel records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListToxcastErPathwayModel(
        request: HazardListToxcastErPathwayModelRequest
    ): CompletableFuture<ToxcastErPathwayModelListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/er"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ToxcastErPathwayModelListResponse>(),
            errorType = HazardListToxcastErPathwayModelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List ToxcastErPathwayModel records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListToxcastErPathwayModelAsResult(
        request: HazardListToxcastErPathwayModelRequest
    ): CompletableFuture<
        ApiResult<ToxcastErPathwayModelListResponse, HazardListToxcastErPathwayModelError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/toxcast/er"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ToxcastErPathwayModelListResponse>(),
            errorType = HazardListToxcastErPathwayModelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find ToxCast AR pathway models by CIChem ID
     *
     * Returns all ToxCast androgen receptor pathway model predictions for the specified CIChem
     * identifier. Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including confidence intervals, cytotoxicity, and pseudo AC
     *   metrics
     * - cipher-toxcast-ar: flattened agonist and antagonist model results Returns an empty list if
     *   no results are found.
     */
    fun hazardSearchToxcastArPathwayModelByCichemId(
        request: HazardSearchToxcastArPathwayModelByCichemIdRequest
    ): CompletableFuture<List<ToxcastArPathwayModelProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/models/toxcast/ar/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ToxcastArPathwayModelProjectionResponse>>(),
            errorType = HazardSearchToxcastArPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find ToxCast AR pathway models by CIChem ID
     *
     * Returns all ToxCast androgen receptor pathway model predictions for the specified CIChem
     * identifier. Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including confidence intervals, cytotoxicity, and pseudo AC
     *   metrics
     * - cipher-toxcast-ar: flattened agonist and antagonist model results Returns an empty list if
     *   no results are found.
     */
    fun hazardSearchToxcastArPathwayModelByCichemIdAsResult(
        request: HazardSearchToxcastArPathwayModelByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<ToxcastArPathwayModelProjectionResponse>,
            HazardSearchToxcastArPathwayModelByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/models/toxcast/ar/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ToxcastArPathwayModelProjectionResponse>>(),
            errorType = HazardSearchToxcastArPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find ToxCast ER pathway models by CIChem ID
     *
     * Returns all ToxCast estrogen receptor pathway model predictions for the specified CIChem
     * identifier. Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including threshold values and references
     * - cipher-toxcast-er: fields for the Navigator UI Returns an empty list if no results are
     *   found.
     */
    fun hazardSearchToxcastErPathwayModelByCichemId(
        request: HazardSearchToxcastErPathwayModelByCichemIdRequest
    ): CompletableFuture<List<ToxcastErPathwayModelProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/models/toxcast/er/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ToxcastErPathwayModelProjectionResponse>>(),
            errorType = HazardSearchToxcastErPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find ToxCast ER pathway models by CIChem ID
     *
     * Returns all ToxCast estrogen receptor pathway model predictions for the specified CIChem
     * identifier. Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including threshold values and references
     * - cipher-toxcast-er: fields for the Navigator UI Returns an empty list if no results are
     *   found.
     */
    fun hazardSearchToxcastErPathwayModelByCichemIdAsResult(
        request: HazardSearchToxcastErPathwayModelByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<ToxcastErPathwayModelProjectionResponse>,
            HazardSearchToxcastErPathwayModelByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/models/toxcast/er/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ToxcastErPathwayModelProjectionResponse>>(),
            errorType = HazardSearchToxcastErPathwayModelByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
