package com.chemicalinsightsapi

import com.chemicalinsightsapi.core.auth.AuthScheme
import com.chemicalinsightsapi.core.auth.apikey.ApiKeyHeaderScheme
import com.chemicalinsightsapi.core.auth.apikey.ApiKeyQueryScheme
import com.chemicalinsightsapi.core.environmentVariable

internal class AuthSchemes(configuration: ClientConfiguration) {

    val apiKeyHeader: AuthScheme =
        ApiKeyHeaderScheme.create(
            "apiKeyHeader",
            "x-api-key",
            configuration.apiKeyHeaderProvider,
            configuration.apiKeyHeader
                ?: environmentVariable("CHEMICAL_INSIGHTS_API_API_KEY_HEADER"),
        )

    val apiKeyQuery: AuthScheme =
        ApiKeyQueryScheme.create(
            "apiKeyQuery",
            "api_key",
            configuration.apiKeyQueryProvider,
            configuration.apiKeyQuery ?: environmentVariable("CHEMICAL_INSIGHTS_API_API_KEY_QUERY"),
        )
}
