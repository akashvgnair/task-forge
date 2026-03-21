package com.akashvgnair.taskForge.infrastructure.persistence

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskId
import com.akashvgnair.taskForge.domain.repositories.TaskRepository

object InMemoryTaskRepository: TaskRepository {
    private val tasks: MutableMap<TaskId, Task> = mutableMapOf()

    override fun save(task: Task) {
        tasks[task.id] = task
    }

    override fun findById(id: TaskId): Task? {
        return tasks[id]
    }

    override fun findAll(): List<Task> {
        return tasks.values.toList()
    }

    override fun delete(task: Task): Boolean {
        return tasks.remove(task.id) != null
    }
}