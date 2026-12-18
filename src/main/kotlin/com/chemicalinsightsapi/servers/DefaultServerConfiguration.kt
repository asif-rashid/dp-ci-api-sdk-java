package com.chemicalinsightsapi.servers

import com.chemicalinsightsapi.core.models.UrlTemplate

class DefaultServerConfiguration private constructor(val baseUrl: String) {

    internal fun resolve(path: String): UrlTemplate = UrlTemplate(baseUrl, path)

    class Builder {
        private var baseUrl = "https://api.chemicalinsights.ul.org"

        fun baseUrl(baseUrl: String): Builder = apply { this.baseUrl = baseUrl }

        fun build(): DefaultServerConfiguration = DefaultServerConfiguration(baseUrl)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): DefaultServerConfiguration = builder().build()
    }
}
