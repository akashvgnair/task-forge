package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import java.time.Instant
import java.util.UUID

typealias TaskId = String
typealias AssigneeId = String

class Task private constructor(
    val id: TaskId,
    initialTitle: String,
    initialDescription: String,
    initialStatus: TaskStatus,
    val createdAt: Instant,
    initialAssigneeId: AssigneeId?,
    initialPriority: TaskPriority
) {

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

    fun changeStatus(newStatus: TaskStatus) {
        status = newStatus
    }

    fun changeAssignedId(newAssignedId: AssigneeId?) {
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


    companion object {
        fun from(title: String, description: String): Task {
            return Task(
                id = UUID.randomUUID().toString(),
                initialTitle = title,
                initialDescription = description,
                initialStatus = TaskStatus.TODO,
                createdAt = Instant.now(),
                initialAssigneeId = null,
                initialPriority = TaskPriority.MEDIUM
            )
        }
    }
}