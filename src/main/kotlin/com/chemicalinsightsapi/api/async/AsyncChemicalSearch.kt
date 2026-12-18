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
import com.chemicalinsightsapi.core.request.TextRequest
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.ChemicalBatchSearchChemicalByEqualError
import com.chemicalinsightsapi.errors.ChemicalSearchChemicalByContainError
import com.chemicalinsightsapi.errors.ChemicalSearchChemicalByEqualError
import com.chemicalinsightsapi.errors.ChemicalSearchChemicalByStartWithError
import com.chemicalinsightsapi.models.ChemicalBatchSearchResponse
import com.chemicalinsightsapi.models.ChemicalSearchStandardSearchResponse
import com.chemicalinsightsapi.requests.ChemicalBatchSearchChemicalByEqualRequest
import com.chemicalinsightsapi.requests.ChemicalSearchChemicalByContainRequest
import com.chemicalinsightsapi.requests.ChemicalSearchChemicalByEqualRequest
import com.chemicalinsightsapi.requests.ChemicalSearchChemicalByStartWithRequest
import java.util.concurrent.CompletableFuture

/** Chemical search by name, identifier or modified search value. */
class AsyncChemicalSearch
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Batch search chemicals by modified value equality
     *
     * Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank
     * lines. Uses the same normalization and equality lookup as GET equal, with no prefix/contains
     * fallback. The number of nonblank terms is limited to the shared batch maximum (see API
     * limits), with 255 characters per trimmed term (configurable) and 1,048,576 request-body bytes
     * (configurable). Validates the whole batch before lookup. Returns all exact matches, grouped
     * by input order and ordered by rank, search value and id within each term. Repeated inputs and
     * duplicate chemicals are retained. isDuplicate is true if a nonblank cichemId was already
     * returned in this request, otherwise false. Each unmatched term returns one row with null
     * chemical fields, the submitted searchValue, existing no-match messages in searchMsg and
     * CASRN/InChIKey suggestions when available. Matched rows have empty searchMsg and suggestions.
     * No projection, sorting or result truncation.
     */
    fun chemicalBatchSearchChemicalByEqual(
        request: ChemicalBatchSearchChemicalByEqualRequest
    ): CompletableFuture<List<ChemicalBatchSearchResponse>> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/search/equal"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = TextRequest(request.body),
            responseType = JsonResponse.of<List<ChemicalBatchSearchResponse>>(),
            errorType = ChemicalBatchSearchChemicalByEqualError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Batch search chemicals by modified value equality
     *
     * Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank
     * lines. Uses the same normalization and equality lookup as GET equal, with no prefix/contains
     * fallback. The number of nonblank terms is limited to the shared batch maximum (see API
     * limits), with 255 characters per trimmed term (configurable) and 1,048,576 request-body bytes
     * (configurable). Validates the whole batch before lookup. Returns all exact matches, grouped
     * by input order and ordered by rank, search value and id within each term. Repeated inputs and
     * duplicate chemicals are retained. isDuplicate is true if a nonblank cichemId was already
     * returned in this request, otherwise false. Each unmatched term returns one row with null
     * chemical fields, the submitted searchValue, existing no-match messages in searchMsg and
     * CASRN/InChIKey suggestions when available. Matched rows have empty searchMsg and suggestions.
     * No projection, sorting or result truncation.
     */
    fun chemicalBatchSearchChemicalByEqualAsResult(
        request: ChemicalBatchSearchChemicalByEqualRequest
    ): CompletableFuture<
        ApiResult<List<ChemicalBatchSearchResponse>, ChemicalBatchSearchChemicalByEqualError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/search/equal"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = TextRequest(request.body),
            responseType = JsonResponse.of<List<ChemicalBatchSearchResponse>>(),
            errorType = ChemicalBatchSearchChemicalByEqualError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by modified value contains
     *
     * Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey
     * and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced
     * with space; LIKE wildcards escaped) and returns rows whose modified value contains the
     * normalized word.
     */
    fun chemicalSearchChemicalByContain(
        request: ChemicalSearchChemicalByContainRequest
    ): CompletableFuture<ChemicalSearchStandardSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/search/contain/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByContainError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by modified value contains
     *
     * Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey
     * and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced
     * with space; LIKE wildcards escaped) and returns rows whose modified value contains the
     * normalized word.
     */
    fun chemicalSearchChemicalByContainAsResult(
        request: ChemicalSearchChemicalByContainRequest
    ): CompletableFuture<
        ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByContainError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/search/contain/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByContainError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by modified value equality
     *
     * Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey
     * and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced
     * with space; LIKE wildcards escaped) and returns rows whose modified value exactly matches the
     * normalized word.
     */
    fun chemicalSearchChemicalByEqual(
        request: ChemicalSearchChemicalByEqualRequest
    ): CompletableFuture<ChemicalSearchStandardSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/search/equal/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByEqualError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by modified value equality
     *
     * Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey
     * and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced
     * with space; LIKE wildcards escaped) and returns rows whose modified value exactly matches the
     * normalized word.
     */
    fun chemicalSearchChemicalByEqualAsResult(
        request: ChemicalSearchChemicalByEqualRequest
    ): CompletableFuture<
        ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByEqualError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/search/equal/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByEqualError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by identifier, name or value prefix
     *
     * Multi-step chemical search.
     *
     * 1. Pre-processing: trim + uppercase; EC numbers (NNN-NNN-N), CASRN (leading zeros stripped),
     *    InChIKeys and numeric values (e.g. partial CASRN `1912-24`) keep their dashes; unicode
     *    dashes are normalized; otherwise `-` is replaced by a space.
     * 2. Exact step: rows whose modified value equals the word (or the word without spaces) for the
     *    configured identifier/name types.
     * 3. Prefix step (skipped for CASRN, CI chemical/compound ids, DTXSID/DTXCID, or when the first
     *    exact hit is a CASRN): rows whose modified value starts with the word, limited to `top`.
     *    InChIKey values are included only when the word is at least 14 characters long.
     * 4. Post-processing: exact rows first, de-duplicated by chemical (first row wins), limited to
     *    `top`.
     *
     * No match returns `200` with empty `data`, explanatory `messages` and optional `suggestions`
     * (e.g. a formatted CASRN for digits-only input, or related InChIKeys).
     */
    fun chemicalSearchChemicalByStartWith(
        request: ChemicalSearchChemicalByStartWithRequest
    ): CompletableFuture<ChemicalSearchStandardSearchResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/chemical/search/start-with/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = listOf(Param("top", request.top)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByStartWithError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )

    /**
     * Search chemicals by identifier, name or value prefix
     *
     * Multi-step chemical search.
     *
     * 1. Pre-processing: trim + uppercase; EC numbers (NNN-NNN-N), CASRN (leading zeros stripped),
     *    InChIKeys and numeric values (e.g. partial CASRN `1912-24`) keep their dashes; unicode
     *    dashes are normalized; otherwise `-` is replaced by a space.
     * 2. Exact step: rows whose modified value equals the word (or the word without spaces) for the
     *    configured identifier/name types.
     * 3. Prefix step (skipped for CASRN, CI chemical/compound ids, DTXSID/DTXCID, or when the first
     *    exact hit is a CASRN): rows whose modified value starts with the word, limited to `top`.
     *    InChIKey values are included only when the word is at least 14 characters long.
     * 4. Post-processing: exact rows first, de-duplicated by chemical (first row wins), limited to
     *    `top`.
     *
     * No match returns `200` with empty `data`, explanatory `messages` and optional `suggestions`
     * (e.g. a formatted CASRN for digits-only input, or related InChIKeys).
     */
    fun chemicalSearchChemicalByStartWithAsResult(
        request: ChemicalSearchChemicalByStartWithRequest
    ): CompletableFuture<
        ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByStartWithError>
    > =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/chemical/search/start-with/{word}"),
            templateParams = listOf(TemplateParam("word", request.word)),
            queryParams = listOf(Param("top", request.top)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<ChemicalSearchStandardSearchResponse>(),
            errorType = ChemicalSearchChemicalByStartWithError.errorType,
            auth = AuthScheme.any(auth.apiKeyHeader, auth.apiKeyQuery),
        )
}
