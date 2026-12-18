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

/** POD navigator wrapper response with HTPP and HTTR POD data */
@Serializable(with = ProfilingPodNavigatorWrapperResponse.Serializer::class)
@KeepGeneratedSerializer
class ProfilingPodNavigatorWrapperResponse
private constructor(
    /** List of HTTR POD records */
    @SerialName("httrPODs")
    @get:JvmName("httrPoDs")
    val httrPoDs: List<HttrPodNavigatorResponse>? = null,
    /** List of HTPP POD records */
    @SerialName("htppPODs")
    @get:JvmName("htppPoDs")
    val htppPoDs: List<HtppPodNavigatorResponse>? = null,
) : JsonSerializable {

    @SerialName("projection")
    @EncodeDefault
    @get:JvmName("projection")
    val projection: String = "cipher-pod"

    interface FinalStage {
        fun httrPoDs(httrPoDs: List<HttrPodNavigatorResponse>?): FinalStage

        fun htppPoDs(htppPoDs: List<HtppPodNavigatorResponse>?): FinalStage

        fun build(): ProfilingPodNavigatorWrapperResponse
    }

    private class Builder : FinalStage {
        private var httrPoDs: List<HttrPodNavigatorResponse>? = null
        private var htppPoDs: List<HtppPodNavigatorResponse>? = null

        constructor()

        constructor(from: ProfilingPodNavigatorWrapperResponse) {
            httrPoDs = from.httrPoDs
            htppPoDs = from.htppPoDs
        }

        override fun httrPoDs(httrPoDs: List<HttrPodNavigatorResponse>?): Builder = apply {
            this.httrPoDs = httrPoDs
        }

        override fun htppPoDs(htppPoDs: List<HtppPodNavigatorResponse>?): Builder = apply {
            this.htppPoDs = htppPoDs
        }

        override fun build(): ProfilingPodNavigatorWrapperResponse =
            ProfilingPodNavigatorWrapperResponse(
                httrPoDs =
                    httrPoDs?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                htppPoDs =
                    htppPoDs?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ProfilingPodNavigatorWrapperResponse &&
                httrPoDs == other.httrPoDs &&
                htppPoDs == other.htppPoDs)

    override fun hashCode(): Int = Objects.hash(httrPoDs, htppPoDs)

    override fun toString(): String =
        "ProfilingPodNavigatorWrapperResponse{httrPoDs=$httrPoDs, htppPoDs=$htppPoDs, projection=$projection}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<ProfilingPodNavigatorWrapperResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
