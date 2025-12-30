package com.yaox.plugins

import com.intellij.DynamicBundle
import com.yaox.plugins.settings.PluginSettingsState
import org.jetbrains.annotations.NonNls
import org.jetbrains.annotations.PropertyKey
import java.util.*

@NonNls
private const val BUNDLE = "messages.MyBundle"

object MyBundle : DynamicBundle(BUNDLE) {

    @JvmStatic
    fun message(@PropertyKey(resourceBundle = BUNDLE) key: String, vararg params: Any): String {
        // 获取用户设置的语言
        val settings = PluginSettingsState.instance
        val locale = when (settings.language) {
            "zh" -> Locale.CHINESE
            "en" -> Locale.ENGLISH
            "ko" -> Locale.KOREAN
            else -> Locale.ENGLISH // 默认使用英文
        }

        // 使用ResourceBundle直接获取消息，绕过getMessage的参数限制
        return ResourceBundle.getBundle(BUNDLE, locale).getString(key).format(*params)
    }

    @Suppress("unused")
    @JvmStatic
    fun messagePointer(@PropertyKey(resourceBundle = BUNDLE) key: String, vararg params: Any) =
        getLazyMessage(key, *params)
}
