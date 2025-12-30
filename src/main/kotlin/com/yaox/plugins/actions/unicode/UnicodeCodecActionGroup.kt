package com.yaox.plugins.actions.unicode

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.yaox.plugins.MyBundle
import com.yaox.plugins.actions.BaseEncodingActionGroup
import com.yaox.plugins.utils.UnicodeUtils

class UnicodeCodecActionGroup : BaseEncodingActionGroup() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun getChildren(e: AnActionEvent?): Array<AnAction> {
        // 创建Unicode编码操作
        val unicodeEncodeAction = object : AnAction(MyBundle.message("unicodeEncoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val encodedText = UnicodeUtils.encodeUnicode(selectedText)

                showResultDialog(project, editor, encodedText, MyBundle.message("unicodeEncoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        // 创建Unicode解码操作
        val unicodeDecodeAction = object : AnAction(MyBundle.message("unicodeDecoding")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val decodedText = UnicodeUtils.decodeUnicode(selectedText)

                showResultDialog(project, editor, decodedText, MyBundle.message("unicodeDecoding"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        return arrayOf(unicodeEncodeAction, unicodeDecodeAction)
    }
}