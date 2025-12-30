package com.yaox.plugins.utils

import java.nio.charset.Charset

object EscapeUtils {
    /**
     * Escape编码
     */
    fun escape(input: String): String {
        val builder = StringBuilder()
        for (char in input) {
            when {
                char.code in 0..127 -> {
                    // ASCII字符，直接添加
                    when (char) {
                        '@', '*', '/', '+' -> builder.append(char)
                        else -> {
                            if (char.isLetterOrDigit() || char in "-_.") {
                                builder.append(char)
                            } else {
                                builder.append("%${char.code.toString(16).uppercase()}")
                            }
                        }
                    }
                }

                else -> {
                    // 非ASCII字符，使用UTF-8编码后再转义
                    val bytes = char.toString().toByteArray(Charset.forName("UTF-8"))
                    for (byte in bytes) {
                        builder.append("%${(byte.toInt() and 0xFF).toString(16).uppercase()}")
                    }
                }
            }
        }
        return builder.toString()
    }

    /**
     * Escape解码
     */
    fun unescape(input: String): String {
        val builder = StringBuilder()
        var i = 0
        while (i < input.length) {
            val char = input[i]
            if (char == '%' && i + 2 < input.length) {
                try {
                    val hex = input.substring(i + 1, i + 3)
                    val byteValue = hex.toInt(16).toByte()
                    builder.append(byteValue.toInt().toChar())
                    i += 3
                } catch (_: NumberFormatException) {
                    builder.append(char)
                    i++
                }
            } else {
                builder.append(char)
                i++
            }
        }
        return builder.toString()
    }
}