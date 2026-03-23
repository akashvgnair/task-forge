package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.application.validation.TaskValidator
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskOperations
import com.akashvgnair.taskForge.domain.repositories.TaskRepository
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.ValidationResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.LocalDate

class TaskService(private val taskRepository: TaskRepository) :
    TaskOperations {
    private val taskNotFoundError = "Task not found!"
    override fun createTask(name: TaskTitle, description: TaskDescription): TaskResult<Task> {
        when (val result = TaskValidator.validateTaskCreation(name, description)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                val task = Task.from(name, description)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    override fun deleteTask(taskId: TaskId): TaskResult<Boolean> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        val result = taskRepository.delete(task)
        return when (result) {
            true -> TaskResult.Success(true)
            false -> TaskResult.Failure(listOf("Error occurred while deleting the task."))
        }
    }

    fun changeTitle(taskId: TaskId, newTitle: TaskTitle): TaskResult<Task> {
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

    fun changeDescription(taskId: TaskId, newDescription: TaskDescription): TaskResult<Task> {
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

    override fun assignTask(taskId: TaskId, userId: UserId): TaskResult<Task> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        when (val result = TaskValidator.validateAssigneeChange(task.assigneeId, userId)) {
            is ValidationResult.Failure -> {
                return TaskResult.Failure(result.errors)
            }

            is ValidationResult.Success -> {
                task.assign(userId)
                taskRepository.save(task)
                return TaskResult.Success(task)
            }
        }
    }

    override fun unAssignTask(taskId: TaskId): TaskResult<Task> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
        task.unassign()
        taskRepository.save(task)
        return TaskResult.Success(task)
    }

    override fun getTask(taskId: TaskId): TaskResult<Task> {
        val task = taskRepository.findById(taskId) ?: return TaskResult.Failure(listOf(taskNotFoundError))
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