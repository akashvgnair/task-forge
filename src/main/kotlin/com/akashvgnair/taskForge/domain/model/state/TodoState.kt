package com.akashvgnair.taskForge.domain.model.state

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

class TodoState() : TaskState {
    override val status: TaskStatus = TaskStatus.TODO
    override fun moveToInProgress(): TaskState {
        return InProgressState()
    }

    override fun moveToInReview(): TaskState {
        throw IllegalStateException("Task can move from TODO to IN_PROGRESS only")
    }

    override fun moveToDone(): TaskState {
        throw IllegalStateException("Task can move from TODO to IN_PROGRESS only")

    }

    override fun moveToTodo(): TaskState {
        throw IllegalStateException("Task can move from TODO to IN_PROGRESS only")

    }
}