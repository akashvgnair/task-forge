package com.akashvgnair.taskForge.domain.valueObjects

sealed class SprintResult<T> {
    data class Failure<T>(val errors: List<String>) : SprintResult<T>()
    data class Success<T>(val result: T) : SprintResult<T>()
}