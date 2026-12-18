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
import com.chemicalinsightsapi.errors.ExposureBatchSearchHttkByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListHttkError
import com.chemicalinsightsapi.errors.ExposureSearchHttkByCichemIdError
import com.chemicalinsightsapi.models.HttkFullResponse
import com.chemicalinsightsapi.models.HttkListResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchHttkByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListHttkRequest
import com.chemicalinsightsapi.requests.ExposureSearchHttkByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** High-throughput toxicokinetics (HTTK) data. */
class AsyncExposureHttk
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for multiple Chemical Insights identifiers.
     */
    fun exposureBatchSearchHttkByCichemId(
        request: ExposureBatchSearchHttkByCichemIdRequest
    ): CompletableFuture<List<HttkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = ExposureBatchSearchHttkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for multiple Chemical Insights identifiers.
     */
    fun exposureBatchSearchHttkByCichemIdAsResult(
        request: ExposureBatchSearchHttkByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<HttkFullResponse>, ExposureBatchSearchHttkByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = ExposureBatchSearchHttkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTK records
     *
     * Returns full HTTK records ordered by cichem_id and id. total is the page size. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListHttk(request: ExposureListHttkRequest): CompletableFuture<HttkListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/httk"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttkListResponse>(),
            errorType = ExposureListHttkError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List HTTK records
     *
     * Returns full HTTK records ordered by cichem_id and id. total is the page size. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListHttkAsResult(
        request: ExposureListHttkRequest
    ): CompletableFuture<ApiResult<HttkListResponse, ExposureListHttkError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/httk"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<HttkListResponse>(),
            errorType = ExposureListHttkError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for a specific Chemical Insights identifier.
     */
    fun exposureSearchHttkByCichemId(
        request: ExposureSearchHttkByCichemIdRequest
    ): CompletableFuture<List<HttkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = ExposureSearchHttkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search HTTK data by CiChem ID
     *
     * Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life
     * and total clearance, for a specific Chemical Insights identifier.
     */
    fun exposureSearchHttkByCichemIdAsResult(
        request: ExposureSearchHttkByCichemIdRequest
    ): CompletableFuture<ApiResult<List<HttkFullResponse>, ExposureSearchHttkByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/httk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkFullResponse>>(),
            errorType = ExposureSearchHttkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
