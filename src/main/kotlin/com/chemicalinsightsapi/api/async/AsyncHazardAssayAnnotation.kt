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
import com.chemicalinsightsapi.errors.HazardListAssayAnnotationError
import com.chemicalinsightsapi.errors.HazardListAssayListError
import com.chemicalinsightsapi.errors.HazardSearchAssayAnnotationByAeidError
import com.chemicalinsightsapi.errors.HazardSearchAssayAnnotationByAssayNameError
import com.chemicalinsightsapi.errors.HazardSearchAssayAnnotationByNcbiTaxonIdError
import com.chemicalinsightsapi.errors.HazardSearchAssayAnnotationByOfficialSymbolError
import com.chemicalinsightsapi.errors.HazardSearchAssayAnnotationByTissueError
import com.chemicalinsightsapi.errors.HazardSearchAssayListByAeidError
import com.chemicalinsightsapi.errors.HazardSearchAssayListByNameError
import com.chemicalinsightsapi.models.AssayAnnotationListResponse
import com.chemicalinsightsapi.models.AssayAnnotationSearchResponse
import com.chemicalinsightsapi.models.AssayListListResponse
import com.chemicalinsightsapi.models.AssayListSearchResponse
import com.chemicalinsightsapi.requests.HazardListAssayAnnotationRequest
import com.chemicalinsightsapi.requests.HazardListAssayListRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayAnnotationByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayAnnotationByAssayNameRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayAnnotationByNcbiTaxonIdRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayAnnotationByOfficialSymbolRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayAnnotationByTissueRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayListByAeidRequest
import com.chemicalinsightsapi.requests.HazardSearchAssayListByNameRequest
import java.util.concurrent.CompletableFuture

/** Targeted assay annotations and assay lists. */
class AsyncHazardAssayAnnotation
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * List Assay Annotation records
     *
     * Returns full Assay Annotation records ordered by id, using keyset pagination. total is the
     * page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats.
     * page, size, sort and projection are not supported.
     */
    fun hazardListAssayAnnotation(
        request: HazardListAssayAnnotationRequest
    ): CompletableFuture<AssayAnnotationListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/assay-annotation"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationListResponse>(),
            errorType = HazardListAssayAnnotationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Assay Annotation records
     *
     * Returns full Assay Annotation records ordered by id, using keyset pagination. total is the
     * page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats.
     * page, size, sort and projection are not supported.
     */
    fun hazardListAssayAnnotationAsResult(
        request: HazardListAssayAnnotationRequest
    ): CompletableFuture<ApiResult<AssayAnnotationListResponse, HazardListAssayAnnotationError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/assay-annotation"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationListResponse>(),
            errorType = HazardListAssayAnnotationError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Assay Lists records
     *
     * Returns full Assay Lists records ordered by id, using keyset pagination. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size, sort and projection are not supported.
     */
    fun hazardListAssayList(
        request: HazardListAssayListRequest
    ): CompletableFuture<AssayListListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/assay-lists"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListListResponse>(),
            errorType = HazardListAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List Assay Lists records
     *
     * Returns full Assay Lists records ordered by id, using keyset pagination. total is the page
     * size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page,
     * size, sort and projection are not supported.
     */
    fun hazardListAssayListAsResult(
        request: HazardListAssayListRequest
    ): CompletableFuture<ApiResult<AssayListListResponse, HazardListAssayListError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/hazard/targeted-assays/assay-lists"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListListResponse>(),
            errorType = HazardListAssayListError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by aeid
     *
     * Returns assay annotation records for an invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchAssayAnnotationByAeid(
        request: HazardSearchAssayAnnotationByAeidRequest
    ): CompletableFuture<AssayAnnotationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by aeid
     *
     * Returns assay annotation records for an invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchAssayAnnotationByAeidAsResult(
        request: HazardSearchAssayAnnotationByAeidRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAeidError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by assay name
     *
     * Returns assay annotation records matching a human-readable assay name (case-insensitive).
     */
    fun hazardSearchAssayAnnotationByAssayName(
        request: HazardSearchAssayAnnotationByAssayNameRequest
    ): CompletableFuture<AssayAnnotationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}"
                ),
            templateParams = listOf(TemplateParam("assayName", request.assayName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByAssayNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by assay name
     *
     * Returns assay annotation records matching a human-readable assay name (case-insensitive).
     */
    fun hazardSearchAssayAnnotationByAssayNameAsResult(
        request: HazardSearchAssayAnnotationByAssayNameRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAssayNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}"
                ),
            templateParams = listOf(TemplateParam("assayName", request.assayName)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByAssayNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by NCBI taxon id
     *
     * Returns assay annotation records for a NCBI taxonomy id of the assay organism.
     */
    fun hazardSearchAssayAnnotationByNcbiTaxonId(
        request: HazardSearchAssayAnnotationByNcbiTaxonIdRequest
    ): CompletableFuture<AssayAnnotationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}"
                ),
            templateParams = listOf(TemplateParam("ncbiTaxonId", request.ncbiTaxonId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByNcbiTaxonIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by NCBI taxon id
     *
     * Returns assay annotation records for a NCBI taxonomy id of the assay organism.
     */
    fun hazardSearchAssayAnnotationByNcbiTaxonIdAsResult(
        request: HazardSearchAssayAnnotationByNcbiTaxonIdRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByNcbiTaxonIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}"
                ),
            templateParams = listOf(TemplateParam("ncbiTaxonId", request.ncbiTaxonId)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByNcbiTaxonIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by official gene symbol
     *
     * Returns assay annotation records whose semicolon-delimited official gene symbol list contains
     * the given symbol (case-insensitive, partial match).
     */
    fun hazardSearchAssayAnnotationByOfficialSymbol(
        request: HazardSearchAssayAnnotationByOfficialSymbolRequest
    ): CompletableFuture<AssayAnnotationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}"
                ),
            templateParams = listOf(TemplateParam("symbol", request.symbol)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByOfficialSymbolError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by official gene symbol
     *
     * Returns assay annotation records whose semicolon-delimited official gene symbol list contains
     * the given symbol (case-insensitive, partial match).
     */
    fun hazardSearchAssayAnnotationByOfficialSymbolAsResult(
        request: HazardSearchAssayAnnotationByOfficialSymbolRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByOfficialSymbolError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}"
                ),
            templateParams = listOf(TemplateParam("symbol", request.symbol)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByOfficialSymbolError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by tissue
     *
     * Returns assay annotation records matching a tissue of origin (case-insensitive).
     */
    fun hazardSearchAssayAnnotationByTissue(
        request: HazardSearchAssayAnnotationByTissueRequest
    ): CompletableFuture<AssayAnnotationSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}"
                ),
            templateParams = listOf(TemplateParam("tissue", request.tissue)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByTissueError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay annotations by tissue
     *
     * Returns assay annotation records matching a tissue of origin (case-insensitive).
     */
    fun hazardSearchAssayAnnotationByTissueAsResult(
        request: HazardSearchAssayAnnotationByTissueRequest
    ): CompletableFuture<
        ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByTissueError>
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}"
                ),
            templateParams = listOf(TemplateParam("tissue", request.tissue)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayAnnotationSearchResponse>(),
            errorType = HazardSearchAssayAnnotationByTissueError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay lists by aeid
     *
     * Returns assay list records containing an invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchAssayListByAeid(
        request: HazardSearchAssayListByAeidRequest
    ): CompletableFuture<AssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListSearchResponse>(),
            errorType = HazardSearchAssayListByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay lists by aeid
     *
     * Returns assay list records containing an invitrodb assay endpoint id (aeid).
     */
    fun hazardSearchAssayListByAeidAsResult(
        request: HazardSearchAssayListByAeidRequest
    ): CompletableFuture<ApiResult<AssayListSearchResponse, HazardSearchAssayListByAeidError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}"),
            templateParams = listOf(TemplateParam("aeid", request.aeid)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListSearchResponse>(),
            errorType = HazardSearchAssayListByAeidError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay lists by name
     *
     * Returns assay list records matching an assay collection (list) name (case-insensitive).
     */
    fun hazardSearchAssayListByName(
        request: HazardSearchAssayListByNameRequest
    ): CompletableFuture<AssayListSearchResponse> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListSearchResponse>(),
            errorType = HazardSearchAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search assay lists by name
     *
     * Returns assay list records matching an assay collection (list) name (case-insensitive).
     */
    fun hazardSearchAssayListByNameAsResult(
        request: HazardSearchAssayListByNameRequest
    ): CompletableFuture<ApiResult<AssayListSearchResponse, HazardSearchAssayListByNameError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/hazard/targeted-assays/assay-lists/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<AssayListSearchResponse>(),
            errorType = HazardSearchAssayListByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
