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
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.HazardListMcAllDataError
import com.chemicalinsightsapi.errors.HazardListMcRepresentativeSampleError
import com.chemicalinsightsapi.errors.HazardListMcSummaryAssayListError
import com.chemicalinsightsapi.errors.HazardListMcSummaryError
import com.chemicalinsightsapi.errors.HazardSearchMcAllDataByAeidError
import com.chemicalinsightsapi.errors.HazardSearchMcAllDataByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchMcRepresentativeSampleByAeidError
import com.chemicalinsightsapi.errors.HazardSearchMcRepresentativeSampleByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchMcSummaryAssayListByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchMcSummaryAssayListByIdError
import com.chemicalinsightsapi.errors.HazardSearchMcSummaryAssayListByNameError
import com.chemicalinsightsapi.errors.HazardSearchMcSummaryByCichemIdError
import com.chemicalinsightsapi.models.McAllDataListResponse
import com.chemicalinsightsapi.models.McAllDataSearchResponse
import com.chemicalinsightsapi.models.McRepresentativeSampleListResponse
import com.chemicalinsightsapi.models.McRepresentativeSampleSearchResponse
import com.chemicalinsightsapi.models.McSummaryAssayListListResponse
import com.chemicalinsightsapi.models.McSummaryAssayListSearchResponse
import com.chemicalinsightsapi.models.McSummarySearchResponse
import com.chemicalinsightsapi.models.oneof.McRepresentativeSampleProjectionResponse
import com.chemicalinsightsapi.models.oneof.McSummaryProjectionResponse
import com.chemicalinsightsapi.requests.HazardListMcAllDataRequest
import com.chemicalinsightsapi.requests.HazardListMcRepresentativeSampleRequest
import com.chemicalinsightsapi.requests.HazardListMcSummaryAssayListRequest
import com.chemicalinsightsapi.requests.HazardListMcSummaryRequest
import com.chemicalinsightsapi.requests.HazardSearchMcAllDataByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchMcAllDataByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchMcRepresentativeSampleByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchMcRepresentativeSampleByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchMcSummaryAssayListByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchMcSummaryAssayListByIdRequest
import com.chemicalinsightsapi.requests.HazardSearchMcSummaryAssayListByNameRequest
import com.chemicalinsightsapi.requests.HazardSearchMcSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Targeted assay multi-concentration (MC) data, summaries and representative samples. */
class AsyncHazardAssayMc
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List Mc All Data records
     *
     * Returns full Mc All Data records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcAllData(
        request: HazardListMcAllDataRequest
    ): CompletableFuture<McAllDataListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataListResponse>(),
            errorType = HazardListMcAllDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Mc All Data records
     *
     * Returns full Mc All Data records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcAllDataAsResult(
        request: HazardListMcAllDataRequest
    ): CompletableFuture<ApiResult<McAllDataListResponse, HazardListMcAllDataError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataListResponse>(),
            errorType = HazardListMcAllDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Mc Representative Sample records
     *
     * Returns full Mc Representative Sample records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcRepresentativeSample(
        request: HazardListMcRepresentativeSampleRequest
    ): CompletableFuture<McRepresentativeSampleListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc/representative"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleListResponse>(),
            errorType = HazardListMcRepresentativeSampleError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Mc Representative Sample records
     *
     * Returns full Mc Representative Sample records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcRepresentativeSampleAsResult(
        request: HazardListMcRepresentativeSampleRequest
    ): CompletableFuture<
        ApiResult<McRepresentativeSampleListResponse, HazardListMcRepresentativeSampleError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc/representative"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleListResponse>(),
            errorType = HazardListMcRepresentativeSampleError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List mc bioactivity summary records
     *
     * Without a projection parameter, returns full mc bioactivity summary records ordered by
     * cichem_id and id, using keyset pagination (limit, nextCursor); total is the page size and
     * traversal is not a snapshot. When a projection parameter is supplied, returns all records
     * without pagination using `cipher-mc-sum-med-ac50` (cichem/DTXSID, median AC50, log10 median
     * AC50). page, size and sort are not supported.
     */
    fun hazardListMcSummary(
        request: HazardListMcSummaryRequest
    ): CompletableFuture<McSummaryProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("projection", request.projection),
                    Param("limit", request.limit),
                    Param("nextCursor", request.nextCursor),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryProjectionResponse>(),
            errorType = HazardListMcSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List mc bioactivity summary records
     *
     * Without a projection parameter, returns full mc bioactivity summary records ordered by
     * cichem_id and id, using keyset pagination (limit, nextCursor); total is the page size and
     * traversal is not a snapshot. When a projection parameter is supplied, returns all records
     * without pagination using `cipher-mc-sum-med-ac50` (cichem/DTXSID, median AC50, log10 median
     * AC50). page, size and sort are not supported.
     */
    fun hazardListMcSummaryAsResult(
        request: HazardListMcSummaryRequest
    ): CompletableFuture<ApiResult<McSummaryProjectionResponse, HazardListMcSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/mc/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("projection", request.projection),
                    Param("limit", request.limit),
                    Param("nextCursor", request.nextCursor),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryProjectionResponse>(),
            errorType = HazardListMcSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Mc Bioactivity Summary By Assay List records
     *
     * Returns full Mc Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcSummaryAssayList(
        request: HazardListMcSummaryAssayListRequest
    ): CompletableFuture<McSummaryAssayListListResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListListResponse>(),
            errorType = HazardListMcSummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Mc Bioactivity Summary By Assay List records
     *
     * Returns full Mc Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMcSummaryAssayListAsResult(
        request: HazardListMcSummaryAssayListRequest
    ): CompletableFuture<
        ApiResult<McSummaryAssayListListResponse, HazardListMcSummaryAssayListError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListListResponse>(),
            errorType = HazardListMcSummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc all data by aeid
     *
     * Returns mc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchMcAllDataByAeid(
        request: HazardSearchMcAllDataByAeidRequest
    ): CompletableFuture<McAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = HazardSearchMcAllDataByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc all data by aeid
     *
     * Returns mc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchMcAllDataByAeidAsResult(
        request: HazardSearchMcAllDataByAeidRequest
    ): CompletableFuture<ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = HazardSearchMcAllDataByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc all data by CIChem id
     *
     * Returns mc all data records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMcAllDataByCichemId(
        request: HazardSearchMcAllDataByCichemIdRequest
    ): CompletableFuture<McAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = HazardSearchMcAllDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc all data by CIChem id
     *
     * Returns mc all data records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMcAllDataByCichemIdAsResult(
        request: HazardSearchMcAllDataByCichemIdRequest
    ): CompletableFuture<ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McAllDataSearchResponse>(),
            errorType = HazardSearchMcAllDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc representative sample by aeid
     *
     * Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchMcRepresentativeSampleByAeid(
        request: HazardSearchMcRepresentativeSampleByAeidRequest
    ): CompletableFuture<McRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchMcRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc representative sample by aeid
     *
     * Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchMcRepresentativeSampleByAeidAsResult(
        request: HazardSearchMcRepresentativeSampleByAeidRequest
    ): CompletableFuture<
        ApiResult<
            McRepresentativeSampleSearchResponse,
            HazardSearchMcRepresentativeSampleByAeidError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchMcRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc representative sample by CIChem id
     *
     * Returns mc representative sample records for the given CIChem checksum chemical identifier.
     * Supports 'detail' (default, all columns) and 'cipher-mbc-dist-histo' (active-hit AC50
     * potency, compact) projections.
     */
    fun hazardSearchMcRepresentativeSampleByCichemId(
        request: HazardSearchMcRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<McRepresentativeSampleProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleProjectionResponse>(),
            errorType = HazardSearchMcRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc representative sample by CIChem id
     *
     * Returns mc representative sample records for the given CIChem checksum chemical identifier.
     * Supports 'detail' (default, all columns) and 'cipher-mbc-dist-histo' (active-hit AC50
     * potency, compact) projections.
     */
    fun hazardSearchMcRepresentativeSampleByCichemIdAsResult(
        request: HazardSearchMcRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            McRepresentativeSampleProjectionResponse,
            HazardSearchMcRepresentativeSampleByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McRepresentativeSampleProjectionResponse>(),
            errorType = HazardSearchMcRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by CIChem id
     *
     * Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun hazardSearchMcSummaryAssayListByCichemId(
        request: HazardSearchMcSummaryAssayListByCichemIdRequest
    ): CompletableFuture<McSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by CIChem id
     *
     * Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun hazardSearchMcSummaryAssayListByCichemIdAsResult(
        request: HazardSearchMcSummaryAssayListByCichemIdRequest
    ): CompletableFuture<
        ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list id
     *
     * Returns mc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun hazardSearchMcSummaryAssayListById(
        request: HazardSearchMcSummaryAssayListByIdRequest
    ): CompletableFuture<McSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list id
     *
     * Returns mc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun hazardSearchMcSummaryAssayListByIdAsResult(
        request: HazardSearchMcSummaryAssayListByIdRequest
    ): CompletableFuture<
        ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list name
     *
     * Returns mc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun hazardSearchMcSummaryAssayListByName(
        request: HazardSearchMcSummaryAssayListByNameRequest
    ): CompletableFuture<McSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by assay list by assay list name
     *
     * Returns mc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun hazardSearchMcSummaryAssayListByNameAsResult(
        request: HazardSearchMcSummaryAssayListByNameRequest
    ): CompletableFuture<
        ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummaryAssayListSearchResponse>(),
            errorType = HazardSearchMcSummaryAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by CIChem id
     *
     * Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMcSummaryByCichemId(
        request: HazardSearchMcSummaryByCichemIdRequest
    ): CompletableFuture<McSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummarySearchResponse>(),
            errorType = HazardSearchMcSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search mc bioactivity summary by CIChem id
     *
     * Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMcSummaryByCichemIdAsResult(
        request: HazardSearchMcSummaryByCichemIdRequest
    ): CompletableFuture<ApiResult<McSummarySearchResponse, HazardSearchMcSummaryByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<McSummarySearchResponse>(),
            errorType = HazardSearchMcSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
