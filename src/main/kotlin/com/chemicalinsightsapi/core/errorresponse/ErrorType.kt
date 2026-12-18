package com.chemicalinsightsapi.core.errorresponse

import com.chemicalinsightsapi.core.http.HttpResponse
import com.chemicalinsightsapi.core.models.CallContext

internal fun interface ErrorType<E : ApiError> {
    fun map(response: HttpResponse, call: CallContext): E
}
