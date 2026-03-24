package com.akashvgnair.taskForge.application.usecases

import com.akashvgnair.taskForge.application.dtos.MoveTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.MoveTaskResponseDto
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class MoveTaskUseCase(val projectRepository: ProjectRepository, val eventPublisher: EventPublisher) :
    UseCase<MoveTaskRequestDto, MoveTaskResponseDto> {
    override fun execute(request: MoveTaskRequestDto): MoveTaskResponseDto {
        val project = projectRepository.findById(ProjectId(request.projectId)) ?: return MoveTaskResponseDto(
            success = false,
            errors = listOf("Project not found")
        )
        val task = project.getTaskById(TaskId(request.taskId)) ?: return MoveTaskResponseDto(
            success = false,
            errors = listOf("Task not found")
        )

        val newStatus = try {
            TaskStatus.valueOf(request.newStatus)
        } catch (e: IllegalArgumentException) {
            return MoveTaskResponseDto(
                success = false,
                errors = listOf(e.message.toString())
            )
        }

        project.moveTaskStatus(task.id, newStatus)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return MoveTaskResponseDto(
            success = true,
            errors = emptyList()
        )
    }
}