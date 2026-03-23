package com.akashvgnair.taskForge.infrastructure.stubs

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskOperations
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

class StubTaskOperation : TaskOperations {
    val calls: MutableList<String> = mutableListOf()
    private val task = Task.from(TaskTitle("Base title"), TaskDescription("Base description"))

    override fun createTask(
        name: TaskTitle,
        description: TaskDescription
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
        userId: UserId
    ): TaskResult<Task> {
        calls.add("Assign a task. $taskId with user $userId")
        return TaskResult.Success(task)
    }

    override fun unAssignTask(taskId: TaskId): TaskResult<Task> {
        calls.add("Unassign a task. $taskId")
        return TaskResult.Success(task)
    }

}