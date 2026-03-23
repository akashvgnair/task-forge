package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.UserId

class AssigneeFilter(private val assigneeId: UserId): TaskFilter {
    override fun matches(task: Task): Boolean = task.assigneeId == assigneeId
}