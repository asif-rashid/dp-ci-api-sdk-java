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
 * Stable machine-readable error code. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = ErrorCode.Serializer::class)
class ErrorCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        CONFLICT,
        INTERNAL_ERROR,
        INVALID_PROJECTION,
        NOT_FOUND,
        PAYLOAD_TOO_LARGE,
        SMILES_UNAVAILABLE,
        SUBSTRUCTURE_NOT_FOUND,
        UNSUPPORTED_MEDIA_TYPE,
        VALIDATION_ERROR,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ErrorCode>(KNOWN, { raw -> ErrorCode(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val CONFLICT: ErrorCode = ErrorCode("CONFLICT", Known.CONFLICT)

        @JvmField val INTERNAL_ERROR: ErrorCode = ErrorCode("INTERNAL_ERROR", Known.INTERNAL_ERROR)

        @JvmField
        val INVALID_PROJECTION: ErrorCode =
            ErrorCode("INVALID_PROJECTION", Known.INVALID_PROJECTION)

        @JvmField val NOT_FOUND: ErrorCode = ErrorCode("NOT_FOUND", Known.NOT_FOUND)

        @JvmField
        val PAYLOAD_TOO_LARGE: ErrorCode = ErrorCode("PAYLOAD_TOO_LARGE", Known.PAYLOAD_TOO_LARGE)

        @JvmField
        val SMILES_UNAVAILABLE: ErrorCode =
            ErrorCode("SMILES_UNAVAILABLE", Known.SMILES_UNAVAILABLE)

        @JvmField
        val SUBSTRUCTURE_NOT_FOUND: ErrorCode =
            ErrorCode("SUBSTRUCTURE_NOT_FOUND", Known.SUBSTRUCTURE_NOT_FOUND)

        @JvmField
        val UNSUPPORTED_MEDIA_TYPE: ErrorCode =
            ErrorCode("UNSUPPORTED_MEDIA_TYPE", Known.UNSUPPORTED_MEDIA_TYPE)

        @JvmField
        val VALIDATION_ERROR: ErrorCode = ErrorCode("VALIDATION_ERROR", Known.VALIDATION_ERROR)

        private val KNOWN: Map<String, ErrorCode> =
            listOf(
                    CONFLICT,
                    INTERNAL_ERROR,
                    INVALID_PROJECTION,
                    NOT_FOUND,
                    PAYLOAD_TOO_LARGE,
                    SMILES_UNAVAILABLE,
                    SUBSTRUCTURE_NOT_FOUND,
                    UNSUPPORTED_MEDIA_TYPE,
                    VALIDATION_ERROR,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ErrorCode> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ErrorCode> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
