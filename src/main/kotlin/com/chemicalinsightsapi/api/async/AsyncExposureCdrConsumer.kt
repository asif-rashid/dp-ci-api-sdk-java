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
import com.chemicalinsightsapi.errors.ExposureBatchSearchCdrConsumerDataByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchCdrConsumerSummaryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListCdrConsumerDataError
import com.chemicalinsightsapi.errors.ExposureListCdrConsumerSummaryError
import com.chemicalinsightsapi.errors.ExposureSearchCdrConsumerDataByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchCdrConsumerSummaryByCichemIdError
import com.chemicalinsightsapi.models.CdrConsumerDataFullSearchResponse
import com.chemicalinsightsapi.models.CdrConsumerDataListResponse
import com.chemicalinsightsapi.models.CdrConsumerDataResponse
import com.chemicalinsightsapi.models.CdrConsumerSummaryFullSearchResponse
import com.chemicalinsightsapi.models.CdrConsumerSummaryListResponse
import com.chemicalinsightsapi.models.CdrConsumerSummaryResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchCdrConsumerDataByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListCdrConsumerDataRequest
import com.chemicalinsightsapi.requests.ExposureListCdrConsumerSummaryRequest
import com.chemicalinsightsapi.requests.ExposureSearchCdrConsumerDataByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchCdrConsumerSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** EPA CDR consumer and commercial use data and summaries. */
class AsyncExposureCdrConsumer
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search CDR consumer data by cichem_id
     *
     * Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrConsumerDataByCichemId(
        request: ExposureBatchSearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<CdrConsumerDataFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerDataFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR consumer data by cichem_id
     *
     * Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrConsumerDataByCichemIdAsResult(
        request: ExposureBatchSearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CdrConsumerDataFullSearchResponse,
            ExposureBatchSearchCdrConsumerDataByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerDataFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR consumer summary by cichem_id
     *
     * Returns CDR consumer summary records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrConsumerSummaryByCichemId(
        request: ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<CdrConsumerSummaryFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerSummaryFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR consumer summary by cichem_id
     *
     * Returns CDR consumer summary records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrConsumerSummaryByCichemIdAsResult(
        request: ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CdrConsumerSummaryFullSearchResponse,
            ExposureBatchSearchCdrConsumerSummaryByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrConsumerSummaryFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR consumer data records
     *
     * Returns full CDR consumer data records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListCdrConsumerData(
        request: ExposureListCdrConsumerDataRequest
    ): CompletableFuture<CdrConsumerDataListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataListResponse>(),
            errorType = ExposureListCdrConsumerDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR consumer data records
     *
     * Returns full CDR consumer data records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListCdrConsumerDataAsResult(
        request: ExposureListCdrConsumerDataRequest
    ): CompletableFuture<ApiResult<CdrConsumerDataListResponse, ExposureListCdrConsumerDataError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataListResponse>(),
            errorType = ExposureListCdrConsumerDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR consumer summary records
     *
     * Returns full CDR consumer summary records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCdrConsumerSummary(
        request: ExposureListCdrConsumerSummaryRequest
    ): CompletableFuture<CdrConsumerSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryListResponse>(),
            errorType = ExposureListCdrConsumerSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR consumer summary records
     *
     * Returns full CDR consumer summary records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCdrConsumerSummaryAsResult(
        request: ExposureListCdrConsumerSummaryRequest
    ): CompletableFuture<
        ApiResult<CdrConsumerSummaryListResponse, ExposureListCdrConsumerSummaryError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/consumer/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryListResponse>(),
            errorType = ExposureListCdrConsumerSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR consumer data by CIChem ID
     *
     * Returns CDR consumer and commercial use data for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun exposureSearchCdrConsumerDataByCichemId(
        request: ExposureSearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<CdrConsumerDataResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataResponse>(),
            errorType = ExposureSearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR consumer data by CIChem ID
     *
     * Returns CDR consumer and commercial use data for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun exposureSearchCdrConsumerDataByCichemIdAsResult(
        request: ExposureSearchCdrConsumerDataByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrConsumerDataResponse, ExposureSearchCdrConsumerDataByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerDataResponse>(),
            errorType = ExposureSearchCdrConsumerDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR consumer summary by CIChem ID
     *
     * Returns summary of commercial or consumer use categories for a given Chemical Insights
     * Registry of Chemicals Identifier.
     */
    fun exposureSearchCdrConsumerSummaryByCichemId(
        request: ExposureSearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<CdrConsumerSummaryResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryResponse>(),
            errorType = ExposureSearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR consumer summary by CIChem ID
     *
     * Returns summary of commercial or consumer use categories for a given Chemical Insights
     * Registry of Chemicals Identifier.
     */
    fun exposureSearchCdrConsumerSummaryByCichemIdAsResult(
        request: ExposureSearchCdrConsumerSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrConsumerSummaryResponse, ExposureSearchCdrConsumerSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrConsumerSummaryResponse>(),
            errorType = ExposureSearchCdrConsumerSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
