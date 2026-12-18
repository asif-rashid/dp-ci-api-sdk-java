package com.chemicalinsightsapi.api

import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.models.TemplateParam
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.request.JsonRequest
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.errors.CreateColumnsError
import com.chemicalinsightsapi.errors.CreateGridError
import com.chemicalinsightsapi.errors.GetAllHelpContentError
import com.chemicalinsightsapi.errors.GetAllLinkSpecsError
import com.chemicalinsightsapi.errors.GetByGridKeyError
import com.chemicalinsightsapi.models.GridColumnCreatedResponse
import com.chemicalinsightsapi.models.GridConfigResponse
import com.chemicalinsightsapi.models.HelpContentResponse
import com.chemicalinsightsapi.models.LinkSpecResponse
import com.chemicalinsightsapi.requests.CreateColumnsRequest
import com.chemicalinsightsapi.requests.CreateGridRequest
import com.chemicalinsightsapi.requests.GetByGridKeyRequest

/**
 * UI configuration used by the Navigator frontend: grid configuration, link specifications and help
 * content.
 */
class PlatformUiConfig
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Create one or more columns for an existing grid
     *
     * Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array
     * of column definitions. All columns are validated before any are inserted (all-or-nothing).
     * fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and
     * across existing columns.
     */
    fun createColumns(request: CreateColumnsRequest): List<GridColumnCreatedResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/grid/{gridKey}/columns"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<GridColumnCreatedResponse>>(),
            errorType = CreateColumnsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create one or more columns for an existing grid
     *
     * Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array
     * of column definitions. All columns are validated before any are inserted (all-or-nothing).
     * fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and
     * across existing columns.
     */
    fun createColumnsAsResult(
        request: CreateColumnsRequest
    ): ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/grid/{gridKey}/columns"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<List<GridColumnCreatedResponse>>(),
            errorType = CreateColumnsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create a grid configuration
     *
     * Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.
     */
    fun createGrid(request: CreateGridRequest): GridConfigResponse =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/grid"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = CreateGridError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Create a grid configuration
     *
     * Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.
     */
    fun createGridAsResult(
        request: CreateGridRequest
    ): ApiResult<GridConfigResponse, CreateGridError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/grid"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = CreateGridError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all UI help content records
     *
     * Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend
     * loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array
     * when no records are configured.
     */
    fun getAllHelpContent(): List<HelpContentResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/help-content"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HelpContentResponse>>(),
            errorType = GetAllHelpContentError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all UI help content records
     *
     * Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend
     * loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array
     * when no records are configured.
     */
    fun getAllHelpContentAsResult(): ApiResult<List<HelpContentResponse>, GetAllHelpContentError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/help-content"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<HelpContentResponse>>(),
            errorType = GetAllHelpContentError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all active UI link specifications
     *
     * Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows
     * where is_active = true are returned. The frontend loads this at startup and resolves link
     * behavior by linkKey. Returns an empty array when no active records are configured.
     */
    fun getAllLinkSpecs(): List<LinkSpecResponse> =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/link-specs"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<LinkSpecResponse>>(),
            errorType = GetAllLinkSpecsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get all active UI link specifications
     *
     * Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows
     * where is_active = true are returned. The frontend loads this at startup and resolves link
     * behavior by linkKey. Returns an empty array when no active records are configured.
     */
    fun getAllLinkSpecsAsResult(): ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/link-specs"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<List<LinkSpecResponse>>(),
            errorType = GetAllLinkSpecsError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get grid configuration by grid key
     *
     * Returns the grid configuration including ordered active column definitions for the given
     * unique grid key. Only active grids and active columns are returned. Columns are ordered by
     * display order. When detailGridKey is set, the detail grid is loaded and included one level
     * deep.
     */
    fun getByGridKey(request: GetByGridKeyRequest): GridConfigResponse =
        rawClient.execute(
            urlTemplate = server.default_("/ui-config/grid/search/by-grid-key/{gridKey}"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = GetByGridKeyError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Get grid configuration by grid key
     *
     * Returns the grid configuration including ordered active column definitions for the given
     * unique grid key. Only active grids and active columns are returned. Columns are ordered by
     * display order. When detailGridKey is set, the detail grid is loaded and included one level
     * deep.
     */
    fun getByGridKeyAsResult(
        request: GetByGridKeyRequest
    ): ApiResult<GridConfigResponse, GetByGridKeyError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/ui-config/grid/search/by-grid-key/{gridKey}"),
            templateParams = listOf(TemplateParam("gridKey", request.gridKey)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<GridConfigResponse>(),
            errorType = GetByGridKeyError.errorType,
            auth = AuthScheme.none(),
        )
}
