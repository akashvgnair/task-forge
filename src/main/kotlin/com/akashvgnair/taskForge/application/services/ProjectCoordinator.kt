package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.domain.model.NotificationService
import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.model.SprintId
import com.akashvgnair.taskForge.domain.model.SprintOperations
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskId
import com.akashvgnair.taskForge.domain.model.TaskOperations
import com.akashvgnair.taskForge.domain.valueObjects.SprintResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import java.time.LocalDate

class ProjectCoordinator(
    private val taskOperations: TaskOperations,
    private val sprintOperations: SprintOperations,
    private val notificationService: NotificationService
) {
    fun createAndAssignTask(title: String, description: String, userId: String): TaskResult<Task> {
        val createTaskResult = this.createTask(title, description)
        if (createTaskResult is TaskResult.Success) {
            return this.assignTask(createTaskResult.result.id, userId)
        }
        return createTaskResult
    }

    fun createTask(name: String, description: String): TaskResult<Task> {
        return taskOperations.createTask(name, description)
    }

    fun assignTask(taskId: TaskId, userId: String): TaskResult<Task> {
        val assignTaskResult = taskOperations.assignTask(taskId, userId)
        if (assignTaskResult is TaskResult.Success) {
            notificationService.notify(userId, "Task ($taskId) is assigned to user ($userId).")
        }
        return assignTaskResult
    }

    fun unAssignTask(taskId: TaskId): TaskResult<Task> {
        return taskOperations.unAssignTask(taskId)
    }

    fun deleteTask(taskId: String): TaskResult<Boolean> {
        return taskOperations.deleteTask(taskId)
    }

    fun createSprint(name: String, description: String, startDate: LocalDate, endDate: LocalDate): SprintResult<Sprint> {
        return sprintOperations.createSprint(name, description, startDate, endDate)
    }

    fun addTaskToSprint(sprintId: String, taskId: String): SprintResult<Boolean> {
        return sprintOperations.addTaskToSprint(taskId, sprintId)
    }

    fun deleteSprint(sprintId: SprintId): SprintResult<Boolean> {
        return sprintOperations.removeSprint(sprintId)
    }

}