package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** HTPP feature navigator wrapper response with features and category data */
@Serializable(with = HtppFeatureNavigatorWrapperResponse.Serializer::class)
@KeepGeneratedSerializer
class HtppFeatureNavigatorWrapperResponse
private constructor(
    /** List of HTPP feature records */
    @SerialName("features")
    @get:JvmName("features")
    val features: List<HtppFeatureNavigatorResponse>? = null,
    /** List of category and treatment condition combinations */
    @SerialName("categories")
    @get:JvmName("categories")
    val categories: List<HtppCategoryNavigatorResponse>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-htpp-feature"

    interface FinalStage {
        fun features(features: List<HtppFeatureNavigatorResponse>?): FinalStage

        fun categories(categories: List<HtppCategoryNavigatorResponse>?): FinalStage

        fun build(): HtppFeatureNavigatorWrapperResponse
    }

    private class Builder : FinalStage {
        private var features: List<HtppFeatureNavigatorResponse>? = null
        private var categories: List<HtppCategoryNavigatorResponse>? = null

        constructor()

        constructor(from: HtppFeatureNavigatorWrapperResponse) {
            features = from.features
            categories = from.categories
        }

        override fun features(features: List<HtppFeatureNavigatorResponse>?): Builder = apply {
            this.features = features
        }

        override fun categories(categories: List<HtppCategoryNavigatorResponse>?): Builder = apply {
            this.categories = categories
        }

        override fun build(): HtppFeatureNavigatorWrapperResponse =
            HtppFeatureNavigatorWrapperResponse(
                features =
                    features?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                categories =
                    categories?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HtppFeatureNavigatorWrapperResponse &&
                features == other.features &&
                categories == other.categories)

    override fun hashCode(): Int = Objects.hash(features, categories)

    override fun toString(): String =
        "HtppFeatureNavigatorWrapperResponse{features=$features, categories=$categories, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<HtppFeatureNavigatorWrapperResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
