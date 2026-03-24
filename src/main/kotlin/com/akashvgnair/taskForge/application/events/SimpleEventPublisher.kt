package com.akashvgnair.taskForge.application.events

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.EventHandler
import com.akashvgnair.taskForge.domain.events.EventPublisher
import com.akashvgnair.taskForge.domain.valueObjects.EventType

object SimpleEventPublisher : EventPublisher {
    private val handlers: MutableMap<EventType, MutableList<EventHandler>> = mutableMapOf()

    fun registerHandler(eventType: EventType, handler: EventHandler) {
        handlers.getOrPut(eventType) { mutableListOf() }.add(handler)
    }

    override fun publish(event: DomainEvent) {
        handlers[event.eventType]?.forEach { it.handle(event) }
    }
}