package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import java.time.LocalDate

class OverdueFilter() : TaskFilter {
    override fun matches(task: Task): Boolean {
        val dueDate = task.dueDate ?: return false
        return dueDate.isBefore(LocalDate.now()) && task.status != TaskStatus.DONE
    }
}