package com.yaox.plugins.utils

import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object UrlUtils {
    /**
     * URL编码
     */
    fun urlEncode(input: String): String {
        return URLEncoder.encode(input, StandardCharsets.UTF_8)
    }

    /**
     * URL解码
     */
    fun urlDecode(input: String): String {
        return URLDecoder.decode(input, StandardCharsets.UTF_8)
    }
}