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
import com.chemicalinsightsapi.errors.ExposureBatchSearchCollectedFunctionalUseByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchPredictedFunctionalUseByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListCollectedFunctionalUseError
import com.chemicalinsightsapi.errors.ExposureListPredictedFunctionalUseError
import com.chemicalinsightsapi.errors.ExposureSearchCollectedFunctionalUseByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchPredictedFunctionalUseByCichemIdError
import com.chemicalinsightsapi.models.FunctionalUseFullSearchResponse
import com.chemicalinsightsapi.models.FunctionalUseListResponse
import com.chemicalinsightsapi.models.FunctionalUseResponse
import com.chemicalinsightsapi.models.PredictedFunctionalUseFullSearchResponse
import com.chemicalinsightsapi.models.PredictedFunctionalUseListResponse
import com.chemicalinsightsapi.models.PredictedFunctionalUseResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListCollectedFunctionalUseRequest
import com.chemicalinsightsapi.requests.ExposureListPredictedFunctionalUseRequest
import com.chemicalinsightsapi.requests.ExposureSearchCollectedFunctionalUseByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchPredictedFunctionalUseByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Collected and predicted functional use data. */
class AsyncExposureFunctionalUse
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search collected functional use data by cichem_id
     *
     * Returns collected functional use data records for a batch of Chemical Insights Chemical
     * Identifiers.
     */
    fun exposureBatchSearchCollectedFunctionalUseByCichemId(
        request: ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<FunctionalUseFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<FunctionalUseFullSearchResponse>(),
            errorType = ExposureBatchSearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search collected functional use data by cichem_id
     *
     * Returns collected functional use data records for a batch of Chemical Insights Chemical
     * Identifiers.
     */
    fun exposureBatchSearchCollectedFunctionalUseByCichemIdAsResult(
        request: ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            FunctionalUseFullSearchResponse,
            ExposureBatchSearchCollectedFunctionalUseByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<FunctionalUseFullSearchResponse>(),
            errorType = ExposureBatchSearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search predicted functional use by cichem_id
     *
     * Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchPredictedFunctionalUseByCichemId(
        request: ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<PredictedFunctionalUseFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PredictedFunctionalUseFullSearchResponse>(),
            errorType = ExposureBatchSearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search predicted functional use by cichem_id
     *
     * Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchPredictedFunctionalUseByCichemIdAsResult(
        request: ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            PredictedFunctionalUseFullSearchResponse,
            ExposureBatchSearchPredictedFunctionalUseByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PredictedFunctionalUseFullSearchResponse>(),
            errorType = ExposureBatchSearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List collected functional use records
     *
     * Returns full collected functional use records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCollectedFunctionalUse(
        request: ExposureListCollectedFunctionalUseRequest
    ): CompletableFuture<FunctionalUseListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseListResponse>(),
            errorType = ExposureListCollectedFunctionalUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List collected functional use records
     *
     * Returns full collected functional use records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCollectedFunctionalUseAsResult(
        request: ExposureListCollectedFunctionalUseRequest
    ): CompletableFuture<
        ApiResult<FunctionalUseListResponse, ExposureListCollectedFunctionalUseError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/collected"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseListResponse>(),
            errorType = ExposureListCollectedFunctionalUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List predicted functional use records
     *
     * Returns full predicted functional use records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListPredictedFunctionalUse(
        request: ExposureListPredictedFunctionalUseRequest
    ): CompletableFuture<PredictedFunctionalUseListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseListResponse>(),
            errorType = ExposureListPredictedFunctionalUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List predicted functional use records
     *
     * Returns full predicted functional use records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListPredictedFunctionalUseAsResult(
        request: ExposureListPredictedFunctionalUseRequest
    ): CompletableFuture<
        ApiResult<PredictedFunctionalUseListResponse, ExposureListPredictedFunctionalUseError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/predicted"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseListResponse>(),
            errorType = ExposureListPredictedFunctionalUseError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collected functional use data by CIChem ID
     *
     * Returns collected functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchCollectedFunctionalUseByCichemId(
        request: ExposureSearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<FunctionalUseResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/collected/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseResponse>(),
            errorType = ExposureSearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collected functional use data by CIChem ID
     *
     * Returns collected functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchCollectedFunctionalUseByCichemIdAsResult(
        request: ExposureSearchCollectedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<FunctionalUseResponse, ExposureSearchCollectedFunctionalUseByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/collected/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionalUseResponse>(),
            errorType = ExposureSearchCollectedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search predicted functional use data by CIChem ID
     *
     * Returns predicted functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchPredictedFunctionalUseByCichemId(
        request: ExposureSearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<PredictedFunctionalUseResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/predicted/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseResponse>(),
            errorType = ExposureSearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search predicted functional use data by CIChem ID
     *
     * Returns predicted functional use data for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchPredictedFunctionalUseByCichemIdAsResult(
        request: ExposureSearchPredictedFunctionalUseByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            PredictedFunctionalUseResponse,
            ExposureSearchPredictedFunctionalUseByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/predicted/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PredictedFunctionalUseResponse>(),
            errorType = ExposureSearchPredictedFunctionalUseByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
