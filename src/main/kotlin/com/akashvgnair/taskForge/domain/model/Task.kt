package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import java.time.Instant
import java.time.LocalDate
import java.util.UUID

typealias TaskId = String
typealias AssigneeId = String

class Task private constructor(
    override val id: TaskId,
    initialTitle: String,
    initialDescription: String,
    initialStatus: TaskStatus,
    val createdAt: Instant,
    initialAssigneeId: AssigneeId?,
    initialPriority: TaskPriority,
    initialDueDate: LocalDate?
) : ProjectItem(id, initialTitle, createdAt), Assignable {

    var title = initialTitle
        private set

    var description = initialDescription
        private set

    var status = initialStatus
        private set

    var assigneeId = initialAssigneeId
        private set

    var priority = initialPriority
        private set

    var dueDate = initialDueDate
        private set

    fun changeStatus(newStatus: TaskStatus) {
        status = newStatus
    }

    private fun changeAssignedId(newAssignedId: AssigneeId?) {
        assigneeId = newAssignedId
    }

    fun changePriority(newPriority: TaskPriority) {
        priority = newPriority
    }

    fun changeTitle(newTitle: String) {
        title = newTitle
    }

    fun changeDescription(newDescription: String) {
        description = newDescription
    }

    fun changeDueDate(newDueDate: LocalDate?) {
        dueDate = newDueDate
    }

    override fun toString(): String {
        return "Task(id='$id', createdAt=$createdAt, title='$title', description='$description', status=$status, assignedId=$assigneeId, priority=$priority)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Task

        return id == other.id
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }

    override fun estimateEffort(): Int {
        return priority.effort
    }

    override fun assign(userId: String) {
        changeAssignedId(userId)
    }

    override fun unassign() {
        changeAssignedId(null)
    }


    companion object {
        fun from(title: String, description: String): Task {
            return Task(
                id = UUID.randomUUID().toString(),
                initialTitle = title,
                initialDescription = description,
                initialStatus = TaskStatus.TODO,
                createdAt = Instant.now(),
                initialAssigneeId = null,
                initialPriority = TaskPriority.MEDIUM,
                initialDueDate = null
            )
        }
    }
}