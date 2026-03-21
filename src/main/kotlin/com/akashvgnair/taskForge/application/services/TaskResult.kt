package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.domain.model.Task

sealed class TaskResult<T> {
    class Success<T>(val result: T) : TaskResult<T>()
    class Failure<T>(val errors: List<String>) : TaskResult<T>()
}