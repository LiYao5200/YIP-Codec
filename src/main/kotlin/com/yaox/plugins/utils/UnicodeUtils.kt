package com.yaox.plugins.utils

/**
 * Unicode编解码工具类
 */
object UnicodeUtils {

    /**
     * 将字符串转换为Unicode编码
     */
    fun encodeUnicode(str: String): String {
        val result = StringBuilder()
        for (char in str) {
            val codePoint = char.code
            if (codePoint < 0x10000) {
                result.append("\\u").append(codePoint.toString(16).padStart(4, '0'))
            } else { // 处理代理对
                val highSurrogate = ((codePoint - 0x10000) shr 10 + 0xD800).toChar()
                val lowSurrogate = ((codePoint - 0x10000) and 0x3FF + 0xDC00).toChar()
                result.append("\\u").append(highSurrogate.code.toString(16).padStart(4, '0'))
                    .append("\\u").append(lowSurrogate.code.toString(16).padStart(4, '0'))
            }
        }
        return result.toString()
    }

    /**
     * 将Unicode编码转换为字符串
     */
    fun decodeUnicode(str: String): String {
        val regex = Regex("\\\\u[0-9a-fA-F]{4}")

        return regex.replace(str) { matchResult ->
            val hexCode = matchResult.value.substring(2) // 去掉"\u"
            try {
                val codePoint = hexCode.toInt(16)
                String(charArrayOf(codePoint.toChar()))
            } catch (_: NumberFormatException) {
                matchResult.value // 如果转换失败，返回原字符串
            }
        }
    }
}