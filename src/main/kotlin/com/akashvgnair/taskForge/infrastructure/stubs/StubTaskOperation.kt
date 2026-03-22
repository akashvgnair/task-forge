package com.akashvgnair.taskForge.infrastructure.stubs

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskId
import com.akashvgnair.taskForge.domain.model.TaskOperations
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult

class StubTaskOperation : TaskOperations {
    val calls: MutableList<String> = mutableListOf()
    private val task = Task.from("Base title", "Base description")

    override fun createTask(
        name: String,
        description: String
    ): TaskResult<Task> {
        calls.add("Create task called. $name")
        return TaskResult.Success(task)
    }

    override fun getTask(taskId: TaskId): TaskResult<Task> {
        calls.add("Get a new task. $taskId")
        return TaskResult.Success(task)
    }

    override fun deleteTask(taskId: TaskId): TaskResult<Boolean> {
        calls.add("Delete a task. $taskId")
        return TaskResult.Success(true)
    }

    override fun assignTask(
        taskId: TaskId,
        userId: String
    ): TaskResult<Task> {
        calls.add("Assign a task. $taskId with user $userId")
        return TaskResult.Success(task)
    }

    override fun unAssignTask(taskId: TaskId): TaskResult<Task> {
        calls.add("Unassign a task. $taskId")
        return TaskResult.Success(task)
    }

}