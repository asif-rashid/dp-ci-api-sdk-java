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
import com.chemicalinsightsapi.errors.ExposureBatchSearchIviveByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchIviveChemicalByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListIviveChemicalError
import com.chemicalinsightsapi.errors.ExposureListIviveError
import com.chemicalinsightsapi.errors.ExposureSearchIviveByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchIviveChemicalByCichemIdError
import com.chemicalinsightsapi.models.IviveChemicalListResponse
import com.chemicalinsightsapi.models.IviveFullResponse
import com.chemicalinsightsapi.models.IviveListResponse
import com.chemicalinsightsapi.models.oneof.IviveChemicalProjectionResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchIviveByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchIviveChemicalByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListIviveChemicalRequest
import com.chemicalinsightsapi.requests.ExposureListIviveRequest
import com.chemicalinsightsapi.requests.ExposureSearchIviveByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchIviveChemicalByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** In vitro to in vivo extrapolation (IVIVE) chemicals and results. */
class AsyncExposureIvive
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun exposureBatchSearchIviveByCichemId(
        request: ExposureBatchSearchIviveByCichemIdRequest
    ): CompletableFuture<List<IviveFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = ExposureBatchSearchIviveByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun exposureBatchSearchIviveByCichemIdAsResult(
        request: ExposureBatchSearchIviveByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<IviveFullResponse>, ExposureBatchSearchIviveByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = ExposureBatchSearchIviveByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search IVIVE chemicals by cichem_id values
     *
     * Returns physico-chemical property records matching the provided Chemical Insights
     * identifiers. Supports detail (default) and cipher-ivive-chemicals projections, selected by
     * the projection query parameter. The cipher-ivive-chemicals projection uses property-specific
     * ordering. This dataset is intended to be replaced with the ROCprop API.
     */
    fun exposureBatchSearchIviveChemicalByCichemId(
        request: ExposureBatchSearchIviveChemicalByCichemIdRequest
    ): CompletableFuture<List<IviveChemicalProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/chemicals/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveChemicalProjectionResponse>>(),
            errorType = ExposureBatchSearchIviveChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search IVIVE chemicals by cichem_id values
     *
     * Returns physico-chemical property records matching the provided Chemical Insights
     * identifiers. Supports detail (default) and cipher-ivive-chemicals projections, selected by
     * the projection query parameter. The cipher-ivive-chemicals projection uses property-specific
     * ordering. This dataset is intended to be replaced with the ROCprop API.
     */
    fun exposureBatchSearchIviveChemicalByCichemIdAsResult(
        request: ExposureBatchSearchIviveChemicalByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<IviveChemicalProjectionResponse>,
            ExposureBatchSearchIviveChemicalByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/chemicals/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveChemicalProjectionResponse>>(),
            errorType = ExposureBatchSearchIviveChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List IVIVE records
     *
     * Returns full IVIVE records ordered by cichem_id and id. total is the page size. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIvive(request: ExposureListIviveRequest): CompletableFuture<IviveListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveListResponse>(),
            errorType = ExposureListIviveError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List IVIVE records
     *
     * Returns full IVIVE records ordered by cichem_id and id. total is the page size. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIviveAsResult(
        request: ExposureListIviveRequest
    ): CompletableFuture<ApiResult<IviveListResponse, ExposureListIviveError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveListResponse>(),
            errorType = ExposureListIviveError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List IVIVE chemical property records
     *
     * Returns full IVIVE chemical property records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListIviveChemical(
        request: ExposureListIviveChemicalRequest
    ): CompletableFuture<IviveChemicalListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveChemicalListResponse>(),
            errorType = ExposureListIviveChemicalError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List IVIVE chemical property records
     *
     * Returns full IVIVE chemical property records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun exposureListIviveChemicalAsResult(
        request: ExposureListIviveChemicalRequest
    ): CompletableFuture<ApiResult<IviveChemicalListResponse, ExposureListIviveChemicalError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveChemicalListResponse>(),
            errorType = ExposureListIviveChemicalError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun exposureSearchIviveByCichemId(
        request: ExposureSearchIviveByCichemIdRequest
    ): CompletableFuture<List<IviveFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = ExposureSearchIviveByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search IVIVE data by CiChem ID
     *
     * Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These
     * factors convert in vitro bioactive concentrations into administered equivalent doses.
     */
    fun exposureSearchIviveByCichemIdAsResult(
        request: ExposureSearchIviveByCichemIdRequest
    ): CompletableFuture<ApiResult<List<IviveFullResponse>, ExposureSearchIviveByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveFullResponse>>(),
            errorType = ExposureSearchIviveByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search IVIVE chemicals by cichem_id
     *
     * Returns physico-chemical property records matching the specified Chemical Insights
     * identifier. Supports detail (default) and cipher-ivive-chemicals projections. This dataset is
     * intended to be replaced with the ROCprop API.
     */
    fun exposureSearchIviveChemicalByCichemId(
        request: ExposureSearchIviveChemicalByCichemIdRequest
    ): CompletableFuture<List<IviveChemicalProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/ivive/chemicals/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveChemicalProjectionResponse>>(),
            errorType = ExposureSearchIviveChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search IVIVE chemicals by cichem_id
     *
     * Returns physico-chemical property records matching the specified Chemical Insights
     * identifier. Supports detail (default) and cipher-ivive-chemicals projections. This dataset is
     * intended to be replaced with the ROCprop API.
     */
    fun exposureSearchIviveChemicalByCichemIdAsResult(
        request: ExposureSearchIviveChemicalByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<IviveChemicalProjectionResponse>, ExposureSearchIviveChemicalByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/ivive/chemicals/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveChemicalProjectionResponse>>(),
            errorType = ExposureSearchIviveChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
