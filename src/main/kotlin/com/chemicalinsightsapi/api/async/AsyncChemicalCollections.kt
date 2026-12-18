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
import com.chemicalinsightsapi.errors.ChemicalBatchSearchCollectionByIdError
import com.chemicalinsightsapi.errors.ChemicalBatchSearchCollectionByNameError
import com.chemicalinsightsapi.errors.ChemicalBatchSearchCollectionChemicalByCollectionGroupsError
import com.chemicalinsightsapi.errors.ChemicalGetCollectionByIdError
import com.chemicalinsightsapi.errors.ChemicalListCollectionChemicalError
import com.chemicalinsightsapi.errors.ChemicalListCollectionError
import com.chemicalinsightsapi.errors.ChemicalSearchCollectionByNameError
import com.chemicalinsightsapi.errors.ChemicalSearchCollectionChemicalByCichemIdError
import com.chemicalinsightsapi.errors.ChemicalSearchCollectionChemicalByCollectionIdError
import com.chemicalinsightsapi.models.ChemicalCollectionFullResponse
import com.chemicalinsightsapi.models.CollectionChemicalIntegrateResponse
import com.chemicalinsightsapi.models.CollectionChemicalListResponse
import com.chemicalinsightsapi.models.anyof.ChemicalCollectionsResponse
import com.chemicalinsightsapi.models.oneof.CollectionChemicalByCichemResponse
import com.chemicalinsightsapi.models.oneof.CollectionChemicalByCollectionResponse
import com.chemicalinsightsapi.requests.ChemicalBatchSearchCollectionByIdRequest
import com.chemicalinsightsapi.requests.ChemicalBatchSearchCollectionByNameRequest
import com.chemicalinsightsapi.requests.ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest
import com.chemicalinsightsapi.requests.ChemicalGetCollectionByIdRequest
import com.chemicalinsightsapi.requests.ChemicalListCollectionChemicalRequest
import com.chemicalinsightsapi.requests.ChemicalListCollectionRequest
import com.chemicalinsightsapi.requests.ChemicalSearchCollectionByNameRequest
import com.chemicalinsightsapi.requests.ChemicalSearchCollectionChemicalByCichemIdRequest
import com.chemicalinsightsapi.requests.ChemicalSearchCollectionChemicalByCollectionIdRequest
import java.util.concurrent.CompletableFuture

/** Chemical collections catalog and collection-to-chemical lookups. */
class AsyncChemicalCollections
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Search collection by collection id using request body
     *
     * Returns one collection by the public collection identifier stored in collection_id from the
     * request body. Individual collection responses expose the table primary key as id and
     * collection_id as collectionId. Returns all columns.
     */
    fun chemicalBatchSearchCollectionById(
        request: ChemicalBatchSearchCollectionByIdRequest
    ): CompletableFuture<ChemicalCollectionFullResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalBatchSearchCollectionByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by collection id using request body
     *
     * Returns one collection by the public collection identifier stored in collection_id from the
     * request body. Individual collection responses expose the table primary key as id and
     * collection_id as collectionId. Returns all columns.
     */
    fun chemicalBatchSearchCollectionByIdAsResult(
        request: ChemicalBatchSearchCollectionByIdRequest
    ): CompletableFuture<
        ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-id"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalBatchSearchCollectionByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by name using request body
     *
     * Returns one collection by name from request body. Individual collection responses expose the
     * table primary key as id and collection_id as collectionId. Returns all columns.
     */
    fun chemicalBatchSearchCollectionByName(
        request: ChemicalBatchSearchCollectionByNameRequest
    ): CompletableFuture<ChemicalCollectionFullResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-name"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalBatchSearchCollectionByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by name using request body
     *
     * Returns one collection by name from request body. Individual collection responses expose the
     * table primary key as id and collection_id as collectionId. Returns all columns.
     */
    fun chemicalBatchSearchCollectionByNameAsResult(
        request: ChemicalBatchSearchCollectionByNameRequest
    ): CompletableFuture<
        ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-name"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalBatchSearchCollectionByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Integrate chemicals across collection groups
     *
     * Returns chemicals from the union of collection ids within each group and the intersection
     * across groups. Supports up to three groups and five collection ids per group. Empty groups
     * are ignored; zero effective groups and no matches return an empty array.
     */
    fun chemicalBatchSearchCollectionChemicalByCollectionGroups(
        request: ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest
    ): CompletableFuture<List<CollectionChemicalIntegrateResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals/integrate"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<CollectionChemicalIntegrateResponse>>(),
            errorType = ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Integrate chemicals across collection groups
     *
     * Returns chemicals from the union of collection ids within each group and the intersection
     * across groups. Supports up to three groups and five collection ids per group. Empty groups
     * are ignored; zero effective groups and no matches return an empty array.
     */
    fun chemicalBatchSearchCollectionChemicalByCollectionGroupsAsResult(
        request: ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest
    ): CompletableFuture<
        ApiResult<
            List<CollectionChemicalIntegrateResponse>,
            ChemicalBatchSearchCollectionChemicalByCollectionGroupsError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals/integrate"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<CollectionChemicalIntegrateResponse>>(),
            errorType = ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by collection id
     *
     * Returns one collection by the public collection identifier stored in collection_id.
     * Individual collection responses expose the table primary key as id and collection_id as
     * collectionId. Returns all columns.
     */
    fun chemicalGetCollectionById(
        request: ChemicalGetCollectionByIdRequest
    ): CompletableFuture<ChemicalCollectionFullResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-id/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalGetCollectionByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by collection id
     *
     * Returns one collection by the public collection identifier stored in collection_id.
     * Individual collection responses expose the table primary key as id and collection_id as
     * collectionId. Returns all columns.
     */
    fun chemicalGetCollectionByIdAsResult(
        request: ChemicalGetCollectionByIdRequest
    ): CompletableFuture<
        ApiResult<ChemicalCollectionFullResponse, ChemicalGetCollectionByIdError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-id/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalGetCollectionByIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get collection catalog
     *
     * Individual collection responses expose the table primary key as id and collection_id as
     * collectionId. Without projection, returns a keyset page ordered by internal id, with total
     * equal to the page size. This replaces the former default unpaginated array; use
     * projection=full for the previous behavior. Traversal is not a snapshot. page, size and sort
     * are not supported on the paginated branch. With an explicit projection, returns the existing
     * unpaginated projection array; pagination parameters are ignored. Aggregate histogram
     * projections are summaries and do not expose collection identifiers.
     */
    fun chemicalListCollection(
        request: ChemicalListCollectionRequest
    ): CompletableFuture<ChemicalCollectionsResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collections"),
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
            responseType = JsonResponse.of<ChemicalCollectionsResponse>(),
            errorType = ChemicalListCollectionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Get collection catalog
     *
     * Individual collection responses expose the table primary key as id and collection_id as
     * collectionId. Without projection, returns a keyset page ordered by internal id, with total
     * equal to the page size. This replaces the former default unpaginated array; use
     * projection=full for the previous behavior. Traversal is not a snapshot. page, size and sort
     * are not supported on the paginated branch. With an explicit projection, returns the existing
     * unpaginated projection array; pagination parameters are ignored. Aggregate histogram
     * projections are summaries and do not expose collection identifiers.
     */
    fun chemicalListCollectionAsResult(
        request: ChemicalListCollectionRequest
    ): CompletableFuture<ApiResult<ChemicalCollectionsResponse, ChemicalListCollectionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collections"),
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
            responseType = JsonResponse.of<ChemicalCollectionsResponse>(),
            errorType = ChemicalListCollectionError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List collection-chemical links
     *
     * Returns link records ordered by internal id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListCollectionChemical(
        request: ChemicalListCollectionChemicalRequest
    ): CompletableFuture<CollectionChemicalListResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CollectionChemicalListResponse>(),
            errorType = ChemicalListCollectionChemicalError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * List collection-chemical links
     *
     * Returns link records ordered by internal id. total is the page size. Traversal is not a
     * snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not
     * supported.
     */
    fun chemicalListCollectionChemicalAsResult(
        request: ChemicalListCollectionChemicalRequest
    ): CompletableFuture<
        ApiResult<CollectionChemicalListResponse, ChemicalListCollectionChemicalError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collection/chemicals"),
            templateParams = emptyList(),
            queryParams =
                listOf(Param("limit", request.limit), Param("nextCursor", request.nextCursor)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CollectionChemicalListResponse>(),
            errorType = ChemicalListCollectionChemicalError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by name
     *
     * Returns one collection by name. Individual collection responses expose the table primary key
     * as id and collection_id as collectionId. Returns all columns.
     */
    fun chemicalSearchCollectionByName(
        request: ChemicalSearchCollectionByNameRequest
    ): CompletableFuture<ChemicalCollectionFullResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalSearchCollectionByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection by name
     *
     * Returns one collection by name. Individual collection responses expose the table primary key
     * as id and collection_id as collectionId. Returns all columns.
     */
    fun chemicalSearchCollectionByNameAsResult(
        request: ChemicalSearchCollectionByNameRequest
    ): CompletableFuture<
        ApiResult<ChemicalCollectionFullResponse, ChemicalSearchCollectionByNameError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/collections/search/by-name/{name}"),
            templateParams = listOf(TemplateParam("name", request.name)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalCollectionFullResponse>(),
            errorType = ChemicalSearchCollectionByNameError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection chemicals by cichem id
     *
     * Returns all link rows for a cichem id. Projection controls response shape: full (link row
     * columns), chemicaldetails (link row columns plus chemical details fields),
     * cipher-chm-cols/cipher-exp-cols/cipher-hzd-cols/cipher-tk-cols
     * (Chemistry/Exposure/Hazard/TK-cipher collections containing the chemical with domain-type tag
     * names aggregated into collectionTypes), or
     * cipher-chm-cols-histo/cipher-exp-cols-histo/cipher-hzd-cols-histo/cipher-tk-cols-histo
     * (histogram of domain tag names across the corresponding cipher collections containing the
     * chemical, plus an Unspecified bucket for collections with no domain tag).
     */
    fun chemicalSearchCollectionChemicalByCichemId(
        request: ChemicalSearchCollectionChemicalByCichemIdRequest
    ): CompletableFuture<List<CollectionChemicalByCichemResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/chemical/collection/chemicals/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CollectionChemicalByCichemResponse>>(),
            errorType = ChemicalSearchCollectionChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection chemicals by cichem id
     *
     * Returns all link rows for a cichem id. Projection controls response shape: full (link row
     * columns), chemicaldetails (link row columns plus chemical details fields),
     * cipher-chm-cols/cipher-exp-cols/cipher-hzd-cols/cipher-tk-cols
     * (Chemistry/Exposure/Hazard/TK-cipher collections containing the chemical with domain-type tag
     * names aggregated into collectionTypes), or
     * cipher-chm-cols-histo/cipher-exp-cols-histo/cipher-hzd-cols-histo/cipher-tk-cols-histo
     * (histogram of domain tag names across the corresponding cipher collections containing the
     * chemical, plus an Unspecified bucket for collections with no domain tag).
     */
    fun chemicalSearchCollectionChemicalByCichemIdAsResult(
        request: ChemicalSearchCollectionChemicalByCichemIdRequest
    ): CompletableFuture<
        ApiResult<
            List<CollectionChemicalByCichemResponse>,
            ChemicalSearchCollectionChemicalByCichemIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/chemical/collection/chemicals/search/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CollectionChemicalByCichemResponse>>(),
            errorType = ChemicalSearchCollectionChemicalByCichemIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection chemicals by collection id
     *
     * Returns all link rows for a collection id. Projection controls response shape: full (link row
     * columns) or chemicaldetails (link row columns plus chemical identifier fields).
     */
    fun chemicalSearchCollectionChemicalByCollectionId(
        request: ChemicalSearchCollectionChemicalByCollectionIdRequest
    ): CompletableFuture<List<CollectionChemicalByCollectionResponse>> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_(
                    "/chemical/collection/chemicals/search/by-collection-id/{collectionId}"
                ),
            templateParams = listOf(TemplateParam("collectionId", request.collectionId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CollectionChemicalByCollectionResponse>>(),
            errorType = ChemicalSearchCollectionChemicalByCollectionIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search collection chemicals by collection id
     *
     * Returns all link rows for a collection id. Projection controls response shape: full (link row
     * columns) or chemicaldetails (link row columns plus chemical identifier fields).
     */
    fun chemicalSearchCollectionChemicalByCollectionIdAsResult(
        request: ChemicalSearchCollectionChemicalByCollectionIdRequest
    ): CompletableFuture<
        ApiResult<
            List<CollectionChemicalByCollectionResponse>,
            ChemicalSearchCollectionChemicalByCollectionIdError,
        >
    > =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_(
                    "/chemical/collection/chemicals/search/by-collection-id/{collectionId}"
                ),
            templateParams = listOf(TemplateParam("collectionId", request.collectionId)),
            queryParams = listOf(Param("projection", request.projection)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<CollectionChemicalByCollectionResponse>>(),
            errorType = ChemicalSearchCollectionChemicalByCollectionIdError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
