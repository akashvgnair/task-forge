package com.akashvgnair.taskForge.domain.filters

import com.akashvgnair.taskForge.domain.model.Task

class TitleContainsFilter(private val keyword: String) : TaskFilter {
    override fun matches(task: Task): Boolean {
        return task.title.value.contains(keyword)
    }
}