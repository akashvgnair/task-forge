package com.akashvgnair.taskForge.domain.valueObjects.task

data class TaskTitle(val value: String) {
    private val maxLength = 200

    init {
        require(value.isNotBlank()) {
            "Title cannot be blank"
        }
        require(value.length < maxLength) {
            "Title should be less than $maxLength characters"
        }
    }
}