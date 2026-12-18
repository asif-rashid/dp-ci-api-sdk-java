package com.chemicalinsightsapi.servers

import com.chemicalinsightsapi.core.models.UrlTemplate

class TertiaryServerConfiguration private constructor(val baseUrl: String) {

    internal fun resolve(path: String): UrlTemplate = UrlTemplate(baseUrl, path)

    class Builder {
        private var baseUrl = "https://ulri-ci-api-dev-01.azurewebsites.net"

        fun baseUrl(baseUrl: String): Builder = apply { this.baseUrl = baseUrl }

        fun build(): TertiaryServerConfiguration = TertiaryServerConfiguration(baseUrl)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): TertiaryServerConfiguration = builder().build()
    }
}
