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
@Serializable(with = CollectionCatalogProjection.Serializer::class)
class CollectionCatalogProjection
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        STANDARD,
        FULL,
        CIPHER_CHM_COLS_HISTO,
        CIPHER_CHM_COLS,
        CIPHER_EXP_COLS,
        CIPHER_EXP_COLS_HISTO,
        CIPHER_EXP_THMB,
        CIPHER_HZD_COLS_HISTO,
        CIPHER_HZD_COLS,
        CIPHER_HZD_THMB,
        CIPHER_TK_COLS_HISTO,
        CIPHER_TK_COLS,
        CIPHER_TK_THMB,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CollectionCatalogProjection>(
            KNOWN,
            { raw -> CollectionCatalogProjection(raw, Known._UNKNOWN) },
        )

    companion object {
        @JvmField
        val STANDARD: CollectionCatalogProjection =
            CollectionCatalogProjection("standard", Known.STANDARD)

        @JvmField
        val FULL: CollectionCatalogProjection = CollectionCatalogProjection("full", Known.FULL)

        @JvmField
        val CIPHER_CHM_COLS_HISTO: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-chm-cols-histo", Known.CIPHER_CHM_COLS_HISTO)

        @JvmField
        val CIPHER_CHM_COLS: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-chm-cols", Known.CIPHER_CHM_COLS)

        @JvmField
        val CIPHER_EXP_COLS: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-exp-cols", Known.CIPHER_EXP_COLS)

        @JvmField
        val CIPHER_EXP_COLS_HISTO: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-exp-cols-histo", Known.CIPHER_EXP_COLS_HISTO)

        @JvmField
        val CIPHER_EXP_THMB: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-exp-thmb", Known.CIPHER_EXP_THMB)

        @JvmField
        val CIPHER_HZD_COLS_HISTO: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-hzd-cols-histo", Known.CIPHER_HZD_COLS_HISTO)

        @JvmField
        val CIPHER_HZD_COLS: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-hzd-cols", Known.CIPHER_HZD_COLS)

        @JvmField
        val CIPHER_HZD_THMB: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-hzd-thmb", Known.CIPHER_HZD_THMB)

        @JvmField
        val CIPHER_TK_COLS_HISTO: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-tk-cols-histo", Known.CIPHER_TK_COLS_HISTO)

        @JvmField
        val CIPHER_TK_COLS: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-tk-cols", Known.CIPHER_TK_COLS)

        @JvmField
        val CIPHER_TK_THMB: CollectionCatalogProjection =
            CollectionCatalogProjection("cipher-tk-thmb", Known.CIPHER_TK_THMB)

        private val KNOWN: Map<String, CollectionCatalogProjection> =
            listOf(
                    STANDARD,
                    FULL,
                    CIPHER_CHM_COLS_HISTO,
                    CIPHER_CHM_COLS,
                    CIPHER_EXP_COLS,
                    CIPHER_EXP_COLS_HISTO,
                    CIPHER_EXP_THMB,
                    CIPHER_HZD_COLS_HISTO,
                    CIPHER_HZD_COLS,
                    CIPHER_HZD_THMB,
                    CIPHER_TK_COLS_HISTO,
                    CIPHER_TK_COLS,
                    CIPHER_TK_THMB,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CollectionCatalogProjection> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CollectionCatalogProjection> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
