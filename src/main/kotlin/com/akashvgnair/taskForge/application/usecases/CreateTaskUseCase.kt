package com.akashvgnair.taskForge.application.usecases

import com.akashvgnair.taskForge.application.dtos.CreateTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.CreateTaskResponseDto
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

//CreateTaskUseCase — takes CreateTaskRequest(projectId, title, description), returns CreateTaskResponse(taskId, success, errors)
//MoveTaskUseCase — takes MoveTaskRequest(projectId, taskId, newStatus), returns MoveTaskResponse(success, errors)
//AssignTaskUseCase — takes AssignTaskRequest(projectId, taskId, userId), returns AssignTaskResponse(success, errors)
//CreateSprintUseCase — takes CreateSprintRequest(name, description, startDate, endDate), returns CreateSprintResponse(sprintId, success, errors)
//StartSprintUseCase — takes StartSprintRequest(sprintId), returns StartSprintResponse(success, errors)

class CreateTaskUseCase(private val projectRepository: ProjectRepository, private val eventPublisher: EventPublisher) :
    UseCase<CreateTaskRequestDto, CreateTaskResponseDto> {
    override fun execute(request: CreateTaskRequestDto): CreateTaskResponseDto {
        val project = projectRepository.findById(ProjectId(request.projectId)) ?: return CreateTaskResponseDto(
            taskId = null,
            success = false,
            errors = listOf("Project not found!")
        )
        val task = try {
            project.addTask(TaskTitle(request.title), TaskDescription(request.description))
        } catch (e: Exception) {
            return CreateTaskResponseDto(
                taskId = null,
                success = false,
                errors = listOf(e.message.toString())
            )
        }

        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return CreateTaskResponseDto(task.id.value, true, emptyList())
    }
}