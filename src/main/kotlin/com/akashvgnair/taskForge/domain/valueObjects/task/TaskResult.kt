package com.akashvgnair.taskForge.domain.valueObjects.task

sealed class TaskResult<T> {
    class Success<T>(val result: T) : TaskResult<T>()
    class Failure<T>(val errors: List<String>) : TaskResult<T>()
}