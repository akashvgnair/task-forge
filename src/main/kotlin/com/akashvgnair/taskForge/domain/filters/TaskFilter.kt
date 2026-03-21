package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task

interface TaskFilter {
    fun matches(task: Task): Boolean
}