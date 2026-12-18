package com.chemicalinsightsapi.api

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
import com.chemicalinsightsapi.errors.ExposureBatchSearchIviveInVivoByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListIviveInVivoError
import com.chemicalinsightsapi.errors.ExposureSearchIviveInVivoByCichemIdError
import com.chemicalinsightsapi.models.IviveInVivoFullResponse
import com.chemicalinsightsapi.models.IviveInVivoListResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchIviveInVivoByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListIviveInVivoRequest
import com.chemicalinsightsapi.requests.ExposureSearchIviveInVivoByCichemIdRequest

/** IVIVE in vivo data. */
class ExposureIviveInVivo
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for multiple Chemical Insights identifiers. Human data are used by default when
     * available.
     */
    fun exposureBatchSearchIviveInVivoByCichemId(
        request: ExposureBatchSearchIviveInVivoByCichemIdRequest
    ): List<IviveInVivoFullResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveInVivoFullResponse>>(),
            errorType = ExposureBatchSearchIviveInVivoByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for multiple Chemical Insights identifiers. Human data are used by default when
     * available.
     */
    fun exposureBatchSearchIviveInVivoByCichemIdAsResult(
        request: ExposureBatchSearchIviveInVivoByCichemIdRequest
    ): ApiResult<List<IviveInVivoFullResponse>, ExposureBatchSearchIviveInVivoByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IviveInVivoFullResponse>>(),
            errorType = ExposureBatchSearchIviveInVivoByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vivo records
     *
     * Returns full in vivo records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIviveInVivo(request: ExposureListIviveInVivoRequest): IviveInVivoListResponse =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/invivo"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveInVivoListResponse>(),
            errorType = ExposureListIviveInVivoError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List in vivo records
     *
     * Returns full in vivo records ordered by cichem_id and id. total is the page size. Traversal
     * is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIviveInVivoAsResult(
        request: ExposureListIviveInVivoRequest
    ): ApiResult<IviveInVivoListResponse, ExposureListIviveInVivoError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/invivo"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IviveInVivoListResponse>(),
            errorType = ExposureListIviveInVivoError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for a specific Chemical Insights identifier. Human data are used by default when
     * available.
     */
    fun exposureSearchIviveInVivoByCichemId(
        request: ExposureSearchIviveInVivoByCichemIdRequest
    ): List<IviveInVivoFullResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveInVivoFullResponse>>(),
            errorType = ExposureSearchIviveInVivoByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search in vivo data by CiChem ID
     *
     * Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal
     * studies, for a specific Chemical Insights identifier. Human data are used by default when
     * available.
     */
    fun exposureSearchIviveInVivoByCichemIdAsResult(
        request: ExposureSearchIviveInVivoByCichemIdRequest
    ): ApiResult<List<IviveInVivoFullResponse>, ExposureSearchIviveInVivoByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/exposure/ivive/invivo/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IviveInVivoFullResponse>>(),
            errorType = ExposureSearchIviveInVivoByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
