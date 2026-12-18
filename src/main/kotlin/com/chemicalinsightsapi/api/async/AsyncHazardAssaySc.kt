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
import com.chemicalinsightsapi.errors.HazardListScAllDataError
import com.chemicalinsightsapi.errors.HazardListScRepresentativeSampleError
import com.chemicalinsightsapi.errors.HazardListScSummaryAssayListError
import com.chemicalinsightsapi.errors.HazardListScSummaryError
import com.chemicalinsightsapi.errors.HazardSearchScAllDataByAeidError
import com.chemicalinsightsapi.errors.HazardSearchScAllDataByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchScRepresentativeSampleByAeidError
import com.chemicalinsightsapi.errors.HazardSearchScRepresentativeSampleByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchScSummaryAssayListByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchScSummaryAssayListByIdError
import com.chemicalinsightsapi.errors.HazardSearchScSummaryAssayListByNameError
import com.chemicalinsightsapi.errors.HazardSearchScSummaryByCichemIdError
import com.chemicalinsightsapi.models.ScAllDataListResponse
import com.chemicalinsightsapi.models.ScAllDataSearchResponse
import com.chemicalinsightsapi.models.ScRepresentativeSampleListResponse
import com.chemicalinsightsapi.models.ScRepresentativeSampleSearchResponse
import com.chemicalinsightsapi.models.ScSummaryAssayListListResponse
import com.chemicalinsightsapi.models.ScSummaryAssayListSearchResponse
import com.chemicalinsightsapi.models.ScSummaryListResponse
import com.chemicalinsightsapi.models.ScSummarySearchResponse
import com.chemicalinsightsapi.requests.HazardListScAllDataRequest
import com.chemicalinsightsapi.requests.HazardListScRepresentativeSampleRequest
import com.chemicalinsightsapi.requests.HazardListScSummaryAssayListRequest
import com.chemicalinsightsapi.requests.HazardListScSummaryRequest
import com.chemicalinsightsapi.requests.HazardSearchScAllDataByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchScAllDataByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchScRepresentativeSampleByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchScRepresentativeSampleByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchScSummaryAssayListByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchScSummaryAssayListByIdRequest
import com.chemicalinsightsapi.requests.HazardSearchScSummaryAssayListByNameRequest
import com.chemicalinsightsapi.requests.HazardSearchScSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Targeted assay single-concentration (SC) data, summaries and representative samples. */
class AsyncHazardAssaySc
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List Sc All Data records
     *
     * Returns full Sc All Data records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScAllData(
        request: HazardListScAllDataRequest
    ): CompletableFuture<ScAllDataListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataListResponse>(),
            errorType = HazardListScAllDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc All Data records
     *
     * Returns full Sc All Data records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScAllDataAsResult(
        request: HazardListScAllDataRequest
    ): CompletableFuture<ApiResult<ScAllDataListResponse, HazardListScAllDataError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataListResponse>(),
            errorType = HazardListScAllDataError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Representative Sample records
     *
     * Returns full Sc Representative Sample records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScRepresentativeSample(
        request: HazardListScRepresentativeSampleRequest
    ): CompletableFuture<ScRepresentativeSampleListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc/representative"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleListResponse>(),
            errorType = HazardListScRepresentativeSampleError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Representative Sample records
     *
     * Returns full Sc Representative Sample records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScRepresentativeSampleAsResult(
        request: HazardListScRepresentativeSampleRequest
    ): CompletableFuture<
        ApiResult<ScRepresentativeSampleListResponse, HazardListScRepresentativeSampleError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc/representative"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleListResponse>(),
            errorType = HazardListScRepresentativeSampleError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Bioactivity Summary records
     *
     * Returns full Sc Bioactivity Summary records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScSummary(
        request: HazardListScSummaryRequest
    ): CompletableFuture<ScSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryListResponse>(),
            errorType = HazardListScSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Bioactivity Summary records
     *
     * Returns full Sc Bioactivity Summary records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScSummaryAsResult(
        request: HazardListScSummaryRequest
    ): CompletableFuture<ApiResult<ScSummaryListResponse, HazardListScSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/sc/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryListResponse>(),
            errorType = HazardListScSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Bioactivity Summary By Assay List records
     *
     * Returns full Sc Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScSummaryAssayList(
        request: HazardListScSummaryAssayListRequest
    ): CompletableFuture<ScSummaryAssayListListResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListListResponse>(),
            errorType = HazardListScSummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Sc Bioactivity Summary By Assay List records
     *
     * Returns full Sc Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListScSummaryAssayListAsResult(
        request: HazardListScSummaryAssayListRequest
    ): CompletableFuture<
        ApiResult<ScSummaryAssayListListResponse, HazardListScSummaryAssayListError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListListResponse>(),
            errorType = HazardListScSummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc all data by aeid
     *
     * Returns sc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchScAllDataByAeid(
        request: HazardSearchScAllDataByAeidRequest
    ): CompletableFuture<ScAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = HazardSearchScAllDataByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc all data by aeid
     *
     * Returns sc all data records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchScAllDataByAeidAsResult(
        request: HazardSearchScAllDataByAeidRequest
    ): CompletableFuture<ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = HazardSearchScAllDataByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc all data by CIChem id
     *
     * Returns sc all data records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScAllDataByCichemId(
        request: HazardSearchScAllDataByCichemIdRequest
    ): CompletableFuture<ScAllDataSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = HazardSearchScAllDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc all data by CIChem id
     *
     * Returns sc all data records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScAllDataByCichemIdAsResult(
        request: HazardSearchScAllDataByCichemIdRequest
    ): CompletableFuture<ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScAllDataSearchResponse>(),
            errorType = HazardSearchScAllDataByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc representative sample by aeid
     *
     * Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchScRepresentativeSampleByAeid(
        request: HazardSearchScRepresentativeSampleByAeidRequest
    ): CompletableFuture<ScRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchScRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc representative sample by aeid
     *
     * Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchScRepresentativeSampleByAeidAsResult(
        request: HazardSearchScRepresentativeSampleByAeidRequest
    ): CompletableFuture<
        ApiResult<
            ScRepresentativeSampleSearchResponse,
            HazardSearchScRepresentativeSampleByAeidError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}"
                ),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchScRepresentativeSampleByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc representative sample by CIChem id
     *
     * Returns sc representative sample records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScRepresentativeSampleByCichemId(
        request: HazardSearchScRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<ScRepresentativeSampleSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchScRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc representative sample by CIChem id
     *
     * Returns sc representative sample records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScRepresentativeSampleByCichemIdAsResult(
        request: HazardSearchScRepresentativeSampleByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            ScRepresentativeSampleSearchResponse,
            HazardSearchScRepresentativeSampleByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScRepresentativeSampleSearchResponse>(),
            errorType = HazardSearchScRepresentativeSampleByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by CIChem id
     *
     * Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun hazardSearchScSummaryAssayListByCichemId(
        request: HazardSearchScSummaryAssayListByCichemIdRequest
    ): CompletableFuture<ScSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by CIChem id
     *
     * Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical
     * identifier (exact match).
     */
    fun hazardSearchScSummaryAssayListByCichemIdAsResult(
        request: HazardSearchScSummaryAssayListByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list id
     *
     * Returns sc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun hazardSearchScSummaryAssayListById(
        request: HazardSearchScSummaryAssayListByIdRequest
    ): CompletableFuture<ScSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list id
     *
     * Returns sc bioactivity summary by assay list records for the given invitrodb assay list
     * (collection) id (exact match).
     */
    fun hazardSearchScSummaryAssayListByIdAsResult(
        request: HazardSearchScSummaryAssayListByIdRequest
    ): CompletableFuture<
        ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}"
                ),
            templateParams = listOf(TemplateParam("assayListId", request.assayListId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list name
     *
     * Returns sc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun hazardSearchScSummaryAssayListByName(
        request: HazardSearchScSummaryAssayListByNameRequest
    ): CompletableFuture<ScSummaryAssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by assay list by assay list name
     *
     * Returns sc bioactivity summary by assay list records whose assay collection (list) name
     * contains the given value, using a case-insensitive partial match (ILIKE).
     */
    fun hazardSearchScSummaryAssayListByNameAsResult(
        request: HazardSearchScSummaryAssayListByNameRequest
    ): CompletableFuture<
        ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}"
                ),
            templateParams = listOf(TemplateParam("assayListName", request.assayListName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummaryAssayListSearchResponse>(),
            errorType = HazardSearchScSummaryAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by CIChem id
     *
     * Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScSummaryByCichemId(
        request: HazardSearchScSummaryByCichemIdRequest
    ): CompletableFuture<ScSummarySearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummarySearchResponse>(),
            errorType = HazardSearchScSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sc bioactivity summary by CIChem id
     *
     * Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchScSummaryByCichemIdAsResult(
        request: HazardSearchScSummaryByCichemIdRequest
    ): CompletableFuture<ApiResult<ScSummarySearchResponse, HazardSearchScSummaryByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ScSummarySearchResponse>(),
            errorType = HazardSearchScSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
