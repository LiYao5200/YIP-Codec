package com.yaox.plugins.actions

import com.intellij.openapi.actionSystem.*
import com.yaox.plugins.MyBundle

class MainEncodingActionGroup : ActionGroup() {
    init {
        templatePresentation.text = MyBundle.message("encodingToolsTitle")
    }

    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT


    override fun getChildren(e: AnActionEvent?): Array<AnAction> {
        val actionManager = ActionManager.getInstance()

        // 获取摘要算法组
        val digestGroup = actionManager.getAction("com.yaox.plugins.actions.digest.DigestActionGroup")
        digestGroup.templatePresentation.text = MyBundle.message("digestGroup")

        // 获取URL编解码组
        val urlCodecGroup = actionManager.getAction("com.yaox.plugins.actions.url.UrlCodecActionGroup")
        urlCodecGroup.templatePresentation.text = MyBundle.message("urlCodecGroup")

        // 获取Escape编解码组
        val escapeCodecGroup = actionManager.getAction("com.yaox.plugins.actions.escape.EscapeCodecActionGroup")
        escapeCodecGroup.templatePresentation.text = MyBundle.message("escapeCodecGroup")

        // 获取Unicode编解码组
        val unicodeCodecGroup = actionManager.getAction("com.yaox.plugins.actions.unicode.UnicodeCodecActionGroup")
        unicodeCodecGroup.templatePresentation.text = MyBundle.message("unicodeCodecGroup")

        return arrayOf(digestGroup, urlCodecGroup, escapeCodecGroup, unicodeCodecGroup)
    }
}