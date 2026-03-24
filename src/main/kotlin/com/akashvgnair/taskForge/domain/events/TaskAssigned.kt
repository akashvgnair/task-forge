package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId

data class TaskAssigned(val taskId: TaskId, val userId: UserId): DomainEvent() {
    override val eventType = EventType.TASK_ASSIGNED
    override fun toString(): String {
        return "TaskAssigned(taskId=$taskId, userId=$userId, eventType=$eventType)"
    }


}
