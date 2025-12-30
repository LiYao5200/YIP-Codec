package com.yaox.plugins.actions.dialog

import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.Messages
import com.yaox.plugins.MyBundle

class EncodingResultDialog(project: Project, actionName: String, resultText: String) {
    enum class Option { COPY, REPLACE, CANCEL }

    private var selectedOption: Option = Option.CANCEL

    init {
        val result = Messages.showYesNoCancelDialog(
            project,
            resultText,
            MyBundle.message("encodingResultDialogTitle", actionName),
            MyBundle.message("copyButton"),
            MyBundle.message("replaceButton"),
            MyBundle.message("cancelButton"),
            Messages.getInformationIcon()
        )

        selectedOption = when (result) {
            Messages.OK -> Option.COPY
            Messages.NO -> Option.REPLACE
            else -> Option.CANCEL
        }
    }

    fun getSelectedOption(): Option = selectedOption

}