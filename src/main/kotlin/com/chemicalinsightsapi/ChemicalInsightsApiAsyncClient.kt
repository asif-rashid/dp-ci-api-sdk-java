package com.chemicalinsightsapi

import com.chemicalinsightsapi.api.async.AsyncChemicalCollections
import com.chemicalinsightsapi.api.async.AsyncChemicalDetails
import com.chemicalinsightsapi.api.async.AsyncChemicalIdentifiers
import com.chemicalinsightsapi.api.async.AsyncChemicalImage
import com.chemicalinsightsapi.api.async.AsyncChemicalProperties
import com.chemicalinsightsapi.api.async.AsyncChemicalReferenceData
import com.chemicalinsightsapi.api.async.AsyncChemicalSearch
import com.chemicalinsightsapi.api.async.AsyncExposureCache
import com.chemicalinsightsapi.api.async.AsyncExposureCdrConsumer
import com.chemicalinsightsapi.api.async.AsyncExposureCdrIndustrial
import com.chemicalinsightsapi.api.async.AsyncExposureEmission
import com.chemicalinsightsapi.api.async.AsyncExposureFunctionalUse
import com.chemicalinsightsapi.api.async.AsyncExposureHttk
import com.chemicalinsightsapi.api.async.AsyncExposureInVitroTk
import com.chemicalinsightsapi.api.async.AsyncExposureIntake
import com.chemicalinsightsapi.api.async.AsyncExposureIvive
import com.chemicalinsightsapi.api.async.AsyncExposureIviveInVivo
import com.chemicalinsightsapi.api.async.AsyncExposureListPresence
import com.chemicalinsightsapi.api.async.AsyncExposureMedia
import com.chemicalinsightsapi.api.async.AsyncExposureProducts
import com.chemicalinsightsapi.api.async.AsyncExposureTkSummary
import com.chemicalinsightsapi.api.async.AsyncExposureUseDefinitions
import com.chemicalinsightsapi.api.async.AsyncExposureUseSummary
import com.chemicalinsightsapi.api.async.AsyncHazardAssayAnnotation
import com.chemicalinsightsapi.api.async.AsyncHazardAssayBioactivity
import com.chemicalinsightsapi.api.async.AsyncHazardAssayMc
import com.chemicalinsightsapi.api.async.AsyncHazardAssaySc
import com.chemicalinsightsapi.api.async.AsyncHazardAssessments
import com.chemicalinsightsapi.api.async.AsyncHazardHtpp
import com.chemicalinsightsapi.api.async.AsyncHazardHttr
import com.chemicalinsightsapi.api.async.AsyncHazardInVivo
import com.chemicalinsightsapi.api.async.AsyncHazardModelsSummary
import com.chemicalinsightsapi.api.async.AsyncHazardOpera
import com.chemicalinsightsapi.api.async.AsyncHazardSkinSensitization
import com.chemicalinsightsapi.api.async.AsyncHazardToxCast
import com.chemicalinsightsapi.api.async.AsyncPlatformApiKeys
import com.chemicalinsightsapi.api.async.AsyncPlatformUiConfig
import com.chemicalinsightsapi.core.RawClient

/**
 * The CI API provides programmatic access to public chemical, hazard and exposure data through a
 * set of endpoints.
 *
 * **Terms of use:** The API is provided as-is, without warranty. Data may change between data
 * versions; check `dataVersion` and `exportDate` on each record. Please keep request rates
 * reasonable and cite Chemical Insights when using the data.
 */
class ChemicalInsightsApiAsyncClient
internal constructor(
    private val client: ChemicalInsightsApiClient,
    private val rawClient: RawClient,
    private val server: Server,
    private val authSchemes: AuthSchemes,
) {

    /** Chemical collections catalog and collection-to-chemical lookups. */
    @get:JvmName("chemicalCollections")
    val chemicalCollections: AsyncChemicalCollections by lazy {
        AsyncChemicalCollections(rawClient, server, authSchemes)
    }

    /** Chemical details lookup by identifier. */
    @get:JvmName("chemicalDetails")
    val chemicalDetails: AsyncChemicalDetails by lazy {
        AsyncChemicalDetails(rawClient, server, authSchemes)
    }

    /** Chemical identifier lookup operations. */
    @get:JvmName("chemicalIdentifiers")
    val chemicalIdentifiers: AsyncChemicalIdentifiers by lazy {
        AsyncChemicalIdentifiers(rawClient, server, authSchemes)
    }

    /** Chemical structure image rendering from SMILES. */
    @get:JvmName("chemicalImage")
    val chemicalImage: AsyncChemicalImage by lazy { AsyncChemicalImage(rawClient, server) }

    /** Chemical property records for a chemical. */
    @get:JvmName("chemicalProperties")
    val chemicalProperties: AsyncChemicalProperties by lazy {
        AsyncChemicalProperties(rawClient, server, authSchemes)
    }

    /** Reference lists such as QC levels and identifier types. */
    @get:JvmName("chemicalReferenceData")
    val chemicalReferenceData: AsyncChemicalReferenceData by lazy {
        AsyncChemicalReferenceData(rawClient, server, authSchemes)
    }

    /** Chemical search by name, identifier or modified search value. */
    @get:JvmName("chemicalSearch")
    val chemicalSearch: AsyncChemicalSearch by lazy {
        AsyncChemicalSearch(rawClient, server, authSchemes)
    }

    /** EPA CDR consumer and commercial use data and summaries. */
    @get:JvmName("exposureCdrConsumer")
    val exposureCdrConsumer: AsyncExposureCdrConsumer by lazy {
        AsyncExposureCdrConsumer(rawClient, server, authSchemes)
    }

    /** EPA CDR industrial use data and summaries. */
    @get:JvmName("exposureCdrIndustrial")
    val exposureCdrIndustrial: AsyncExposureCdrIndustrial by lazy {
        AsyncExposureCdrIndustrial(rawClient, server, authSchemes)
    }

    /** Exposure card snapshot and cache refresh status. */
    @get:JvmName("exposureCache")
    val exposureCache: AsyncExposureCache by lazy {
        AsyncExposureCache(rawClient, server, authSchemes)
    }

    /** Emission, predicted emission and production use data. */
    @get:JvmName("exposureEmission")
    val exposureEmission: AsyncExposureEmission by lazy {
        AsyncExposureEmission(rawClient, server, authSchemes)
    }

    /** Collected and predicted functional use data. */
    @get:JvmName("exposureFunctionalUse")
    val exposureFunctionalUse: AsyncExposureFunctionalUse by lazy {
        AsyncExposureFunctionalUse(rawClient, server, authSchemes)
    }

    /** High-throughput toxicokinetics (HTTK) data. */
    @get:JvmName("exposureHttk")
    val exposureHttk: AsyncExposureHttk by lazy {
        AsyncExposureHttk(rawClient, server, authSchemes)
    }

    /** In vitro to in vivo extrapolation (IVIVE) chemicals and results. */
    @get:JvmName("exposureIvive")
    val exposureIvive: AsyncExposureIvive by lazy {
        AsyncExposureIvive(rawClient, server, authSchemes)
    }

    /** IVIVE in vivo data. */
    @get:JvmName("exposureIviveInVivo")
    val exposureIviveInVivo: AsyncExposureIviveInVivo by lazy {
        AsyncExposureIviveInVivo(rawClient, server, authSchemes)
    }

    /** In vitro toxicokinetics data. */
    @get:JvmName("exposureInVitroTk")
    val exposureInVitroTk: AsyncExposureInVitroTk by lazy {
        AsyncExposureInVitroTk(rawClient, server, authSchemes)
    }

    /**
     * Intake data: exposure pathways, biomonitoring-inferred exposures, SEEM predictions and
     * summaries.
     */
    @get:JvmName("exposureIntake")
    val exposureIntake: AsyncExposureIntake by lazy {
        AsyncExposureIntake(rawClient, server, authSchemes)
    }

    /** List presence data for chemicals. */
    @get:JvmName("exposureListPresence")
    val exposureListPresence: AsyncExposureListPresence by lazy {
        AsyncExposureListPresence(rawClient, server, authSchemes)
    }

    /** Environmental media samples, sample summaries and study detections. */
    @get:JvmName("exposureMedia")
    val exposureMedia: AsyncExposureMedia by lazy {
        AsyncExposureMedia(rawClient, server, authSchemes)
    }

    /** Product categories and product composition. */
    @get:JvmName("exposureProducts")
    val exposureProducts: AsyncExposureProducts by lazy {
        AsyncExposureProducts(rawClient, server, authSchemes)
    }

    /** Toxicokinetics executive summary of data availability across tables. */
    @get:JvmName("exposureTkSummary")
    val exposureTkSummary: AsyncExposureTkSummary by lazy {
        AsyncExposureTkSummary(rawClient, server, authSchemes)
    }

    /**
     * Definitions for function categories, list presence keywords and product use categories (PUC).
     */
    @get:JvmName("exposureUseDefinitions")
    val exposureUseDefinitions: AsyncExposureUseDefinitions by lazy {
        AsyncExposureUseDefinitions(rawClient, server, authSchemes)
    }

    /** Use data summaries. */
    @get:JvmName("exposureUseSummary")
    val exposureUseSummary: AsyncExposureUseSummary by lazy {
        AsyncExposureUseSummary(rawClient, server, authSchemes)
    }

    /** Targeted assay annotations and assay lists. */
    @get:JvmName("hazardAssayAnnotation")
    val hazardAssayAnnotation: AsyncHazardAssayAnnotation by lazy {
        AsyncHazardAssayAnnotation(rawClient, server, authSchemes)
    }

    /** Targeted assay bioactivity, summaries and minimum bioactivity. */
    @get:JvmName("hazardAssayBioactivity")
    val hazardAssayBioactivity: AsyncHazardAssayBioactivity by lazy {
        AsyncHazardAssayBioactivity(rawClient, server, authSchemes)
    }

    /** Targeted assay multi-concentration (MC) data, summaries and representative samples. */
    @get:JvmName("hazardAssayMc")
    val hazardAssayMc: AsyncHazardAssayMc by lazy {
        AsyncHazardAssayMc(rawClient, server, authSchemes)
    }

    /** Targeted assay single-concentration (SC) data, summaries and representative samples. */
    @get:JvmName("hazardAssaySc")
    val hazardAssaySc: AsyncHazardAssaySc by lazy {
        AsyncHazardAssaySc(rawClient, server, authSchemes)
    }

    /** Hazard assessments, including carcinogenic classification. */
    @get:JvmName("hazardAssessments")
    val hazardAssessments: AsyncHazardAssessments by lazy {
        AsyncHazardAssessments(rawClient, server, authSchemes)
    }

    /** High-throughput phenotypic profiling (HTPP) category, feature and POD summaries. */
    @get:JvmName("hazardHtpp")
    val hazardHtpp: AsyncHazardHtpp by lazy { AsyncHazardHtpp(rawClient, server, authSchemes) }

    /** High-throughput transcriptomics (HTTR) POD and signature summaries. */
    @get:JvmName("hazardHttr")
    val hazardHttr: AsyncHazardHttr by lazy { AsyncHazardHttr(rawClient, server, authSchemes) }

    /** In vivo study summaries. */
    @get:JvmName("hazardInVivo")
    val hazardInVivo: AsyncHazardInVivo by lazy {
        AsyncHazardInVivo(rawClient, server, authSchemes)
    }

    /** Executive summary of hazard model data availability. */
    @get:JvmName("hazardModelsSummary")
    val hazardModelsSummary: AsyncHazardModelsSummary by lazy {
        AsyncHazardModelsSummary(rawClient, server, authSchemes)
    }

    /** OPERA CatMOS and CERAPP/CoMPARA model endpoint predictions. */
    @get:JvmName("hazardOpera")
    val hazardOpera: AsyncHazardOpera by lazy { AsyncHazardOpera(rawClient, server, authSchemes) }

    /** Skin sensitization data. */
    @get:JvmName("hazardSkinSensitization")
    val hazardSkinSensitization: AsyncHazardSkinSensitization by lazy {
        AsyncHazardSkinSensitization(rawClient, server, authSchemes)
    }

    /** ToxCast androgen receptor (AR) and estrogen receptor (ER) pathway models. */
    @get:JvmName("hazardToxCast")
    val hazardToxCast: AsyncHazardToxCast by lazy {
        AsyncHazardToxCast(rawClient, server, authSchemes)
    }

    /**
     * Request an API key. Approved keys are sent in the x-api-key header; requests are reviewed by
     * an administrator.
     */
    @get:JvmName("platformApiKeys")
    val platformApiKeys: AsyncPlatformApiKeys by lazy { AsyncPlatformApiKeys(rawClient, server) }

    /**
     * UI configuration used by the Navigator frontend: grid configuration, link specifications and
     * help content.
     */
    @get:JvmName("platformUiConfig")
    val platformUiConfig: AsyncPlatformUiConfig by lazy { AsyncPlatformUiConfig(rawClient, server) }

    fun sync(): ChemicalInsightsApiClient = client
}
