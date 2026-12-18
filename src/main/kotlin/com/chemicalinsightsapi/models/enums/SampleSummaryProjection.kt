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
@Serializable(with = SampleSummaryProjection.Serializer::class)
class SampleSummaryProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_SMPL_SMRY_PLOT,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SampleSummaryProjection>(
            KNOWN,
            { raw -> SampleSummaryProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val DETAIL: SampleSummaryProjection = SampleSummaryProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_SMPL_SMRY_PLOT: SampleSummaryProjection =
            SampleSummaryProjection("cipher-smpl-smry-plot", Known.CIPHER_SMPL_SMRY_PLOT)

        private val KNOWN: Map<String, SampleSummaryProjection> =
            listOf(DETAIL, CIPHER_SMPL_SMRY_PLOT).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SampleSummaryProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SampleSummaryProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
