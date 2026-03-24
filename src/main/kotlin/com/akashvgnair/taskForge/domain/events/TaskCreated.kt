package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

data class TaskCreated(
    val taskId: TaskId,
    val projectId: ProjectId,
    val title: TaskTitle
) : DomainEvent() {
    override val eventType: EventType = EventType.TASK_CREATED
    override fun toString(): String {
        return "TaskCreated(taskId=$taskId, projectId=$projectId, title=$title, eventType=$eventType)"
    }

}