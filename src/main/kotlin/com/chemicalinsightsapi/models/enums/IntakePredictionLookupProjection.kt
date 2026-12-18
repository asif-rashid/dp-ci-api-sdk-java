package com.chemicalinsightsapi.models.enums

import com.chemicalinsightsapi.core.enums.StringEnum
import com.chemicalinsightsapi.core.enums.StringEnumSerializer
import com.chemicalinsightsapi.core.json.JsonSerializable
import com.chemicalinsightsapi.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = IntakePredictionLookupProjection.Serializer::class)
class IntakePredictionLookupProjection
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        SEEM3_CONSENSUS_PATH_TILES,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<IntakePredictionLookupProjection>(
            KNOWN,
            { raw -> IntakePredictionLookupProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val DETAIL: IntakePredictionLookupProjection =
            IntakePredictionLookupProjection("detail", Known.DETAIL)

        @JvmField
        val SEEM3_CONSENSUS_PATH_TILES: IntakePredictionLookupProjection =
            IntakePredictionLookupProjection(
                "seem3-consensus-path-tiles",
                Known.SEEM3_CONSENSUS_PATH_TILES,
            )

        private val KNOWN: Map<String, IntakePredictionLookupProjection> =
            listOf(DETAIL, SEEM3_CONSENSUS_PATH_TILES).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<IntakePredictionLookupProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<IntakePredictionLookupProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
