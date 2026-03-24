package com.akashvgnair.taskForge.application.reports

import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.TaskId

class TaskDetailReportGenerator(val project: Project, val taskId: TaskId) : ReportGenerator() {
    private var task: Task? = null
    override fun gatherData() {
        task = project.getTaskById(taskId = taskId)
    }

    override fun formatHeader(): String {
        return "Task Title: ${task?.title}"
    }

    override fun formatBody(): String {
        return task?.toString() ?: ""
    }

    override fun formatFooter(): String {
        return ""
    }
}