package com.akashvgnair.taskForge.application.usecases

import com.akashvgnair.taskForge.application.dtos.CreateProjectRequestDto
import com.akashvgnair.taskForge.application.dtos.CreateProjectResponseDto
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.ProjectName
import java.util.UUID

class CreateProjectUseCase(
    private val projectRepository: ProjectRepository,
    private val eventPublisher: EventPublisher
) : UseCase<CreateProjectRequestDto, CreateProjectResponseDto> {
    override fun execute(request: CreateProjectRequestDto): CreateProjectResponseDto {
        val project = Project(ProjectId(UUID.randomUUID().toString()), ProjectName(request.name))
        projectRepository.save(project)

        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return CreateProjectResponseDto(
            projectId = project.id.value,
            success = true,
            errors = emptyList()
        )
    }
}