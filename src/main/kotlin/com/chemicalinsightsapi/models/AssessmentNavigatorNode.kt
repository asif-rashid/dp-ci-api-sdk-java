package com.chemicalinsightsapi.models

import com.chemicalinsightsapi.core.json.DelegatingSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Hierarchical assessment summary node for navigator visualization */
@Serializable(with = AssessmentNavigatorNode.Serializer::class)
@KeepGeneratedSerializer
class AssessmentNavigatorNode
private constructor(
    /** Node label (Total, exposure route, or assessment value type) */
    @SerialName("labels") @get:JvmName("labels") val labels: String? = null,
    /** Count of assessment records at this hierarchy level */
    @SerialName("n") @get:JvmName("n") val n: Double? = null,
    /** Parent node label for hierarchical relationship (null for root) */
    @SerialName("parents") @get:JvmName("parents") val parents: String? = null,
    /** Full hierarchical path identifier for unique node identification */
    @SerialName("ids") @get:JvmName("ids") val ids: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun labels(labels: String?): FinalStage

        fun n(n: Double?): FinalStage

        fun parents(parents: String?): FinalStage

        fun ids(ids: String?): FinalStage

        fun build(): AssessmentNavigatorNode
    }

    private class Builder : FinalStage {
        private var labels: String? = null
        private var n: Double? = null
        private var parents: String? = null
        private var ids: String? = null

        constructor()

        constructor(from: AssessmentNavigatorNode) {
            labels = from.labels
            n = from.n
            parents = from.parents
            ids = from.ids
        }

        override fun labels(labels: String?): Builder = apply { this.labels = labels }

        override fun n(n: Double?): Builder = apply { this.n = n }

        override fun parents(parents: String?): Builder = apply { this.parents = parents }

        override fun ids(ids: String?): Builder = apply { this.ids = ids }

        override fun build(): AssessmentNavigatorNode =
            AssessmentNavigatorNode(labels = labels, n = n, parents = parents, ids = ids)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssessmentNavigatorNode &&
                labels == other.labels &&
                n == other.n &&
                parents == other.parents &&
                ids == other.ids)

    override fun hashCode(): Int = Objects.hash(labels, n, parents, ids)

    override fun toString(): String =
        "AssessmentNavigatorNode{labels=$labels, n=$n, parents=$parents, ids=$ids}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AssessmentNavigatorNode>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
