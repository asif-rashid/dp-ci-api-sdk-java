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
import com.chemicalinsightsapi.errors.ExposureBatchSearchListPresenceByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListListPresenceError
import com.chemicalinsightsapi.errors.ExposureSearchListPresenceByCichemIdError
import com.chemicalinsightsapi.models.ListPresenceFullSearchResponse
import com.chemicalinsightsapi.models.ListPresenceListResponse
import com.chemicalinsightsapi.models.ListPresenceResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchListPresenceByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListListPresenceRequest
import com.chemicalinsightsapi.requests.ExposureSearchListPresenceByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** List presence data for chemicals. */
class AsyncExposureListPresence
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search list presence data by cichem_id
     *
     * Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchListPresenceByCichemId(
        request: ExposureBatchSearchListPresenceByCichemIdRequest
    ): CompletableFuture<ListPresenceFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ListPresenceFullSearchResponse>(),
            errorType = ExposureBatchSearchListPresenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search list presence data by cichem_id
     *
     * Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchListPresenceByCichemIdAsResult(
        request: ExposureBatchSearchListPresenceByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ListPresenceFullSearchResponse, ExposureBatchSearchListPresenceByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/list-presence/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ListPresenceFullSearchResponse>(),
            errorType = ExposureBatchSearchListPresenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List list presence records
     *
     * Returns full list presence records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListListPresence(
        request: ExposureListListPresenceRequest
    ): CompletableFuture<ListPresenceListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/list-presence"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceListResponse>(),
            errorType = ExposureListListPresenceError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List list presence records
     *
     * Returns full list presence records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListListPresenceAsResult(
        request: ExposureListListPresenceRequest
    ): CompletableFuture<ApiResult<ListPresenceListResponse, ExposureListListPresenceError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/list-presence"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceListResponse>(),
            errorType = ExposureListListPresenceError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search list presence data by CIChem ID
     *
     * Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchListPresenceByCichemId(
        request: ExposureSearchListPresenceByCichemIdRequest
    ): CompletableFuture<ListPresenceResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/use/list-presence/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceResponse>(),
            errorType = ExposureSearchListPresenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search list presence data by CIChem ID
     *
     * Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.
     */
    fun exposureSearchListPresenceByCichemIdAsResult(
        request: ExposureSearchListPresenceByCichemIdRequest
    ): CompletableFuture<
        ApiResult<ListPresenceResponse, ExposureSearchListPresenceByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/use/list-presence/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ListPresenceResponse>(),
            errorType = ExposureSearchListPresenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
