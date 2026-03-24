package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

data class TaskTitleChanged(val taskId: TaskId, val oldTitle: TaskTitle, val newTitle: TaskTitle): DomainEvent() {
    override val eventType = EventType.TASK_TITLE_CHANGED
    override fun toString(): String {
        return "TaskTitleChanged(taskId=$taskId, oldTitle=$oldTitle, newTitle=$newTitle, eventType=$eventType)"
    }

}
