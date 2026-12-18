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
@Serializable(with = CollectionChemicalByCichemProjection.Serializer::class)
class CollectionChemicalByCichemProjection
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        FULL,
        CHEMICALDETAILS,
        CIPHER_CHM_COLS,
        CIPHER_CHM_COLS_HISTO,
        CIPHER_EXP_COLS,
        CIPHER_EXP_COLS_HISTO,
        CIPHER_HZD_COLS,
        CIPHER_HZD_COLS_HISTO,
        CIPHER_TK_COLS,
        CIPHER_TK_COLS_HISTO,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CollectionChemicalByCichemProjection>(
            KNOWN,
            { raw -> CollectionChemicalByCichemProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val FULL: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("full", Known.FULL)

        @JvmField
        val CHEMICALDETAILS: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("chemicaldetails", Known.CHEMICALDETAILS)

        @JvmField
        val CIPHER_CHM_COLS: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("cipher-chm-cols", Known.CIPHER_CHM_COLS)

        @JvmField
        val CIPHER_CHM_COLS_HISTO: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection(
                "cipher-chm-cols-histo",
                Known.CIPHER_CHM_COLS_HISTO,
            )

        @JvmField
        val CIPHER_EXP_COLS: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("cipher-exp-cols", Known.CIPHER_EXP_COLS)

        @JvmField
        val CIPHER_EXP_COLS_HISTO: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection(
                "cipher-exp-cols-histo",
                Known.CIPHER_EXP_COLS_HISTO,
            )

        @JvmField
        val CIPHER_HZD_COLS: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("cipher-hzd-cols", Known.CIPHER_HZD_COLS)

        @JvmField
        val CIPHER_HZD_COLS_HISTO: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection(
                "cipher-hzd-cols-histo",
                Known.CIPHER_HZD_COLS_HISTO,
            )

        @JvmField
        val CIPHER_TK_COLS: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("cipher-tk-cols", Known.CIPHER_TK_COLS)

        @JvmField
        val CIPHER_TK_COLS_HISTO: CollectionChemicalByCichemProjection =
            CollectionChemicalByCichemProjection("cipher-tk-cols-histo", Known.CIPHER_TK_COLS_HISTO)

        private val KNOWN: Map<String, CollectionChemicalByCichemProjection> =
            listOf(
                    FULL,
                    CHEMICALDETAILS,
                    CIPHER_CHM_COLS,
                    CIPHER_CHM_COLS_HISTO,
                    CIPHER_EXP_COLS,
                    CIPHER_EXP_COLS_HISTO,
                    CIPHER_HZD_COLS,
                    CIPHER_HZD_COLS_HISTO,
                    CIPHER_TK_COLS,
                    CIPHER_TK_COLS_HISTO,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CollectionChemicalByCichemProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CollectionChemicalByCichemProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
