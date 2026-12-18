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
import com.chemicalinsightsapi.errors.ExposureBatchSearchEmissionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchPredictedEmissionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchProductionUseByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListEmissionError
import com.chemicalinsightsapi.errors.ExposureListPredictedEmissionError
import com.chemicalinsightsapi.errors.ExposureListProductionUseError
import com.chemicalinsightsapi.errors.ExposureSearchEmissionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchPredictedEmissionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchProductionUseByCichemIdError
import com.chemicalinsightsapi.models.EmissionListResponse
import com.chemicalinsightsapi.models.PredictedEmissionListResponse
import com.chemicalinsightsapi.models.ProductionUseListResponse
import com.chemicalinsightsapi.models.oneof.EmissionProjectionResponse
import com.chemicalinsightsapi.models.oneof.PredictedEmissionProjectionResponse
import com.chemicalinsightsapi.models.oneof.ProductionUseProjectionResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchEmissionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchPredictedEmissionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchProductionUseByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListEmissionRequest
import com.chemicalinsightsapi.requests.ExposureListPredictedEmissionRequest
import com.chemicalinsightsapi.requests.ExposureListProductionUseRequest
import com.chemicalinsightsapi.requests.ExposureSearchEmissionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchPredictedEmissionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchProductionUseByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Emission, predicted emission and production use data. */
class AsyncExposureEmission
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search emissions by chemical IDs
     *
     * Returns emission records for multiple chemical IDs. Supports projection selection through the
     * projection query parameter (default detail).
     */
    fun exposureBatchSearchEmissionByCichemId(
        request: ExposureBatchSearchEmissionByCichemIdRequest
    ): CompletableFuture<List<EmissionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureBatchSearchEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search emissions by chemical IDs
     *
     * Returns emission records for multiple chemical IDs. Supports projection selection through the
     * projection query parameter (default detail).
     */
    fun exposureBatchSearchEmissionByCichemIdAsResult(
        request: ExposureBatchSearchEmissionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<EmissionProjectionResponse>, ExposureBatchSearchEmissionByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureBatchSearchEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search predicted emissions by chemical IDs
     *
     * Returns predicted emission records for multiple chemical IDs. Supports projection selection
     * through the projection query parameter (default detail).
     */
    fun exposureBatchSearchPredictedEmissionByCichemId(
        request: ExposureBatchSearchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<List<PredictedEmissionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<PredictedEmissionProjectionResponse>>(),
            errorType = ExposureBatchSearchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search predicted emissions by chemical IDs
     *
     * Returns predicted emission records for multiple chemical IDs. Supports projection selection
     * through the projection query parameter (default detail).
     */
    fun exposureBatchSearchPredictedEmissionByCichemIdAsResult(
        request: ExposureBatchSearchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<PredictedEmissionProjectionResponse>,
            ExposureBatchSearchPredictedEmissionByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<PredictedEmissionProjectionResponse>>(),
            errorType = ExposureBatchSearchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search production and use records by chemical IDs
     *
     * Returns production and use volume records for multiple chemical IDs. Supports projection
     * selection through the projection query parameter (default detail).
     */
    fun exposureBatchSearchProductionUseByCichemId(
        request: ExposureBatchSearchProductionUseByCichemIdRequest
    ): CompletableFuture<List<ProductionUseProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/production-use/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ProductionUseProjectionResponse>>(),
            errorType = ExposureBatchSearchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search production and use records by chemical IDs
     *
     * Returns production and use volume records for multiple chemical IDs. Supports projection
     * selection through the projection query parameter (default detail).
     */
    fun exposureBatchSearchProductionUseByCichemIdAsResult(
        request: ExposureBatchSearchProductionUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<ProductionUseProjectionResponse>,
            ExposureBatchSearchProductionUseByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/production-use/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<ProductionUseProjectionResponse>>(),
            errorType = ExposureBatchSearchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List emissions
     *
     * Returns full emission records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListEmission(
        request: ExposureListEmissionRequest
    ): CompletableFuture<EmissionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<EmissionListResponse>(),
            errorType = ExposureListEmissionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List emissions
     *
     * Returns full emission records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListEmissionAsResult(
        request: ExposureListEmissionRequest
    ): CompletableFuture<ApiResult<EmissionListResponse, ExposureListEmissionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<EmissionListResponse>(),
            errorType = ExposureListEmissionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List predicted emissions
     *
     * Returns full predicted emission records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListPredictedEmission(
        request: ExposureListPredictedEmissionRequest
    ): CompletableFuture<PredictedEmissionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/predicted"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedEmissionListResponse>(),
            errorType = ExposureListPredictedEmissionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List predicted emissions
     *
     * Returns full predicted emission records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListPredictedEmissionAsResult(
        request: ExposureListPredictedEmissionRequest
    ): CompletableFuture<
        ApiResult<PredictedEmissionListResponse, ExposureListPredictedEmissionError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/predicted"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedEmissionListResponse>(),
            errorType = ExposureListPredictedEmissionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List production use records
     *
     * Returns full production use records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductionUse(
        request: ExposureListProductionUseRequest
    ): CompletableFuture<ProductionUseListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/production-use"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductionUseListResponse>(),
            errorType = ExposureListProductionUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List production use records
     *
     * Returns full production use records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductionUseAsResult(
        request: ExposureListProductionUseRequest
    ): CompletableFuture<ApiResult<ProductionUseListResponse, ExposureListProductionUseError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/production-use"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductionUseListResponse>(),
            errorType = ExposureListProductionUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search emissions by chemical ID
     *
     * Returns emission records for the given chemical ID. Supports optional projection parameter to
     * control response detail level (default detail).
     */
    fun exposureSearchEmissionByCichemId(
        request: ExposureSearchEmissionByCichemIdRequest
    ): CompletableFuture<List<EmissionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureSearchEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search emissions by chemical ID
     *
     * Returns emission records for the given chemical ID. Supports optional projection parameter to
     * control response detail level (default detail).
     */
    fun exposureSearchEmissionByCichemIdAsResult(
        request: ExposureSearchEmissionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<EmissionProjectionResponse>, ExposureSearchEmissionByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/emission/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureSearchEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search predicted emissions by chemical ID
     *
     * Returns predicted emission records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun exposureSearchPredictedEmissionByCichemId(
        request: ExposureSearchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<List<EmissionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/emission/predicted/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureSearchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search predicted emissions by chemical ID
     *
     * Returns predicted emission records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun exposureSearchPredictedEmissionByCichemIdAsResult(
        request: ExposureSearchPredictedEmissionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<EmissionProjectionResponse>, ExposureSearchPredictedEmissionByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/emission/predicted/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<EmissionProjectionResponse>>(),
            errorType = ExposureSearchPredictedEmissionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search production and use records by chemical ID
     *
     * Returns production and use volume records for the given chemical ID. Supports optional
     * projection parameter to control response detail level.
     */
    fun exposureSearchProductionUseByCichemId(
        request: ExposureSearchProductionUseByCichemIdRequest
    ): CompletableFuture<List<ProductionUseProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/emission/production-use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ProductionUseProjectionResponse>>(),
            errorType = ExposureSearchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search production and use records by chemical ID
     *
     * Returns production and use volume records for the given chemical ID. Supports optional
     * projection parameter to control response detail level.
     */
    fun exposureSearchProductionUseByCichemIdAsResult(
        request: ExposureSearchProductionUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ProductionUseProjectionResponse>, ExposureSearchProductionUseByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/emission/production-use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ProductionUseProjectionResponse>>(),
            errorType = ExposureSearchProductionUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
