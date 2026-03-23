package com.akashvgnair.taskForge.domain.valueObjects

data class TeamName(val value: String) {
    private val maxLength = 20

    init {
        require(value.isNotBlank()) {
            "Team name cannot be blank"
        }
        require(value.length < maxLength) {
            "Team name should be less than $maxLength characters"
        }
    }
}
