package com.chemicalinsightsapi.core.exceptions

import com.chemicalinsightsapi.core.errorresponse.ApiError
import com.chemicalinsightsapi.core.models.CallContext
import java.util.Optional

abstract class ApiErrorException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
) : ApiException(message, call, statusCode, headers, null) {

    abstract val error: ApiError

    fun <E : ApiError> errorAs(type: Class<E>): Optional<E> =
        if (type.isInstance(error)) Optional.of(type.cast(error)) else Optional.empty()
}
