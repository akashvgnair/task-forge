package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus

data class TaskStatusChanged(
    val taskId: TaskId,
    val oldStatus: TaskStatus,
    val newStatus: TaskStatus
) : DomainEvent() {
    override val eventType: EventType = EventType.TASK_STATUS_CHANGED
    override fun toString(): String {
        return "TaskStatusChanged(taskId=$taskId, oldStatus=$oldStatus, newStatus=$newStatus, eventType=$eventType)"
    }

}
