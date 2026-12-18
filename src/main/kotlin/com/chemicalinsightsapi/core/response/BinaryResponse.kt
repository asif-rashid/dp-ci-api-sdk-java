package com.chemicalinsightsapi.core.response

import com.chemicalinsightsapi.core.http.HttpResponse
import com.chemicalinsightsapi.core.models.BinaryContent
import com.chemicalinsightsapi.core.models.CallContext
import java.net.URLDecoder

internal object BinaryResponse : ResponseType<BinaryContent> {
    override fun map(response: HttpResponse, call: CallContext): BinaryContent =
        BinaryContent.builder(response.body)
            .contentType(response.header("Content-Type") ?: OCTET_STREAM)
            .fileName(fileName(response.header("Content-Disposition")))
            .contentLength(contentLength(response.header("Content-Length")))
            .build()

    override fun discard(value: BinaryContent) = value.close()

    private const val OCTET_STREAM = "application/octet-stream"
}

/** The first value of [name], whatever case the transport kept it in. */
internal fun HttpResponse.header(name: String): String? = headers[name]?.firstOrNull()

internal fun fileName(contentDisposition: String?): String? {
    if (contentDisposition == null) return null
    val parameters = contentDisposition.split(';').drop(1).map { parameter -> parameter.trim() }
    val extended = parameters.firstOrNull { parameter ->
        parameter.startsWith(
            "filename*=",
            ignoreCase = true,
        )
    }
    if (extended != null) {
        val encoded = extended.substringAfter('=').substringAfter("''")
        try {
            return URLDecoder.decode(encoded.replace("+", "%2B"), "UTF-8")
        } catch (_: IllegalArgumentException) {
            // Not RFC 5987 text (a bad percent escape); the plain name, if any, stands in for it.
        }
    }
    return parameters
        .firstOrNull { parameter ->
            parameter.startsWith(
                "filename=",
                ignoreCase = true,
            )
        }
        ?.substringAfter('=')
        ?.trim('"')
}

private fun contentLength(header: String?): Long? =
    header?.trim()?.toLongOrNull()?.takeIf { length -> length >= 0 }
