package com.akashvgnair.taskForge.domain.sort

import com.akashvgnair.taskForge.domain.model.Task

class SortByTitle(private val sortOrder: SortOrder = SortOrder.DESC): SortStrategy {
    override fun sort(tasks: List<Task>): List<Task> {
        if(sortOrder == SortOrder.ASC) {
            return tasks.sortedBy { it.title.value }
        }
        return tasks.sortedByDescending { it.title.value }
    }
}