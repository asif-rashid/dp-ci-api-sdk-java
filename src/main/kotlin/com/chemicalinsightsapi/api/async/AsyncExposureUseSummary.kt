package com.chemicalinsightsapi.api.async

import com.chemicalinsightsapi.AuthSchemes
import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.models.TemplateParam
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.ExposureSearchUseSummaryByCichemIdError
import com.chemicalinsightsapi.models.UseSummaryResponse
import com.chemicalinsightsapi.requests.ExposureSearchUseSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Use data summaries. */
class AsyncExposureUseSummary
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Get exposure-use executive summary by CIChem ID
     *
     * Returns an executive summary of exposure-use data for a given Chemical Insights Registry of
     * Chemicals Identifier. The summary includes aggregated counts across multiple data sources:
     * - Product Use Categories
     * - CDR Consumer Categories
     * - CDR NAICS Codes
     * - Products
     * - Reported Functions
     * - Predicted Functions (probability > 0.9)
     * - List Presence Keywords
     *
     * Results are ordered by display_order for consistent UI presentation.
     */
    fun exposureSearchUseSummaryByCichemId(
        request: ExposureSearchUseSummaryByCichemIdRequest
    ): CompletableFuture<List<UseSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<UseSummaryResponse>>(),
            errorType = ExposureSearchUseSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get exposure-use executive summary by CIChem ID
     *
     * Returns an executive summary of exposure-use data for a given Chemical Insights Registry of
     * Chemicals Identifier. The summary includes aggregated counts across multiple data sources:
     * - Product Use Categories
     * - CDR Consumer Categories
     * - CDR NAICS Codes
     * - Products
     * - Reported Functions
     * - Predicted Functions (probability > 0.9)
     * - List Presence Keywords
     *
     * Results are ordered by display_order for consistent UI presentation.
     */
    fun exposureSearchUseSummaryByCichemIdAsResult(
        request: ExposureSearchUseSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<UseSummaryResponse>, ExposureSearchUseSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/use/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<UseSummaryResponse>>(),
            errorType = ExposureSearchUseSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
