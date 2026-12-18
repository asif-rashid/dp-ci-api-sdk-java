package com.chemicalinsightsapi

import com.chemicalinsightsapi.core.models.UrlTemplate

internal class Server(private val configuration: ServerConfiguration) {

    fun default_(path: String): UrlTemplate = configuration.default_.resolve(path)

    fun secondary(path: String): UrlTemplate = configuration.secondary.resolve(path)

    fun tertiary(path: String): UrlTemplate = configuration.tertiary.resolve(path)

    fun quaternary(path: String): UrlTemplate = configuration.quaternary.resolve(path)
}
