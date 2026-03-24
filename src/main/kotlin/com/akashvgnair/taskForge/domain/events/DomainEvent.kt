package com.akashvgnair.taskForge.domain.events

import com.akashvgnair.taskForge.domain.valueObjects.EventId
import com.akashvgnair.taskForge.domain.valueObjects.EventType
import java.time.Instant
import java.util.UUID

abstract class DomainEvent(
    val eventId: EventId = EventId(UUID.randomUUID().toString()),
    val occurredAt: Instant = Instant.now()
) {
    abstract val eventType: EventType
    override fun toString(): String {
        return "DomainEvent(eventId=$eventId, occurredAt=$occurredAt, eventType=$eventType)"
    }
}