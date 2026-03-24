package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId

data class TaskUserUnassigned(val taskId: TaskId) : DomainEvent() {
    override val eventType = EventType.TASK_USER_UNASSIGNED
    override fun toString(): String {
        return "TaskUserUnassigned(taskId=$taskId, eventType=$eventType)"
    }

}
