package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId

data class TaskUserAssigned(val taskId: TaskId, val userId: UserId) : DomainEvent() {
    override val eventType = EventType.TASK_USER_ASSIGNED
    override fun toString(): String {
        return "TaskUserAssigned(taskId=$taskId, userId=$userId, eventType=$eventType)"
    }

}
