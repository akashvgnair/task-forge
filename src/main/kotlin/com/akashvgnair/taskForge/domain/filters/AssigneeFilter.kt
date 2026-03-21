package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.AssigneeId
import com.akashvgnair.taskForge.domain.model.Task

class AssigneeFilter(private val assigneeId: AssigneeId): TaskFilter {
    override fun matches(task: Task): Boolean = task.assigneeId == assigneeId
}