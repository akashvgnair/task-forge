package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId

data class TaskDeleted(val taskId: TaskId): DomainEvent() {
    override val eventType: EventType = EventType.TASK_DELETED
    override fun toString(): String {
        return "TaskDeleted(taskId=$taskId, eventType=$eventType)"
    }

}
