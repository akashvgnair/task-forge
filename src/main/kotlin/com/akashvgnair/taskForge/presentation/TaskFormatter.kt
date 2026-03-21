package com.akashvgnair.taskForge.presentation

import com.akashvgnair.taskForge.domain.model.Task

object TaskFormatter {
    fun toShortString(task: Task): String {
        return "Task: ${task.title}. Priority: ${task.priority}, Assignee: ${task.assigneeId}"
    }

    fun toShortErrorsString(errors: List<String>): String {
        return errors.toString()
    }

    fun toDetailedString(task: Task): String {
        return """
        --- Task Details ---
        ID:          ${task.id}
        Title:       ${task.title}
        Description: ${task.description}
        Status:      ${task.status}
        Priority:    ${task.priority}
        Assignee:    ${task.assigneeId ?: "Unassigned"}
        Created:     ${task.createdAt}
        Due Date:    ${task.dueDate ?: ""}
        ---
    """.trimIndent()
    }
}