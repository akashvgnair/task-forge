package com.akashvgnair.taskForge.domain.events

interface EventPublisher {
    fun publish(event: DomainEvent)
}