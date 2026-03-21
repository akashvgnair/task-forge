package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.domain.filters.TaskFilter
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.sort.SortStrategy

object TaskQueryEngine {
    fun query(tasks: List<Task>, filter: TaskFilter, sort: SortStrategy): List<Task> {
        val filteredTasks = tasks.filter {
            filter.matches(it)
        }

        return sort.sort(filteredTasks)
    }
}