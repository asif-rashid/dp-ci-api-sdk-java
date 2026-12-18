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
import com.chemicalinsightsapi.core.request.JsonRequest
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.HazardBatchSearchHtppCategoryByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchHtppFeatureByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchHtppPodByCichemIdError
import com.chemicalinsightsapi.errors.HazardListHtppCategoryError
import com.chemicalinsightsapi.errors.HazardListHtppFeatureError
import com.chemicalinsightsapi.errors.HazardListHtppPodError
import com.chemicalinsightsapi.errors.HazardSearchHtppCategoryByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchHtppFeatureByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchHtppPodByCichemIdError
import com.chemicalinsightsapi.models.HtppCategoryListResponse
import com.chemicalinsightsapi.models.HtppCategoryResponse
import com.chemicalinsightsapi.models.HtppFeatureListResponse
import com.chemicalinsightsapi.models.HtppPodListResponse
import com.chemicalinsightsapi.models.oneof.HtppFeatureProjectionResponse
import com.chemicalinsightsapi.models.oneof.HtppPodProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchHtppCategoryByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchHtppFeatureByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchHtppPodByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListHtppCategoryRequest
import com.chemicalinsightsapi.requests.HazardListHtppFeatureRequest
import com.chemicalinsightsapi.requests.HazardListHtppPodRequest
import com.chemicalinsightsapi.requests.HazardSearchHtppCategoryByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchHtppFeatureByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchHtppPodByCichemIdRequest

/** High-throughput phenotypic profiling (HTPP) category, feature and POD summaries. */
class HazardHtpp
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search HTPP category by cichem_id
     *
     * Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchHtppCategoryByCichemId(
        request: HazardBatchSearchHtppCategoryByCichemIdRequest
    ): List<HtppCategoryResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppCategoryResponse>>(),
            errorType = HazardBatchSearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTPP category by cichem_id
     *
     * Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchHtppCategoryByCichemIdAsResult(
        request: HazardBatchSearchHtppCategoryByCichemIdRequest
    ): ApiResult<List<HtppCategoryResponse>, HazardBatchSearchHtppCategoryByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppCategoryResponse>>(),
            errorType = HazardBatchSearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTPP feature by cichem_id
     *
     * Returns HTPP feature records for a batch of Chemical Insights Unique Chemical IDs. Supported
     * projections: detail (default), cipher-htpp-feature.
     */
    fun hazardBatchSearchHtppFeatureByCichemId(
        request: HazardBatchSearchHtppFeatureByCichemIdRequest
    ): List<HtppFeatureProjectionResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/feature/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppFeatureProjectionResponse>>(),
            errorType = HazardBatchSearchHtppFeatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTPP feature by cichem_id
     *
     * Returns HTPP feature records for a batch of Chemical Insights Unique Chemical IDs. Supported
     * projections: detail (default), cipher-htpp-feature.
     */
    fun hazardBatchSearchHtppFeatureByCichemIdAsResult(
        request: HazardBatchSearchHtppFeatureByCichemIdRequest
    ): ApiResult<List<HtppFeatureProjectionResponse>, HazardBatchSearchHtppFeatureByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/feature/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppFeatureProjectionResponse>>(),
            errorType = HazardBatchSearchHtppFeatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTPP POD by cichem_id
     *
     * Returns HTPP POD records for a batch of Chemical Insights Unique Chemical IDs. Supported
     * projections: detail (default), cipher-pod.
     */
    fun hazardBatchSearchHtppPodByCichemId(
        request: HazardBatchSearchHtppPodByCichemIdRequest
    ): List<HtppPodProjectionResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/pod/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppPodProjectionResponse>>(),
            errorType = HazardBatchSearchHtppPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTPP POD by cichem_id
     *
     * Returns HTPP POD records for a batch of Chemical Insights Unique Chemical IDs. Supported
     * projections: detail (default), cipher-pod.
     */
    fun hazardBatchSearchHtppPodByCichemIdAsResult(
        request: HazardBatchSearchHtppPodByCichemIdRequest
    ): ApiResult<List<HtppPodProjectionResponse>, HazardBatchSearchHtppPodByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/pod/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HtppPodProjectionResponse>>(),
            errorType = HazardBatchSearchHtppPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP category records
     *
     * Returns full HTPP category records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHtppCategory(request: HazardListHtppCategoryRequest): HtppCategoryListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/category"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppCategoryListResponse>(),
            errorType = HazardListHtppCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP category records
     *
     * Returns full HTPP category records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHtppCategoryAsResult(
        request: HazardListHtppCategoryRequest
    ): ApiResult<HtppCategoryListResponse, HazardListHtppCategoryError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/category"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppCategoryListResponse>(),
            errorType = HazardListHtppCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP feature records
     *
     * Returns full HTPP feature records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHtppFeature(request: HazardListHtppFeatureRequest): HtppFeatureListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/feature"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppFeatureListResponse>(),
            errorType = HazardListHtppFeatureError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP feature records
     *
     * Returns full HTPP feature records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size,
     * sort and projection are not supported.
     */
    fun hazardListHtppFeatureAsResult(
        request: HazardListHtppFeatureRequest
    ): ApiResult<HtppFeatureListResponse, HazardListHtppFeatureError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/feature"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppFeatureListResponse>(),
            errorType = HazardListHtppFeatureError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP POD records
     *
     * Returns full HTPP POD records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and
     * projection are not supported.
     */
    fun hazardListHtppPod(request: HazardListHtppPodRequest): HtppPodListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/hazard/profiling/htpp/pod"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppPodListResponse>(),
            errorType = HazardListHtppPodError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTPP POD records
     *
     * Returns full HTPP POD records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and
     * projection are not supported.
     */
    fun hazardListHtppPodAsResult(
        request: HazardListHtppPodRequest
    ): ApiResult<HtppPodListResponse, HazardListHtppPodError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/hazard/profiling/htpp/pod"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HtppPodListResponse>(),
            errorType = HazardListHtppPodError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP category by cichem_id
     *
     * Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHtppCategoryByCichemId(
        request: HazardSearchHtppCategoryByCichemIdRequest
    ): List<HtppCategoryResponse> =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppCategoryResponse>>(),
            errorType = HazardSearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP category by cichem_id
     *
     * Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHtppCategoryByCichemIdAsResult(
        request: HazardSearchHtppCategoryByCichemIdRequest
    ): ApiResult<List<HtppCategoryResponse>, HazardSearchHtppCategoryByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppCategoryResponse>>(),
            errorType = HazardSearchHtppCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP feature by cichem_id
     *
     * Returns HTPP feature records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHtppFeatureByCichemId(
        request: HazardSearchHtppFeatureByCichemIdRequest
    ): List<HtppFeatureProjectionResponse> =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/feature/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppFeatureProjectionResponse>>(),
            errorType = HazardSearchHtppFeatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP feature by cichem_id
     *
     * Returns HTPP feature records for one Chemical Insights Unique Chemical ID. Empty matches
     * return empty list.
     */
    fun hazardSearchHtppFeatureByCichemIdAsResult(
        request: HazardSearchHtppFeatureByCichemIdRequest
    ): ApiResult<List<HtppFeatureProjectionResponse>, HazardSearchHtppFeatureByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/feature/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppFeatureProjectionResponse>>(),
            errorType = HazardSearchHtppFeatureByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP POD by cichem_id
     *
     * Returns HTPP POD records for one Chemical Insights Unique Chemical ID. Empty matches return
     * empty list.
     */
    fun hazardSearchHtppPodByCichemId(
        request: HazardSearchHtppPodByCichemIdRequest
    ): List<HtppPodProjectionResponse> =
        rawClient.execute(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/pod/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppPodProjectionResponse>>(),
            errorType = HazardSearchHtppPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTPP POD by cichem_id
     *
     * Returns HTPP POD records for one Chemical Insights Unique Chemical ID. Empty matches return
     * empty list.
     */
    fun hazardSearchHtppPodByCichemIdAsResult(
        request: HazardSearchHtppPodByCichemIdRequest
    ): ApiResult<List<HtppPodProjectionResponse>, HazardSearchHtppPodByCichemIdError> =
        rawClient.executeResult(
            urlTemplate =
                server.default_("/hazard/profiling/htpp/pod/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HtppPodProjectionResponse>>(),
            errorType = HazardSearchHtppPodByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
