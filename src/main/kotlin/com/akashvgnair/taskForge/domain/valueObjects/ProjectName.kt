package com.akashvgnair.taskForge.domain.valueObjects

data class ProjectName(val value: String) {
    private val maxLength = 20
    init {
        require(value.isNotBlank()) {
            "Project name cannot be blank"
        }
        require(value.length < maxLength) {
            "Project name should be less than $maxLength characters"
        }
    }
}
