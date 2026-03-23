package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

interface TaskOperations {
    fun createTask(name: TaskTitle, description: TaskDescription): TaskResult<Task>
    fun getTask(taskId: TaskId): TaskResult<Task>
    fun deleteTask(taskId: TaskId): TaskResult<Boolean>
    fun assignTask(taskId: TaskId, userId: UserId): TaskResult<Task>
    fun unAssignTask(taskId: TaskId): TaskResult<Task>
}