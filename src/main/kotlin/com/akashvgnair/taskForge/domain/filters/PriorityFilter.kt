package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority

class PriorityFilter(private val priority: TaskPriority): TaskFilter {
    override fun matches(task: Task): Boolean = task.priority == priority
}