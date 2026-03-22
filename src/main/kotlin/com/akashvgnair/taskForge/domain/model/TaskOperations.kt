package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult

interface TaskOperations {
    fun createTask(name: String, description: String): TaskResult<Task>
    fun getTask(taskId: TaskId): TaskResult<Task>
    fun deleteTask(taskId: TaskId): TaskResult<Boolean>
    fun assignTask(taskId: TaskId, userId: String): TaskResult<Task>
    fun unAssignTask(taskId: TaskId): TaskResult<Task>
}