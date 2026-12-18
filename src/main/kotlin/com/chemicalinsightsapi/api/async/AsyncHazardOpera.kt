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
import com.chemicalinsightsapi.errors.HazardBatchSearchOperaCatmosEndpointByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchOperaCerappComparaEndpointByCichemIdError
import com.chemicalinsightsapi.errors.HazardListOperaCatmosEndpointError
import com.chemicalinsightsapi.errors.HazardListOperaCerappComparaEndpointError
import com.chemicalinsightsapi.errors.HazardSearchOperaCatmosEndpointByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchOperaCerappComparaEndpointByCichemIdError
import com.chemicalinsightsapi.models.OperaCatmosEndpointListResponse
import com.chemicalinsightsapi.models.OperaCerappComparaEndpointListResponse
import com.chemicalinsightsapi.models.oneof.OperaCatmosEndpointProjectionResponse
import com.chemicalinsightsapi.models.oneof.OperaCerappComparaEndpointProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchOperaCatmosEndpointByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListOperaCatmosEndpointRequest
import com.chemicalinsightsapi.requests.HazardListOperaCerappComparaEndpointRequest
import com.chemicalinsightsapi.requests.HazardSearchOperaCatmosEndpointByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchOperaCerappComparaEndpointByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** OPERA CatMOS and CERAPP/CoMPARA model endpoint predictions. */
class AsyncHazardOpera
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch find OPERA CatMOS endpoint predictions by cichem_id list
     *
     * Returns all OPERA CatMOS endpoint prediction records for the provided list of cichem_id
     * values. Supports optional 'projection' query parameter. Allowed projection values: detail
     * (default), cipher-catmos. Returns an empty list when no records match (not an error).
     */
    fun hazardBatchSearchOperaCatmosEndpointByCichemId(
        request: HazardBatchSearchOperaCatmosEndpointByCichemIdRequest
    ): CompletableFuture<List<OperaCatmosEndpointProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/catmos/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<OperaCatmosEndpointProjectionResponse>>(),
            errorType = HazardBatchSearchOperaCatmosEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch find OPERA CatMOS endpoint predictions by cichem_id list
     *
     * Returns all OPERA CatMOS endpoint prediction records for the provided list of cichem_id
     * values. Supports optional 'projection' query parameter. Allowed projection values: detail
     * (default), cipher-catmos. Returns an empty list when no records match (not an error).
     */
    fun hazardBatchSearchOperaCatmosEndpointByCichemIdAsResult(
        request: HazardBatchSearchOperaCatmosEndpointByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<OperaCatmosEndpointProjectionResponse>,
            HazardBatchSearchOperaCatmosEndpointByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/catmos/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<OperaCatmosEndpointProjectionResponse>>(),
            errorType = HazardBatchSearchOperaCatmosEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch find OPERA CERAPP or CoMPARA endpoint predictions by cichem_id list
     *
     * Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the provided list of
     * cichem_id values. Supports optional 'projection' query parameter. Allowed projection values:
     * detail (default), cipher-compara. Returns an empty list when no records match (not an error).
     */
    fun hazardBatchSearchOperaCerappComparaEndpointByCichemId(
        request: HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest
    ): CompletableFuture<List<OperaCerappComparaEndpointProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/compara/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<OperaCerappComparaEndpointProjectionResponse>>(),
            errorType = HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch find OPERA CERAPP or CoMPARA endpoint predictions by cichem_id list
     *
     * Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the provided list of
     * cichem_id values. Supports optional 'projection' query parameter. Allowed projection values:
     * detail (default), cipher-compara. Returns an empty list when no records match (not an error).
     */
    fun hazardBatchSearchOperaCerappComparaEndpointByCichemIdAsResult(
        request: HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<OperaCerappComparaEndpointProjectionResponse>,
            HazardBatchSearchOperaCerappComparaEndpointByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/compara/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<OperaCerappComparaEndpointProjectionResponse>>(),
            errorType = HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List OperaCatmosEndpoint records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListOperaCatmosEndpoint(
        request: HazardListOperaCatmosEndpointRequest
    ): CompletableFuture<OperaCatmosEndpointListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/catmos"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<OperaCatmosEndpointListResponse>(),
            errorType = HazardListOperaCatmosEndpointError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List OperaCatmosEndpoint records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListOperaCatmosEndpointAsResult(
        request: HazardListOperaCatmosEndpointRequest
    ): CompletableFuture<
        ApiResult<OperaCatmosEndpointListResponse, HazardListOperaCatmosEndpointError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/catmos"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<OperaCatmosEndpointListResponse>(),
            errorType = HazardListOperaCatmosEndpointError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List OperaCerappComparaEndpoint records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListOperaCerappComparaEndpoint(
        request: HazardListOperaCerappComparaEndpointRequest
    ): CompletableFuture<OperaCerappComparaEndpointListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/compara"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<OperaCerappComparaEndpointListResponse>(),
            errorType = HazardListOperaCerappComparaEndpointError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List OperaCerappComparaEndpoint records
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun hazardListOperaCerappComparaEndpointAsResult(
        request: HazardListOperaCerappComparaEndpointRequest
    ): CompletableFuture<
        ApiResult<OperaCerappComparaEndpointListResponse, HazardListOperaCerappComparaEndpointError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/compara"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<OperaCerappComparaEndpointListResponse>(),
            errorType = HazardListOperaCerappComparaEndpointError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find OPERA CatMOS endpoint predictions by cichem_id
     *
     * Returns all OPERA CatMOS endpoint prediction records for the given cichem_id. Supports
     * optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including neighbor arrays
     * - cipher-catmos: optimized fields for Navigator UI (includes neighbor arrays) Returns an
     *   empty list when no records are found (not an error).
     */
    fun hazardSearchOperaCatmosEndpointByCichemId(
        request: HazardSearchOperaCatmosEndpointByCichemIdRequest
    ): CompletableFuture<List<OperaCatmosEndpointProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/catmos/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<OperaCatmosEndpointProjectionResponse>>(),
            errorType = HazardSearchOperaCatmosEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find OPERA CatMOS endpoint predictions by cichem_id
     *
     * Returns all OPERA CatMOS endpoint prediction records for the given cichem_id. Supports
     * optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including neighbor arrays
     * - cipher-catmos: optimized fields for Navigator UI (includes neighbor arrays) Returns an
     *   empty list when no records are found (not an error).
     */
    fun hazardSearchOperaCatmosEndpointByCichemIdAsResult(
        request: HazardSearchOperaCatmosEndpointByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<OperaCatmosEndpointProjectionResponse>,
            HazardSearchOperaCatmosEndpointByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/catmos/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<OperaCatmosEndpointProjectionResponse>>(),
            errorType = HazardSearchOperaCatmosEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find OPERA CERAPP or CoMPARA endpoint predictions by cichem_id
     *
     * Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the given cichem_id.
     * Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including neighbor arrays
     * - cipher-compara: optimized fields for Navigator UI (includes neighbor arrays) Returns an
     *   empty list when no records are found (not an error).
     */
    fun hazardSearchOperaCerappComparaEndpointByCichemId(
        request: HazardSearchOperaCerappComparaEndpointByCichemIdRequest
    ): CompletableFuture<List<OperaCerappComparaEndpointProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/models/compara/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<OperaCerappComparaEndpointProjectionResponse>>(),
            errorType = HazardSearchOperaCerappComparaEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find OPERA CERAPP or CoMPARA endpoint predictions by cichem_id
     *
     * Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the given cichem_id.
     * Supports optional 'projection' query parameter to control response shape:
     * - detail (default): all fields including neighbor arrays
     * - cipher-compara: optimized fields for Navigator UI (includes neighbor arrays) Returns an
     *   empty list when no records are found (not an error).
     */
    fun hazardSearchOperaCerappComparaEndpointByCichemIdAsResult(
        request: HazardSearchOperaCerappComparaEndpointByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<OperaCerappComparaEndpointProjectionResponse>,
            HazardSearchOperaCerappComparaEndpointByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/models/compara/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<OperaCerappComparaEndpointProjectionResponse>>(),
            errorType = HazardSearchOperaCerappComparaEndpointByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
