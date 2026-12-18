package com.chemicalinsightsapi.core.request

import com.chemicalinsightsapi.core.http.HttpRequestBody

internal interface RequestType {
    val canRetry: Boolean

    fun toHttpRequestBody(): HttpRequestBody?
}
