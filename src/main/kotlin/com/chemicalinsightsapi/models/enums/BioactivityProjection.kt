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
@Serializable(with = BioactivityProjection.Serializer::class)
class BioactivityProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_POTENCY_DETAILS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<BioactivityProjection>(
            KNOWN,
            { raw -> BioactivityProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField val DETAIL: BioactivityProjection = BioactivityProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_POTENCY_DETAILS: BioactivityProjection =
            BioactivityProjection("cipher-potency-details", Known.CIPHER_POTENCY_DETAILS)

        private val KNOWN: Map<String, BioactivityProjection> =
            listOf(DETAIL, CIPHER_POTENCY_DETAILS).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<BioactivityProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<BioactivityProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
