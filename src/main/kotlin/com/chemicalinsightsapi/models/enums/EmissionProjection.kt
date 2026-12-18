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
@Serializable(with = EmissionProjection.Serializer::class)
class EmissionProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_EMISSION_SUMMARY,
        CIPHER_EMISSION_SUMMARY2,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<EmissionProjection>(
            KNOWN,
            { raw -> EmissionProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField val DETAIL: EmissionProjection = EmissionProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_EMISSION_SUMMARY: EmissionProjection =
            EmissionProjection("cipher-emission-summary", Known.CIPHER_EMISSION_SUMMARY)

        @JvmField
        val CIPHER_EMISSION_SUMMARY2: EmissionProjection =
            EmissionProjection("CIPHER_EMISSION_SUMMARY", Known.CIPHER_EMISSION_SUMMARY2)

        private val KNOWN: Map<String, EmissionProjection> =
            listOf(DETAIL, CIPHER_EMISSION_SUMMARY, CIPHER_EMISSION_SUMMARY2).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<EmissionProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<EmissionProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
