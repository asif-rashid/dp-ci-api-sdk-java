package com.chemicalinsightsapi.api

import com.chemicalinsightsapi.Server
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.http.HttpMethod
import com.chemicalinsightsapi.core.models.ApiResult
import com.chemicalinsightsapi.core.models.BinaryContent
import com.chemicalinsightsapi.core.models.Param
import com.chemicalinsightsapi.core.models.TemplateParam
import com.chemicalinsightsapi.core.request.EmptyBody
import com.chemicalinsightsapi.core.response.BinaryResponse
import com.chemicalinsightsapi.errors.ChemicalGetImageByCichemIdError
import com.chemicalinsightsapi.requests.ChemicalGetImageByCichemIdRequest

/** Chemical structure image rendering from SMILES. */
class ChemicalImage
internal constructor(private val rawClient: RawClient, private val server: Server) {

    /**
     * Render chemical structure image
     *
     * Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the
     * given cichem_id.
     */
    fun chemicalGetImageByCichemId(request: ChemicalGetImageByCichemIdRequest): BinaryContent =
        rawClient.execute(
            urlTemplate = server.default_("/chemical/image/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("type", request.type)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = BinaryResponse,
            errorType = ChemicalGetImageByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )

    /**
     * Render chemical structure image
     *
     * Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the
     * given cichem_id.
     */
    fun chemicalGetImageByCichemIdAsResult(
        request: ChemicalGetImageByCichemIdRequest
    ): ApiResult<BinaryContent, ChemicalGetImageByCichemIdError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/chemical/image/by-cichem-id/{cichemId}"),
            templateParams = listOf(TemplateParam("cichemId", request.cichemId)),
            queryParams = listOf(Param("type", request.type)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = BinaryResponse,
            errorType = ChemicalGetImageByCichemIdError.errorType,
            auth = AuthScheme.none(),
        )
}
