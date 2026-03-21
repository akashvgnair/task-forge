package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.application.validation.TaskValidator
import com.akashvgnair.taskForge.domain.model.AssigneeId
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskId
import com.akashvgnair.taskForge.domain.repositories.TaskRepository
import com.akashvgnair.taskForge.domain.valueObjects.ValidationResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import java.time.LocalDate

class TaskService(private val taskRepository: TaskRepository) {
    private val taskNotFoundError = "Task not found!"
    fun createTask(title: String, description: String): TaskResult<Task> {
        when (val result = TaskValidator.validateTaskCreation(title, description)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                val task = Task.from(title, description)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }

    }

    fun changeTitle(taskId: TaskId, newTitle: String): TaskResult<Task> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateTitleChange(task.title, newTitle)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changeTitle(newTitle)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    fun changeDescription(taskId: TaskId, newDescription: String): TaskResult<Task> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateDescriptionChange(task.description, newDescription)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changeDescription(newDescription)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    fun changeStatus(id: TaskId, newStatus: TaskStatus): TaskResult<Task> {
        val task = taskRepository.findById(id) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateStatusChange(task.status, newStatus)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changeStatus(newStatus)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }

    }

    fun changePriority(id: TaskId, newPriority: TaskPriority): TaskResult<Task> {
        val task = taskRepository.findById(id) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validatePriorityChange(task.priority, newPriority)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changePriority(newPriority)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    fun assignTask(id: TaskId, newAssigneeId: AssigneeId): TaskResult<Task> {
        val task = taskRepository.findById(id) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateAssigneeChange(task.assigneeId, newAssigneeId)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changeAssignedId(newAssigneeId)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    fun getTask(id: TaskId): TaskResult<Task> {
        val task = taskRepository.findById(id) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        return TaskResult.Success(task)
    }

    fun getAllTasks(): TaskResult<List<Task>> {
        val tasks = taskRepository.findAll()
        return TaskResult.Success(tasks)
    }

    fun changeDueDate(id: TaskId, newDueDate: LocalDate?): TaskResult<Task> {
        val task = taskRepository.findById(id) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateDueDateChange(task.dueDate, newDueDate)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.changeDueDate(newDueDate)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }
}