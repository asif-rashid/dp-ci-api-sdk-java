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
@Serializable(with = InVivoSummaryProjection.Serializer::class)
class InVivoSummaryProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_EXEC_SUMMARY,
        IN_VIVO_HUMAN,
        IN_VIVO_DOSE_RESPONSE,
        IN_VIVO_ENDOCRINE_SCREENING,
        IN_VIVO_MORTALITY_RESPONSE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<InVivoSummaryProjection>(
            KNOWN,
            { raw -> InVivoSummaryProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val DETAIL: InVivoSummaryProjection = InVivoSummaryProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_EXEC_SUMMARY: InVivoSummaryProjection =
            InVivoSummaryProjection("cipher-exec-summary", Known.CIPHER_EXEC_SUMMARY)

        @JvmField
        val IN_VIVO_HUMAN: InVivoSummaryProjection =
            InVivoSummaryProjection("in-vivo-human", Known.IN_VIVO_HUMAN)

        @JvmField
        val IN_VIVO_DOSE_RESPONSE: InVivoSummaryProjection =
            InVivoSummaryProjection("in-vivo-dose-response", Known.IN_VIVO_DOSE_RESPONSE)

        @JvmField
        val IN_VIVO_ENDOCRINE_SCREENING: InVivoSummaryProjection =
            InVivoSummaryProjection(
                "in-vivo-endocrine-screening",
                Known.IN_VIVO_ENDOCRINE_SCREENING,
            )

        @JvmField
        val IN_VIVO_MORTALITY_RESPONSE: InVivoSummaryProjection =
            InVivoSummaryProjection("in-vivo-mortality-response", Known.IN_VIVO_MORTALITY_RESPONSE)

        private val KNOWN: Map<String, InVivoSummaryProjection> =
            listOf(
                    DETAIL,
                    CIPHER_EXEC_SUMMARY,
                    IN_VIVO_HUMAN,
                    IN_VIVO_DOSE_RESPONSE,
                    IN_VIVO_ENDOCRINE_SCREENING,
                    IN_VIVO_MORTALITY_RESPONSE,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<InVivoSummaryProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<InVivoSummaryProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
