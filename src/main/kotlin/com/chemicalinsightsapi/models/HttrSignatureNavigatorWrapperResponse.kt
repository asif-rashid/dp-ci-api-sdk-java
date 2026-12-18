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

/** HTTR signature navigator wrapper response with signatures and celltype data */
@Serializable(with = HttrSignatureNavigatorWrapperResponse.Serializer::class)
@KeepGeneratedSerializer
class HttrSignatureNavigatorWrapperResponse
private constructor(
    /** List of signature records */
    @SerialName("signatures")
    @get:JvmName("signatures")
    val signatures: List<HttrSignatureNavigatorResponse>? = null,
    /** List of cell type and treatment condition combinations */
    @SerialName("celltype")
    @get:JvmName("celltype")
    val celltype: List<HttrSignatureCelltypeResponse>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-httr-signature"

    interface FinalStage {
        fun signatures(signatures: List<HttrSignatureNavigatorResponse>?): FinalStage

        fun celltype(celltype: List<HttrSignatureCelltypeResponse>?): FinalStage

        fun build(): HttrSignatureNavigatorWrapperResponse
    }

    private class Builder : FinalStage {
        private var signatures: List<HttrSignatureNavigatorResponse>? = null
        private var celltype: List<HttrSignatureCelltypeResponse>? = null

        constructor()

        constructor(from: HttrSignatureNavigatorWrapperResponse) {
            signatures = from.signatures
            celltype = from.celltype
        }

        override fun signatures(signatures: List<HttrSignatureNavigatorResponse>?): Builder =
            apply {
                this.signatures = signatures
            }

        override fun celltype(celltype: List<HttrSignatureCelltypeResponse>?): Builder = apply {
            this.celltype = celltype
        }

        override fun build(): HttrSignatureNavigatorWrapperResponse =
            HttrSignatureNavigatorWrapperResponse(
                signatures =
                    signatures?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                celltype =
                    celltype?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is HttrSignatureNavigatorWrapperResponse &&
                signatures == other.signatures &&
                celltype == other.celltype)

    override fun hashCode(): Int = Objects.hash(signatures, celltype)

    override fun toString(): String =
        "HttrSignatureNavigatorWrapperResponse{signatures=$signatures, celltype=$celltype, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<HttrSignatureNavigatorWrapperResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
