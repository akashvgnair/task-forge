package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.domain.events.EventHandler
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.events.TaskCreated
import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.ProjectName
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.LocalDate
import java.util.UUID

class ProjectService(private val projectRepository: ProjectRepository, private val eventPublisher: EventPublisher) {
    fun createProject(name: ProjectName): Project {
        val project = Project(ProjectId(UUID.randomUUID().toString()), name)
        projectRepository.save(project)
        return project
    }

    fun addTask(projectId: ProjectId, title: TaskTitle, description: TaskDescription): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.addTask(title, description)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun removeTask(projectId: ProjectId, taskId: TaskId): Boolean {
        val project = projectRepository.findById(projectId) ?: return false
        project.removeTask(taskId)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return true
    }

    fun assignTask(projectId: ProjectId, taskId: TaskId, userId: UserId): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.assignUserToTask(taskId, userId)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun updateTaskDescription(projectId: ProjectId, taskId: TaskId, newDescription: TaskDescription): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.updateTaskDescription(taskId, newDescription)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun updateTaskDueDate(projectId: ProjectId, taskId: TaskId, newDueDate: LocalDate?): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.updateTaskDueDate(taskId, newDueDate)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun updateTaskPriority(projectId: ProjectId, taskId: TaskId, newPriority: TaskPriority): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.moveTaskPriority(taskId, newPriority)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun updateTaskStatus(projectId: ProjectId, taskId: TaskId, newStatus: TaskStatus): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.moveTaskStatus(taskId, newStatus)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }

    fun updateTaskTitle(projectId: ProjectId, taskId: TaskId, newTitle: TaskTitle): Project? {
        val project = projectRepository.findById(projectId) ?: return null
        project.updateTaskTitle(taskId, newTitle)
        projectRepository.save(project)
        project.pullEvents().forEach {
            eventPublisher.publish(it)
        }
        return project
    }
}