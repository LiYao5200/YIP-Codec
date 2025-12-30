package com.yaox.plugins.settings

import com.intellij.openapi.options.Configurable
import com.intellij.openapi.ui.ComboBox
import com.yaox.plugins.MyBundle
import java.awt.FlowLayout
import javax.swing.*

class PluginSettingsConfigurable : Configurable {
    private var settingsPanel: JPanel? = null
    private var languageComboBox: JComboBox<String>? = null
    private val settings = PluginSettingsState.instance

    override fun getDisplayName(): String {
        return MyBundle.message("settingsDisplayName")
    }

    override fun getHelpTopic(): String? {
        return null
    }

    override fun createComponent(): JComponent? {
        settingsPanel = JPanel()
        settingsPanel!!.layout = BoxLayout(settingsPanel, BoxLayout.Y_AXIS)

        val languagePanel = JPanel(FlowLayout(FlowLayout.LEFT))
        val languageLabel = JLabel(MyBundle.message("languageSetting"))
        languageComboBox = ComboBox(
            arrayOf(
                MyBundle.message("chinese"),
                MyBundle.message("english"),
                MyBundle.message("korean")
            )
        )

        // 设置当前选中的语言
        when (settings.language) {
            "zh" -> languageComboBox!!.selectedIndex = 0
            "en" -> languageComboBox!!.selectedIndex = 1
            "ko" -> languageComboBox!!.selectedIndex = 2
        }

        languagePanel.add(languageLabel)
        languagePanel.add(languageComboBox)
        settingsPanel!!.add(languagePanel)

        val descriptionLabel = JLabel("<html><i>" + MyBundle.message("languageSettingDescription") + "</i></html>")
        descriptionLabel.border = BorderFactory.createEmptyBorder(0, languageLabel.preferredSize.width + 10, 0, 0)
        settingsPanel!!.add(descriptionLabel)

        return settingsPanel
    }

    override fun isModified(): Boolean {
        return when (languageComboBox!!.selectedIndex) {
            0 -> settings.language != "zh"
            1 -> settings.language != "en"
            2 -> settings.language != "ko"
            else -> false
        }
    }

    override fun apply() {
        settings.language = when (languageComboBox!!.selectedIndex) {
            0 -> "zh"
            1 -> "en"
            2 -> "ko"
            else -> "zh"
        }
    }

    override fun reset() {
        when (settings.language) {
            "zh" -> languageComboBox!!.selectedIndex = 0
            "en" -> languageComboBox!!.selectedIndex = 1
            "ko" -> languageComboBox!!.selectedIndex = 2
            else -> languageComboBox!!.selectedIndex = 0
        }
    }

    override fun disposeUIResources() {
        settingsPanel = null
        languageComboBox = null
    }
}