package com.chemicalinsightsapi.models.oneof

import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import com.chemicalinsightsapi.models.NavigatorEmissionSummaryResponse
import com.chemicalinsightsapi.models.NavigatorProdVolResponse
import com.chemicalinsightsapi.models.ProductionUseDetailResponse
import java.util.Optional
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement

/** Production use row for search by chemical ID; the projection property selects the variant. */
@Serializable(with = ProductionUseProjectionResponse.Serializer::class)
sealed class ProductionUseProjectionResponse private constructor() : JsonSerializable {

    /** Detailed response for production and use volume data with all available fields */
    class ProductionUseDetailResponseArm
    internal constructor(@get:JvmName("value") val value: ProductionUseDetailResponse) :
        ProductionUseProjectionResponse()

    /** Cipher emission summary with source, country/region grouping, and record count */
    class NavigatorEmissionSummaryResponseArm
    internal constructor(@get:JvmName("value") val value: NavigatorEmissionSummaryResponse) :
        ProductionUseProjectionResponse()

    /** Cipher production volume response with formatted display fields */
    class NavigatorProdVolResponseArm
    internal constructor(@get:JvmName("value") val value: NavigatorProdVolResponse) :
        ProductionUseProjectionResponse()

    interface Visitor<R> {
        fun visitProductionUseDetailResponse(
            productionUseDetailResponse: ProductionUseDetailResponse
        ): R

        fun visitNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): R

        fun visitNavigatorProdVolResponse(navigatorProdVolResponse: NavigatorProdVolResponse): R
    }

    fun isProductionUseDetailResponse(): Boolean = this is ProductionUseDetailResponseArm

    fun isNavigatorEmissionSummaryResponse(): Boolean = this is NavigatorEmissionSummaryResponseArm

    fun isNavigatorProdVolResponse(): Boolean = this is NavigatorProdVolResponseArm

    fun productionUseDetailResponse(): Optional<ProductionUseDetailResponse> =
        if (this is ProductionUseDetailResponseArm) Optional.of(value) else Optional.empty()

    fun navigatorEmissionSummaryResponse(): Optional<NavigatorEmissionSummaryResponse> =
        if (this is NavigatorEmissionSummaryResponseArm) Optional.of(value) else Optional.empty()

    fun navigatorProdVolResponse(): Optional<NavigatorProdVolResponse> =
        if (this is NavigatorProdVolResponseArm) Optional.of(value) else Optional.empty()

    fun <R> accept(visitor: Visitor<R>): R =
        when (this) {
            is ProductionUseDetailResponseArm -> visitor.visitProductionUseDetailResponse(value)
            is NavigatorEmissionSummaryResponseArm ->
                visitor.visitNavigatorEmissionSummaryResponse(value)
            is NavigatorProdVolResponseArm -> visitor.visitNavigatorProdVolResponse(value)
        }

    private fun payload(): Any =
        when (this) {
            is ProductionUseDetailResponseArm -> value
            is NavigatorEmissionSummaryResponseArm -> value
            is NavigatorProdVolResponseArm -> value
        }

    final override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProductionUseProjectionResponse &&
                other.javaClass == javaClass &&
                other.payload() == payload())

    final override fun hashCode(): Int = payload().hashCode()

    final override fun toString(): String =
        when (this) {
            is ProductionUseDetailResponseArm ->
                "ProductionUseProjectionResponse{productionUseDetailResponse=$value}"
            is NavigatorEmissionSummaryResponseArm ->
                "ProductionUseProjectionResponse{navigatorEmissionSummaryResponse=$value}"
            is NavigatorProdVolResponseArm ->
                "ProductionUseProjectionResponse{navigatorProdVolResponse=$value}"
        }

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer : KSerializer<ProductionUseProjectionResponse> {
        override val descriptor: SerialDescriptor = buildClassSerialDescriptor(javaClass.name)

        override fun deserialize(decoder: Decoder): ProductionUseProjectionResponse {
            val root = decoder.decodeSerializableValue(JsonObject.serializer())

            val tag = root["projection"]

            val discriminator =
                if (tag is JsonPrimitive && tag.isString) tag.content
                else
                    throw SerializationException(
                        "Missing or non-string 'projection' discriminator field"
                    )

            return when (discriminator) {
                "detail" ->
                    ProductionUseDetailResponseArm(
                        SdkJson.instance.decodeFromJsonElement<ProductionUseDetailResponse>(root)
                    )
                "cipher-emission-summary" ->
                    NavigatorEmissionSummaryResponseArm(
                        SdkJson.instance.decodeFromJsonElement<NavigatorEmissionSummaryResponse>(
                            root
                        )
                    )
                "cipher-prod-vol" ->
                    NavigatorProdVolResponseArm(
                        SdkJson.instance.decodeFromJsonElement<NavigatorProdVolResponse>(root)
                    )
                else ->
                    throw SerializationException(
                        "JSON does not match ProductionUseDetailResponse, NavigatorEmissionSummaryResponse or NavigatorProdVolResponse schemas: $root"
                    )
            }
        }

        override fun serialize(encoder: Encoder, value: ProductionUseProjectionResponse) {
            when (value) {
                is ProductionUseDetailResponseArm ->
                    encoder.encodeSerializableValue(
                        ProductionUseDetailResponse.serializer(),
                        value.value,
                    )
                is NavigatorEmissionSummaryResponseArm ->
                    encoder.encodeSerializableValue(
                        NavigatorEmissionSummaryResponse.serializer(),
                        value.value,
                    )
                is NavigatorProdVolResponseArm ->
                    encoder.encodeSerializableValue(
                        NavigatorProdVolResponse.serializer(),
                        value.value,
                    )
            }
        }
    }

    companion object {
        @JvmStatic
        fun ofProductionUseDetailResponse(
            productionUseDetailResponse: ProductionUseDetailResponse
        ): ProductionUseProjectionResponse =
            ProductionUseDetailResponseArm(productionUseDetailResponse)

        @JvmStatic
        fun ofNavigatorEmissionSummaryResponse(
            navigatorEmissionSummaryResponse: NavigatorEmissionSummaryResponse
        ): ProductionUseProjectionResponse =
            NavigatorEmissionSummaryResponseArm(navigatorEmissionSummaryResponse)

        @JvmStatic
        fun ofNavigatorProdVolResponse(
            navigatorProdVolResponse: NavigatorProdVolResponse
        ): ProductionUseProjectionResponse = NavigatorProdVolResponseArm(navigatorProdVolResponse)
    }
}
