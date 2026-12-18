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
import com.chemicalinsightsapi.errors.HazardBatchSearchHttrPodByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchHttrSignatureByCichemIdError
import com.chemicalinsightsapi.errors.HazardListHttrPodError
import com.chemicalinsightsapi.errors.HazardListHttrSignatureError
import com.chemicalinsightsapi.errors.HazardSearchHttrPodByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchHttrSignatureByCichemIdError
import com.chemicalinsightsapi.models.HttrPodListResponse
import com.chemicalinsightsapi.models.HttrSignatureListResponse
import com.chemicalinsightsapi.models.oneof.HttrPodProjectionResponse
import com.chemicalinsightsapi.models.oneof.HttrSignatureProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchHttrPodByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchHttrSignatureByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListHttrPodRequest
import com.chemicalinsightsapi.requests.HazardListHttrSignatureRequest
import com.chemicalinsightsapi.requests.HazardSearchHttrPodByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchHttrSignatureByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** High-throughput transcriptomics (HTTR) POD and signature summaries. */
class AsyncHazardHttr
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search HTTR POD by cichem_id
     *
     * Returns HTTR POD records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchHttrPodByCichemId(
        request: HazardBatchSearchHttrPodByCichemIdRequest
    ): CompletableFuture<List<HttrPodProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/pod/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttrPodProjectionResponse>>(),
            errorType = HazardBatchSearchHttrPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTTR POD by cichem_id
     *
     * Returns HTTR POD records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchHttrPodByCichemIdAsResult(
        request: HazardBatchSearchHttrPodByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HttrPodProjectionResponse>, HazardBatchSearchHttrPodByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/pod/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttrPodProjectionResponse>>(),
            errorType = HazardBatchSearchHttrPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTTR signature by cichem_id
     *
     * Returns HTTR signature records for a batch of Chemical Insights Unique Chemical IDs. The
     * 'cipher-httr-signature' projection returns a wrapper with signatures and celltype nodes.
     */
    fun hazardBatchSearchHttrSignatureByCichemId(
        request: HazardBatchSearchHttrSignatureByCichemIdRequest
    ): CompletableFuture<List<HttrSignatureProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/signature/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttrSignatureProjectionResponse>>(),
            errorType = HazardBatchSearchHttrSignatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTTR signature by cichem_id
     *
     * Returns HTTR signature records for a batch of Chemical Insights Unique Chemical IDs. The
     * 'cipher-httr-signature' projection returns a wrapper with signatures and celltype nodes.
     */
    fun hazardBatchSearchHttrSignatureByCichemIdAsResult(
        request: HazardBatchSearchHttrSignatureByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<HttrSignatureProjectionResponse>,
            HazardBatchSearchHttrSignatureByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/signature/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttrSignatureProjectionResponse>>(),
            errorType = HazardBatchSearchHttrSignatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTR POD records
     *
     * Returns full HTTR POD records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and
     * projection are not supported.
     */
    fun hazardListHttrPod(
        request: HazardListHttrPodRequest
    ): CompletableFuture<HttrPodListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/pod"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttrPodListResponse>(),
            errorType = HazardListHttrPodError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTR POD records
     *
     * Returns full HTTR POD records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and
     * projection are not supported.
     */
    fun hazardListHttrPodAsResult(
        request: HazardListHttrPodRequest
    ): CompletableFuture<ApiResult<HttrPodListResponse, HazardListHttrPodError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/pod"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttrPodListResponse>(),
            errorType = HazardListHttrPodError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTR signature records
     *
     * Returns full HTTR signature records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHttrSignature(
        request: HazardListHttrSignatureRequest
    ): CompletableFuture<HttrSignatureListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/signature"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttrSignatureListResponse>(),
            errorType = HazardListHttrSignatureError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTR signature records
     *
     * Returns full HTTR signature records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHttrSignatureAsResult(
        request: HazardListHttrSignatureRequest
    ): CompletableFuture<ApiResult<HttrSignatureListResponse, HazardListHttrSignatureError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/profiling/httr/signature"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttrSignatureListResponse>(),
            errorType = HazardListHttrSignatureError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTR POD by cichem_id
     *
     * Returns HTTR POD records for one Chemical Insights Unique Chemical ID. Empty matches return
     * empty list.
     */
    fun hazardSearchHttrPodByCichemId(
        request: HazardSearchHttrPodByCichemIdRequest
    ): CompletableFuture<List<HttrPodProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/profiling/httr/pod/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttrPodProjectionResponse>>(),
            errorType = HazardSearchHttrPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTR POD by cichem_id
     *
     * Returns HTTR POD records for one Chemical Insights Unique Chemical ID. Empty matches return
     * empty list.
     */
    fun hazardSearchHttrPodByCichemIdAsResult(
        request: HazardSearchHttrPodByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HttrPodProjectionResponse>, HazardSearchHttrPodByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/profiling/httr/pod/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttrPodProjectionResponse>>(),
            errorType = HazardSearchHttrPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTR signature by cichem_id
     *
     * Returns HTTR signature records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHttrSignatureByCichemId(
        request: HazardSearchHttrSignatureByCichemIdRequest
    ): CompletableFuture<List<HttrSignatureProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/profiling/httr/signature/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttrSignatureProjectionResponse>>(),
            errorType = HazardSearchHttrSignatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTR signature by cichem_id
     *
     * Returns HTTR signature records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHttrSignatureByCichemIdAsResult(
        request: HazardSearchHttrSignatureByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HttrSignatureProjectionResponse>, HazardSearchHttrSignatureByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/profiling/httr/signature/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttrSignatureProjectionResponse>>(),
            errorType = HazardSearchHttrSignatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
