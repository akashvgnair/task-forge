package com.akashvgnair.taskForge.domain.model.state

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

interface TaskState {
    val status: TaskStatus
    fun moveToInProgress(): TaskState
    fun moveToInReview(): TaskState
    fun moveToDone(): TaskState
    fun moveToTodo(): TaskState
}