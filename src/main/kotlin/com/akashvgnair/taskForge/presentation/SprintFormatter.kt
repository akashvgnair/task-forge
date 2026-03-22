package com.akashvgnair.taskForge.presentation

import com.akashvgnair.taskForge.domain.model.Sprint

object SprintFormatter {
    fun toShortString(sprint: Sprint): String {
        return "Sprint: ${sprint}."
    }

    fun toShortErrorsString(errors: List<String>): String {
        return errors.toString()
    }

    fun toDetailedString(sprint: Sprint): String {
        return """
        --- Sprint Details ---
        ID:          ${sprint.id}
        Title:       ${sprint.name}
        Description: ${sprint.description}
        Start date:  ${sprint.startDate}
        End date:    ${sprint.endDate}
        TaskIds:    ${sprint.getTaskIds()}
        ---
    """.trimIndent()
    }
}