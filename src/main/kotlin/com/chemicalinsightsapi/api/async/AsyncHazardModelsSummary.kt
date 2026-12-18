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
import com.chemicalinsightsapi.errors.HazardSearchModelsExecSummaryByCichemIdError
import com.chemicalinsightsapi.models.ModelsExecSummaryResponse
import com.chemicalinsightsapi.requests.HazardSearchModelsExecSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Executive summary of hazard model data availability. */
class AsyncHazardModelsSummary
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Search hazard models executive summary by CIChem ID
     *
     * Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result
     * classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER
     * pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1
     * when a positive (bioactivity models) or reliable (structure-based models) result is found,
     * otherwise 0.
     */
    fun hazardSearchModelsExecSummaryByCichemId(
        request: HazardSearchModelsExecSummaryByCichemIdRequest
    ): CompletableFuture<List<ModelsExecSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/models/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ModelsExecSummaryResponse>>(),
            errorType = HazardSearchModelsExecSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search hazard models executive summary by CIChem ID
     *
     * Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result
     * classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER
     * pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1
     * when a positive (bioactivity models) or reliable (structure-based models) result is found,
     * otherwise 0.
     */
    fun hazardSearchModelsExecSummaryByCichemIdAsResult(
        request: HazardSearchModelsExecSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<ModelsExecSummaryResponse>, HazardSearchModelsExecSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/models/exec-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<ModelsExecSummaryResponse>>(),
            errorType = HazardSearchModelsExecSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
