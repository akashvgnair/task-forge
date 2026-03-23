package com.akashvgnair.taskForge.domain.repositories

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.TaskId

interface TaskRepository {
    fun save(task: Task)
    fun findById(id: TaskId): Task?
    fun findAll(): List<Task>
    fun delete(task: Task): Boolean
}