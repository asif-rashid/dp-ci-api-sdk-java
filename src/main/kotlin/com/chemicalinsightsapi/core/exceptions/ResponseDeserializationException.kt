package com.chemicalinsightsapi.core.exceptions

import com.chemicalinsightsapi.core.models.CallContext

class ResponseDeserializationException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    cause: RuntimeException,
) : ApiException(message, call, statusCode, headers, cause)
