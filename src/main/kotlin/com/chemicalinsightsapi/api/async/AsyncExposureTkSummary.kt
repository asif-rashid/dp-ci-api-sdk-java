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
import com.chemicalinsightsapi.errors.ExposureListTkExecSummaryError
import com.chemicalinsightsapi.errors.ExposureSearchTkExecSummaryByCichemIdError
import com.chemicalinsightsapi.models.HttkMetricsResponse
import com.chemicalinsightsapi.models.TkExecSummaryResponse
import com.chemicalinsightsapi.requests.ExposureSearchTkExecSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Toxicokinetics executive summary of data availability across tables. */
class AsyncExposureTkSummary
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Get HTTK and IVIVE metrics
     *
     * Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts,
     * in-vivo data (human and animal), and HTTK measurements (measured and predicted).
     */
    fun exposureListTkExecSummary(): CompletableFuture<List<HttkMetricsResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/ivive/tk/exec-summary"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkMetricsResponse>>(),
            errorType = ExposureListTkExecSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get HTTK and IVIVE metrics
     *
     * Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts,
     * in-vivo data (human and animal), and HTTK measurements (measured and predicted).
     */
    fun exposureListTkExecSummaryAsResult():
        CompletableFuture<ApiResult<List<HttkMetricsResponse>, ExposureListTkExecSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/ivive/tk/exec-summary"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HttkMetricsResponse>>(),
            errorType = ExposureListTkExecSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search TK data availability by CiChem ID
     *
     * Returns a summary of TK data availability for a specific chemical identifier across multiple
     * tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human),
     * and mv_ivive tables.
     */
    fun exposureSearchTkExecSummaryByCichemId(
        request: ExposureSearchTkExecSummaryByCichemIdRequest
    ): CompletableFuture<List<TkExecSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<TkExecSummaryResponse>>(),
            errorType = ExposureSearchTkExecSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search TK data availability by CiChem ID
     *
     * Returns a summary of TK data availability for a specific chemical identifier across multiple
     * tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human),
     * and mv_ivive tables.
     */
    fun exposureSearchTkExecSummaryByCichemIdAsResult(
        request: ExposureSearchTkExecSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<TkExecSummaryResponse>, ExposureSearchTkExecSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<TkExecSummaryResponse>>(),
            errorType = ExposureSearchTkExecSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
