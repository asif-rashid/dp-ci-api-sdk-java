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
@Serializable(with = AssessmentProjection.Serializer::class)
class AssessmentProjection private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        DETAIL,
        CIPHER_EXEC_SUMMARY,
        NONCANCER_ASSESSMENTS,
        ASSESSMENTS_CANCER_POTENCY,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<AssessmentProjection>(
            KNOWN,
            { raw -> AssessmentProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField val DETAIL: AssessmentProjection = AssessmentProjection("detail", Known.DETAIL)

        @JvmField
        val CIPHER_EXEC_SUMMARY: AssessmentProjection =
            AssessmentProjection("cipher-exec-summary", Known.CIPHER_EXEC_SUMMARY)

        @JvmField
        val NONCANCER_ASSESSMENTS: AssessmentProjection =
            AssessmentProjection("noncancer-assessments", Known.NONCANCER_ASSESSMENTS)

        @JvmField
        val ASSESSMENTS_CANCER_POTENCY: AssessmentProjection =
            AssessmentProjection("assessments-cancer-potency", Known.ASSESSMENTS_CANCER_POTENCY)

        private val KNOWN: Map<String, AssessmentProjection> =
            listOf(DETAIL, CIPHER_EXEC_SUMMARY, NONCANCER_ASSESSMENTS, ASSESSMENTS_CANCER_POTENCY)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<AssessmentProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<AssessmentProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
