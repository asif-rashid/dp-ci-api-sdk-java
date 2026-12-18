package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.time.OffsetDateTime
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * In vivo summary record - filtered projection (human, dose-response, endocrine-screening,
 * mortality-response)
 */
@Serializable(with = InVivoSummaryProjectionResponse.Serializer::class)
@KeepGeneratedSerializer
class InVivoSummaryProjectionResponse
private constructor(
    /** Date when data was exported from database version */
    @SerialName("exportDate") @get:JvmName("exportDate") val exportDate: @Contextual OffsetDateTime,
    /** Database version */
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String,
    /** DSSTox generic substance ID */
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String,
    /** Originator of source data */
    @SerialName("source") @get:JvmName("source") val source: String? = null,
    /** Originator subgroup of source data */
    @SerialName("subSource") @get:JvmName("subSource") val subSource: String? = null,
    /** Effect level type */
    @SerialName("responseType") @get:JvmName("responseType") val responseType: String? = null,
    /** Effect level subtype */
    @SerialName("responseTypeModifier")
    @get:JvmName("responseTypeModifier")
    val responseTypeModifier: String? = null,
    /** Categorization of effect level type */
    @SerialName("responseTypeSupercategory")
    @get:JvmName("responseTypeSupercategory")
    val responseTypeSupercategory: String? = null,
    /** Qualifier on the numeric value */
    @SerialName("responseQualifier")
    @get:JvmName("responseQualifier")
    val responseQualifier: String? = null,
    /** Numeric value of the record, corresponding to the toxval_type */
    @SerialName("responseValue") @get:JvmName("responseValue") val responseValue: Double? = null,
    /** Units of the numeric value */
    @SerialName("responseUnits") @get:JvmName("responseUnits") val responseUnits: String? = null,
    /** Study category based on exposure duration */
    @SerialName("studyType") @get:JvmName("studyType") val studyType: String? = null,
    /** Categorical description of exposure duration */
    @SerialName("durationClass") @get:JvmName("durationClass") val durationClass: String? = null,
    /** Numeric length of exposure duration */
    @SerialName("durationValue") @get:JvmName("durationValue") val durationValue: Double? = null,
    /** Units of the numeric exposure duration */
    @SerialName("durationUnits") @get:JvmName("durationUnits") val durationUnits: String? = null,
    /** Common name of the studied species */
    @SerialName("speciesCommon") @get:JvmName("speciesCommon") val speciesCommon: String? = null,
    /** Strain of the studied species */
    @SerialName("strain") @get:JvmName("strain") val strain: String? = null,
    /** Sex of the studied species */
    @SerialName("sex") @get:JvmName("sex") val sex: String? = null,
    /** Generation in which the observation was made */
    @SerialName("generation") @get:JvmName("generation") val generation: String? = null,
    /** Lifestage in which the observation was made */
    @SerialName("exposureLifestage")
    @get:JvmName("exposureLifestage")
    val exposureLifestage: String? = null,
    /** Exposure route to the test chemical */
    @SerialName("exposureRoute") @get:JvmName("exposureRoute") val exposureRoute: String? = null,
    /** Method through which test chemical exposure occurred */
    @SerialName("exposureMethod") @get:JvmName("exposureMethod") val exposureMethod: String? = null,
    /** Form or vehicle of test chemical exposure */
    @SerialName("vehicle") @get:JvmName("vehicle") val vehicle: String? = null,
    /** Test chemical vehicle */
    @SerialName("media") @get:JvmName("media") val media: String? = null,
    /** Treatment-related effect observed within the study group */
    @SerialName("toxicologicalEffect")
    @get:JvmName("toxicologicalEffect")
    val toxicologicalEffect: String? = null,
    /**
     * A flag of whether the record represents data from an experimental study for the test chemical
     */
    @SerialName("testType") @get:JvmName("testType") val testType: String? = null,
    /** A group of records within a source from the same study */
    @SerialName("studyGroup") @get:JvmName("studyGroup") val studyGroup: String? = null,
    /** Long form of the reference */
    @SerialName("citation") @get:JvmName("citation") val citation: String? = null,
    /** The reference Digital Object Identifier */
    @SerialName("doi") @get:JvmName("doi") val doi: String? = null,
    /** Report year */
    @SerialName("reportYear") @get:JvmName("reportYear") val reportYear: String? = null,
    /** Study guideline reported by the data source for the record */
    @SerialName("testGuideline") @get:JvmName("testGuideline") val testGuideline: String? = null,
    /** Unique identifier for a record based on select record field values */
    @SerialName("sourceHash") @get:JvmName("sourceHash") val sourceHash: String? = null,
    /** URL for the source */
    @SerialName("sourceUrl") @get:JvmName("sourceUrl") val sourceUrl: String? = null,
    /** URL for the subsource */
    @SerialName("subsourceUrl") @get:JvmName("subsourceUrl") val subsourceUrl: String? = null,
    /** Clowder document link */
    @SerialName("storedSourceRecord")
    @get:JvmName("storedSourceRecord")
    val storedSourceRecord: String? = null,
    /**
     * Tag for if the document is where the record was extracted or an additional reference document
     */
    @SerialName("recordSourceLevel")
    @get:JvmName("recordSourceLevel")
    val recordSourceLevel: String? = null,
    /** Age at exposure (informational) */
    @SerialName("exposureAge") @get:JvmName("exposureAge") val exposureAge: String? = null,
    /** Units of exposure age (informational) */
    @SerialName("exposureAgeUnits")
    @get:JvmName("exposureAgeUnits")
    val exposureAgeUnits: String? = null,
    /** The year in which the observation was made */
    @SerialName("studyYear") @get:JvmName("studyYear") val studyYear: String? = null,
    /** Study population (informational) */
    @SerialName("population") @get:JvmName("population") val population: String? = null,
    /** Key finding (informational) */
    @SerialName("keyFinding") @get:JvmName("keyFinding") val keyFinding: String? = null,
    /** Limit test indicator (informational) */
    @SerialName("limitTest") @get:JvmName("limitTest") val limitTest: String? = null,
    /** Doses tested (informational) */
    @SerialName("dosesTested") @get:JvmName("dosesTested") val dosesTested: String? = null,
    /** Dose frequency (informational) */
    @SerialName("doseFrequency") @get:JvmName("doseFrequency") val doseFrequency: String? = null,
    /** Number of individuals per sex per dose (informational) */
    @SerialName("numberIndividualsPerSexPerDose")
    @get:JvmName("numberIndividualsPerSexPerDose")
    val numberIndividualsPerSexPerDose: String? = null,
    /** Outcome lifestage (informational) */
    @SerialName("outcomeLifestage")
    @get:JvmName("outcomeLifestage")
    val outcomeLifestage: String? = null,
    /** Organ system (informational) */
    @SerialName("organSystem") @get:JvmName("organSystem") val organSystem: String? = null,
    /** Reliability score (informational) */
    @SerialName("reliabilityScore")
    @get:JvmName("reliabilityScore")
    val reliabilityScore: String? = null,
    /** Chemical form (informational) */
    @SerialName("chemicalForm") @get:JvmName("chemicalForm") val chemicalForm: String? = null,
    /** Application site (informational) */
    @SerialName("applicationSite")
    @get:JvmName("applicationSite")
    val applicationSite: String? = null,
    /** Skin preparation (informational) */
    @SerialName("skinPreparation")
    @get:JvmName("skinPreparation")
    val skinPreparation: String? = null,
    /** Clipped fur (informational) */
    @SerialName("clippedFur") @get:JvmName("clippedFur") val clippedFur: String? = null,
    /** Coverage area (informational) */
    @SerialName("coverageArea") @get:JvmName("coverageArea") val coverageArea: String? = null,
    /** Coverage area units (informational) */
    @SerialName("coverageAreaUnits")
    @get:JvmName("coverageAreaUnits")
    val coverageAreaUnits: String? = null,
    /** Applied dose (informational) */
    @SerialName("appliedDose") @get:JvmName("appliedDose") val appliedDose: String? = null,
    /** Applied dose units (informational) */
    @SerialName("appliedDoseUnits")
    @get:JvmName("appliedDoseUnits")
    val appliedDoseUnits: String? = null,
    /** Concentration (informational) */
    @SerialName("concentration") @get:JvmName("concentration") val concentration: String? = null,
    /** Concentration units (informational) */
    @SerialName("concentrationUnits")
    @get:JvmName("concentrationUnits")
    val concentrationUnits: String? = null,
    /** Exposure duration per application (informational) */
    @SerialName("exposureDurationPerApplication")
    @get:JvmName("exposureDurationPerApplication")
    val exposureDurationPerApplication: String? = null,
    /** Exposure duration per application units (informational) */
    @SerialName("exposureDurationPerApplicationUnits")
    @get:JvmName("exposureDurationPerApplicationUnits")
    val exposureDurationPerApplicationUnits: String? = null,
    /** Chemical phase (informational) */
    @SerialName("chemicalPhase") @get:JvmName("chemicalPhase") val chemicalPhase: String? = null,
    /** Particle diameter (informational) */
    @SerialName("particleDiameter")
    @get:JvmName("particleDiameter")
    val particleDiameter: String? = null,
    /** Particle diameter units (informational) */
    @SerialName("particleDiameterUnits")
    @get:JvmName("particleDiameterUnits")
    val particleDiameterUnits: String? = null,
    /** Injection site (informational) */
    @SerialName("injectionSite") @get:JvmName("injectionSite") val injectionSite: String? = null,
    /** Injection volume (informational) */
    @SerialName("injectionVolume")
    @get:JvmName("injectionVolume")
    val injectionVolume: String? = null,
    /** Injection volume units (informational) */
    @SerialName("injectionVolumeUnits")
    @get:JvmName("injectionVolumeUnits")
    val injectionVolumeUnits: String? = null,
    /** Autoincrement unique record identifier column */
    @SerialName("id") @get:JvmName("id") val id: Int,
    /** Chemical Insights Unique Chemical ID */
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String,
    /** Autoincremented database identifier for a unique ToxValDB (tamdb) record */
    @SerialName("tamdbId") @get:JvmName("tamdbId") val tamdbId: Int? = null,
    /** Assay family classification */
    @SerialName("assayFamily") @get:JvmName("assayFamily") val assayFamily: String? = null,
    /** Adjustment applied to the response type classification */
    @SerialName("responseTypeAdjustment")
    @get:JvmName("responseTypeAdjustment")
    val responseTypeAdjustment: String? = null,
    /** Category of the response type */
    @SerialName("responseTypeCategory")
    @get:JvmName("responseTypeCategory")
    val responseTypeCategory: String? = null,
    /** Exposure duration expressed in days */
    @SerialName("durationDays") @get:JvmName("durationDays") val durationDays: Double? = null,
) : JsonSerializable {

    interface ExportDateStage {
        fun exportDate(exportDate: OffsetDateTime): DataVersionStage
    }

    interface DataVersionStage {
        fun dataVersion(dataVersion: String): DtxsidStage
    }

    interface DtxsidStage {
        fun dtxsid(dtxsid: String): IdStage
    }

    interface IdStage {
        fun id(id: Int): CichemIdStage
    }

    interface CichemIdStage {
        fun cichemId(cichemId: String): FinalStage
    }

    interface FinalStage {
        fun exportDate(exportDate: OffsetDateTime): FinalStage

        fun dataVersion(dataVersion: String): FinalStage

        fun dtxsid(dtxsid: String): FinalStage

        fun source(source: String?): FinalStage

        fun subSource(subSource: String?): FinalStage

        fun responseType(responseType: String?): FinalStage

        fun responseTypeModifier(responseTypeModifier: String?): FinalStage

        fun responseTypeSupercategory(responseTypeSupercategory: String?): FinalStage

        fun responseQualifier(responseQualifier: String?): FinalStage

        fun responseValue(responseValue: Double?): FinalStage

        fun responseUnits(responseUnits: String?): FinalStage

        fun studyType(studyType: String?): FinalStage

        fun durationClass(durationClass: String?): FinalStage

        fun durationValue(durationValue: Double?): FinalStage

        fun durationUnits(durationUnits: String?): FinalStage

        fun speciesCommon(speciesCommon: String?): FinalStage

        fun strain(strain: String?): FinalStage

        fun sex(sex: String?): FinalStage

        fun generation(generation: String?): FinalStage

        fun exposureLifestage(exposureLifestage: String?): FinalStage

        fun exposureRoute(exposureRoute: String?): FinalStage

        fun exposureMethod(exposureMethod: String?): FinalStage

        fun vehicle(vehicle: String?): FinalStage

        fun media(media: String?): FinalStage

        fun toxicologicalEffect(toxicologicalEffect: String?): FinalStage

        fun testType(testType: String?): FinalStage

        fun studyGroup(studyGroup: String?): FinalStage

        fun citation(citation: String?): FinalStage

        fun doi(doi: String?): FinalStage

        fun reportYear(reportYear: String?): FinalStage

        fun testGuideline(testGuideline: String?): FinalStage

        fun sourceHash(sourceHash: String?): FinalStage

        fun sourceUrl(sourceUrl: String?): FinalStage

        fun subsourceUrl(subsourceUrl: String?): FinalStage

        fun storedSourceRecord(storedSourceRecord: String?): FinalStage

        fun recordSourceLevel(recordSourceLevel: String?): FinalStage

        fun exposureAge(exposureAge: String?): FinalStage

        fun exposureAgeUnits(exposureAgeUnits: String?): FinalStage

        fun studyYear(studyYear: String?): FinalStage

        fun population(population: String?): FinalStage

        fun keyFinding(keyFinding: String?): FinalStage

        fun limitTest(limitTest: String?): FinalStage

        fun dosesTested(dosesTested: String?): FinalStage

        fun doseFrequency(doseFrequency: String?): FinalStage

        fun numberIndividualsPerSexPerDose(numberIndividualsPerSexPerDose: String?): FinalStage

        fun outcomeLifestage(outcomeLifestage: String?): FinalStage

        fun organSystem(organSystem: String?): FinalStage

        fun reliabilityScore(reliabilityScore: String?): FinalStage

        fun chemicalForm(chemicalForm: String?): FinalStage

        fun applicationSite(applicationSite: String?): FinalStage

        fun skinPreparation(skinPreparation: String?): FinalStage

        fun clippedFur(clippedFur: String?): FinalStage

        fun coverageArea(coverageArea: String?): FinalStage

        fun coverageAreaUnits(coverageAreaUnits: String?): FinalStage

        fun appliedDose(appliedDose: String?): FinalStage

        fun appliedDoseUnits(appliedDoseUnits: String?): FinalStage

        fun concentration(concentration: String?): FinalStage

        fun concentrationUnits(concentrationUnits: String?): FinalStage

        fun exposureDurationPerApplication(exposureDurationPerApplication: String?): FinalStage

        fun exposureDurationPerApplicationUnits(
            exposureDurationPerApplicationUnits: String?
        ): FinalStage

        fun chemicalPhase(chemicalPhase: String?): FinalStage

        fun particleDiameter(particleDiameter: String?): FinalStage

        fun particleDiameterUnits(particleDiameterUnits: String?): FinalStage

        fun injectionSite(injectionSite: String?): FinalStage

        fun injectionVolume(injectionVolume: String?): FinalStage

        fun injectionVolumeUnits(injectionVolumeUnits: String?): FinalStage

        fun id(id: Int): FinalStage

        fun cichemId(cichemId: String): FinalStage

        fun tamdbId(tamdbId: Int?): FinalStage

        fun assayFamily(assayFamily: String?): FinalStage

        fun responseTypeAdjustment(responseTypeAdjustment: String?): FinalStage

        fun responseTypeCategory(responseTypeCategory: String?): FinalStage

        fun durationDays(durationDays: Double?): FinalStage

        fun build(): InVivoSummaryProjectionResponse
    }

    private class Builder :
        ExportDateStage, DataVersionStage, DtxsidStage, IdStage, CichemIdStage, FinalStage {
        private var exportDate: OffsetDateTime? = null
        private var dataVersion: String? = null
        private var dtxsid: String? = null
        private var source: String? = null
        private var subSource: String? = null
        private var responseType: String? = null
        private var responseTypeModifier: String? = null
        private var responseTypeSupercategory: String? = null
        private var responseQualifier: String? = null
        private var responseValue: Double? = null
        private var responseUnits: String? = null
        private var studyType: String? = null
        private var durationClass: String? = null
        private var durationValue: Double? = null
        private var durationUnits: String? = null
        private var speciesCommon: String? = null
        private var strain: String? = null
        private var sex: String? = null
        private var generation: String? = null
        private var exposureLifestage: String? = null
        private var exposureRoute: String? = null
        private var exposureMethod: String? = null
        private var vehicle: String? = null
        private var media: String? = null
        private var toxicologicalEffect: String? = null
        private var testType: String? = null
        private var studyGroup: String? = null
        private var citation: String? = null
        private var doi: String? = null
        private var reportYear: String? = null
        private var testGuideline: String? = null
        private var sourceHash: String? = null
        private var sourceUrl: String? = null
        private var subsourceUrl: String? = null
        private var storedSourceRecord: String? = null
        private var recordSourceLevel: String? = null
        private var exposureAge: String? = null
        private var exposureAgeUnits: String? = null
        private var studyYear: String? = null
        private var population: String? = null
        private var keyFinding: String? = null
        private var limitTest: String? = null
        private var dosesTested: String? = null
        private var doseFrequency: String? = null
        private var numberIndividualsPerSexPerDose: String? = null
        private var outcomeLifestage: String? = null
        private var organSystem: String? = null
        private var reliabilityScore: String? = null
        private var chemicalForm: String? = null
        private var applicationSite: String? = null
        private var skinPreparation: String? = null
        private var clippedFur: String? = null
        private var coverageArea: String? = null
        private var coverageAreaUnits: String? = null
        private var appliedDose: String? = null
        private var appliedDoseUnits: String? = null
        private var concentration: String? = null
        private var concentrationUnits: String? = null
        private var exposureDurationPerApplication: String? = null
        private var exposureDurationPerApplicationUnits: String? = null
        private var chemicalPhase: String? = null
        private var particleDiameter: String? = null
        private var particleDiameterUnits: String? = null
        private var injectionSite: String? = null
        private var injectionVolume: String? = null
        private var injectionVolumeUnits: String? = null
        private var id: Int? = null
        private var cichemId: String? = null
        private var tamdbId: Int? = null
        private var assayFamily: String? = null
        private var responseTypeAdjustment: String? = null
        private var responseTypeCategory: String? = null
        private var durationDays: Double? = null

        constructor()

        constructor(from: InVivoSummaryProjectionResponse) {
            exportDate = from.exportDate
            dataVersion = from.dataVersion
            dtxsid = from.dtxsid
            source = from.source
            subSource = from.subSource
            responseType = from.responseType
            responseTypeModifier = from.responseTypeModifier
            responseTypeSupercategory = from.responseTypeSupercategory
            responseQualifier = from.responseQualifier
            responseValue = from.responseValue
            responseUnits = from.responseUnits
            studyType = from.studyType
            durationClass = from.durationClass
            durationValue = from.durationValue
            durationUnits = from.durationUnits
            speciesCommon = from.speciesCommon
            strain = from.strain
            sex = from.sex
            generation = from.generation
            exposureLifestage = from.exposureLifestage
            exposureRoute = from.exposureRoute
            exposureMethod = from.exposureMethod
            vehicle = from.vehicle
            media = from.media
            toxicologicalEffect = from.toxicologicalEffect
            testType = from.testType
            studyGroup = from.studyGroup
            citation = from.citation
            doi = from.doi
            reportYear = from.reportYear
            testGuideline = from.testGuideline
            sourceHash = from.sourceHash
            sourceUrl = from.sourceUrl
            subsourceUrl = from.subsourceUrl
            storedSourceRecord = from.storedSourceRecord
            recordSourceLevel = from.recordSourceLevel
            exposureAge = from.exposureAge
            exposureAgeUnits = from.exposureAgeUnits
            studyYear = from.studyYear
            population = from.population
            keyFinding = from.keyFinding
            limitTest = from.limitTest
            dosesTested = from.dosesTested
            doseFrequency = from.doseFrequency
            numberIndividualsPerSexPerDose = from.numberIndividualsPerSexPerDose
            outcomeLifestage = from.outcomeLifestage
            organSystem = from.organSystem
            reliabilityScore = from.reliabilityScore
            chemicalForm = from.chemicalForm
            applicationSite = from.applicationSite
            skinPreparation = from.skinPreparation
            clippedFur = from.clippedFur
            coverageArea = from.coverageArea
            coverageAreaUnits = from.coverageAreaUnits
            appliedDose = from.appliedDose
            appliedDoseUnits = from.appliedDoseUnits
            concentration = from.concentration
            concentrationUnits = from.concentrationUnits
            exposureDurationPerApplication = from.exposureDurationPerApplication
            exposureDurationPerApplicationUnits = from.exposureDurationPerApplicationUnits
            chemicalPhase = from.chemicalPhase
            particleDiameter = from.particleDiameter
            particleDiameterUnits = from.particleDiameterUnits
            injectionSite = from.injectionSite
            injectionVolume = from.injectionVolume
            injectionVolumeUnits = from.injectionVolumeUnits
            id = from.id
            cichemId = from.cichemId
            tamdbId = from.tamdbId
            assayFamily = from.assayFamily
            responseTypeAdjustment = from.responseTypeAdjustment
            responseTypeCategory = from.responseTypeCategory
            durationDays = from.durationDays
        }

        override fun exportDate(exportDate: OffsetDateTime): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun dtxsid(dtxsid: String): Builder = apply { this.dtxsid = dtxsid }

        override fun source(source: String?): Builder = apply { this.source = source }

        override fun subSource(subSource: String?): Builder = apply { this.subSource = subSource }

        override fun responseType(responseType: String?): Builder = apply {
            this.responseType = responseType
        }

        override fun responseTypeModifier(responseTypeModifier: String?): Builder = apply {
            this.responseTypeModifier = responseTypeModifier
        }

        override fun responseTypeSupercategory(responseTypeSupercategory: String?): Builder =
            apply {
                this.responseTypeSupercategory = responseTypeSupercategory
            }

        override fun responseQualifier(responseQualifier: String?): Builder = apply {
            this.responseQualifier = responseQualifier
        }

        override fun responseValue(responseValue: Double?): Builder = apply {
            this.responseValue = responseValue
        }

        override fun responseUnits(responseUnits: String?): Builder = apply {
            this.responseUnits = responseUnits
        }

        override fun studyType(studyType: String?): Builder = apply { this.studyType = studyType }

        override fun durationClass(durationClass: String?): Builder = apply {
            this.durationClass = durationClass
        }

        override fun durationValue(durationValue: Double?): Builder = apply {
            this.durationValue = durationValue
        }

        override fun durationUnits(durationUnits: String?): Builder = apply {
            this.durationUnits = durationUnits
        }

        override fun speciesCommon(speciesCommon: String?): Builder = apply {
            this.speciesCommon = speciesCommon
        }

        override fun strain(strain: String?): Builder = apply { this.strain = strain }

        override fun sex(sex: String?): Builder = apply { this.sex = sex }

        override fun generation(generation: String?): Builder = apply {
            this.generation = generation
        }

        override fun exposureLifestage(exposureLifestage: String?): Builder = apply {
            this.exposureLifestage = exposureLifestage
        }

        override fun exposureRoute(exposureRoute: String?): Builder = apply {
            this.exposureRoute = exposureRoute
        }

        override fun exposureMethod(exposureMethod: String?): Builder = apply {
            this.exposureMethod = exposureMethod
        }

        override fun vehicle(vehicle: String?): Builder = apply { this.vehicle = vehicle }

        override fun media(media: String?): Builder = apply { this.media = media }

        override fun toxicologicalEffect(toxicologicalEffect: String?): Builder = apply {
            this.toxicologicalEffect = toxicologicalEffect
        }

        override fun testType(testType: String?): Builder = apply { this.testType = testType }

        override fun studyGroup(studyGroup: String?): Builder = apply {
            this.studyGroup = studyGroup
        }

        override fun citation(citation: String?): Builder = apply { this.citation = citation }

        override fun doi(doi: String?): Builder = apply { this.doi = doi }

        override fun reportYear(reportYear: String?): Builder = apply {
            this.reportYear = reportYear
        }

        override fun testGuideline(testGuideline: String?): Builder = apply {
            this.testGuideline = testGuideline
        }

        override fun sourceHash(sourceHash: String?): Builder = apply {
            this.sourceHash = sourceHash
        }

        override fun sourceUrl(sourceUrl: String?): Builder = apply { this.sourceUrl = sourceUrl }

        override fun subsourceUrl(subsourceUrl: String?): Builder = apply {
            this.subsourceUrl = subsourceUrl
        }

        override fun storedSourceRecord(storedSourceRecord: String?): Builder = apply {
            this.storedSourceRecord = storedSourceRecord
        }

        override fun recordSourceLevel(recordSourceLevel: String?): Builder = apply {
            this.recordSourceLevel = recordSourceLevel
        }

        override fun exposureAge(exposureAge: String?): Builder = apply {
            this.exposureAge = exposureAge
        }

        override fun exposureAgeUnits(exposureAgeUnits: String?): Builder = apply {
            this.exposureAgeUnits = exposureAgeUnits
        }

        override fun studyYear(studyYear: String?): Builder = apply { this.studyYear = studyYear }

        override fun population(population: String?): Builder = apply {
            this.population = population
        }

        override fun keyFinding(keyFinding: String?): Builder = apply {
            this.keyFinding = keyFinding
        }

        override fun limitTest(limitTest: String?): Builder = apply { this.limitTest = limitTest }

        override fun dosesTested(dosesTested: String?): Builder = apply {
            this.dosesTested = dosesTested
        }

        override fun doseFrequency(doseFrequency: String?): Builder = apply {
            this.doseFrequency = doseFrequency
        }

        override fun numberIndividualsPerSexPerDose(
            numberIndividualsPerSexPerDose: String?
        ): Builder = apply { this.numberIndividualsPerSexPerDose = numberIndividualsPerSexPerDose }

        override fun outcomeLifestage(outcomeLifestage: String?): Builder = apply {
            this.outcomeLifestage = outcomeLifestage
        }

        override fun organSystem(organSystem: String?): Builder = apply {
            this.organSystem = organSystem
        }

        override fun reliabilityScore(reliabilityScore: String?): Builder = apply {
            this.reliabilityScore = reliabilityScore
        }

        override fun chemicalForm(chemicalForm: String?): Builder = apply {
            this.chemicalForm = chemicalForm
        }

        override fun applicationSite(applicationSite: String?): Builder = apply {
            this.applicationSite = applicationSite
        }

        override fun skinPreparation(skinPreparation: String?): Builder = apply {
            this.skinPreparation = skinPreparation
        }

        override fun clippedFur(clippedFur: String?): Builder = apply {
            this.clippedFur = clippedFur
        }

        override fun coverageArea(coverageArea: String?): Builder = apply {
            this.coverageArea = coverageArea
        }

        override fun coverageAreaUnits(coverageAreaUnits: String?): Builder = apply {
            this.coverageAreaUnits = coverageAreaUnits
        }

        override fun appliedDose(appliedDose: String?): Builder = apply {
            this.appliedDose = appliedDose
        }

        override fun appliedDoseUnits(appliedDoseUnits: String?): Builder = apply {
            this.appliedDoseUnits = appliedDoseUnits
        }

        override fun concentration(concentration: String?): Builder = apply {
            this.concentration = concentration
        }

        override fun concentrationUnits(concentrationUnits: String?): Builder = apply {
            this.concentrationUnits = concentrationUnits
        }

        override fun exposureDurationPerApplication(
            exposureDurationPerApplication: String?
        ): Builder = apply { this.exposureDurationPerApplication = exposureDurationPerApplication }

        override fun exposureDurationPerApplicationUnits(
            exposureDurationPerApplicationUnits: String?
        ): Builder = apply {
            this.exposureDurationPerApplicationUnits = exposureDurationPerApplicationUnits
        }

        override fun chemicalPhase(chemicalPhase: String?): Builder = apply {
            this.chemicalPhase = chemicalPhase
        }

        override fun particleDiameter(particleDiameter: String?): Builder = apply {
            this.particleDiameter = particleDiameter
        }

        override fun particleDiameterUnits(particleDiameterUnits: String?): Builder = apply {
            this.particleDiameterUnits = particleDiameterUnits
        }

        override fun injectionSite(injectionSite: String?): Builder = apply {
            this.injectionSite = injectionSite
        }

        override fun injectionVolume(injectionVolume: String?): Builder = apply {
            this.injectionVolume = injectionVolume
        }

        override fun injectionVolumeUnits(injectionVolumeUnits: String?): Builder = apply {
            this.injectionVolumeUnits = injectionVolumeUnits
        }

        override fun id(id: Int): Builder = apply { this.id = id }

        override fun cichemId(cichemId: String): Builder = apply { this.cichemId = cichemId }

        override fun tamdbId(tamdbId: Int?): Builder = apply { this.tamdbId = tamdbId }

        override fun assayFamily(assayFamily: String?): Builder = apply {
            this.assayFamily = assayFamily
        }

        override fun responseTypeAdjustment(responseTypeAdjustment: String?): Builder = apply {
            this.responseTypeAdjustment = responseTypeAdjustment
        }

        override fun responseTypeCategory(responseTypeCategory: String?): Builder = apply {
            this.responseTypeCategory = responseTypeCategory
        }

        override fun durationDays(durationDays: Double?): Builder = apply {
            this.durationDays = durationDays
        }

        override fun build(): InVivoSummaryProjectionResponse =
            InVivoSummaryProjectionResponse(
                exportDate = checkNotNull(exportDate) { "exportDate is required" },
                dataVersion = checkNotNull(dataVersion) { "dataVersion is required" },
                dtxsid = checkNotNull(dtxsid) { "dtxsid is required" },
                source = source,
                subSource = subSource,
                responseType = responseType,
                responseTypeModifier = responseTypeModifier,
                responseTypeSupercategory = responseTypeSupercategory,
                responseQualifier = responseQualifier,
                responseValue = responseValue,
                responseUnits = responseUnits,
                studyType = studyType,
                durationClass = durationClass,
                durationValue = durationValue,
                durationUnits = durationUnits,
                speciesCommon = speciesCommon,
                strain = strain,
                sex = sex,
                generation = generation,
                exposureLifestage = exposureLifestage,
                exposureRoute = exposureRoute,
                exposureMethod = exposureMethod,
                vehicle = vehicle,
                media = media,
                toxicologicalEffect = toxicologicalEffect,
                testType = testType,
                studyGroup = studyGroup,
                citation = citation,
                doi = doi,
                reportYear = reportYear,
                testGuideline = testGuideline,
                sourceHash = sourceHash,
                sourceUrl = sourceUrl,
                subsourceUrl = subsourceUrl,
                storedSourceRecord = storedSourceRecord,
                recordSourceLevel = recordSourceLevel,
                exposureAge = exposureAge,
                exposureAgeUnits = exposureAgeUnits,
                studyYear = studyYear,
                population = population,
                keyFinding = keyFinding,
                limitTest = limitTest,
                dosesTested = dosesTested,
                doseFrequency = doseFrequency,
                numberIndividualsPerSexPerDose = numberIndividualsPerSexPerDose,
                outcomeLifestage = outcomeLifestage,
                organSystem = organSystem,
                reliabilityScore = reliabilityScore,
                chemicalForm = chemicalForm,
                applicationSite = applicationSite,
                skinPreparation = skinPreparation,
                clippedFur = clippedFur,
                coverageArea = coverageArea,
                coverageAreaUnits = coverageAreaUnits,
                appliedDose = appliedDose,
                appliedDoseUnits = appliedDoseUnits,
                concentration = concentration,
                concentrationUnits = concentrationUnits,
                exposureDurationPerApplication = exposureDurationPerApplication,
                exposureDurationPerApplicationUnits = exposureDurationPerApplicationUnits,
                chemicalPhase = chemicalPhase,
                particleDiameter = particleDiameter,
                particleDiameterUnits = particleDiameterUnits,
                injectionSite = injectionSite,
                injectionVolume = injectionVolume,
                injectionVolumeUnits = injectionVolumeUnits,
                id = checkNotNull(id) { "id is required" },
                cichemId = checkNotNull(cichemId) { "cichemId is required" },
                tamdbId = tamdbId,
                assayFamily = assayFamily,
                responseTypeAdjustment = responseTypeAdjustment,
                responseTypeCategory = responseTypeCategory,
                durationDays = durationDays,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is InVivoSummaryProjectionResponse &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion &&
                dtxsid == other.dtxsid &&
                source == other.source &&
                subSource == other.subSource &&
                responseType == other.responseType &&
                responseTypeModifier == other.responseTypeModifier &&
                responseTypeSupercategory == other.responseTypeSupercategory &&
                responseQualifier == other.responseQualifier &&
                responseValue == other.responseValue &&
                responseUnits == other.responseUnits &&
                studyType == other.studyType &&
                durationClass == other.durationClass &&
                durationValue == other.durationValue &&
                durationUnits == other.durationUnits &&
                speciesCommon == other.speciesCommon &&
                strain == other.strain &&
                sex == other.sex &&
                generation == other.generation &&
                exposureLifestage == other.exposureLifestage &&
                exposureRoute == other.exposureRoute &&
                exposureMethod == other.exposureMethod &&
                vehicle == other.vehicle &&
                media == other.media &&
                toxicologicalEffect == other.toxicologicalEffect &&
                testType == other.testType &&
                studyGroup == other.studyGroup &&
                citation == other.citation &&
                doi == other.doi &&
                reportYear == other.reportYear &&
                testGuideline == other.testGuideline &&
                sourceHash == other.sourceHash &&
                sourceUrl == other.sourceUrl &&
                subsourceUrl == other.subsourceUrl &&
                storedSourceRecord == other.storedSourceRecord &&
                recordSourceLevel == other.recordSourceLevel &&
                exposureAge == other.exposureAge &&
                exposureAgeUnits == other.exposureAgeUnits &&
                studyYear == other.studyYear &&
                population == other.population &&
                keyFinding == other.keyFinding &&
                limitTest == other.limitTest &&
                dosesTested == other.dosesTested &&
                doseFrequency == other.doseFrequency &&
                numberIndividualsPerSexPerDose == other.numberIndividualsPerSexPerDose &&
                outcomeLifestage == other.outcomeLifestage &&
                organSystem == other.organSystem &&
                reliabilityScore == other.reliabilityScore &&
                chemicalForm == other.chemicalForm &&
                applicationSite == other.applicationSite &&
                skinPreparation == other.skinPreparation &&
                clippedFur == other.clippedFur &&
                coverageArea == other.coverageArea &&
                coverageAreaUnits == other.coverageAreaUnits &&
                appliedDose == other.appliedDose &&
                appliedDoseUnits == other.appliedDoseUnits &&
                concentration == other.concentration &&
                concentrationUnits == other.concentrationUnits &&
                exposureDurationPerApplication == other.exposureDurationPerApplication &&
                exposureDurationPerApplicationUnits == other.exposureDurationPerApplicationUnits &&
                chemicalPhase == other.chemicalPhase &&
                particleDiameter == other.particleDiameter &&
                particleDiameterUnits == other.particleDiameterUnits &&
                injectionSite == other.injectionSite &&
                injectionVolume == other.injectionVolume &&
                injectionVolumeUnits == other.injectionVolumeUnits &&
                id == other.id &&
                cichemId == other.cichemId &&
                tamdbId == other.tamdbId &&
                assayFamily == other.assayFamily &&
                responseTypeAdjustment == other.responseTypeAdjustment &&
                responseTypeCategory == other.responseTypeCategory &&
                durationDays == other.durationDays)

    override fun hashCode(): Int =
        Objects.hash(
            exportDate,
            dataVersion,
            dtxsid,
            source,
            subSource,
            responseType,
            responseTypeModifier,
            responseTypeSupercategory,
            responseQualifier,
            responseValue,
            responseUnits,
            studyType,
            durationClass,
            durationValue,
            durationUnits,
            speciesCommon,
            strain,
            sex,
            generation,
            exposureLifestage,
            exposureRoute,
            exposureMethod,
            vehicle,
            media,
            toxicologicalEffect,
            testType,
            studyGroup,
            citation,
            doi,
            reportYear,
            testGuideline,
            sourceHash,
            sourceUrl,
            subsourceUrl,
            storedSourceRecord,
            recordSourceLevel,
            exposureAge,
            exposureAgeUnits,
            studyYear,
            population,
            keyFinding,
            limitTest,
            dosesTested,
            doseFrequency,
            numberIndividualsPerSexPerDose,
            outcomeLifestage,
            organSystem,
            reliabilityScore,
            chemicalForm,
            applicationSite,
            skinPreparation,
            clippedFur,
            coverageArea,
            coverageAreaUnits,
            appliedDose,
            appliedDoseUnits,
            concentration,
            concentrationUnits,
            exposureDurationPerApplication,
            exposureDurationPerApplicationUnits,
            chemicalPhase,
            particleDiameter,
            particleDiameterUnits,
            injectionSite,
            injectionVolume,
            injectionVolumeUnits,
            id,
            cichemId,
            tamdbId,
            assayFamily,
            responseTypeAdjustment,
            responseTypeCategory,
            durationDays,
        )

    override fun toString(): String =
        "InVivoSummaryProjectionResponse{exportDate=$exportDate, dataVersion=$dataVersion, dtxsid=$dtxsid, source=$source, subSource=$subSource, responseType=$responseType, responseTypeModifier=$responseTypeModifier, responseTypeSupercategory=$responseTypeSupercategory, responseQualifier=$responseQualifier, responseValue=$responseValue, responseUnits=$responseUnits, studyType=$studyType, durationClass=$durationClass, durationValue=$durationValue, durationUnits=$durationUnits, speciesCommon=$speciesCommon, strain=$strain, sex=$sex, generation=$generation, exposureLifestage=$exposureLifestage, exposureRoute=$exposureRoute, exposureMethod=$exposureMethod, vehicle=$vehicle, media=$media, toxicologicalEffect=$toxicologicalEffect, testType=$testType, studyGroup=$studyGroup, citation=$citation, doi=$doi, reportYear=$reportYear, testGuideline=$testGuideline, sourceHash=$sourceHash, sourceUrl=$sourceUrl, subsourceUrl=$subsourceUrl, storedSourceRecord=$storedSourceRecord, recordSourceLevel=$recordSourceLevel, exposureAge=$exposureAge, exposureAgeUnits=$exposureAgeUnits, studyYear=$studyYear, population=$population, keyFinding=$keyFinding, limitTest=$limitTest, dosesTested=$dosesTested, doseFrequency=$doseFrequency, numberIndividualsPerSexPerDose=$numberIndividualsPerSexPerDose, outcomeLifestage=$outcomeLifestage, organSystem=$organSystem, reliabilityScore=$reliabilityScore, chemicalForm=$chemicalForm, applicationSite=$applicationSite, skinPreparation=$skinPreparation, clippedFur=$clippedFur, coverageArea=$coverageArea, coverageAreaUnits=$coverageAreaUnits, appliedDose=$appliedDose, appliedDoseUnits=$appliedDoseUnits, concentration=$concentration, concentrationUnits=$concentrationUnits, exposureDurationPerApplication=$exposureDurationPerApplication, exposureDurationPerApplicationUnits=$exposureDurationPerApplicationUnits, chemicalPhase=$chemicalPhase, particleDiameter=$particleDiameter, particleDiameterUnits=$particleDiameterUnits, injectionSite=$injectionSite, injectionVolume=$injectionVolume, injectionVolumeUnits=$injectionVolumeUnits, id=$id, cichemId=$cichemId, tamdbId=$tamdbId, assayFamily=$assayFamily, responseTypeAdjustment=$responseTypeAdjustment, responseTypeCategory=$responseTypeCategory, durationDays=$durationDays}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<InVivoSummaryProjectionResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ExportDateStage = Builder()
    }
}
