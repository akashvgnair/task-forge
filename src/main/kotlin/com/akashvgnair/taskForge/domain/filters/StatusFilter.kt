package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class StatusFilter(private val status: TaskStatus) : TaskFilter {
    override fun matches(task: Task): Boolean {
        return task.status == status
    }
}