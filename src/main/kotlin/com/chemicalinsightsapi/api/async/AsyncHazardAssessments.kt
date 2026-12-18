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
import com.chemicalinsightsapi.errors.HazardBatchSearchAssessmentByCichemIdError
import com.chemicalinsightsapi.errors.HazardBatchSearchCarcinogenicClassificationByCichemIdError
import com.chemicalinsightsapi.errors.HazardListAssessmentError
import com.chemicalinsightsapi.errors.HazardListCarcinogenicClassificationError
import com.chemicalinsightsapi.errors.HazardSearchAssessmentByCichemIdError
import com.chemicalinsightsapi.errors.HazardSearchCarcinogenicClassificationByCichemIdError
import com.chemicalinsightsapi.models.AssessmentListResponse
import com.chemicalinsightsapi.models.CarcinogenicClassificationListResponse
import com.chemicalinsightsapi.models.CarcinogenicClassificationSearchResponse
import com.chemicalinsightsapi.models.oneof.AssessmentProjectionResponse
import com.chemicalinsightsapi.requests.HazardBatchSearchAssessmentByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardBatchSearchCarcinogenicClassificationByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardListAssessmentRequest
import com.chemicalinsightsapi.requests.HazardListCarcinogenicClassificationRequest
import com.chemicalinsightsapi.requests.HazardSearchAssessmentByCichemIdRequest
import com.chemicalinsightsapi.requests.HazardSearchCarcinogenicClassificationByCichemIdRequest
import java.util.concurrent.CompletableFuture

/** Hazard assessments, including carcinogenic classification. */
class AsyncHazardAssessments
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search assessments by cichem_id
     *
     * Returns assessments for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchAssessmentByCichemId(
        request: HazardBatchSearchAssessmentByCichemIdRequest
    ): CompletableFuture<AssessmentProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/assessments/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<AssessmentProjectionResponse>(),
            errorType = HazardBatchSearchAssessmentByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search assessments by cichem_id
     *
     * Returns assessments for a batch of Chemical Insights Unique Chemical IDs.
     */
    fun hazardBatchSearchAssessmentByCichemIdAsResult(
        request: HazardBatchSearchAssessmentByCichemIdRequest
    ): CompletableFuture<
        ApiResult<AssessmentProjectionResponse, HazardBatchSearchAssessmentByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/assessments/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<AssessmentProjectionResponse>(),
            errorType = HazardBatchSearchAssessmentByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical
     * IDs.
     */
    fun hazardBatchSearchCarcinogenicClassificationByCichemId(
        request: HazardBatchSearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<CarcinogenicClassificationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/carcinogenic-classifications/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = HazardBatchSearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical
     * IDs.
     */
    fun hazardBatchSearchCarcinogenicClassificationByCichemIdAsResult(
        request: HazardBatchSearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CarcinogenicClassificationSearchResponse,
            HazardBatchSearchCarcinogenicClassificationByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/carcinogenic-classifications/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = HazardBatchSearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List assessments
     *
     * Returns full assessment records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun hazardListAssessment(
        request: HazardListAssessmentRequest
    ): CompletableFuture<AssessmentListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/assessments"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssessmentListResponse>(),
            errorType = HazardListAssessmentError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List assessments
     *
     * Returns full assessment records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun hazardListAssessmentAsResult(
        request: HazardListAssessmentRequest
    ): CompletableFuture<ApiResult<AssessmentListResponse, HazardListAssessmentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/assessments"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssessmentListResponse>(),
            errorType = HazardListAssessmentError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List carcinogenic classifications
     *
     * Returns carcinogenic classification records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun hazardListCarcinogenicClassification(
        request: HazardListCarcinogenicClassificationRequest
    ): CompletableFuture<CarcinogenicClassificationListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/carcinogenic-classifications"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationListResponse>(),
            errorType = HazardListCarcinogenicClassificationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List carcinogenic classifications
     *
     * Returns carcinogenic classification records ordered by cichem_id and id. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size and sort are not supported.
     */
    fun hazardListCarcinogenicClassificationAsResult(
        request: HazardListCarcinogenicClassificationRequest
    ): CompletableFuture<
        ApiResult<CarcinogenicClassificationListResponse, HazardListCarcinogenicClassificationError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/carcinogenic-classifications"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationListResponse>(),
            errorType = HazardListCarcinogenicClassificationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assessments by cichem_id
     *
     * Returns hazard assessment records for a single Chemical Insights Unique Chemical ID. Empty
     * matches return data=[].
     */
    fun hazardSearchAssessmentByCichemId(
        request: HazardSearchAssessmentByCichemIdRequest
    ): CompletableFuture<AssessmentProjectionResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/assessments/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssessmentProjectionResponse>(),
            errorType = HazardSearchAssessmentByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assessments by cichem_id
     *
     * Returns hazard assessment records for a single Chemical Insights Unique Chemical ID. Empty
     * matches return data=[].
     */
    fun hazardSearchAssessmentByCichemIdAsResult(
        request: HazardSearchAssessmentByCichemIdRequest
    ): CompletableFuture<
        ApiResult<AssessmentProjectionResponse, HazardSearchAssessmentByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/assessments/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssessmentProjectionResponse>(),
            errorType = HazardSearchAssessmentByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID.
     * Empty matches return data=[].
     */
    fun hazardSearchCarcinogenicClassificationByCichemId(
        request: HazardSearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<CarcinogenicClassificationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = HazardSearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search carcinogenic classification by cichem_id
     *
     * Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID.
     * Empty matches return data=[].
     */
    fun hazardSearchCarcinogenicClassificationByCichemIdAsResult(
        request: HazardSearchCarcinogenicClassificationByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            CarcinogenicClassificationSearchResponse,
            HazardSearchCarcinogenicClassificationByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}"
                ),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CarcinogenicClassificationSearchResponse>(),
            errorType = HazardSearchCarcinogenicClassificationByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
