package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority

data class TaskPriorityChanged(val taskId: TaskId, val oldPriority: TaskPriority, val newPriority: TaskPriority) :
    DomainEvent() {
    override val eventType = EventType.TASK_PRIORITY_CHANGED
    override fun toString(): String {
        return "TaskPriorityChanged(taskId=$taskId, oldPriority=$oldPriority, newPriority=$newPriority, eventType=$eventType)"
    }


}
