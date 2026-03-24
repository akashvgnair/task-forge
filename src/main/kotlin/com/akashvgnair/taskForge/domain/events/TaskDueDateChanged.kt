package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import java.time.LocalDate

data class TaskDueDateChanged(val taskId: TaskId, val oldDueDate: LocalDate?, val newDueDate: LocalDate?) :
    DomainEvent() {
    override val eventType = EventType.TASK_DUE_DATE_CHANGED
    override fun toString(): String {
        return "TaskDueDateChanged(taskId=$taskId, oldDueDate=$oldDueDate, newDueDate=$newDueDate, eventType=$eventType)"
    }

}
