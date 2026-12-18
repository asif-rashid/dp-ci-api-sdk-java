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
@Serializable(with = StudyDetectionProjection.Serializer::class)
class StudyDetectionProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_GRP_POP_BY_SOURCE,
        CIPHER_GRP_POP_BY_COUNTRY,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<StudyDetectionProjection>(
            KNOWN,
            { raw -> StudyDetectionProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val DETAIL: StudyDetectionProjection = StudyDetectionProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_GRP_POP_BY_SOURCE: StudyDetectionProjection =
            StudyDetectionProjection("cipher-grp-pop-by-source", Known.CIPHER_GRP_POP_BY_SOURCE)

        @JvmField
        val CIPHER_GRP_POP_BY_COUNTRY: StudyDetectionProjection =
            StudyDetectionProjection("cipher-grp-pop-by-country", Known.CIPHER_GRP_POP_BY_COUNTRY)

        private val KNOWN: Map<String, StudyDetectionProjection> =
            listOf(DETAIL, CIPHER_GRP_POP_BY_SOURCE, CIPHER_GRP_POP_BY_COUNTRY).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<StudyDetectionProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<StudyDetectionProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
