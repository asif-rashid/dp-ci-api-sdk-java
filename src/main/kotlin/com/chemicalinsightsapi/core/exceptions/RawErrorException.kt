package com.chemicalinsightsapi.core.exceptions

import com.chemicalinsightsapi.core.errorresponse.RawError
import com.chemicalinsightsapi.core.models.CallContext

class RawErrorException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: RawError,
) : ApiErrorException(message, call, statusCode, headers)
