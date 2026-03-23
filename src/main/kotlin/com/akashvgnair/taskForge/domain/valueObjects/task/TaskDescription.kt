package com.akashvgnair.taskForge.domain.valueObjects.task

data class TaskDescription(val value: String) {
    private val maxLength = 500

    init {
        require(value.isNotBlank()) {
            "Task description cannot be blank"
        }
        require(value.length < maxLength) {
            "Task description should be less than $maxLength characters"
        }
    }
}