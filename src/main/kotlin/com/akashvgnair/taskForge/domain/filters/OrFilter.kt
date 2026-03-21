package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task

class OrFilter(private val filters: List<TaskFilter>) : TaskFilter {
    override fun matches(task: Task): Boolean {
        return filters.any {
            it.matches(task)
        }
    }
}