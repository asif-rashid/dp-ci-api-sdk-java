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
import com.chemicalinsightsapi.errors.ChemicalListPropertyError
import com.chemicalinsightsapi.errors.ChemicalSearchPropertyByCichemIdError
import com.chemicalinsightsapi.models.ChemicalPropertyListResponse
import com.chemicalinsightsapi.models.oneof.ChemicalPropertyProjectionResponse
import com.chemicalinsightsapi.requests.ChemicalListPropertyRequest
import com.chemicalinsightsapi.requests.ChemicalSearchPropertyByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical property records for a chemical. */
class AsyncChemicalProperties
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List raw chemical properties
     *
     * Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListProperty(
        request: ChemicalListPropertyRequest
    ): CompletableFuture<ChemicalPropertyListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/properties"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalPropertyListResponse>(),
            errorType = ChemicalListPropertyError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List raw chemical properties
     *
     * Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListPropertyAsResult(
        request: ChemicalListPropertyRequest
    ): CompletableFuture<ApiResult<ChemicalPropertyListResponse, ChemicalListPropertyError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/properties"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalPropertyListResponse>(),
            errorType = ChemicalListPropertyError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get chemical properties by cichem_id
     *
     * Returns the raw property records for the cichem_id when no projection is supplied. If
     * projection=cipher-chem-props, returns grouped aggregate rows for each property name. Empty
     * list when no records are found.
     */
    fun chemicalSearchPropertyByCichemId(
        request: ChemicalSearchPropertyByCichemIdRequest
    ): CompletableFuture<List<ChemicalPropertyProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/properties/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ChemicalPropertyProjectionResponse>>(),
            errorType = ChemicalSearchPropertyByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get chemical properties by cichem_id
     *
     * Returns the raw property records for the cichem_id when no projection is supplied. If
     * projection=cipher-chem-props, returns grouped aggregate rows for each property name. Empty
     * list when no records are found.
     */
    fun chemicalSearchPropertyByCichemIdAsResult(
        request: ChemicalSearchPropertyByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ChemicalPropertyProjectionResponse>, ChemicalSearchPropertyByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/properties/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ChemicalPropertyProjectionResponse>>(),
            errorType = ChemicalSearchPropertyByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
