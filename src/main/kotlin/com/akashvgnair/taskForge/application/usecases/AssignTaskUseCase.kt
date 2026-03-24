package com.akashvgnair.taskForge.application.usecases

import com.akashvgnair.taskForge.application.dtos.AssignTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.AssignTaskResponseDto
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId

class AssignTaskUseCase(private val projectRepository: ProjectRepository, private val eventPublisher: EventPublisher) :
    UseCase<AssignTaskRequestDto, AssignTaskResponseDto> {
    override fun execute(request: AssignTaskRequestDto): AssignTaskResponseDto {
        val project = projectRepository.findById(ProjectId(request.projectId)) ?: return AssignTaskResponseDto(
            success = false,
            errors = listOf("Project not found")
        )

        project.getTaskById(TaskId(request.taskId)) ?: return AssignTaskResponseDto(
            success = false,
            errors = listOf("Task not found")
        )

        project.assignUserToTask(taskId = TaskId(request.taskId), userId = UserId(request.userId))
            ?: return AssignTaskResponseDto(
                success = false,
                errors = listOf("User assignment failed")
            )
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }

        return AssignTaskResponseDto(
            success = true,
            errors = emptyList()
        )
    }
}