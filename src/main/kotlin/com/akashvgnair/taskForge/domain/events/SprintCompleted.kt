package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.domain.valueObjects.SprintId

data class SprintCompleted(val sprintId: SprintId) : DomainEvent() {
    override val eventType = EventType.SPRINT_COMPLETED
}
