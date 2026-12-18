package com.chemicalinsightsapi

import com.chemicalinsightsapi.api.ChemicalCollections
import com.chemicalinsightsapi.api.ChemicalDetails
import com.chemicalinsightsapi.api.ChemicalIdentifiers
import com.chemicalinsightsapi.api.ChemicalImage
import com.chemicalinsightsapi.api.ChemicalProperties
import com.chemicalinsightsapi.api.ChemicalReferenceData
import com.chemicalinsightsapi.api.ChemicalSearch
import com.chemicalinsightsapi.api.ExposureCache
import com.chemicalinsightsapi.api.ExposureCdrConsumer
import com.chemicalinsightsapi.api.ExposureCdrIndustrial
import com.chemicalinsightsapi.api.ExposureEmission
import com.chemicalinsightsapi.api.ExposureFunctionalUse
import com.chemicalinsightsapi.api.ExposureHttk
import com.chemicalinsightsapi.api.ExposureInVitroTk
import com.chemicalinsightsapi.api.ExposureIntake
import com.chemicalinsightsapi.api.ExposureIvive
import com.chemicalinsightsapi.api.ExposureIviveInVivo
import com.chemicalinsightsapi.api.ExposureListPresence
import com.chemicalinsightsapi.api.ExposureMedia
import com.chemicalinsightsapi.api.ExposureProducts
import com.chemicalinsightsapi.api.ExposureTkSummary
import com.chemicalinsightsapi.api.ExposureUseDefinitions
import com.chemicalinsightsapi.api.ExposureUseSummary
import com.chemicalinsightsapi.api.HazardAssayAnnotation
import com.chemicalinsightsapi.api.HazardAssayBioactivity
import com.chemicalinsightsapi.api.HazardAssayMc
import com.chemicalinsightsapi.api.HazardAssaySc
import com.chemicalinsightsapi.api.HazardAssessments
import com.chemicalinsightsapi.api.HazardHtpp
import com.chemicalinsightsapi.api.HazardHttr
import com.chemicalinsightsapi.api.HazardInVivo
import com.chemicalinsightsapi.api.HazardModelsSummary
import com.chemicalinsightsapi.api.HazardOpera
import com.chemicalinsightsapi.api.HazardSkinSensitization
import com.chemicalinsightsapi.api.HazardToxCast
import com.chemicalinsightsapi.api.PlatformApiKeys
import com.chemicalinsightsapi.api.PlatformUiConfig
import com.chemicalinsightsapi.core.HeadersFactory
import com.chemicalinsightsapi.core.QueryParameterFactory
import com.chemicalinsightsapi.core.RawClient
import com.chemicalinsightsapi.core.TemplateParameterFactory
import com.chemicalinsightsapi.core.UriFactory
import com.chemicalinsightsapi.core.http.ConfiguredHttpClient
import com.chemicalinsightsapi.core.http.HttpClient
import com.chemicalinsightsapi.core.retry.RetryConfiguration
import java.time.Clock
import java.time.Duration
import java.util.function.Supplier

/**
 * The CI API provides programmatic access to public chemical, hazard and exposure data through a
 * set of endpoints.
 *
 * **Terms of use:** The API is provided as-is, without warranty. Data may change between data
 * versions; check `dataVersion` and `exportDate` on each record. Please keep request rates
 * reasonable and cite Chemical Insights when using the data.
 */
class ChemicalInsightsApiClient private constructor(configuration: ClientConfiguration) :
    AutoCloseable {

    private val rawClient: RawClient
    private val server: Server
    private val authSchemes: AuthSchemes

    init {
        val uriFactory = UriFactory(TemplateParameterFactory(), QueryParameterFactory())
        val configuredHttpClient =
            ConfiguredHttpClient.create(
                configuration.httpClient,
                configuration.okHttpClient,
                configuration.idleTimeout,
                configuration.retry.timeout,
            )
        rawClient =
            RawClient(
                configuredHttpClient,
                uriFactory,
                HeadersFactory(),
                configuration.retry,
                configuration.clock,
            )
        server = Server(configuration.serverConfiguration)
        authSchemes = AuthSchemes(configuration)
    }

    /** Chemical collections catalog and collection-to-chemical lookups. */
    @get:JvmName("chemicalCollections")
    val chemicalCollections: ChemicalCollections by lazy {
        ChemicalCollections(rawClient, server, authSchemes)
    }

    /** Chemical details lookup by identifier. */
    @get:JvmName("chemicalDetails")
    val chemicalDetails: ChemicalDetails by lazy { ChemicalDetails(rawClient, server, authSchemes) }

    /** Chemical identifier lookup operations. */
    @get:JvmName("chemicalIdentifiers")
    val chemicalIdentifiers: ChemicalIdentifiers by lazy {
        ChemicalIdentifiers(rawClient, server, authSchemes)
    }

    /** Chemical structure image rendering from SMILES. */
    @get:JvmName("chemicalImage")
    val chemicalImage: ChemicalImage by lazy { ChemicalImage(rawClient, server) }

    /** Chemical property records for a chemical. */
    @get:JvmName("chemicalProperties")
    val chemicalProperties: ChemicalProperties by lazy {
        ChemicalProperties(rawClient, server, authSchemes)
    }

    /** Reference lists such as QC levels and identifier types. */
    @get:JvmName("chemicalReferenceData")
    val chemicalReferenceData: ChemicalReferenceData by lazy {
        ChemicalReferenceData(rawClient, server, authSchemes)
    }

    /** Chemical search by name, identifier or modified search value. */
    @get:JvmName("chemicalSearch")
    val chemicalSearch: ChemicalSearch by lazy { ChemicalSearch(rawClient, server, authSchemes) }

    /** EPA CDR consumer and commercial use data and summaries. */
    @get:JvmName("exposureCdrConsumer")
    val exposureCdrConsumer: ExposureCdrConsumer by lazy {
        ExposureCdrConsumer(rawClient, server, authSchemes)
    }

    /** EPA CDR industrial use data and summaries. */
    @get:JvmName("exposureCdrIndustrial")
    val exposureCdrIndustrial: ExposureCdrIndustrial by lazy {
        ExposureCdrIndustrial(rawClient, server, authSchemes)
    }

    /** Exposure card snapshot and cache refresh status. */
    @get:JvmName("exposureCache")
    val exposureCache: ExposureCache by lazy { ExposureCache(rawClient, server, authSchemes) }

    /** Emission, predicted emission and production use data. */
    @get:JvmName("exposureEmission")
    val exposureEmission: ExposureEmission by lazy {
        ExposureEmission(rawClient, server, authSchemes)
    }

    /** Collected and predicted functional use data. */
    @get:JvmName("exposureFunctionalUse")
    val exposureFunctionalUse: ExposureFunctionalUse by lazy {
        ExposureFunctionalUse(rawClient, server, authSchemes)
    }

    /** High-throughput toxicokinetics (HTTK) data. */
    @get:JvmName("exposureHttk")
    val exposureHttk: ExposureHttk by lazy { ExposureHttk(rawClient, server, authSchemes) }

    /** In vitro to in vivo extrapolation (IVIVE) chemicals and results. */
    @get:JvmName("exposureIvive")
    val exposureIvive: ExposureIvive by lazy { ExposureIvive(rawClient, server, authSchemes) }

    /** IVIVE in vivo data. */
    @get:JvmName("exposureIviveInVivo")
    val exposureIviveInVivo: ExposureIviveInVivo by lazy {
        ExposureIviveInVivo(rawClient, server, authSchemes)
    }

    /** In vitro toxicokinetics data. */
    @get:JvmName("exposureInVitroTk")
    val exposureInVitroTk: ExposureInVitroTk by lazy {
        ExposureInVitroTk(rawClient, server, authSchemes)
    }

    /**
     * Intake data: exposure pathways, biomonitoring-inferred exposures, SEEM predictions and
     * summaries.
     */
    @get:JvmName("exposureIntake")
    val exposureIntake: ExposureIntake by lazy { ExposureIntake(rawClient, server, authSchemes) }

    /** List presence data for chemicals. */
    @get:JvmName("exposureListPresence")
    val exposureListPresence: ExposureListPresence by lazy {
        ExposureListPresence(rawClient, server, authSchemes)
    }

    /** Environmental media samples, sample summaries and study detections. */
    @get:JvmName("exposureMedia")
    val exposureMedia: ExposureMedia by lazy { ExposureMedia(rawClient, server, authSchemes) }

    /** Product categories and product composition. */
    @get:JvmName("exposureProducts")
    val exposureProducts: ExposureProducts by lazy {
        ExposureProducts(rawClient, server, authSchemes)
    }

    /** Toxicokinetics executive summary of data availability across tables. */
    @get:JvmName("exposureTkSummary")
    val exposureTkSummary: ExposureTkSummary by lazy {
        ExposureTkSummary(rawClient, server, authSchemes)
    }

    /**
     * Definitions for function categories, list presence keywords and product use categories (PUC).
     */
    @get:JvmName("exposureUseDefinitions")
    val exposureUseDefinitions: ExposureUseDefinitions by lazy {
        ExposureUseDefinitions(rawClient, server, authSchemes)
    }

    /** Use data summaries. */
    @get:JvmName("exposureUseSummary")
    val exposureUseSummary: ExposureUseSummary by lazy {
        ExposureUseSummary(rawClient, server, authSchemes)
    }

    /** Targeted assay annotations and assay lists. */
    @get:JvmName("hazardAssayAnnotation")
    val hazardAssayAnnotation: HazardAssayAnnotation by lazy {
        HazardAssayAnnotation(rawClient, server, authSchemes)
    }

    /** Targeted assay bioactivity, summaries and minimum bioactivity. */
    @get:JvmName("hazardAssayBioactivity")
    val hazardAssayBioactivity: HazardAssayBioactivity by lazy {
        HazardAssayBioactivity(rawClient, server, authSchemes)
    }

    /** Targeted assay multi-concentration (MC) data, summaries and representative samples. */
    @get:JvmName("hazardAssayMc")
    val hazardAssayMc: HazardAssayMc by lazy { HazardAssayMc(rawClient, server, authSchemes) }

    /** Targeted assay single-concentration (SC) data, summaries and representative samples. */
    @get:JvmName("hazardAssaySc")
    val hazardAssaySc: HazardAssaySc by lazy { HazardAssaySc(rawClient, server, authSchemes) }

    /** Hazard assessments, including carcinogenic classification. */
    @get:JvmName("hazardAssessments")
    val hazardAssessments: HazardAssessments by lazy {
        HazardAssessments(rawClient, server, authSchemes)
    }

    /** High-throughput phenotypic profiling (HTPP) category, feature and POD summaries. */
    @get:JvmName("hazardHtpp")
    val hazardHtpp: HazardHtpp by lazy { HazardHtpp(rawClient, server, authSchemes) }

    /** High-throughput transcriptomics (HTTR) POD and signature summaries. */
    @get:JvmName("hazardHttr")
    val hazardHttr: HazardHttr by lazy { HazardHttr(rawClient, server, authSchemes) }

    /** In vivo study summaries. */
    @get:JvmName("hazardInVivo")
    val hazardInVivo: HazardInVivo by lazy { HazardInVivo(rawClient, server, authSchemes) }

    /** Executive summary of hazard model data availability. */
    @get:JvmName("hazardModelsSummary")
    val hazardModelsSummary: HazardModelsSummary by lazy {
        HazardModelsSummary(rawClient, server, authSchemes)
    }

    /** OPERA CatMOS and CERAPP/CoMPARA model endpoint predictions. */
    @get:JvmName("hazardOpera")
    val hazardOpera: HazardOpera by lazy { HazardOpera(rawClient, server, authSchemes) }

    /** Skin sensitization data. */
    @get:JvmName("hazardSkinSensitization")
    val hazardSkinSensitization: HazardSkinSensitization by lazy {
        HazardSkinSensitization(rawClient, server, authSchemes)
    }

    /** ToxCast androgen receptor (AR) and estrogen receptor (ER) pathway models. */
    @get:JvmName("hazardToxCast")
    val hazardToxCast: HazardToxCast by lazy { HazardToxCast(rawClient, server, authSchemes) }

    /**
     * Request an API key. Approved keys are sent in the x-api-key header; requests are reviewed by
     * an administrator.
     */
    @get:JvmName("platformApiKeys")
    val platformApiKeys: PlatformApiKeys by lazy { PlatformApiKeys(rawClient, server) }

    /**
     * UI configuration used by the Navigator frontend: grid configuration, link specifications and
     * help content.
     */
    @get:JvmName("platformUiConfig")
    val platformUiConfig: PlatformUiConfig by lazy { PlatformUiConfig(rawClient, server) }

    @get:JvmName("async")
    val async: ChemicalInsightsApiAsyncClient by lazy {
        ChemicalInsightsApiAsyncClient(this, rawClient, server, authSchemes)
    }

    override fun close(): Unit = rawClient.close()

    class Builder {
        private val configuration = ClientConfiguration.builder()

        fun serverConfiguration(serverConfiguration: ServerConfiguration): Builder = apply {
            configuration.serverConfiguration(serverConfiguration)
        }

        fun httpClient(httpClient: HttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun httpClient(httpClient: okhttp3.OkHttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun clock(clock: Clock): Builder = apply { configuration.clock(clock) }

        fun retry(retry: RetryConfiguration): Builder = apply { configuration.retry(retry) }

        fun idleTimeout(idleTimeout: Duration): Builder = apply {
            configuration.idleTimeout(idleTimeout)
        }

        /** API key sent in the x-api-key header. Request one with POST /apikey/request. */
        fun apiKeyHeader(apiKeyHeader: String): Builder = apply {
            configuration.apiKeyHeader(apiKeyHeader)
        }

        fun apiKeyHeaderProvider(apiKeyHeaderProvider: Supplier<String?>): Builder = apply {
            configuration.apiKeyHeaderProvider(apiKeyHeaderProvider)
        }

        /** API key sent as the api_key query parameter. The header is preferred. */
        fun apiKeyQuery(apiKeyQuery: String): Builder = apply {
            configuration.apiKeyQuery(apiKeyQuery)
        }

        fun apiKeyQueryProvider(apiKeyQueryProvider: Supplier<String?>): Builder = apply {
            configuration.apiKeyQueryProvider(apiKeyQueryProvider)
        }

        fun build(): ChemicalInsightsApiClient = ChemicalInsightsApiClient(configuration.build())
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()
    }
}
