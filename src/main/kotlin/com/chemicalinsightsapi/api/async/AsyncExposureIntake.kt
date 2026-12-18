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
import com.chemicalinsightsapi.errors.ExposureBatchSearchIntakeInferenceByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchIntakePathwayByCichemIdError
import com.chemicalinsightsapi.errors.ExposureBatchSearchIntakePredictionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureListIntakeInferenceError
import com.chemicalinsightsapi.errors.ExposureListIntakePathwayError
import com.chemicalinsightsapi.errors.ExposureListIntakePredictionError
import com.chemicalinsightsapi.errors.ExposureListIntakeSummaryError
import com.chemicalinsightsapi.errors.ExposureSearchIntakeInferenceByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchIntakePathwayByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchIntakePredictionByCichemIdError
import com.chemicalinsightsapi.errors.ExposureSearchIntakeSummaryByCichemIdError
import com.chemicalinsightsapi.models.IntakeInferenceFullResponse
import com.chemicalinsightsapi.models.IntakeInferenceListResponse
import com.chemicalinsightsapi.models.IntakePathwayFullSearchResponse
import com.chemicalinsightsapi.models.IntakePathwayListResponse
import com.chemicalinsightsapi.models.IntakeSummaryListResponse
import com.chemicalinsightsapi.models.IntakeSummaryResponse
import com.chemicalinsightsapi.models.anyof.ExposureIntakePredictionsResponse
import com.chemicalinsightsapi.models.oneof.IntakePredictionLookupProjectionResponse
import com.chemicalinsightsapi.requests.ExposureBatchSearchIntakeInferenceByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchIntakePathwayByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureBatchSearchIntakePredictionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureListIntakeInferenceRequest
import com.chemicalinsightsapi.requests.ExposureListIntakePathwayRequest
import com.chemicalinsightsapi.requests.ExposureListIntakePredictionRequest
import com.chemicalinsightsapi.requests.ExposureListIntakeSummaryRequest
import com.chemicalinsightsapi.requests.ExposureSearchIntakeInferenceByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchIntakePathwayByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchIntakePredictionByCichemIdRequest
import com.chemicalinsightsapi.requests.ExposureSearchIntakeSummaryByCichemIdRequest
import java.util.concurrent.CompletableFuture

/**
 * Intake data: exposure pathways, biomonitoring-inferred exposures, SEEM predictions and summaries.
 */
class AsyncExposureIntake
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Find exposure inferences by list of CiChem IDs
     *
     * Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchIntakeInferenceByCichemId(
        request: ExposureBatchSearchIntakeInferenceByCichemIdRequest
    ): CompletableFuture<List<IntakeInferenceFullResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/inferences/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IntakeInferenceFullResponse>>(),
            errorType = ExposureBatchSearchIntakeInferenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure inferences by list of CiChem IDs
     *
     * Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchIntakeInferenceByCichemIdAsResult(
        request: ExposureBatchSearchIntakeInferenceByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<IntakeInferenceFullResponse>,
            ExposureBatchSearchIntakeInferenceByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/inferences/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IntakeInferenceFullResponse>>(),
            errorType = ExposureBatchSearchIntakeInferenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search exposure pathways by cichem_id
     *
     * Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchIntakePathwayByCichemId(
        request: ExposureBatchSearchIntakePathwayByCichemIdRequest
    ): CompletableFuture<IntakePathwayFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/pathways/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<IntakePathwayFullSearchResponse>(),
            errorType = ExposureBatchSearchIntakePathwayByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search exposure pathways by cichem_id
     *
     * Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.
     */
    fun exposureBatchSearchIntakePathwayByCichemIdAsResult(
        request: ExposureBatchSearchIntakePathwayByCichemIdRequest
    ): CompletableFuture<
        ApiResult<IntakePathwayFullSearchResponse, ExposureBatchSearchIntakePathwayByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/pathways/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<IntakePathwayFullSearchResponse>(),
            errorType = ExposureBatchSearchIntakePathwayByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure predictions by list of CiChem IDs
     *
     * Returns exposure prediction records for a batch of Chemical Insights Chemical Identifiers.
     * Supports the detail (default) and seem3-consensus-path-tiles projections.
     */
    fun exposureBatchSearchIntakePredictionByCichemId(
        request: ExposureBatchSearchIntakePredictionByCichemIdRequest
    ): CompletableFuture<List<IntakePredictionLookupProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/predictions/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IntakePredictionLookupProjectionResponse>>(),
            errorType = ExposureBatchSearchIntakePredictionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure predictions by list of CiChem IDs
     *
     * Returns exposure prediction records for a batch of Chemical Insights Chemical Identifiers.
     * Supports the detail (default) and seem3-consensus-path-tiles projections.
     */
    fun exposureBatchSearchIntakePredictionByCichemIdAsResult(
        request: ExposureBatchSearchIntakePredictionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<IntakePredictionLookupProjectionResponse>,
            ExposureBatchSearchIntakePredictionByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/predictions/search/by-cichem-id"),
            templateParams = emptyList(),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<IntakePredictionLookupProjectionResponse>>(),
            errorType = ExposureBatchSearchIntakePredictionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure inferences
     *
     * Returns full records using keyset pagination ordered by cichem_id and id ascending. total is
     * the number of records in this page, not the dataset count. Pass the nextCursor from the
     * preceding response; null means there are no more results. Traversal is not a snapshot;
     * concurrent changes can cause omissions or repeats. page, size and sort are not supported.
     */
    fun exposureListIntakeInference(
        request: ExposureListIntakeInferenceRequest
    ): CompletableFuture<IntakeInferenceListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/inferences"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakeInferenceListResponse>(),
            errorType = ExposureListIntakeInferenceError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure inferences
     *
     * Returns full records using keyset pagination ordered by cichem_id and id ascending. total is
     * the number of records in this page, not the dataset count. Pass the nextCursor from the
     * preceding response; null means there are no more results. Traversal is not a snapshot;
     * concurrent changes can cause omissions or repeats. page, size and sort are not supported.
     */
    fun exposureListIntakeInferenceAsResult(
        request: ExposureListIntakeInferenceRequest
    ): CompletableFuture<ApiResult<IntakeInferenceListResponse, ExposureListIntakeInferenceError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/inferences"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakeInferenceListResponse>(),
            errorType = ExposureListIntakeInferenceError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure pathways
     *
     * Returns full records using keyset pagination ordered by cichem_id and id ascending. total is
     * the number of records in this page, not the dataset count. Pass the nextCursor from the
     * preceding response; null means there are no more results. Traversal is not a snapshot;
     * concurrent changes can cause omissions or repeats. page, size and sort are not supported.
     */
    fun exposureListIntakePathway(
        request: ExposureListIntakePathwayRequest
    ): CompletableFuture<IntakePathwayListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/pathways"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakePathwayListResponse>(),
            errorType = ExposureListIntakePathwayError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure pathways
     *
     * Returns full records using keyset pagination ordered by cichem_id and id ascending. total is
     * the number of records in this page, not the dataset count. Pass the nextCursor from the
     * preceding response; null means there are no more results. Traversal is not a snapshot;
     * concurrent changes can cause omissions or repeats. page, size and sort are not supported.
     */
    fun exposureListIntakePathwayAsResult(
        request: ExposureListIntakePathwayRequest
    ): CompletableFuture<ApiResult<IntakePathwayListResponse, ExposureListIntakePathwayError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/pathways"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakePathwayListResponse>(),
            errorType = ExposureListIntakePathwayError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure predictions
     *
     * Without a projection, returns full exposure prediction records using keyset pagination
     * ordered by cichem_id and id ascending. total is the number of records in this page, not the
     * dataset count. Pass the nextCursor from the preceding response; null means there are no more
     * results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats.
     * page, size and sort are not supported. The seem3-consensus-histo projection returns all
     * SEEM3-Consensus rows as a plain array, preserving duplicates and nulls without guaranteed
     * ordering; limit and nextCursor are ignored.
     */
    fun exposureListIntakePrediction(
        request: ExposureListIntakePredictionRequest
    ): CompletableFuture<ExposureIntakePredictionsResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/predictions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("projection", request.projection),
                    Param("limit", request.limit),
                    Param("nextCursor", request.nextCursor),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ExposureIntakePredictionsResponse>(),
            errorType = ExposureListIntakePredictionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure predictions
     *
     * Without a projection, returns full exposure prediction records using keyset pagination
     * ordered by cichem_id and id ascending. total is the number of records in this page, not the
     * dataset count. Pass the nextCursor from the preceding response; null means there are no more
     * results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats.
     * page, size and sort are not supported. The seem3-consensus-histo projection returns all
     * SEEM3-Consensus rows as a plain array, preserving duplicates and nulls without guaranteed
     * ordering; limit and nextCursor are ignored.
     */
    fun exposureListIntakePredictionAsResult(
        request: ExposureListIntakePredictionRequest
    ): CompletableFuture<
        ApiResult<ExposureIntakePredictionsResponse, ExposureListIntakePredictionError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/predictions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("projection", request.projection),
                    Param("limit", request.limit),
                    Param("nextCursor", request.nextCursor),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ExposureIntakePredictionsResponse>(),
            errorType = ExposureListIntakePredictionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure-intake summaries
     *
     * Returns exposure-intake summary rows (SEEM3-Consensus predictions for the Total demographic
     * joined with Total inferences) using keyset pagination ordered by cichem_id and prediction id
     * ascending. total is the number of records in this page, not the dataset count. Pass the
     * nextCursor from the preceding response; null means there are no more results. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIntakeSummary(
        request: ExposureListIntakeSummaryRequest
    ): CompletableFuture<IntakeSummaryListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakeSummaryListResponse>(),
            errorType = ExposureListIntakeSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List exposure-intake summaries
     *
     * Returns exposure-intake summary rows (SEEM3-Consensus predictions for the Total demographic
     * joined with Total inferences) using keyset pagination ordered by cichem_id and prediction id
     * ascending. total is the number of records in this page, not the dataset count. Pass the
     * nextCursor from the preceding response; null means there are no more results. Traversal is
     * not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are
     * not supported.
     */
    fun exposureListIntakeSummaryAsResult(
        request: ExposureListIntakeSummaryRequest
    ): CompletableFuture<ApiResult<IntakeSummaryListResponse, ExposureListIntakeSummaryError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/summary"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakeSummaryListResponse>(),
            errorType = ExposureListIntakeSummaryError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure inferences by CiChem ID
     *
     * Returns exposure inference records for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchIntakeInferenceByCichemId(
        request: ExposureSearchIntakeInferenceByCichemIdRequest
    ): CompletableFuture<List<IntakeInferenceFullResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/intake/inferences/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakeInferenceFullResponse>>(),
            errorType = ExposureSearchIntakeInferenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure inferences by CiChem ID
     *
     * Returns exposure inference records for a given Chemical Insights Chemical Identifier.
     */
    fun exposureSearchIntakeInferenceByCichemIdAsResult(
        request: ExposureSearchIntakeInferenceByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<IntakeInferenceFullResponse>, ExposureSearchIntakeInferenceByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/intake/inferences/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakeInferenceFullResponse>>(),
            errorType = ExposureSearchIntakeInferenceByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search exposure pathways by CiChem ID
     *
     * Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical
     * Identifier.
     */
    fun exposureSearchIntakePathwayByCichemId(
        request: ExposureSearchIntakePathwayByCichemIdRequest
    ): CompletableFuture<IntakePathwayFullSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/intake/pathways/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakePathwayFullSearchResponse>(),
            errorType = ExposureSearchIntakePathwayByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search exposure pathways by CiChem ID
     *
     * Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical
     * Identifier.
     */
    fun exposureSearchIntakePathwayByCichemIdAsResult(
        request: ExposureSearchIntakePathwayByCichemIdRequest
    ): CompletableFuture<
        ApiResult<IntakePathwayFullSearchResponse, ExposureSearchIntakePathwayByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/intake/pathways/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<IntakePathwayFullSearchResponse>(),
            errorType = ExposureSearchIntakePathwayByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure predictions by CiChem ID
     *
     * Returns exposure prediction records for a given Chemical Insights Chemical Identifier. The
     * seem3-consensus-path-tiles projection returns predicted exposure pathway probabilities from
     * the SEEM framework, rounded to two decimal places, left-joined with SEEM3-Consensus
     * predictions for inSeemAd. Pathways without a consensus prediction retain a null inSeemAd.
     * Multiple consensus matches produce multiple rows; ordering is unspecified.
     */
    fun exposureSearchIntakePredictionByCichemId(
        request: ExposureSearchIntakePredictionByCichemIdRequest
    ): CompletableFuture<List<IntakePredictionLookupProjectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/exposure/intake/predictions/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakePredictionLookupProjectionResponse>>(),
            errorType = ExposureSearchIntakePredictionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Find exposure predictions by CiChem ID
     *
     * Returns exposure prediction records for a given Chemical Insights Chemical Identifier. The
     * seem3-consensus-path-tiles projection returns predicted exposure pathway probabilities from
     * the SEEM framework, rounded to two decimal places, left-joined with SEEM3-Consensus
     * predictions for inSeemAd. Pathways without a consensus prediction retain a null inSeemAd.
     * Multiple consensus matches produce multiple rows; ordering is unspecified.
     */
    fun exposureSearchIntakePredictionByCichemIdAsResult(
        request: ExposureSearchIntakePredictionByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<IntakePredictionLookupProjectionResponse>,
            ExposureSearchIntakePredictionByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/exposure/intake/predictions/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakePredictionLookupProjectionResponse>>(),
            errorType = ExposureSearchIntakePredictionByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get exposure-intake summary by CIChem ID
     *
     * Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
     * The data combines exposure predictions with exposure inferences for the Total demographic
     * using the SEEM3-Consensus method.
     *
     * The response includes:
     * - Percentile and rank values from both inference and prediction data
     * - 50th percentile (p50) exposure values from both sources
     * - Chemical identifier, method, and demographic information
     *
     * Returns an empty list if no data is found for the given CIChem ID.
     */
    fun exposureSearchIntakeSummaryByCichemId(
        request: ExposureSearchIntakeSummaryByCichemIdRequest
    ): CompletableFuture<List<IntakeSummaryResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/exposure/intake/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakeSummaryResponse>>(),
            errorType = ExposureSearchIntakeSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get exposure-intake summary by CIChem ID
     *
     * Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
     * The data combines exposure predictions with exposure inferences for the Total demographic
     * using the SEEM3-Consensus method.
     *
     * The response includes:
     * - Percentile and rank values from both inference and prediction data
     * - 50th percentile (p50) exposure values from both sources
     * - Chemical identifier, method, and demographic information
     *
     * Returns an empty list if no data is found for the given CIChem ID.
     */
    fun exposureSearchIntakeSummaryByCichemIdAsResult(
        request: ExposureSearchIntakeSummaryByCichemIdRequest
    ): CompletableFuture<
        ApiResult<List<IntakeSummaryResponse>, ExposureSearchIntakeSummaryByCichemIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/exposure/intake/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<IntakeSummaryResponse>>(),
            errorType = ExposureSearchIntakeSummaryByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
