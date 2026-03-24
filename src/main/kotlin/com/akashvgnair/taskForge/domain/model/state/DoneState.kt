package com.akashvgnair.taskForge.domain.model.state

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class DoneState : TaskState {
    override val status: TaskStatus = TaskStatus.DONE
    override fun moveToInProgress(): TaskState {
        throw IllegalStateException("Task can move from DONE to TODO")
    }

    override fun moveToInReview(): TaskState {
        throw IllegalStateException("Task can move from DONE to TODO")
    }

    override fun moveToDone(): TaskState {
        throw IllegalStateException("Task can move from DONE to TODO")
    }

    override fun moveToTodo(): TaskState {
        return TodoState()
    }
}