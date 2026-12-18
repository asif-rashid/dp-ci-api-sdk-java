package com.chemicalinsightsapi.api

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
import com.chemicalinsightsapi.errors.HazardListBioactivityAssayListError
import com.chemicalinsightsapi.errors.HazardListBioactivityError
import com.chemicalinsightsapi.errors.HazardListBioactivitySummaryAssayListError
import com.chemicalinsightsapi.errors.HazardListBioactivitySummaryError
import com.chemicalinsightsapi.errors.HazardListMinimumBioactivityError
import com.chemicalinsightsapi.errors.HazardSearchBioactivityAssayListByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchBioactivityByAeidError
import com.chemicalinsightsapi.errors.HazardSearchBioactivityByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchBioactivitySummaryAssayListByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchBioactivitySummaryByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchMinimumBioactivityByCichemIdError
import com.chemicalinsightsapi.models.BioactivityAssayListListResponse
import com.chemicalinsightsapi.models.BioactivityListResponse
import com.chemicalinsightsapi.models.BioactivitySearchResponse
import com.chemicalinsightsapi.models.BioactivitySummaryAssayListListResponse
import com.chemicalinsightsapi.models.BioactivitySummaryListResponse
import com.chemicalinsightsapi.models.MinimumBioactivityListResponse
import com.chemicalinsightsapi.models.MinimumBioactivitySearchResponse
import com.chemicalinsightsapi.models.oneof.BioactivityAssayListProjectionResponse
import com.chemicalinsightsapi.models.oneof.BioactivityProjectionResponse
import com.chemicalinsightsapi.models.oneof.BioactivitySummaryAssayListProjectionResponse
import com.chemicalinsightsapi.models.oneof.BioactivitySummaryProjectionResponse
import com.chemicalinsightsapi.requests.HazardListBioactivityAssayListRequest
import com.chemicalinsightsapi.requests.HazardListBioactivityRequest
import com.chemicalinsightsapi.requests.HazardListBioactivitySummaryAssayListRequest
import com.chemicalinsightsapi.requests.HazardListBioactivitySummaryRequest
import com.chemicalinsightsapi.requests.HazardListMinimumBioactivityRequest
import com.chemicalinsightsapi.requests.HazardSearchBioactivityAssayListByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchBioactivityByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchBioactivityByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchBioactivitySummaryAssayListByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchBioactivitySummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchMinimumBioactivityByCichemIdRequest

/** Targeted assay bioactivity, summaries and minimum bioactivity. */
class HazardAssayBioactivity
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List Bioactivity records
     *
     * Returns full Bioactivity records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivity(request: HazardListBioactivityRequest): BioactivityListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityListResponse>(),
            errorType = HazardListBioactivityError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity records
     *
     * Returns full Bioactivity records ordered by cichem_id and id, using keyset pagination. total
     * is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or
     * repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivityAsResult(
        request: HazardListBioactivityRequest
    ): ApiResult<BioactivityListResponse, HazardListBioactivityError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityListResponse>(),
            errorType = HazardListBioactivityError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity By Assay List records
     *
     * Returns full Bioactivity By Assay List records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivityAssayList(
        request: HazardListBioactivityAssayListRequest
    ): BioactivityAssayListListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityAssayListListResponse>(),
            errorType = HazardListBioactivityAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity By Assay List records
     *
     * Returns full Bioactivity By Assay List records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivityAssayListAsResult(
        request: HazardListBioactivityAssayListRequest
    ): ApiResult<BioactivityAssayListListResponse, HazardListBioactivityAssayListError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityAssayListListResponse>(),
            errorType = HazardListBioactivityAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity Summary records
     *
     * Returns full Bioactivity Summary records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivitySummary(
        request: HazardListBioactivitySummaryRequest
    ): BioactivitySummaryListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryListResponse>(),
            errorType = HazardListBioactivitySummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity Summary records
     *
     * Returns full Bioactivity Summary records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivitySummaryAsResult(
        request: HazardListBioactivitySummaryRequest
    ): ApiResult<BioactivitySummaryListResponse, HazardListBioactivitySummaryError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryListResponse>(),
            errorType = HazardListBioactivitySummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity Summary By Assay List records
     *
     * Returns full Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivitySummaryAssayList(
        request: HazardListBioactivitySummaryAssayListRequest
    ): BioactivitySummaryAssayListListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryAssayListListResponse>(),
            errorType = HazardListBioactivitySummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Bioactivity Summary By Assay List records
     *
     * Returns full Bioactivity Summary By Assay List records ordered by cichem_id and id, using
     * keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes
     * can cause omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListBioactivitySummaryAssayListAsResult(
        request: HazardListBioactivitySummaryAssayListRequest
    ): ApiResult<
        BioactivitySummaryAssayListListResponse,
        HazardListBioactivitySummaryAssayListError,
    > =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/summary/assay-list"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryAssayListListResponse>(),
            errorType = HazardListBioactivitySummaryAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Minimum Bioactivity records
     *
     * Returns full Minimum Bioactivity records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMinimumBioactivity(
        request: HazardListMinimumBioactivityRequest
    ): MinimumBioactivityListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/minimum"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivityListResponse>(),
            errorType = HazardListMinimumBioactivityError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Minimum Bioactivity records
     *
     * Returns full Minimum Bioactivity records ordered by cichem_id and id, using keyset
     * pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause
     * omissions or repeats. page, size, sort and projection are not supported.
     */
    fun hazardListMinimumBioactivityAsResult(
        request: HazardListMinimumBioactivityRequest
    ): ApiResult<MinimumBioactivityListResponse, HazardListMinimumBioactivityError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/targeted-assays/bioactivity/minimum"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivityListResponse>(),
            errorType = HazardListMinimumBioactivityError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity-by-assay-list by CIChem id
     *
     * Returns bioactivity-by-assay-list records for the given CIChem checksum chemical identifier.
     * Use the 'projection' parameter to select 'detail' (default, all columns),
     * 'cipher-potency-assay-list' (compact AC50/cytotoxicity potency by assay list, representative
     * high-confidence active hits only), or 'cipher-potency-tissue' (same, grouped by tissue).
     */
    fun hazardSearchBioactivityAssayListByCichemId(
        request: HazardSearchBioactivityAssayListByCichemIdRequest
    ): BioactivityAssayListProjectionResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityAssayListProjectionResponse>(),
            errorType = HazardSearchBioactivityAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity-by-assay-list by CIChem id
     *
     * Returns bioactivity-by-assay-list records for the given CIChem checksum chemical identifier.
     * Use the 'projection' parameter to select 'detail' (default, all columns),
     * 'cipher-potency-assay-list' (compact AC50/cytotoxicity potency by assay list, representative
     * high-confidence active hits only), or 'cipher-potency-tissue' (same, grouped by tissue).
     */
    fun hazardSearchBioactivityAssayListByCichemIdAsResult(
        request: HazardSearchBioactivityAssayListByCichemIdRequest
    ): ApiResult<
        BioactivityAssayListProjectionResponse,
        HazardSearchBioactivityAssayListByCichemIdError,
    > =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityAssayListProjectionResponse>(),
            errorType = HazardSearchBioactivityAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity by aeid
     *
     * Returns bioactivity records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchBioactivityByAeid(
        request: HazardSearchBioactivityByAeidRequest
    ): BioactivitySearchResponse =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySearchResponse>(),
            errorType = HazardSearchBioactivityByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity by aeid
     *
     * Returns bioactivity records for the given invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchBioactivityByAeidAsResult(
        request: HazardSearchBioactivityByAeidRequest
    ): ApiResult<BioactivitySearchResponse, HazardSearchBioactivityByAeidError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySearchResponse>(),
            errorType = HazardSearchBioactivityByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity by CIChem id
     *
     * Returns bioactivity records for the given CIChem checksum chemical identifier. Use the
     * 'projection' parameter to select 'detail' (default, all columns) or 'cipher-potency-details'
     * (compact potency/cytotoxicity/assay-annotation view).
     */
    fun hazardSearchBioactivityByCichemId(
        request: HazardSearchBioactivityByCichemIdRequest
    ): BioactivityProjectionResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityProjectionResponse>(),
            errorType = HazardSearchBioactivityByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity by CIChem id
     *
     * Returns bioactivity records for the given CIChem checksum chemical identifier. Use the
     * 'projection' parameter to select 'detail' (default, all columns) or 'cipher-potency-details'
     * (compact potency/cytotoxicity/assay-annotation view).
     */
    fun hazardSearchBioactivityByCichemIdAsResult(
        request: HazardSearchBioactivityByCichemIdRequest
    ): ApiResult<BioactivityProjectionResponse, HazardSearchBioactivityByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivityProjectionResponse>(),
            errorType = HazardSearchBioactivityByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity-summary-by-assay-list by CIChem id
     *
     * Returns bioactivity-summary-by-assay-list records for the given CIChem checksum chemical
     * identifier. Supports the `cipher-lst-cov-histo` (assay-list screening coverage) and
     * `cipher-lst-active-histo` (assay-list active endpoint counts) projections.
     */
    fun hazardSearchBioactivitySummaryAssayListByCichemId(
        request: HazardSearchBioactivitySummaryAssayListByCichemIdRequest
    ): BioactivitySummaryAssayListProjectionResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryAssayListProjectionResponse>(),
            errorType = HazardSearchBioactivitySummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity-summary-by-assay-list by CIChem id
     *
     * Returns bioactivity-summary-by-assay-list records for the given CIChem checksum chemical
     * identifier. Supports the `cipher-lst-cov-histo` (assay-list screening coverage) and
     * `cipher-lst-active-histo` (assay-list active endpoint counts) projections.
     */
    fun hazardSearchBioactivitySummaryAssayListByCichemIdAsResult(
        request: HazardSearchBioactivitySummaryAssayListByCichemIdRequest
    ): ApiResult<
        BioactivitySummaryAssayListProjectionResponse,
        HazardSearchBioactivitySummaryAssayListByCichemIdError,
    > =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/summary/assay-list/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryAssayListProjectionResponse>(),
            errorType = HazardSearchBioactivitySummaryAssayListByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity summary by CIChem id
     *
     * Returns bioactivity summary records for the given CIChem checksum chemical identifier.
     * Supports 'detail' (default, all columns), 'cipher-ta-exec-sum' (compact executive summary),
     * and 'cipher-assay-summary' (chemistry-enriched summary for the Cipher UI) projections.
     */
    fun hazardSearchBioactivitySummaryByCichemId(
        request: HazardSearchBioactivitySummaryByCichemIdRequest
    ): BioactivitySummaryProjectionResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryProjectionResponse>(),
            errorType = HazardSearchBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search bioactivity summary by CIChem id
     *
     * Returns bioactivity summary records for the given CIChem checksum chemical identifier.
     * Supports 'detail' (default, all columns), 'cipher-ta-exec-sum' (compact executive summary),
     * and 'cipher-assay-summary' (chemistry-enriched summary for the Cipher UI) projections.
     */
    fun hazardSearchBioactivitySummaryByCichemIdAsResult(
        request: HazardSearchBioactivitySummaryByCichemIdRequest
    ): ApiResult<
        BioactivitySummaryProjectionResponse,
        HazardSearchBioactivitySummaryByCichemIdError,
    > =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/summary/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BioactivitySummaryProjectionResponse>(),
            errorType = HazardSearchBioactivitySummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search minimum bioactivity by CIChem id
     *
     * Returns minimum bioactivity records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMinimumBioactivityByCichemId(
        request: HazardSearchMinimumBioactivityByCichemIdRequest
    ): MinimumBioactivitySearchResponse =
        rawClient.execute(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivitySearchResponse>(),
            errorType = HazardSearchMinimumBioactivityByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search minimum bioactivity by CIChem id
     *
     * Returns minimum bioactivity records for the given CIChem checksum chemical identifier.
     */
    fun hazardSearchMinimumBioactivityByCichemIdAsResult(
        request: HazardSearchMinimumBioactivityByCichemIdRequest
    ): ApiResult<MinimumBioactivitySearchResponse, HazardSearchMinimumBioactivityByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<MinimumBioactivitySearchResponse>(),
            errorType = HazardSearchMinimumBioactivityByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
