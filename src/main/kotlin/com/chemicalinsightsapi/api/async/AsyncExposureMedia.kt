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
import com.chemicalinsightsapi.errors.ExposureBatchSearchSampleSummaryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchStudyDetectionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureGetMediaByCichemIdError
import com.chemicalinsightsapi.errors.ExposureGetSampleSummaryByCichemIdError
import com.chemicalinsightsapi.errors.ExposureGetStudyDetectionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListMediaError
import com.chemicalinsightsapi.errors.ExposureListSampleSummaryError
import com.chemicalinsightsapi.errors.ExposureListStudyDetectionError
import com.chemicalinsightsapi.models.MediaResponse
import com.chemicalinsightsapi.models.SampleSummaryListResponse
import com.chemicalinsightsapi.models.StudyDetectionListResponse
import com.chemicalinsightsapi.models.oneof.SampleSummaryProjectionResponse
import com.chemicalinsightsapi.models.oneof.StudyDetectionProjectionResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchSampleSummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchStudyDetectionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureGetMediaByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureGetSampleSummaryByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureGetStudyDetectionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListSampleSummaryRequest
import com.chemicalinsightsapi.requests.ExposureListStudyDetectionRequest
import java.util.concurrent.CompletableFuture

/** Environmental media samples, sample summaries and study detections. */
class AsyncExposureMedia
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search sample summaries by chemical IDs
     *
     * Returns sample summaries for multiple chemical IDs. Supports projection selection via the
     * projection query parameter.
     */
    fun exposureBatchSearchSampleSummaryByCichemId(
        request: ExposureBatchSearchSampleSummaryByCichemIdRequest
    ): CompletableFuture<List<SampleSummaryProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media/sample-summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<SampleSummaryProjectionResponse>>(),
            errorType = ExposureBatchSearchSampleSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search sample summaries by chemical IDs
     *
     * Returns sample summaries for multiple chemical IDs. Supports projection selection via the
     * projection query parameter.
     */
    fun exposureBatchSearchSampleSummaryByCichemIdAsResult(
        request: ExposureBatchSearchSampleSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<SampleSummaryProjectionResponse>,
            ExposureBatchSearchSampleSummaryByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media/sample-summary/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<SampleSummaryProjectionResponse>>(),
            errorType = ExposureBatchSearchSampleSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search study detections by chemical IDs
     *
     * Returns study detection records for multiple chemical IDs. Supports projection selection via
     * the projection query parameter.
     */
    fun exposureBatchSearchStudyDetectionByCichemId(
        request: ExposureBatchSearchStudyDetectionByCichemIdRequest
    ): CompletableFuture<List<StudyDetectionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media/study-detections/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<StudyDetectionProjectionResponse>>(),
            errorType = ExposureBatchSearchStudyDetectionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search study detections by chemical IDs
     *
     * Returns study detection records for multiple chemical IDs. Supports projection selection via
     * the projection query parameter.
     */
    fun exposureBatchSearchStudyDetectionByCichemIdAsResult(
        request: ExposureBatchSearchStudyDetectionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<StudyDetectionProjectionResponse>,
            ExposureBatchSearchStudyDetectionByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media/study-detections/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<StudyDetectionProjectionResponse>>(),
            errorType = ExposureBatchSearchStudyDetectionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get distinct harmonized media by CICHEM ID
     *
     * Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries
     * (with detection_count > 0) and study detections.
     */
    fun exposureGetMediaByCichemId(
        request: ExposureGetMediaByCichemIdRequest
    ): CompletableFuture<List<MediaResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = ExposureGetMediaByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get distinct harmonized media by CICHEM ID
     *
     * Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries
     * (with detection_count > 0) and study detections.
     */
    fun exposureGetMediaByCichemIdAsResult(
        request: ExposureGetMediaByCichemIdRequest
    ): CompletableFuture<ApiResult<List<MediaResponse>, ExposureGetMediaByCichemIdError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = ExposureGetMediaByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sample summaries by chemical ID
     *
     * Returns sample summaries for the given chemical ID. Supports optional projection parameter to
     * control response detail level.
     */
    fun exposureGetSampleSummaryByCichemId(
        request: ExposureGetSampleSummaryByCichemIdRequest
    ): CompletableFuture<List<SampleSummaryProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/media/sample-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<SampleSummaryProjectionResponse>>(),
            errorType = ExposureGetSampleSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search sample summaries by chemical ID
     *
     * Returns sample summaries for the given chemical ID. Supports optional projection parameter to
     * control response detail level.
     */
    fun exposureGetSampleSummaryByCichemIdAsResult(
        request: ExposureGetSampleSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<SampleSummaryProjectionResponse>, ExposureGetSampleSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/media/sample-summary/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<SampleSummaryProjectionResponse>>(),
            errorType = ExposureGetSampleSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search study detections by chemical ID
     *
     * Returns study detection records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun exposureGetStudyDetectionByCichemId(
        request: ExposureGetStudyDetectionByCichemIdRequest
    ): CompletableFuture<List<StudyDetectionProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/media/study-detections/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<StudyDetectionProjectionResponse>>(),
            errorType = ExposureGetStudyDetectionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search study detections by chemical ID
     *
     * Returns study detection records for the given chemical ID. Supports optional projection
     * parameter to control response detail level.
     */
    fun exposureGetStudyDetectionByCichemIdAsResult(
        request: ExposureGetStudyDetectionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<StudyDetectionProjectionResponse>, ExposureGetStudyDetectionByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/media/study-detections/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<StudyDetectionProjectionResponse>>(),
            errorType = ExposureGetStudyDetectionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get all distinct harmonized media
     *
     * Returns all distinct harmonized medium values from sample summaries (with
     * detection_count > 0) and study detections.
     */
    fun exposureListMedia(): CompletableFuture<List<MediaResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = ExposureListMediaError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get all distinct harmonized media
     *
     * Returns all distinct harmonized medium values from sample summaries (with
     * detection_count > 0) and study detections.
     */
    fun exposureListMediaAsResult():
        CompletableFuture<ApiResult<List<MediaResponse>, ExposureListMediaError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<MediaResponse>>(),
            errorType = ExposureListMediaError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List sample summaries
     *
     * Returns full sample summaries records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListSampleSummary(
        request: ExposureListSampleSummaryRequest
    ): CompletableFuture<SampleSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media/sample-summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SampleSummaryListResponse>(),
            errorType = ExposureListSampleSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List sample summaries
     *
     * Returns full sample summaries records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListSampleSummaryAsResult(
        request: ExposureListSampleSummaryRequest
    ): CompletableFuture<ApiResult<SampleSummaryListResponse, ExposureListSampleSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media/sample-summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SampleSummaryListResponse>(),
            errorType = ExposureListSampleSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List study detections
     *
     * Returns full study detections records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListStudyDetection(
        request: ExposureListStudyDetectionRequest
    ): CompletableFuture<StudyDetectionListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/media/study-detections"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<StudyDetectionListResponse>(),
            errorType = ExposureListStudyDetectionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List study detections
     *
     * Returns full study detections records ordered by cichem_id and id. total is the page size.
     * Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size
     * and sort are not supported.
     */
    fun exposureListStudyDetectionAsResult(
        request: ExposureListStudyDetectionRequest
    ): CompletableFuture<ApiResult<StudyDetectionListResponse, ExposureListStudyDetectionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/media/study-detections"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<StudyDetectionListResponse>(),
            errorType = ExposureListStudyDetectionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
