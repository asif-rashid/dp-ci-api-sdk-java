package com.chemicalinsightsapi.api.async

import com.chemicalinsightsapi.AuthSchemes
import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.ChemicalListIdentifierTypeError
import com.chemicalinsightsapi.errors.ChemicalListQcLevelError
import com.chemicalinsightsapi.models.IdentifierTypeResponse
import com.chemicalinsightsapi.models.QcLevelResponse
import java.util.concurrent.CompletableFuture

/** Reference lists such as QC levels and identifier types. */
class AsyncChemicalReferenceData
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Get all identifier types
     *
     * Returns all records from mv_identifier_types ordered by id ascending.
     */
    fun chemicalListIdentifierType(): CompletableFuture<List<IdentifierTypeResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/identifier-types"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IdentifierTypeResponse>>(),
            errorType = ChemicalListIdentifierTypeError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get all identifier types
     *
     * Returns all records from mv_identifier_types ordered by id ascending.
     */
    fun chemicalListIdentifierTypeAsResult():
        CompletableFuture<
            ApiResult<List<IdentifierTypeResponse>, ChemicalListIdentifierTypeError>
        > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/identifier-types"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IdentifierTypeResponse>>(),
            errorType = ChemicalListIdentifierTypeError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get all QC levels
     *
     * Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.
     */
    fun chemicalListQcLevel(): CompletableFuture<List<QcLevelResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/qc-level"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<QcLevelResponse>>(),
            errorType = ChemicalListQcLevelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get all QC levels
     *
     * Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.
     */
    fun chemicalListQcLevelAsResult():
        CompletableFuture<ApiResult<List<QcLevelResponse>, ChemicalListQcLevelError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/qc-level"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<QcLevelResponse>>(),
            errorType = ChemicalListQcLevelError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
