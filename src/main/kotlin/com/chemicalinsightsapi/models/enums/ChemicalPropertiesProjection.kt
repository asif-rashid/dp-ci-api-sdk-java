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
@Serializable(with = ChemicalPropertiesProjection.Serializer::class)
class ChemicalPropertiesProjection
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        CIPHER_CHEM_PROPS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ChemicalPropertiesProjection>(
            KNOWN,
            { raw -> ChemicalPropertiesProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val CIPHER_CHEM_PROPS: ChemicalPropertiesProjection =
            ChemicalPropertiesProjection("cipher-chem-props", Known.CIPHER_CHEM_PROPS)

        private val KNOWN: Map<String, ChemicalPropertiesProjection> =
            listOf(CIPHER_CHEM_PROPS).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ChemicalPropertiesProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ChemicalPropertiesProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
