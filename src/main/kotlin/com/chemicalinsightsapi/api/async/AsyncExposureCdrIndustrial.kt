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
import com.chemicalinsightsapi.errors.ExposureBatchSearchCdrIndustrialDataByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchCdrIndustrialSummaryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListCdrIndustrialDataError
import com.chemicalinsightsapi.errors.ExposureListCdrIndustrialSummaryError
import com.chemicalinsightsapi.errors.ExposureSearchCdrIndustrialDataByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchCdrIndustrialSummaryByCichemIdError
import com.chemicalinsightsapi.models.CdrIndustrialDataFullSearchResponse
import com.chemicalinsightsapi.models.CdrIndustrialDataListResponse
import com.chemicalinsightsapi.models.CdrIndustrialDataResponse
import com.chemicalinsightsapi.models.CdrIndustrialSummaryFullSearchResponse
import com.chemicalinsightsapi.models.CdrIndustrialSummaryListResponse
import com.chemicalinsightsapi.models.CdrIndustrialSummaryResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchCdrIndustrialDataByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListCdrIndustrialDataRequest
import com.chemicalinsightsapi.requests.ExposureListCdrIndustrialSummaryRequest
import com.chemicalinsightsapi.requests.ExposureSearchCdrIndustrialDataByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchCdrIndustrialSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** EPA CDR industrial use data and summaries. */
class AsyncExposureCdrIndustrial
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search CDR industrial data by cichem_id
     *
     * Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrIndustrialDataByCichemId(
        request: ExposureBatchSearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<CdrIndustrialDataFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialDataFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR industrial data by cichem_id
     *
     * Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrIndustrialDataByCichemIdAsResult(
        request: ExposureBatchSearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CdrIndustrialDataFullSearchResponse,
            ExposureBatchSearchCdrIndustrialDataByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialDataFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR industrial summary by cichem_id
     *
     * Returns CDR industrial summary records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrIndustrialSummaryByCichemId(
        request: ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<CdrIndustrialSummaryFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialSummaryFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search CDR industrial summary by cichem_id
     *
     * Returns CDR industrial summary records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchCdrIndustrialSummaryByCichemIdAsResult(
        request: ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CdrIndustrialSummaryFullSearchResponse,
            ExposureBatchSearchCdrIndustrialSummaryByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CdrIndustrialSummaryFullSearchResponse>(),
            errorType = ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR industrial data records
     *
     * Returns full CDR industrial data records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListCdrIndustrialData(
        request: ExposureListCdrIndustrialDataRequest
    ): CompletableFuture<CdrIndustrialDataListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataListResponse>(),
            errorType = ExposureListCdrIndustrialDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR industrial data records
     *
     * Returns full CDR industrial data records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListCdrIndustrialDataAsResult(
        request: ExposureListCdrIndustrialDataRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialDataListResponse, ExposureListCdrIndustrialDataError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataListResponse>(),
            errorType = ExposureListCdrIndustrialDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR industrial summary records
     *
     * Returns full CDR industrial summary records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCdrIndustrialSummary(
        request: ExposureListCdrIndustrialSummaryRequest
    ): CompletableFuture<CdrIndustrialSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryListResponse>(),
            errorType = ExposureListCdrIndustrialSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List CDR industrial summary records
     *
     * Returns full CDR industrial summary records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListCdrIndustrialSummaryAsResult(
        request: ExposureListCdrIndustrialSummaryRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialSummaryListResponse, ExposureListCdrIndustrialSummaryError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/cdr/industrial/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryListResponse>(),
            errorType = ExposureListCdrIndustrialSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR industrial data by CIChem ID
     *
     * Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals
     * Identifier.
     */
    fun exposureSearchCdrIndustrialDataByCichemId(
        request: ExposureSearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<CdrIndustrialDataResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataResponse>(),
            errorType = ExposureSearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR industrial data by CIChem ID
     *
     * Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals
     * Identifier.
     */
    fun exposureSearchCdrIndustrialDataByCichemIdAsResult(
        request: ExposureSearchCdrIndustrialDataByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialDataResponse, ExposureSearchCdrIndustrialDataByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialDataResponse>(),
            errorType = ExposureSearchCdrIndustrialDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR industrial summary by CIChem ID
     *
     * Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun exposureSearchCdrIndustrialSummaryByCichemId(
        request: ExposureSearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<CdrIndustrialSummaryResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryResponse>(),
            errorType = ExposureSearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search CDR industrial summary by CIChem ID
     *
     * Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of
     * Chemicals Identifier.
     */
    fun exposureSearchCdrIndustrialSummaryByCichemIdAsResult(
        request: ExposureSearchCdrIndustrialSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<CdrIndustrialSummaryResponse, ExposureSearchCdrIndustrialSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CdrIndustrialSummaryResponse>(),
            errorType = ExposureSearchCdrIndustrialSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
