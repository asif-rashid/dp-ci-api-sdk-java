package com.chemicalinsightsapi.core

import com.chemicalinsightsapi.core.models.Param
import com.chemicalinsightsapi.core.models.TemplateParam
import com.chemicalinsightsapi.core.models.UrlTemplate
import com.chemicalinsightsapi.core.models.resolveBaseUrl
import java.net.URI

internal class UriFactory(
    private val templateParameterFactory: TemplateParameterFactory,
    private val queryParameterFactory: QueryParameterFactory,
) {

    fun create(
        urlTemplate: UrlTemplate,
        templateParams: List<TemplateParam>,
        queryParams: List<Param>,
    ): URI {
        val baseUrl = urlTemplate.resolveBaseUrl()
        val path = templateParameterFactory.create(urlTemplate.path, templateParams)
        val hostPath = "$baseUrl/$path"

        val query = queryParameterFactory.serialize(queryParams)
        if (query.isEmpty()) return URI.create(hostPath)

        val separator = if ('?' in hostPath) '&' else '?'
        return URI.create("$hostPath$separator$query")
    }
}

internal class TemplateParameterFactory(
    private val defaultParams: List<TemplateParam> = emptyList()
) {

    fun create(path: String, templateParams: List<TemplateParam>): String =
        (templateParams + defaultParams)
            .fold(path) { template, (key, value) ->
                template.replace(
                    "{$key}",
                    ParameterFlattener.flatten(value)
                        .joinToString(",", transform = ::percentEncode),
                )
            }
            .trimStart('/')
}

internal class QueryParameterFactory(private val defaultParams: List<Param> = emptyList()) {

    fun serialize(queryParams: List<Param>): String =
        (defaultParams + queryParams).flatMap(ParameterFlattener::flatten).joinToString("&") { field
            ->
            val delimiter = if (field.delimiter == ",") "," else percentEncode(field.delimiter)
            val value = field.items.joinToString(delimiter, transform = ::percentEncode)
            "${percentEncode(field.key)}=$value"
        }
}
