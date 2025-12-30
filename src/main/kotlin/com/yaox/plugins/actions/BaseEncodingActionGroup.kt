package com.yaox.plugins.actions

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.editor.Document
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.yaox.plugins.MyBundle
import com.yaox.plugins.actions.dialog.EncodingResultDialog
import com.yaox.plugins.actions.dialog.EncodingResultDialog.Option.*
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection

abstract class BaseEncodingActionGroup : com.intellij.openapi.actionSystem.ActionGroup() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT

    protected fun processTextSelection(e: AnActionEvent): Pair<Project, Editor>? {
        val project = e.project ?: return null
        val editor = e.getData(CommonDataKeys.EDITOR) ?: return null
        val selectedText = editor.selectionModel.selectedText

        if (selectedText.isNullOrEmpty()) {
            Messages.showMessageDialog(
                project,
                MyBundle.message("selectTextPrompt"),
                MyBundle.message("encodingToolsTitle"),
                Messages.getWarningIcon()
            )
            return null
        }

        return Pair(project, editor)
    }

    protected fun showResultDialog(project: Project, editor: Editor, resultText: String, actionName: String) {
        val dialog = EncodingResultDialog(project, actionName, resultText)

        when (dialog.getSelectedOption()) {
            COPY -> copyToClipboard(resultText)
            REPLACE -> replaceText(project, editor, resultText)
            CANCEL -> {}
        }
    }


    private fun copyToClipboard(text: String) {
        try {
            val clipboard = Toolkit.getDefaultToolkit().systemClipboard
            val selection = StringSelection(text)
            clipboard.setContents(selection, null)
        } catch (_: Exception) {
            // 忽略异常
        }
    }


    private fun replaceText(project: Project, editor: Editor, resultText: String) {
        WriteCommandAction.runWriteCommandAction(project) {
            val document: Document = editor.document
            val startOffset = editor.selectionModel.selectionStart
            val endOffset = editor.selectionModel.selectionEnd
            document.replaceString(startOffset, endOffset, resultText)
        }
    }
}