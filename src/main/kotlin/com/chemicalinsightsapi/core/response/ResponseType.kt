package com.chemicalinsightsapi.core.response

import com.chemicalinsightsapi.core.http.HttpResponse
import com.chemicalinsightsapi.core.models.CallContext

internal interface ResponseType<T> {
    fun map(response: HttpResponse, call: CallContext): T

    /**
     * Releases a value [map] produced that will not reach the caller. A type whose value keeps the
     * response open closes it here; a type that read the response whole in [map] has nothing to
     * release.
     */
    fun discard(value: T)
}
