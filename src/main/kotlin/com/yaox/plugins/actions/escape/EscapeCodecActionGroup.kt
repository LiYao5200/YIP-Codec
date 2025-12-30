package com.yaox.plugins.actions.escape

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.yaox.plugins.MyBundle
import com.yaox.plugins.actions.BaseEncodingActionGroup
import com.yaox.plugins.utils.EscapeUtils

class EscapeCodecActionGroup : BaseEncodingActionGroup() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun getChildren(e: AnActionEvent?): Array<AnAction> {
        // 创建Escape编码操作
        val escapeEncodeAction = object : AnAction(MyBundle.message("escapeEncoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val encodedText = EscapeUtils.escape(selectedText)

                showResultDialog(project, editor, encodedText, MyBundle.message("escapeEncoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        // 创建Escape解码操作
        val escapeDecodeAction = object : AnAction(MyBundle.message("escapeDecoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val decodedText = EscapeUtils.unescape(selectedText)

                showResultDialog(project, editor, decodedText, MyBundle.message("escapeDecoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        return arrayOf(escapeEncodeAction, escapeDecodeAction)
    }
}