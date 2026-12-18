package com.chemicalinsightsapi

import com.chemicalinsightsapi.core.http.HttpClient
import com.chemicalinsightsapi.core.retry.RetryConfiguration
import java.time.Clock
import java.time.Duration
import java.util.function.Supplier

class ClientConfiguration
private constructor(
    val serverConfiguration: ServerConfiguration,
    internal val httpClient: HttpClient?,
    internal val okHttpClient: okhttp3.OkHttpClient?,
    val clock: Clock,
    val retry: RetryConfiguration,
    val idleTimeout: Duration,
    internal val apiKeyHeader: String?,
    internal val apiKeyHeaderProvider: Supplier<String?>?,
    internal val apiKeyQuery: String?,
    internal val apiKeyQueryProvider: Supplier<String?>?,
) {

    class Builder {
        private var serverConfiguration: ServerConfiguration = ServerConfiguration.default()
        private var httpClient: HttpClient? = null
        private var okHttpClient: okhttp3.OkHttpClient? = null
        private var clock: Clock = Clock.systemUTC()
        private var retry: RetryConfiguration = RetryConfiguration.default()
        private var idleTimeout: Duration = Duration.ofMinutes(10)
        private var apiKeyHeader: String? = null
        private var apiKeyHeaderProvider: Supplier<String?>? = null
        private var apiKeyQuery: String? = null
        private var apiKeyQueryProvider: Supplier<String?>? = null

        fun serverConfiguration(serverConfiguration: ServerConfiguration): Builder = apply {
            this.serverConfiguration = serverConfiguration
        }

        fun httpClient(httpClient: HttpClient): Builder = apply {
            this.httpClient = httpClient
            this.okHttpClient = null
        }

        fun httpClient(httpClient: okhttp3.OkHttpClient): Builder = apply {
            this.httpClient = null
            this.okHttpClient = httpClient
        }

        fun clock(clock: Clock): Builder = apply { this.clock = clock }

        fun retry(retry: RetryConfiguration): Builder = apply { this.retry = retry }

        fun idleTimeout(idleTimeout: Duration): Builder = apply { this.idleTimeout = idleTimeout }

        /** API key sent in the x-api-key header. Request one with POST /apikey/request. */
        fun apiKeyHeader(apiKeyHeader: String): Builder = apply { this.apiKeyHeader = apiKeyHeader }

        fun apiKeyHeaderProvider(apiKeyHeaderProvider: Supplier<String?>): Builder = apply {
            this.apiKeyHeaderProvider = apiKeyHeaderProvider
        }

        /** API key sent as the api_key query parameter. The header is preferred. */
        fun apiKeyQuery(apiKeyQuery: String): Builder = apply { this.apiKeyQuery = apiKeyQuery }

        fun apiKeyQueryProvider(apiKeyQueryProvider: Supplier<String?>): Builder = apply {
            this.apiKeyQueryProvider = apiKeyQueryProvider
        }

        fun build(): ClientConfiguration {
            require(!idleTimeout.isNegative) {
                "idleTimeout must not be negative; zero is no limit: $idleTimeout"
            }
            return ClientConfiguration(
                serverConfiguration,
                httpClient,
                okHttpClient,
                clock,
                retry,
                idleTimeout,
                apiKeyHeader,
                apiKeyHeaderProvider,
                apiKeyQuery,
                apiKeyQueryProvider,
            )
        }
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()
    }
}
