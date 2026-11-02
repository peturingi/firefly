package dk.ingi.firefly.server

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.project.Project
import com.intellij.openapi.roots.ModuleRootEvent
import com.intellij.openapi.roots.ModuleRootListener

/**
 * Interpreter changes and excluded-folder changes both arrive as root changes. Re-evaluate the
 * configuration off the EDT; FireflyService only restarts or notifies Pyrefly when something it
 * cares about actually changed.
 */
class FireflyRootsListener(private val project: Project) : ModuleRootListener {
    override fun rootsChanged(event: ModuleRootEvent) {
        ApplicationManager.getApplication().executeOnPooledThread {
            if (!project.isDisposed) FireflyService.getInstance(project).configurationChanged()
        }
    }
}
