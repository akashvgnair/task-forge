package com.akashvgnair.taskForge.application.usecases

import com.akashvgnair.taskForge.application.dtos.GenerateReportRequestDto
import com.akashvgnair.taskForge.application.dtos.GenerateReportResponseDto
import com.akashvgnair.taskForge.application.reports.ProjectSummaryReportGenerator
import com.akashvgnair.taskForge.application.reports.TaskDetailReportGenerator
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.TaskId

class GenerateReportUseCase(private val projectRepository: ProjectRepository) :
    UseCase<GenerateReportRequestDto, GenerateReportResponseDto> {
    override fun execute(request: GenerateReportRequestDto): GenerateReportResponseDto {
        val project = projectRepository.findById(ProjectId(request.projectId)) ?: return GenerateReportResponseDto(
            report = null,
            success = false,
            errors = listOf("Project not found")
        )
        if (request.taskId == null) {
            val projectReport = ProjectSummaryReportGenerator(project)
            return GenerateReportResponseDto(
                report = projectReport.generate(),
                success = true,
                errors = emptyList()
            )
        } else {
            val task = project.getTaskById(TaskId(request.taskId)) ?: return GenerateReportResponseDto(
                report = null,
                success = false,
                errors = listOf("Task not found")
            )
            val taskReport = TaskDetailReportGenerator(project, TaskId(request.taskId))
            return GenerateReportResponseDto(
                report = taskReport.generate(),
                success = true,
                errors = emptyList()
            )
        }
    }
}