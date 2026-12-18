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
import com.chemicalinsightsapi.errors.ExposureListFunctionCategoryDefinitionError
import com.chemicalinsightsapi.errors.ExposureListListPresenceKeywordDefinitionError
import com.chemicalinsightsapi.errors.ExposureListPucDefinitionError
import com.chemicalinsightsapi.errors.ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError
import com.chemicalinsightsapi.errors.ExposureSearchListPresenceKeywordDefinitionByKeywordError
import com.chemicalinsightsapi.errors.ExposureSearchPucDefinitionByPucShortError
import com.chemicalinsightsapi.models.FunctionCategoryDefinitionDetailSearchResponse
import com.chemicalinsightsapi.models.FunctionCategoryDefinitionListResponse
import com.chemicalinsightsapi.models.ListPresenceKeywordDefinitionDetailSearchResponse
import com.chemicalinsightsapi.models.ListPresenceKeywordDefinitionListResponse
import com.chemicalinsightsapi.models.PucDefinitionDetailSearchResponse
import com.chemicalinsightsapi.models.PucDefinitionListResponse
import com.chemicalinsightsapi.requests.ExposureListFunctionCategoryDefinitionRequest
import com.chemicalinsightsapi.requests.ExposureListListPresenceKeywordDefinitionRequest
import com.chemicalinsightsapi.requests.ExposureListPucDefinitionRequest
import com.chemicalinsightsapi.requests.ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest
import com.chemicalinsightsapi.requests.ExposureSearchListPresenceKeywordDefinitionByKeywordRequest
import com.chemicalinsightsapi.requests.ExposureSearchPucDefinitionByPucShortRequest
import java.util.concurrent.CompletableFuture

/** Definitions for function categories, list presence keywords and product use categories (PUC). */
class AsyncExposureUseDefinitions
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List function category definitions
     *
     * Returns function category definition records ordered by id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListFunctionCategoryDefinition(
        request: ExposureListFunctionCategoryDefinitionRequest
    ): CompletableFuture<FunctionCategoryDefinitionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/functional/category-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionListResponse>(),
            errorType = ExposureListFunctionCategoryDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List function category definitions
     *
     * Returns function category definition records ordered by id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListFunctionCategoryDefinitionAsResult(
        request: ExposureListFunctionCategoryDefinitionRequest
    ): CompletableFuture<
        ApiResult<
            FunctionCategoryDefinitionListResponse,
            ExposureListFunctionCategoryDefinitionError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/functional/category-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionListResponse>(),
            errorType = ExposureListFunctionCategoryDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List list presence keyword definitions
     *
     * Returns list presence keyword definitions records ordered by id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListListPresenceKeywordDefinition(
        request: ExposureListListPresenceKeywordDefinitionRequest
    ): CompletableFuture<ListPresenceKeywordDefinitionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/keyword-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionListResponse>(),
            errorType = ExposureListListPresenceKeywordDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List list presence keyword definitions
     *
     * Returns list presence keyword definitions records ordered by id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListListPresenceKeywordDefinitionAsResult(
        request: ExposureListListPresenceKeywordDefinitionRequest
    ): CompletableFuture<
        ApiResult<
            ListPresenceKeywordDefinitionListResponse,
            ExposureListListPresenceKeywordDefinitionError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/keyword-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionListResponse>(),
            errorType = ExposureListListPresenceKeywordDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List PUC definitions
     *
     * Returns PUC definitions records ordered by id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun exposureListPucDefinition(
        request: ExposureListPucDefinitionRequest
    ): CompletableFuture<PucDefinitionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/puc-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionListResponse>(),
            errorType = ExposureListPucDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List PUC definitions
     *
     * Returns PUC definitions records ordered by id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun exposureListPucDefinitionAsResult(
        request: ExposureListPucDefinitionRequest
    ): CompletableFuture<ApiResult<PucDefinitionListResponse, ExposureListPucDefinitionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/puc-definitions"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionListResponse>(),
            errorType = ExposureListPucDefinitionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search function category definitions by function category
     *
     * Returns function category definition records for a given function category value.
     */
    fun exposureSearchFunctionCategoryDefinitionByFunctionCategory(
        request: ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest
    ): CompletableFuture<FunctionCategoryDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}"
                ),
            templateParams = listOf(TemplateParam("functionCategory", request.functionCategory)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search function category definitions by function category
     *
     * Returns function category definition records for a given function category value.
     */
    fun exposureSearchFunctionCategoryDefinitionByFunctionCategoryAsResult(
        request: ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest
    ): CompletableFuture<
        ApiResult<
            FunctionCategoryDefinitionDetailSearchResponse,
            ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}"
                ),
            templateParams = listOf(TemplateParam("functionCategory", request.functionCategory)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<FunctionCategoryDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search list presence keyword definitions by keyword
     *
     * Returns list presence keyword definition records for a given list presence keyword value
     * (exact match).
     */
    fun exposureSearchListPresenceKeywordDefinitionByKeyword(
        request: ExposureSearchListPresenceKeywordDefinitionByKeywordRequest
    ): CompletableFuture<ListPresenceKeywordDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}"
                ),
            templateParams = listOf(TemplateParam("keyword", request.keyword)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchListPresenceKeywordDefinitionByKeywordError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search list presence keyword definitions by keyword
     *
     * Returns list presence keyword definition records for a given list presence keyword value
     * (exact match).
     */
    fun exposureSearchListPresenceKeywordDefinitionByKeywordAsResult(
        request: ExposureSearchListPresenceKeywordDefinitionByKeywordRequest
    ): CompletableFuture<
        ApiResult<
            ListPresenceKeywordDefinitionDetailSearchResponse,
            ExposureSearchListPresenceKeywordDefinitionByKeywordError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}"
                ),
            templateParams = listOf(TemplateParam("keyword", request.keyword)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceKeywordDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchListPresenceKeywordDefinitionByKeywordError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search PUC definitions by short name
     *
     * Returns PUC definition records for a given PUC short name value (exact match, uses index).
     */
    fun exposureSearchPucDefinitionByPucShort(
        request: ExposureSearchPucDefinitionByPucShortRequest
    ): CompletableFuture<PucDefinitionDetailSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/puc-definitions/search/by-puc-short/{pucShort}"),
            templateParams = listOf(TemplateParam("pucShort", request.pucShort)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchPucDefinitionByPucShortError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search PUC definitions by short name
     *
     * Returns PUC definition records for a given PUC short name value (exact match, uses index).
     */
    fun exposureSearchPucDefinitionByPucShortAsResult(
        request: ExposureSearchPucDefinitionByPucShortRequest
    ): CompletableFuture<
        ApiResult<PucDefinitionDetailSearchResponse, ExposureSearchPucDefinitionByPucShortError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/puc-definitions/search/by-puc-short/{pucShort}"),
            templateParams = listOf(TemplateParam("pucShort", request.pucShort)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PucDefinitionDetailSearchResponse>(),
            errorType = ExposureSearchPucDefinitionByPucShortError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
