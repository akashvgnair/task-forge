package com.akashvgnair.taskForge.domain.model.state

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class InProgressState : TaskState {
    override val status: TaskStatus = TaskStatus.IN_PROGRESS
    override fun moveToInProgress(): TaskState {
        throw IllegalStateException("Task can move from IN_PROGRESS to IN_REVIEW only")
    }

    override fun moveToInReview(): TaskState {
        return InReviewState()
    }

    override fun moveToDone(): TaskState {
        throw IllegalStateException("Task can move from IN_PROGRESS to IN_REVIEW only")
    }

    override fun moveToTodo(): TaskState {
        throw IllegalStateException("Task can move from IN_PROGRESS to IN_REVIEW only")
    }
}