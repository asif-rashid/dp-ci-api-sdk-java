package com.chemicalinsightsapi.core.models

internal data class UrlTemplate(
    val baseUrl: String,
    val path: String,
    val variables: List<ServerVariable> = emptyList(),
)

internal fun UrlTemplate.resolveBaseUrl(): String =
    variables
        .fold(baseUrl) { resolved, (key, value) -> resolved.replace("{$key}", value) }
        .trimEnd('/')
