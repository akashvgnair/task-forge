package com.akashvgnair.taskForge.domain.sort

import com.akashvgnair.taskForge.domain.model.Task

interface SortStrategy {
    fun sort(tasks: List<Task>): List<Task>
}