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
import com.chemicalinsightsapi.errors.ExposureBatchSearchInVitroTkByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListInVitroTkError
import com.chemicalinsightsapi.errors.ExposureSearchInVitroTkByCichemIdError
import com.chemicalinsightsapi.models.InVitroTkFullResponse
import com.chemicalinsightsapi.models.InVitroTkListResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchInVitroTkByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListInVitroTkRequest
import com.chemicalinsightsapi.requests.ExposureSearchInVitroTkByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** In vitro toxicokinetics data. */
class AsyncExposureInVitroTk
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple
     * Chemical Insights identifiers.
     */
    fun exposureBatchSearchInVitroTkByCichemId(
        request: ExposureBatchSearchInVitroTkByCichemIdRequest
    ): CompletableFuture<List<InVitroTkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/invitrotk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InVitroTkFullResponse>>(),
            errorType = ExposureBatchSearchInVitroTkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple
     * Chemical Insights identifiers.
     */
    fun exposureBatchSearchInVitroTkByCichemIdAsResult(
        request: ExposureBatchSearchInVitroTkByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<InVitroTkFullResponse>, ExposureBatchSearchInVitroTkByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/invitrotk/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<InVitroTkFullResponse>>(),
            errorType = ExposureBatchSearchInVitroTkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vitro TK records
     *
     * Returns full in vitro TK records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListInVitroTk(
        request: ExposureListInVitroTkRequest
    ): CompletableFuture<InVitroTkListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/invitrotk"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVitroTkListResponse>(),
            errorType = ExposureListInVitroTkError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vitro TK records
     *
     * Returns full in vitro TK records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListInVitroTkAsResult(
        request: ExposureListInVitroTkRequest
    ): CompletableFuture<ApiResult<InVitroTkListResponse, ExposureListInVitroTkError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/invitrotk"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<InVitroTkListResponse>(),
            errorType = ExposureListInVitroTkError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific
     * Chemical Insights identifier.
     */
    fun exposureSearchInVitroTkByCichemId(
        request: ExposureSearchInVitroTkByCichemIdRequest
    ): CompletableFuture<List<InVitroTkFullResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InVitroTkFullResponse>>(),
            errorType = ExposureSearchInVitroTkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vitro TK data by CiChem ID
     *
     * Returns in vitro measurements of toxicokinetic properties, including chemical-specific
     * intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific
     * Chemical Insights identifier.
     */
    fun exposureSearchInVitroTkByCichemIdAsResult(
        request: ExposureSearchInVitroTkByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<InVitroTkFullResponse>, ExposureSearchInVitroTkByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<InVitroTkFullResponse>>(),
            errorType = ExposureSearchInVitroTkByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
