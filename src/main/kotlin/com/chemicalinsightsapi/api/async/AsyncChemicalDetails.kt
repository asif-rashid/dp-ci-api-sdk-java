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
import com.chemicalinsightsapi.errors.ChemicalBatchSearchDetailByCichemIdError
import com.chemicalinsightsapi.errors.ChemicalListDetailError
import com.chemicalinsightsapi.errors.ChemicalSearchDetailByCichemIdError
import com.chemicalinsightsapi.models.ChemicalDetailListResponse
import com.chemicalinsightsapi.models.ChemicalDetailLookupResponse
import com.chemicalinsightsapi.requests.ChemicalBatchSearchDetailByCichemIdRequest
import com.chemicalinsightsapi.requests.ChemicalListDetailRequest
import com.chemicalinsightsapi.requests.ChemicalSearchDetailByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical details lookup by identifier. */
class AsyncChemicalDetails
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /** Batch search chemical details by cichem ids */
    fun chemicalBatchSearchDetailByCichemId(
        request: ChemicalBatchSearchDetailByCichemIdRequest
    ): CompletableFuture<ChemicalDetailLookupResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/details/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalDetailLookupResponse>(),
            errorType = ChemicalBatchSearchDetailByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /** Batch search chemical details by cichem ids */
    fun chemicalBatchSearchDetailByCichemIdAsResult(
        request: ChemicalBatchSearchDetailByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ChemicalDetailLookupResponse, ChemicalBatchSearchDetailByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/details/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalDetailLookupResponse>(),
            errorType = ChemicalBatchSearchDetailByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List chemical details
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListDetail(
        request: ChemicalListDetailRequest
    ): CompletableFuture<ChemicalDetailListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/details"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailListResponse>(),
            errorType = ChemicalListDetailError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List chemical details
     *
     * Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListDetailAsResult(
        request: ChemicalListDetailRequest
    ): CompletableFuture<ApiResult<ChemicalDetailListResponse, ChemicalListDetailError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/details"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailListResponse>(),
            errorType = ChemicalListDetailError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /** Search chemical details by cichem id */
    fun chemicalSearchDetailByCichemId(
        request: ChemicalSearchDetailByCichemIdRequest
    ): CompletableFuture<ChemicalDetailLookupResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/details/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailLookupResponse>(),
            errorType = ChemicalSearchDetailByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /** Search chemical details by cichem id */
    fun chemicalSearchDetailByCichemIdAsResult(
        request: ChemicalSearchDetailByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ChemicalDetailLookupResponse, ChemicalSearchDetailByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/details/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalDetailLookupResponse>(),
            errorType = ChemicalSearchDetailByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
