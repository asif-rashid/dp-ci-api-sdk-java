package com.chemicalinsightsapi.core.request

import com.chemicalinsightsapi.core.http.HttpRequestBody

internal object EmptyBody : RequestType {
    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody? = null
}
