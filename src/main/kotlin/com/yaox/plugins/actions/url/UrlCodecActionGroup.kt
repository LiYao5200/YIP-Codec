package com.yaox.plugins.actions.url

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.yaox.plugins.MyBundle
import com.yaox.plugins.actions.BaseEncodingActionGroup
import com.yaox.plugins.utils.UrlUtils

class UrlCodecActionGroup : BaseEncodingActionGroup() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun getChildren(e: AnActionEvent?): Array<AnAction> {
        // 创建URL编码操作
        val urlEncodeAction = object : AnAction(MyBundle.message("urlEncoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val encodedText = UrlUtils.urlEncode(selectedText)

                showResultDialog(project, editor, encodedText, MyBundle.message("urlEncoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        // 创建URL解码操作
        val urlDecodeAction = object : AnAction(MyBundle.message("urlDecoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val decodedText = UrlUtils.urlDecode(selectedText)

                showResultDialog(project, editor, decodedText, MyBundle.message("urlDecoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        return arrayOf(urlEncodeAction, urlDecodeAction)
    }
}