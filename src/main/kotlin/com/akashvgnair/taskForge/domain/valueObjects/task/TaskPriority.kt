package com.akashvgnair.taskForge.domain.valueObjects.task

enum class TaskPriority(val effort: Int) {
    LOW(1),
    MEDIUM(2),
    HIGH(4),
    CRITICAL(8)
}