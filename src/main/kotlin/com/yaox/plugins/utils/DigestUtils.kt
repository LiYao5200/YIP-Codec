package com.yaox.plugins.utils

import java.security.MessageDigest

object DigestUtils {
    /**
     * MD5加密
     */
    fun md5(input: String): String {
        val md = MessageDigest.getInstance("MD5")
        val digest = md.digest(input.toByteArray())
        return digest.joinToString("") { "%02x".format(it) }
    }
}