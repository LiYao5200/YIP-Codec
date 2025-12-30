package com.yaox.plugins.actions.digest

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.yaox.plugins.MyBundle
import com.yaox.plugins.actions.BaseEncodingActionGroup
import com.yaox.plugins.utils.DigestUtils

class DigestActionGroup : BaseEncodingActionGroup() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    override fun getChildren(e: AnActionEvent?): Array<AnAction> {
        // 创建MD5加密操作
        val md5Action = object : AnAction(MyBundle.message("md5Encryption")) {
            override fun actionPerformed(e: AnActionEvent) {
                val result = processTextSelection(e) ?: return
                val (project, editor) = result

                val selectedText = editor.selectionModel.selectedText ?: return
                val encodedText = DigestUtils.md5(selectedText)

                showResultDialog(project, editor, encodedText, MyBundle.message("md5Encryption"))
            }

            override fun update(e: AnActionEvent) {
                e.presentation.isEnabledAndVisible = e.project != null
            }

            override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
        }

        return arrayOf(md5Action)
    }
}