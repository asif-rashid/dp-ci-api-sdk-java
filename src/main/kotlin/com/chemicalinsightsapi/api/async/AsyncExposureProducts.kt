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
import com.chemicalinsightsapi.errors.ExposureBatchSearchProductCategoryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchProductCompositionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListProductCategoryError
import com.chemicalinsightsapi.errors.ExposureListProductCompositionError
import com.chemicalinsightsapi.errors.ExposureSearchProductCategoryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchProductCompositionByCichemIdError
import com.chemicalinsightsapi.models.ProductCategoryFullSearchResponse
import com.chemicalinsightsapi.models.ProductCategoryListResponse
import com.chemicalinsightsapi.models.ProductCategoryResponse
import com.chemicalinsightsapi.models.ProductCompositionFullSearchResponse
import com.chemicalinsightsapi.models.ProductCompositionListResponse
import com.chemicalinsightsapi.models.ProductCompositionResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchProductCategoryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchProductCompositionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListProductCategoryRequest
import com.chemicalinsightsapi.requests.ExposureListProductCompositionRequest
import com.chemicalinsightsapi.requests.ExposureSearchProductCategoryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchProductCompositionByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Product categories and product composition. */
class AsyncExposureProducts
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search product categories by cichem_id
     *
     * Returns product category records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchProductCategoryByCichemId(
        request: ExposureBatchSearchProductCategoryByCichemIdRequest
    ): CompletableFuture<ProductCategoryFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/product/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCategoryFullSearchResponse>(),
            errorType = ExposureBatchSearchProductCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search product categories by cichem_id
     *
     * Returns product category records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchProductCategoryByCichemIdAsResult(
        request: ExposureBatchSearchProductCategoryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            ProductCategoryFullSearchResponse,
            ExposureBatchSearchProductCategoryByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/product/category/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCategoryFullSearchResponse>(),
            errorType = ExposureBatchSearchProductCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search product compositions by cichem_id
     *
     * Returns product composition records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchProductCompositionByCichemId(
        request: ExposureBatchSearchProductCompositionByCichemIdRequest
    ): CompletableFuture<ProductCompositionFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/product/composition/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCompositionFullSearchResponse>(),
            errorType = ExposureBatchSearchProductCompositionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search product compositions by cichem_id
     *
     * Returns product composition records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchProductCompositionByCichemIdAsResult(
        request: ExposureBatchSearchProductCompositionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            ProductCompositionFullSearchResponse,
            ExposureBatchSearchProductCompositionByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/product/composition/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ProductCompositionFullSearchResponse>(),
            errorType = ExposureBatchSearchProductCompositionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List product category records
     *
     * Returns full product category records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductCategory(
        request: ExposureListProductCategoryRequest
    ): CompletableFuture<ProductCategoryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/product/category"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryListResponse>(),
            errorType = ExposureListProductCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List product category records
     *
     * Returns full product category records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductCategoryAsResult(
        request: ExposureListProductCategoryRequest
    ): CompletableFuture<ApiResult<ProductCategoryListResponse, ExposureListProductCategoryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/product/category"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryListResponse>(),
            errorType = ExposureListProductCategoryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List product composition records
     *
     * Returns full product composition records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductComposition(
        request: ExposureListProductCompositionRequest
    ): CompletableFuture<ProductCompositionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/product/composition"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionListResponse>(),
            errorType = ExposureListProductCompositionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List product composition records
     *
     * Returns full product composition records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListProductCompositionAsResult(
        request: ExposureListProductCompositionRequest
    ): CompletableFuture<
        ApiResult<ProductCompositionListResponse, ExposureListProductCompositionError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/product/composition"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionListResponse>(),
            errorType = ExposureListProductCompositionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search product categories by CIChem ID
     *
     * Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchProductCategoryByCichemId(
        request: ExposureSearchProductCategoryByCichemIdRequest
    ): CompletableFuture<ProductCategoryResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/product/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryResponse>(),
            errorType = ExposureSearchProductCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search product categories by CIChem ID
     *
     * Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchProductCategoryByCichemIdAsResult(
        request: ExposureSearchProductCategoryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ProductCategoryResponse, ExposureSearchProductCategoryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/product/category/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCategoryResponse>(),
            errorType = ExposureSearchProductCategoryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search product compositions by CIChem ID
     *
     * Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchProductCompositionByCichemId(
        request: ExposureSearchProductCompositionByCichemIdRequest
    ): CompletableFuture<ProductCompositionResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/product/composition/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionResponse>(),
            errorType = ExposureSearchProductCompositionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search product compositions by CIChem ID
     *
     * Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchProductCompositionByCichemIdAsResult(
        request: ExposureSearchProductCompositionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ProductCompositionResponse, ExposureSearchProductCompositionByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/product/composition/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ProductCompositionResponse>(),
            errorType = ExposureSearchProductCompositionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
