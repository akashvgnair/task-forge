package com.akashvgnair.taskForge.application.reports

import com.akashvgnair.taskForge.domain.model.Project

class ProjectSummaryReportGenerator(val project: Project) : ReportGenerator() {
    override fun gatherData() {

    }

    override fun formatHeader(): String {
        return project.name.value
    }

    override fun formatBody(): String {
        return project.getAllTasks().joinToString("\n") {
            "${it.title.value}, Status: ${it.status}, description: ${it.description.value}"
        }
    }

    override fun formatFooter(): String {
        return "Tasks: ${project.getAllTasks().size}"
    }
}