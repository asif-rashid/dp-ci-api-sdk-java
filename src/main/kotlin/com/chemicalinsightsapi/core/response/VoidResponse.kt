package com.chemicalinsightsapi.core.response

import com.chemicalinsightsapi.core.http.HttpResponse
import com.chemicalinsightsapi.core.models.CallContext

internal object VoidResponse : ResponseType<Void?> {
    override fun map(response: HttpResponse, call: CallContext): Void? {
        response.close()
        return null
    }

    override fun discard(value: Void?) {}
}
