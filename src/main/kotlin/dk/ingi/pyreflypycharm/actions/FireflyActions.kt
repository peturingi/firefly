package dk.ingi.firefly.actions

import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.project.DumbAware
import dk.ingi.firefly.server.FireflyService

abstract class FireflyProjectAction : AnAction(), DumbAware {
    override fun getActionUpdateThread() = ActionUpdateThread.BGT
    override fun update(e: AnActionEvent) {
        e.presentation.isEnabledAndVisible = e.project != null
    }
}

class RestartPyreflyAction : FireflyProjectAction() {
    override fun actionPerformed(e: AnActionEvent) {
        FireflyService.getInstance(e.project ?: return).restart()
    }
}

class DisablePyCharmTypeInspectionsAction : FireflyProjectAction() {
    override fun actionPerformed(e: AnActionEvent) {
        PyCharmTypeInspections.setEnabled(e.project ?: return, false)
    }
}

class EnablePyCharmTypeInspectionsAction : FireflyProjectAction() {
    override fun actionPerformed(e: AnActionEvent) {
        PyCharmTypeInspections.setEnabled(e.project ?: return, true)
    }
}
