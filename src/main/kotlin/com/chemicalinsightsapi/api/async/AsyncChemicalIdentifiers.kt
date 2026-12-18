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
import com.chemicalinsightsapi.errors.ChemicalSearchIdentifierByCichemIdError
import com.chemicalinsightsapi.models.oneof.ChemicalIdentifierResponse
import com.chemicalinsightsapi.requests.ChemicalSearchIdentifierByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical identifier lookup operations. */
class AsyncChemicalIdentifiers
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Search chemical identifiers by cichem id
     *
     * Returns identifier rows for a cichem id. Projection values are case-insensitive: full (all
     * columns), header (typeName, typeDescription, value, url; displayInHeaderLinks=true; sorted by
     * typeSortOrder), synonyms (typeName, typeDescription, value, url; displayInSynonymsList=true;
     * sorted by value).
     */
    fun chemicalSearchIdentifierByCichemId(
        request: ChemicalSearchIdentifierByCichemIdRequest
    ): CompletableFuture<List<ChemicalIdentifierResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/identifiers/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ChemicalIdentifierResponse>>(),
            errorType = ChemicalSearchIdentifierByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemical identifiers by cichem id
     *
     * Returns identifier rows for a cichem id. Projection values are case-insensitive: full (all
     * columns), header (typeName, typeDescription, value, url; displayInHeaderLinks=true; sorted by
     * typeSortOrder), synonyms (typeName, typeDescription, value, url; displayInSynonymsList=true;
     * sorted by value).
     */
    fun chemicalSearchIdentifierByCichemIdAsResult(
        request: ChemicalSearchIdentifierByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ChemicalIdentifierResponse>, ChemicalSearchIdentifierByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/identifiers/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ChemicalIdentifierResponse>>(),
            errorType = ChemicalSearchIdentifierByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
