package com.chemicalinsightsapi.core.models

internal data class Param(
    val key: String?,
    val value: Any?,
    val format: SerializationFormat = SerializationFormat.PLAIN,
) {
    constructor(value: Any?) : this(null, value)
}
