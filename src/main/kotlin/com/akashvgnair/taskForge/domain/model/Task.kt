package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.model.state.TaskState
import com.akashvgnair.taskForge.domain.model.state.TodoState
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.Instant
import java.time.LocalDate
import java.util.UUID

class Task private constructor(
    override val id: TaskId,
    initialTitle: TaskTitle,
    initialDescription: TaskDescription,
    val createdAt: Instant,
    initialAssigneeId: UserId?,
    initialPriority: TaskPriority,
    initialDueDate: LocalDate?
) : ProjectItem<TaskId>(id, initialTitle, createdAt), Assignable {

    private var state: TaskState = TodoState()

    var title = initialTitle
        private set

    var description = initialDescription
        private set

    val status: TaskStatus
        get() = state.status

    var assigneeId = initialAssigneeId
        private set

    var priority = initialPriority
        private set

    var dueDate = initialDueDate
        private set

    internal fun moveToInprogress() {
        state = state.moveToInProgress()
    }

    internal fun moveToInReview() {
        state = state.moveToInReview()
    }

    internal fun moveToDone() {
        state = state.moveToDone()
    }

    internal fun moveToTodo() {
        state = state.moveToTodo()
    }

    private fun changeAssignedId(newAssignedId: UserId?) {
        assigneeId = newAssignedId
    }

    internal fun changePriority(newPriority: TaskPriority) {
        priority = newPriority
    }

    internal fun changeTitle(newTitle: TaskTitle) {
        title = newTitle
    }

    internal fun changeDescription(newDescription: TaskDescription) {
        description = newDescription
    }

    internal fun changeDueDate(newDueDate: LocalDate?) {
        dueDate = newDueDate
    }


    override fun estimateEffort(): Int {
        return priority.effort
    }

    override fun assign(userId: UserId) {
        changeAssignedId(userId)
    }

    override fun unassign() {
        changeAssignedId(null)
    }

    override fun toString(): String {
        return "Task(id=$id, createdAt=$createdAt, title=$title, description=$description, status=$status, assigneeId=$assigneeId, priority=$priority, dueDate=$dueDate)"
    }


    companion object {
        internal fun from(title: TaskTitle, description: TaskDescription): Task {
            return Task(
                id = TaskId(UUID.randomUUID().toString()),
                initialTitle = title,
                initialDescription = description,
                createdAt = Instant.now(),
                initialAssigneeId = null,
                initialPriority = TaskPriority.MEDIUM,
                initialDueDate = null
            )
        }
    }
}