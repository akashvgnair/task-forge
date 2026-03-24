package com.akashvgnair.taskForge.domain.model.state

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class InReviewState : TaskState {
    override val status: TaskStatus = TaskStatus.IN_REVIEW
    override fun moveToInProgress(): TaskState {
        return InProgressState()
    }

    override fun moveToInReview(): TaskState {
        throw IllegalStateException("Task can move from IN_REVIEW to IN_PROGRESS or DONE")
    }

    override fun moveToDone(): TaskState {
        return DoneState()
    }

    override fun moveToTodo(): TaskState {
        throw IllegalStateException("Task can move from IN_REVIEW to IN_PROGRESS or DONE")
    }
}