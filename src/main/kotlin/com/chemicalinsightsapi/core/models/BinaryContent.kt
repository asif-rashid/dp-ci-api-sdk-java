package com.chemicalinsightsapi.core.models

import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStream

class BinaryContent
private constructor(
    @get:JvmName("stream") val stream: InputStream,
    @get:JvmName("contentType") val contentType: String?,
    @get:JvmName("fileName") val fileName: String?,
    @get:JvmName("contentLength") val contentLength: Long?,
) : Closeable {

    override fun toString(): String =
        "BinaryContent{contentType=$contentType, fileName=$fileName, contentLength=$contentLength}"

    override fun close() = stream.close()

    class Builder
    internal constructor(
        private val stream: InputStream,
        private var fileName: String?,
        private var contentLength: Long?,
    ) {
        private var contentType: String? = null

        fun contentType(contentType: String?): Builder = apply { this.contentType = contentType }

        fun fileName(fileName: String?): Builder = apply { this.fileName = fileName }

        @JvmSynthetic
        internal fun contentLength(contentLength: Long?): Builder = apply {
            this.contentLength = contentLength
        }

        fun build(): BinaryContent = BinaryContent(stream, contentType, fileName, contentLength)
    }

    companion object {
        @JvmStatic fun builder(stream: InputStream): Builder = Builder(stream, null, null)

        @JvmStatic
        fun builder(bytes: ByteArray): Builder =
            Builder(ByteArrayInputStream(bytes), null, bytes.size.toLong())

        @JvmStatic
        @Throws(IOException::class)
        fun builder(file: File): Builder =
            Builder(FileInputStream(file), file.name, if (file.isFile) file.length() else null)
    }
}
