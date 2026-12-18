package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Batch lookup request by cichem_id list */
@Serializable(with = EmissionCichemIdBatchRequest.Serializer::class)
@KeepGeneratedSerializer
class EmissionCichemIdBatchRequest
private constructor(
    /** List of cichem_id values to look up */
    @SerialName("cichemIds") @get:JvmName("cichemIds") val cichemIds: List<String>
) : JsonSerializable {

    interface CichemIdsStage {
        fun cichemIds(cichemIds: List<String>): FinalStage
    }

    interface FinalStage {
        fun cichemIds(cichemIds: List<String>): FinalStage

        fun build(): EmissionCichemIdBatchRequest
    }

    private class Builder : CichemIdsStage, FinalStage {
        private var cichemIds: List<String>? = null

        constructor()

        constructor(from: EmissionCichemIdBatchRequest) {
            cichemIds = from.cichemIds
        }

        override fun cichemIds(cichemIds: List<String>): Builder = apply {
            this.cichemIds = cichemIds
        }

        override fun build(): EmissionCichemIdBatchRequest =
            EmissionCichemIdBatchRequest(
                cichemIds =
                    Collections.unmodifiableList(
                        ArrayList(checkNotNull(cichemIds) { "cichemIds is required" })
                    )
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is EmissionCichemIdBatchRequest && cichemIds == other.cichemIds)

    override fun hashCode(): Int = Objects.hash(cichemIds)

    override fun toString(): String = "EmissionCichemIdBatchRequest{cichemIds=$cichemIds}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<EmissionCichemIdBatchRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CichemIdsStage = Builder()
    }
}
