package com.akashvgnair.taskForge.application.events

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.EventHandler
import com.akashvgnair.taskForge.domain.events.EventPublisher

object SimpleEventPublisher : EventPublisher {
    private val handlers: MutableList<EventHandler> = mutableListOf()

    fun registerHandler(handler: EventHandler) {
        handlers.add(handler)
    }

    override fun publish(event: DomainEvent) {
        handlers.forEach {
            it.handle(event)
        }
    }
}