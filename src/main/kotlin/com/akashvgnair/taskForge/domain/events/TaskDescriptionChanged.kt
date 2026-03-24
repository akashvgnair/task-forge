package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription

data class TaskDescriptionChanged(
    val taskId: TaskId,
    val oldDescription: TaskDescription,
    val newDescription: TaskDescription
) : DomainEvent() {
    override val eventType = EventType.TASK_DESCRIPTION_CHANGED
    override fun toString(): String {
        return "TaskDescriptionChanged(taskId=$taskId, oldDescription=$oldDescription, newDescription=$newDescription, eventType=$eventType)"
    }

}
